package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;

import java.util.Arrays;
import java.util.Date;
import java.util.function.Function;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.stereotype.Service;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.common.report.BCsPoiReportUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationImportReportDataOTO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationImportReportService}
 * </p>
 * <p>
 * Description: Protocol mass operation import report service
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
@Service
public class BCcProtocolMassOperationImportReportService
		extends BCcAbstractPsafsPoiReportService<BCiProtocolMassCreationImportReportDataOTO>
		implements BCiProtocolMassOperationImportReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aTemplateWorkbook, BCiProtocolMassCreationImportReportDataOTO aReportDataOTO) {

		createHiddenSheet(aTemplateWorkbook, aReportDataOTO);

		XSSFSheet sheet = (XSSFSheet) aTemplateWorkbook.getSheetAt(0);
		sheet.setDisplayZeros(true);

//		lockMainSheet(sheet);

		CellStyle unlockedTextCellStyle = sheet.getColumnStyle(0);

		CellStyle unlockedDateCellStyle = aTemplateWorkbook.createCellStyle();
		unlockedDateCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));
		unlockedDateCellStyle.setLocked(false);

		CellStyle lockedTextCellStyle = aTemplateWorkbook.createCellStyle();
		lockedTextCellStyle.setDataFormat(unlockedTextCellStyle.getDataFormat());
		lockedTextCellStyle.setLocked(true);

		CellStyle lockedTextBoldCellStyle = aTemplateWorkbook.createCellStyle();
		lockedTextBoldCellStyle.setDataFormat(unlockedTextCellStyle.getDataFormat());
		Font font = aTemplateWorkbook.createFont();
		font.setBold(true);
		lockedTextBoldCellStyle.setFont(font);
		lockedTextBoldCellStyle.setLocked(true);

		CellStyle lockedDateCellStyle = aTemplateWorkbook.createCellStyle();
		lockedDateCellStyle.setDataFormat(aTemplateWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));
		lockedDateCellStyle.setLocked(true);

		setDefaultSettingsColumnsAndRows(
				sheet,
				aReportDataOTO.isProtocolAccountingFieldsSupported(),
				unlockedTextCellStyle,
				unlockedDateCellStyle,
				lockedTextCellStyle,
				aReportDataOTO.getDefaultProtocolValidSince(),
				aReportDataOTO.getDefaultProtocolValidUntil());

		createValueCell(
				sheet.getRow(0),
				0,
				"Create protocols for the following clients based on Base condition \"" + aReportDataOTO.getProtocolBaseConditionName() + "\"",
				lockedTextBoldCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROTOCOL_BASE_CONDITION_CODE_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				aReportDataOTO.getProtocolBaseConditionCode(),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROTOCOL_BASE_CONDITION_NAME_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				aReportDataOTO.getProtocolBaseConditionName(),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROTOCOL_TYPE_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				aReportDataOTO.getProtocolTypeName(),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.MARKET_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				aReportDataOTO.getMarketName(),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.MANDANT_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				BCsLocalizator.getText(aReportDataOTO.getMandant().getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.VALID_SINCE_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				aReportDataOTO.getValidSince(),
				lockedDateCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.VALID_UNTIL_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				BCsPoiReportUtils.normalizeValidUntil(aReportDataOTO.getValidUntil()),
				lockedDateCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROMO_CODES_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				aReportDataOTO.getPromoCodeList().stream().reduce("", (a, b) ->
						a.isEmpty() ? b : a + ", " + b),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROTOCOL_LEVEL_SALES_TYPE_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				BCsLocalizator.getText(aReportDataOTO.getProtocolLevel().getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE) + " / "
						+ BCsLocalizator.getText(aReportDataOTO.getProtocolSalesType().getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE),
				lockedTextCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.DATE_ROW_INDEX),
				BCsProtocolMassOperationConsts.INFORMATION_COLUMN_INDEX,
				BCsDateTimeUtils.createCurrentDate(),
				lockedDateCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROTOCOL_STATE_ROW_INDEX),
				BCsProtocolMassOperationConsts.OPTIONS_COLUMN_INDEX,
				BCsLocalizator.getText(BCnProtocolState.IN_PROCESS.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE),
				lockedTextBoldCellStyle);

		createValueCell(
				sheet.getRow(BCsProtocolMassOperationConsts.PROTOCOL_STATE_ROW_INDEX),
				BCsProtocolMassOperationConsts.OPTIONS_COLUMN_INDEX + 1,
				BCsLocalizator.getText(BCnProtocolState.RELEASED.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE),
				lockedTextBoldCellStyle);

		int i = BCsProtocolMassOperationConsts.OPTIONS_COLUMN_INDEX;
		for (BCnProtocolDealerAccessType protocolDealerAccessType : aReportDataOTO.getAvailableProtocolDealerAccessTypeList()) {
			createValueCell(
					sheet.getRow(BCsProtocolMassOperationConsts.DEALER_VISIBILITY_ROW_INDEX),
					i,
					BCsLocalizator.getText(protocolDealerAccessType.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE),
					lockedTextBoldCellStyle);
			i++;
		}

		addValidations(sheet, aReportDataOTO);

		return aTemplateWorkbook;
	}

	private void createHiddenSheet(Workbook aTemplateWorkbook, BCiProtocolMassCreationImportReportDataOTO aReportDataOTO) {
		XSSFSheet sheet = (XSSFSheet) aTemplateWorkbook.createSheet(BCsProtocolMassOperationConsts.HIDDEN_SHEET_NAME);

		sheet.protectSheet(BCsProtocolMassOperationConsts.PASSWORD);

		CellStyle lockedCellStyle = aTemplateWorkbook.createCellStyle();
		lockedCellStyle.setLocked(true);

		createValueCell(
				sheet.createRow(BCsProtocolMassOperationConsts.HIDDEN_PROTOCOL_BASE_CONDITION_ID_ROW_INDEX),
				BCsProtocolMassOperationConsts.HIDDEN_COLUMN_INDEX,
				aReportDataOTO.getProtocolBaseConditionId().getValue(),
				lockedCellStyle);

		sheet.setColumnHidden(BCsProtocolMassOperationConsts.HIDDEN_COLUMN_INDEX, true);

		int sheetIndex = aTemplateWorkbook.getSheetIndex(BCsProtocolMassOperationConsts.HIDDEN_SHEET_NAME);

		aTemplateWorkbook.setSheetHidden(sheetIndex, true);
	}

	private void lockMainSheet(XSSFSheet aSheet) {

		// SPECIFIC LOCKING SHEET
		/*CTSheetProtection sheetProtection = aSheet.getCTWorksheet().addNewSheetProtection();
		aSheet.setSheetPassword(BCsProtocolMassOperationConsts.PASSWORD, null);
		sheetProtection.setSheet(true);
		sheetProtection.setSelectLockedCells(true);
		sheetProtection.setSelectUnlockedCells(true);
		sheetProtection.setFormatCells(true);
		sheetProtection.setFormatColumns(true);
		sheetProtection.setFormatRows(true);
		sheetProtection.setInsertColumns(true);
		sheetProtection.setInsertRows(true);
		sheetProtection.setInsertHyperlinks(true);
		sheetProtection.setDeleteColumns(true);
		sheetProtection.setDeleteRows(true);
		sheetProtection.setSort(true);
		sheetProtection.setAutoFilter(true);
		sheetProtection.setPivotTables(true);
		sheetProtection.setObjects(true);
		sheetProtection.setObjects(true);
		sheetProtection.setScenarios(true);*/

		// SIMPLE LOCKING SHEET
		aSheet.protectSheet(BCsProtocolMassOperationConsts.PASSWORD);
	}

	private void setDefaultSettingsColumnsAndRows(
			Sheet aSheet,
			boolean aIsProtocolAccountingFieldsSupported,
			CellStyle aUnlockedTextCellStyle,
			CellStyle aUnlockedDateCellStyle,
			CellStyle aLockedTextCellStyle,
			Date aDefaultProtocolValidSince,
			Date aDefaultProtocolValidUntil) {

		CellStyle protocolAccountingFieldsCellStyle = aIsProtocolAccountingFieldsSupported ? aUnlockedTextCellStyle : aLockedTextCellStyle;

		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.CUSTOMER_NAME_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.PROMO_CODES_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.TCO_CODE_COLUMN_INDEX, protocolAccountingFieldsCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.CASH_CCB_CODE_COLUMN_INDEX, protocolAccountingFieldsCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.LEASER_CCB_CODE_COLUMN_INDEX, protocolAccountingFieldsCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.ASSIGNMENT_AREA_NAME_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.PROTOCOL_VALID_SINCE_COLUMN_INDEX, aUnlockedDateCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.PROTOCOL_VALID_UNTIL_COLUMN_INDEX, aUnlockedDateCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.PROTOCOL_STATE_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.DEALER_ACCESS_TYPE_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.DEALER_RRDI_CODES_COLUMN_INDEX, aUnlockedTextCellStyle);
		aSheet.setDefaultColumnStyle(BCsProtocolMassOperationConsts.CUSTOMER_LEASER_NATIONAL_IDS_COLUMN_INDEX, aUnlockedTextCellStyle);

		Row dataRow = aSheet.createRow(BCsProtocolMassOperationConsts.DATA_ROW);
		createValueCell(
				dataRow,
				BCsProtocolMassOperationConsts.PROTOCOL_VALID_SINCE_COLUMN_INDEX,
				aDefaultProtocolValidSince,
				aUnlockedDateCellStyle);
		createValueCell(
				dataRow,
				BCsProtocolMassOperationConsts.PROTOCOL_VALID_UNTIL_COLUMN_INDEX,
				BCsPoiReportUtils.normalizeValidUntil(aDefaultProtocolValidUntil),
				aUnlockedDateCellStyle);

		for (int i = 0; i < BCsProtocolMassOperationConsts.DATA_ROW - 1; i++) {
			Row row = aSheet.getRow(i);
			row = row != null ? row : aSheet.createRow(i);
			row.setRowStyle(aLockedTextCellStyle);
		}

		if (!aIsProtocolAccountingFieldsSupported) {
			aSheet.setColumnHidden(BCsProtocolMassOperationConsts.TCO_CODE_COLUMN_INDEX, true);
			aSheet.setColumnHidden(BCsProtocolMassOperationConsts.CASH_CCB_CODE_COLUMN_INDEX, true);
			aSheet.setColumnHidden(BCsProtocolMassOperationConsts.LEASER_CCB_CODE_COLUMN_INDEX, true);
		}
	}

	private void addValidations(Sheet aSheet, BCiProtocolMassCreationImportReportDataOTO aReportDataOTO) {

		addMaxLengthValidation(
				aSheet,
				BCcgMetadata.DPR_PROTOCOL_ENTITY.TCO_CODE_LENGTH,
				BCsProtocolMassOperationConsts.TCO_CODE_COLUMN_INDEX);
		addMaxLengthValidation(
				aSheet,
				BCcgMetadata.DPR_PROTOCOL_ENTITY.CASH_CCB_CODE_LENGTH,
				BCsProtocolMassOperationConsts.CASH_CCB_CODE_COLUMN_INDEX);
		addMaxLengthValidation(
				aSheet,
				BCcgMetadata.DPR_PROTOCOL_ENTITY.LEASER_CCB_CODE_LENGTH,
				BCsProtocolMassOperationConsts.LEASER_CCB_CODE_COLUMN_INDEX);
		addDropDownValidation(
				aSheet,
				new String[] {
						BCsLocalizator.getText(BCnProtocolState.IN_PROCESS.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE),
						BCsLocalizator.getText(BCnProtocolState.RELEASED.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE)
				},
				BCsProtocolMassOperationConsts.PROTOCOL_STATE_COLUMN_INDEX);
		addDropDownValidation(
				aSheet,
				aReportDataOTO.getAvailableProtocolDealerAccessTypeList().stream()
						.map(protocolDealerAccessType ->
								BCsLocalizator.getText(protocolDealerAccessType.getLocalizationKey(), BCsProtocolMassOperationConsts.LOCALE))
						.toArray(String[]::new),
				BCsProtocolMassOperationConsts.DEALER_ACCESS_TYPE_COLUMN_INDEX);
	}

	private void addMaxLengthValidation(Sheet aSheet, int aMaxLength, int aColumnIndex) {

		addValidation(
				aSheet,
				aDataValidationHelper -> aDataValidationHelper.createTextLengthConstraint(
						DataValidationConstraint.OperatorType.LESS_OR_EQUAL,
						Integer.toString(aMaxLength),
						null),
				aColumnIndex, " Please make sure, the maximum length (" + aMaxLength + " digits) of the field is not exceeded.");
	}

	private void addDropDownValidation(Sheet aSheet, String[] aAvailableTextArray, int aColumnIndex) {

		addValidation(
				aSheet,
				aDataValidationHelper -> aDataValidationHelper.createExplicitListConstraint(aAvailableTextArray),
				aColumnIndex,
				" Available values are:\n" + Arrays.stream(aAvailableTextArray).reduce("", (a, b) -> a + "\n" + b));
	}

	private void addValidation(
			Sheet aSheet,
			Function<DataValidationHelper, DataValidationConstraint> aDataValidationConstraintCreation,
			int aColumnIndex,
			String aErrorText) {

		Row row = aSheet.getRow(BCsProtocolMassOperationConsts.DATA_ROW - 1);
		Cell cell = row.getCell(aColumnIndex);

		DataValidationHelper dvHelper = aSheet.getDataValidationHelper();
		DataValidationConstraint dvConstraint = aDataValidationConstraintCreation.apply(dvHelper);
		CellRangeAddressList addressList = new CellRangeAddressList(
				BCsProtocolMassOperationConsts.DATA_ROW,
				BCsProtocolMassOperationConsts.MAX_ROW_INDEX,
				aColumnIndex,
				aColumnIndex);
		DataValidation validation = dvHelper.createValidation(dvConstraint, addressList);
		validation.createErrorBox("Invalid value", "The value in column " + cell.getStringCellValue() + " is invalid." + aErrorText);
		validation.setShowErrorBox(true);
		validation.setEmptyCellAllowed(true);
		aSheet.addValidationData(validation);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return "com/bcpraha/prj/psafs/bl/facade/protocol/mass/protocol_mass_operation_import_template.xlsx";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolMassCreationImportReportDataOTO> aDataCommand) {
		BCiProtocolMassCreationImportReportDataOTO protocolMassCreationImportReportDataOTO = aDataCommand.getData();

		return BCsCommonUtils.concatenateValues(
				"_",
				protocolMassCreationImportReportDataOTO.getProtocolBaseConditionCode(),
				BCsLocalizator.getText(
						protocolMassCreationImportReportDataOTO.getMandant().getLocalizationKey(),
						BCsProtocolMassOperationConsts.LOCALE),
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale()));
	}
}
