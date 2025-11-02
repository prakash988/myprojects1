package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.parser.BCsPoiParserUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolCreationImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolCreationImportItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationImportDataITO;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationImportParser}
 * </p>
 * <p>
 * Description: Protocol mass operation import parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.06.2023 14:34
 */
@Component
public class BCcProtocolMassOperationImportParser {

	@Autowired
	private BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper;

	/**
	 * Parses import document
	 *
	 * @param aInputStream input stream
	 * @return import data
	 */
	public BCiProtocolMassCreationImportDataITO parse(InputStream aInputStream) {

		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			BCcDataId protocolBaseConditionId = resolveProtocolBaseConditionId(wb);

			Sheet sheet = wb.getSheetAt(0);

			List<BCiProtocolCreationImportItemITO> importItemList = parseDataRows(sheet);

			return protocolMassOperationTOHelper.fillProtocolMassCreationImportDataITO(
					new BCcgdProtocolMassCreationImportDataITO(),
					protocolBaseConditionId,
					importItemList);
		}
		catch (IOException e) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLMASSOPERATION_PARSER_ERRORREADINGFILE),
					e,
					BCnMessageType.ERROR);
		}
	}

	private BCcDataId resolveProtocolBaseConditionId(Workbook aWorkbook) {
		Sheet sheet = aWorkbook.getSheet(BCsProtocolMassOperationConsts.HIDDEN_SHEET_NAME);

		BCcDataId protocolBaseConditionId = BCsPoiParserUtils.getDataIdValue(
				sheet.getRow(BCsProtocolMassOperationConsts.HIDDEN_PROTOCOL_BASE_CONDITION_ID_ROW_INDEX),
				BCsProtocolMassOperationConsts.HIDDEN_COLUMN_INDEX);

		return protocolBaseConditionId;
	}

	private List<BCiProtocolCreationImportItemITO> parseDataRows(Sheet aSheet) {

		List<BCiProtocolCreationImportItemITO> importItemList = new ArrayList<>();
		for (Row row : aSheet) {
			int rowNum = row.getRowNum();
			if (rowNum < BCsProtocolMassOperationConsts.DATA_ROW) {
				continue;
			}

			String customerNationalIdent = BCsPoiParserUtils.getStringValue(
					row,
					BCsProtocolMassOperationConsts.CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX);
			String customerName = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.CUSTOMER_NAME_COLUMN_INDEX);
			String promoCodes = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.PROMO_CODES_COLUMN_INDEX);
			String tcoCode = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.TCO_CODE_COLUMN_INDEX);
			String cashCcbCode = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.CASH_CCB_CODE_COLUMN_INDEX);
			String leaserCcbCode = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.LEASER_CCB_CODE_COLUMN_INDEX);
			String assignmentAreaName = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.ASSIGNMENT_AREA_NAME_COLUMN_INDEX);
			Date validSince = BCsPoiParserUtils.getDateValue(row, BCsProtocolMassOperationConsts.PROTOCOL_VALID_SINCE_COLUMN_INDEX);
			Date validUntil = BCsPoiParserUtils.getDateValue(row, BCsProtocolMassOperationConsts.PROTOCOL_VALID_UNTIL_COLUMN_INDEX);
			String protocolStateValue = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.PROTOCOL_STATE_COLUMN_INDEX);
			String dealerAccessTypeValue = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.DEALER_ACCESS_TYPE_COLUMN_INDEX);
			String dealerRrdiCodes = BCsPoiParserUtils.getStringValue(row, BCsProtocolMassOperationConsts.DEALER_RRDI_CODES_COLUMN_INDEX);
			String customerLeaserNationalIds = BCsPoiParserUtils.getStringValue(
					row,
					BCsProtocolMassOperationConsts.CUSTOMER_LEASER_NATIONAL_IDS_COLUMN_INDEX);

			if (StringUtils.isEmpty(customerNationalIdent)
					&& StringUtils.isEmpty(customerName)
					&& StringUtils.isEmpty(promoCodes)
					&& StringUtils.isEmpty(tcoCode)
					&& StringUtils.isEmpty(cashCcbCode)
					&& StringUtils.isEmpty(leaserCcbCode)
					&& StringUtils.isEmpty(assignmentAreaName)
					&& validSince == null && validUntil == null
					&& StringUtils.isEmpty(protocolStateValue)
					&& StringUtils.isEmpty(dealerAccessTypeValue)
					&& StringUtils.isEmpty(dealerRrdiCodes)
					&& StringUtils.isEmpty(customerLeaserNationalIds)) {
				continue;
			}

			Date normalizedValidSince = validSince != null ? BCsCommonUtils.normalizeValidSince(validSince) : null;
			Date normalizedValidUntil = validUntil != null ? BCsCommonUtils.normalizeValidUntil(validUntil) : null;

			BCnProtocolState protocolState = null;
			if (protocolStateValue != null) {
				for (BCnProtocolState locProtocolState : BCnProtocolState.values()) {
					if (BCsLocalizator.getText(
							locProtocolState.getLocalizationKey(),
							BCsProtocolMassOperationConsts.LOCALE).equals(protocolStateValue)) {
						protocolState = locProtocolState;
						break;
					}
				}
			}

			BCnProtocolDealerAccessType dealerAccessType = null;
			if (dealerAccessTypeValue != null) {
				for (BCnProtocolDealerAccessType locDealerAccessType : BCnProtocolDealerAccessType.values()) {
					if (BCsLocalizator.getText(locDealerAccessType.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE).equals(
							dealerAccessTypeValue)) {
						dealerAccessType = locDealerAccessType;
						break;
					}
				}
			}

			List<String> promoCodeList = resolveValueList(promoCodes);
			List<String> dealerRrdiCodeList = resolveValueList(dealerRrdiCodes);
			List<String> customerLeaserNationalIdentList = resolveValueList(customerLeaserNationalIds);

			importItemList.add(protocolMassOperationTOHelper.fillProtocolCreationImportItemITO(
					new BCcgdProtocolCreationImportItemITO(),
					customerNationalIdent,
					customerName,
					promoCodeList,
					tcoCode,
					cashCcbCode,
					leaserCcbCode,
					assignmentAreaName,
					normalizedValidSince,
					normalizedValidUntil,
					protocolState,
					dealerAccessType,
					dealerRrdiCodeList,
					customerLeaserNationalIdentList));

		}
		return importItemList;
	}

	private List<String> resolveValueList(String aValue) {
		if (StringUtils.isEmpty(aValue)) {
			return Collections.emptyList();
		}

		List<String> valueList = Arrays.stream(aValue.split(","))
				.map(StringUtils::trimToNull)
				.filter(Objects::nonNull)
				.collect(Collectors.toList());
		return valueList;
	}

}