package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.parser.BCsPoiParserUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdProtocolAccountingDefinitionImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionImportItemITO;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingImportParser}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2023 14:40
 */
@Component
public class BCcProtocolAccountingImportParser {

	@Autowired
	private BCcProtocolAccountingDefinitionTOHelper protocolAccountingDefinitionTOHelper;

	/**
	 * Parses import document
	 *
	 * @param aInputStream input stream
	 * @return import data
	 */
	public BCiProtocolAccountingDefinitionImportDataITO parse(InputStream aInputStream) {

		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			Sheet sheet = wb.getSheetAt(0);

			BCcDataId marketId = BCsPoiParserUtils.getDataIdValue(
					sheet.getRow(BCsProtocolAccountingDefinitionImportConsts.MARKET_NAME_ROW_INDEX),
					BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_HIDDEN_VALUE_COLUMN_INDEX);
			BCcDataId userId = BCsPoiParserUtils.getDataIdValue(
					sheet.getRow(BCsProtocolAccountingDefinitionImportConsts.USER_IDENT_ROW_INDEX),
					BCsProtocolAccountingDefinitionImportConsts.REPORT_INFO_HIDDEN_VALUE_COLUMN_INDEX);

			List<BCiProtocolAccountingDefinitionImportItemITO> importItemList = parseDataRows(sheet);

			return protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionImportDataITO(
					new BCcgdProtocolAccountingDefinitionImportDataITO(),
					marketId,
					userId,
					importItemList);
		}
		catch (IOException e) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_ERRORREADINGFILE),
					e,
					BCnMessageType.ERROR);
		}

	}

	private List<BCiProtocolAccountingDefinitionImportItemITO> parseDataRows(Sheet aSheet) {

		Date currentDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
		List<BCiProtocolAccountingDefinitionImportItemITO> importItemList = new ArrayList<>();
		for (Row row : aSheet) {
			int rowNum = row.getRowNum();
			if (rowNum <= BCsProtocolAccountingDefinitionImportConsts.HEAD_ROW_INDEX) {
				continue;
			}

			BCcDataId promoCodeId = BCsPoiParserUtils.getDataIdValue(row, BCsProtocolAccountingDefinitionImportConsts.PROMO_CODE_ID_COLUMN_INDEX);
			BCcDataId subSubChannelId = BCsPoiParserUtils.getDataIdValue(
					row,
					BCsProtocolAccountingDefinitionImportConsts.SUB_SUB_CHANNEL_ID_COLUMN_INDEX);
			BCcDataId protocolAccountingDefinitionId = BCsPoiParserUtils.getDataIdValue(
					row,
					BCsProtocolAccountingDefinitionImportConsts.PROTOCOL_ACCOUNTING_DEFINITION_ID_COLUMN_INDEX);

			if (promoCodeId == null && subSubChannelId == null && protocolAccountingDefinitionId == null) {
				continue;
			}

			String opeCode = BCsPoiParserUtils.getStringValue(row, BCsProtocolAccountingDefinitionImportConsts.OPE_CODE_COLUMN_INDEX);
			String eotpCode = BCsPoiParserUtils.getStringValue(row, BCsProtocolAccountingDefinitionImportConsts.EOTP_CODE_COLUMN_INDEX);

			Date validSince = BCsPoiParserUtils.getDateValue(row, BCsProtocolAccountingDefinitionImportConsts.VALID_SINCE_COLUMN_INDEX);
			Date validUntil = BCsPoiParserUtils.getDateValue(row, BCsProtocolAccountingDefinitionImportConsts.VALID_UNTIL_COLUMN_INDEX);

			if (StringUtils.isEmpty(opeCode) != StringUtils.isEmpty(eotpCode)) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_MISSINGACCOUNTIN),
						BCnMessageType.ERROR);
			}
			if (validUntil == null) {
				if (StringUtils.isEmpty(opeCode) && StringUtils.isEmpty(eotpCode)) {
					continue;
				}
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_MISSINGVALIDUNTIL),
						BCnMessageType.ERROR);
			}

			if (validSince == null) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_MISSINGVALIDUNTIL1),
						BCnMessageType.ERROR);
			}
			Date normalizedValidSince = BCsCommonUtils.normalizeValidSince(validSince);
			Date normalizedValidUntil = BCsCommonUtils.normalizeValidUntil(validUntil);

			if (normalizedValidSince.before(currentDate)) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_MISSINGVALIDUNTIL2),
						BCnMessageType.ERROR);
			}
			if (normalizedValidSince.after(normalizedValidUntil)) {
				throw localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLACCOUNTINGDEFINITION_PARSER_MISSINGVALIDUNTIL3),
						BCnMessageType.ERROR);
			}

			importItemList.add(protocolAccountingDefinitionTOHelper.fillProtocolAccountingDefinitionImportItemITO(
					new BCcgdProtocolAccountingDefinitionImportItemITO(),
					protocolAccountingDefinitionId,
					promoCodeId,
					subSubChannelId,
					opeCode,
					eotpCode,
					validSince,
					validUntil));

		}
		return importItemList;
	}

}