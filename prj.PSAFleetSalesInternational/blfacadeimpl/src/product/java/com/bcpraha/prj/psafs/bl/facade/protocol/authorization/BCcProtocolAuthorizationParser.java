package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionItemITO;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationParser}
 * </p>
 * <p>
 * Description: protocol authorization parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/21/2021 12:58 PM
 */
@Component
public class BCcProtocolAuthorizationParser implements BCiProtocolAuthorizationParser {

	@Autowired
	private BCcProtocolAuthorizationTOHelper protocolAuthorizationTOHelper;

	@Override
	public BCiProtocolAuthorizationDataITO parse(InputStream aInputStream) {

		BCiProtocolAuthorizationDataITO protocolAuthorizationDataITO;
		try (Workbook wb = WorkbookFactory.create(aInputStream)) {

			Sheet sheet = wb.getSheetAt(0);
			Cell marketCodeCell = sheet.getRow(BCsProtocolAuthorizationConsts.MARKET_CODE_ROW_INDEX)
					.getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell mandantCell = sheet.getRow(BCsProtocolAuthorizationConsts.MANDANT_ROW_INDEX)
					.getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell protocolAuthorizationLevelCell = sheet.getRow(BCsProtocolAuthorizationConsts.PROTOCOL_AUTHORIZATION_LEVEL_ROW_INDEX)
					.getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell protocolBehaviorCell = sheet.getRow(BCsProtocolAuthorizationConsts.PROTOCOL_BEHAVIOR_ROW_INDEX)
					.getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell restrictionType1Cell = sheet.getRow(BCsProtocolAuthorizationConsts.RESTRICTION_TYPE_1_ROW_INDEX)
					.getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell restrictionType2Cell = sheet.getRow(BCsProtocolAuthorizationConsts.RESTRICTION_TYPE_2_ROW_INDEX)
					.getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell promoCodeNumberCell = sheet.getRow(BCsProtocolAuthorizationConsts.PROMO_CODE_ROW_INDEX).getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);
			Cell carModelNumberCell = sheet.getRow(BCsProtocolAuthorizationConsts.CAR_MODEL_ROW_INDEX).getCell(BCsProtocolAuthorizationConsts.HIDDEN_COLUMN_INDEX);

			if (marketCodeCell == null
					|| marketCodeCell.getStringCellValue() == null
					|| mandantCell == null
					|| mandantCell.getStringCellValue() == null
					|| protocolAuthorizationLevelCell == null
					|| protocolAuthorizationLevelCell.getStringCellValue() == null
					|| protocolBehaviorCell == null
					|| protocolBehaviorCell.getStringCellValue() == null
					|| restrictionType1Cell == null
					|| restrictionType1Cell.getStringCellValue() == null
					|| restrictionType2Cell == null
					|| restrictionType2Cell.getStringCellValue() == null
					|| promoCodeNumberCell == null
					|| carModelNumberCell == null) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgPSAFSBundle.FACADE_PROTOCOLAUTHORIZATION_PARSER_WRONGEXCELFORMAT),
						BCnMessageType.ERROR);
			}

			String marketCode = marketCodeCell.getStringCellValue();
			BCnMandant mandant = BCnMandant.findItem(mandantCell.getStringCellValue());
			BCnProtocolAuthorizationLevel protocolAuthorizationLevel = BCnProtocolAuthorizationLevel.findItem(protocolAuthorizationLevelCell.getStringCellValue());
			BCnProtocolBehavior protocolBehavior = BCnProtocolBehavior.findItem(protocolBehaviorCell.getStringCellValue());
			BCnProtocolAuthorizationRestrictionValueType restrictionType1 = BCnProtocolAuthorizationRestrictionValueType.findItem(
					restrictionType1Cell.getStringCellValue());
			BCnProtocolAuthorizationRestrictionValueType restrictionType2 = restrictionType2Cell.getStringCellValue().isEmpty()
					? null : BCnProtocolAuthorizationRestrictionValueType.findItem(restrictionType2Cell.getStringCellValue());
			double promoCodeNumber = promoCodeNumberCell.getNumericCellValue();
			double carModelNumber = carModelNumberCell.getNumericCellValue();

			List<BCnProtocolAuthorizationRestrictionValueType> restrictionTypeList = new ArrayList<>();
			restrictionTypeList.add(restrictionType1);
			if (restrictionType2 != null) {
				restrictionTypeList.add(restrictionType2);
			}

			List<BCcDataId> promoCodeIdList = new ArrayList<>();
			for (int i = 0; i < promoCodeNumber; i++) {
				Cell cell = sheet.getRow(i).getCell(BCsProtocolAuthorizationConsts.PROMO_CODE_COLUMN_INDEX);
				promoCodeIdList.add(new BCcDataId(cell.getStringCellValue()));
			}

			List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> promoCodeRestrictionIdentList = promoCodeIdList.stream()
					.map(promoCodeId -> restrictionTypeList.stream()
							.map(restrictionValueType -> Pair.of(promoCodeId, restrictionValueType)).collect(Collectors.toList()))
					.flatMap(List::stream)
					.collect(Collectors.toList());

			protocolAuthorizationDataITO = parseCarModelDataRows(
					sheet,
					marketCode,
					mandant,
					protocolAuthorizationLevel,
					protocolBehavior,
					carModelNumber,
					promoCodeRestrictionIdentList);

		}
		catch (IOException e) {
			throw localizableException(
					BCsLocalizator.getText(BCrgPSAFSBundle.FACADE_PROTOCOLAUTHORIZATION_PARSER_ERRORREADINGFILE),
					e,
					BCnMessageType.ERROR);
		}
		return protocolAuthorizationDataITO;
	}

	private BCiProtocolAuthorizationDataITO parseCarModelDataRows(
			Sheet aSheet,
			String aMarketCode,
			BCnMandant aMandant,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel,
			BCnProtocolBehavior aProtocolBehavior,
			double aCarModelSize,
			List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> aPromoCodeRestrictionIdentList) {

		List<BCiProtocolAuthorizationCarModelItemITO> protocolAuthorizationCarModelItemList = new ArrayList<>();
		int i = 0;
		for (Row row : aSheet) {
			if (i >= aCarModelSize) {
				break;
			}

			int rowNum = row.getRowNum();

			if (rowNum < BCsProtocolAuthorizationConsts.ROW_OFFSET) {
				continue;
			}

			Cell carModelIdCell = row.getCell(BCsProtocolAuthorizationConsts.CAR_MODEL_COLUMN_INDEX);
			BCcDataId protocolAuthorizationCarModelId = new BCcDataId(carModelIdCell.getStringCellValue());

			Cell carModelIdentificationCell = row.getCell(BCsProtocolAuthorizationConsts.CAR_MODEL_IDENTIFICATION_COLUMN_INDEX);
			String carModelIdentification = carModelIdentificationCell.getStringCellValue();

			List<BCiProtocolAuthorizationRestrictionItemITO> restrictionValueList = parseRestrictionValues(
					row,
					aPromoCodeRestrictionIdentList);

			BCiProtocolAuthorizationCarModelItemITO protocolAuthorizationCarModelItemITO = protocolAuthorizationTOHelper.fillProtocolAuthorizationCarModelItemITO(
					new BCcgdProtocolAuthorizationCarModelItemITO(),
					protocolAuthorizationCarModelId,
					carModelIdentification,
					restrictionValueList);

			protocolAuthorizationCarModelItemList.add(protocolAuthorizationCarModelItemITO);
			i++;
		}

		BCiProtocolAuthorizationDataITO protocolAuthorizationDataITO = protocolAuthorizationTOHelper.fillProtocolAuthorizationDataITO(
				new BCcgdProtocolAuthorizationDataITO(),
				aMarketCode,
				aMandant,
				aProtocolAuthorizationLevel,
				aProtocolBehavior,
				protocolAuthorizationCarModelItemList);

		return protocolAuthorizationDataITO;
	}

	//----------------------------------------------------------------------------------

	private List<BCiProtocolAuthorizationRestrictionItemITO> parseRestrictionValues(
			Row aRow,
			List<Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType>> aPromoCodeRestrictionIdentList) {
		int columnIndex = BCsProtocolAuthorizationConsts.COLUMN_OFFSET;

		List<BCiProtocolAuthorizationRestrictionItemITO> restrictionValueList = new ArrayList<>();
		for (Pair<BCcDataId, BCnProtocolAuthorizationRestrictionValueType> promoCodeRestrictionIdent : aPromoCodeRestrictionIdentList) {

			BCnProtocolAuthorizationRestrictionValueType restrictionValueType = promoCodeRestrictionIdent.getValue();
			BCcDataId promoCodeId = promoCodeRestrictionIdent.getKey();

			BigDecimal restrictionValue = resolveBigDecimalValue(aRow.getCell(columnIndex));

			if (BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE.equals(restrictionValueType)) {
				restrictionValue = BCsCommonUtils.multiplyBigDecimals(new BigDecimal(100), restrictionValue, 2, false);
			}

			BCiProtocolAuthorizationRestrictionItemITO protocolAuthorizationRestrictionItemITO = protocolAuthorizationTOHelper.fillProtocolAuthorizationRestrictionItemITO(
					new BCcgdProtocolAuthorizationRestrictionItemITO(),
					promoCodeId,
					restrictionValueType,
					restrictionValue);

			restrictionValueList.add(protocolAuthorizationRestrictionItemITO);
			columnIndex++;
		}

		return restrictionValueList;
	}

	private BigDecimal resolveBigDecimalValue(Cell aCell) {
		try {
			if (aCell.getCellType() == CellType.BLANK) {
				return null;
			}
			else {
				double numericValue = aCell.getNumericCellValue();
				return BigDecimal.valueOf(numericValue);
			}
		}
		catch (IllegalStateException aE) {
			throw localizableException(
					BCsLocalizator.getText(
							BCrgPSAFSBundle.FACADE_PROTOCOLAUTHORIZATION_PARSER_ERRORREADINGCELL,
							CellReference.convertNumToColString(aCell.getColumnIndex()), aCell.getRowIndex() + 1),
					BCnMessageType.ERROR);
		}
	}
}