package com.bcpraha.prj.sdbp.bl.facade.budget.baseline.report;

import java.util.Map;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.facade.budget.baseline.BCsBaselineBudgetPlanConsts;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanTemplateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetPlanTemplateReportService}
 * </p>
 * <p>
 * Description: Baseline Budget Plan Template report Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.03.2021 14:44
 */
@Service
public class BCcBaselineBudgetPlanTemplateReportService
		extends BCcAbstractSeatdebpPoiReportService<BCiBaselineBudgetPlanTemplateReportDataOTO>
		implements BCiBaselineBudgetPlanTemplateReportService {

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiBaselineBudgetPlanTemplateReportDataOTO aBaselineBudgetPlanDataOTO) {

		Map<BCnCellType, CellStyle> cellStyleMap = createCellStyleMap(aWorkbook);

		for (BCiBaselineBudgetCustomerCategoryItemOTO customerCategoryItem : aBaselineBudgetPlanDataOTO.getCustomerCategoryItemList()) {
			Sheet sheet = aWorkbook.createSheet(customerCategoryItem.getCustomerCategoryName().toUpperCase());
			setColumnWidths(sheet);
			sheet.protectSheet("This is an uncrackable, hackerproof password. Don't even try to break it! ...123456");
			createHeader(sheet, cellStyleMap, customerCategoryItem);
			int rowNum = BCsBaselineBudgetPlanConsts.HEADER_HEIGHT;
			for (BCiBaselineBudgetCarModelItemOTO modelData : customerCategoryItem.getCarModelItemList()) {
				createModelRow(sheet, rowNum++, modelData, cellStyleMap);
			}
		}
		return aWorkbook;
	}

	private void createHeader(
			Sheet aSheet,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCiBaselineBudgetCustomerCategoryItemOTO aCustomerCategoryItemOTO) {

		CellStyle firstRowStyle = aCellStyleMap.get(BCnCellType.FIRST_ROW);
		CellStyle firstRowCenterStyle = aCellStyleMap.get(BCnCellType.FIRST_ROW_CENTER);
		CellStyle secondRowStyle = aCellStyleMap.get(BCnCellType.SECOND_ROW);
		CellStyle secondRowCenterStyle = aCellStyleMap.get(BCnCellType.SECOND_ROW_CENTER);

		Row firstRow = aSheet.createRow(0);
		BCsPoiUtils.createValueCell(firstRow, 0, "Modell", firstRowCenterStyle, 1, 5);
		BCsPoiUtils.createValueCell(firstRow, 5, "UPE", firstRowCenterStyle, 1, 2);
		BCsPoiUtils.createValueCell(firstRow, 7, "Penetration FS AG", firstRowStyle, 1, 4);

		Row secondRow = aSheet.createRow(1);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.CAR_MODEL_ORDER_COLUMN_INDEX, "Nr.", secondRowStyle);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.CAR_BRAND_COLUMN_INDEX, "Marke", secondRowCenterStyle);
		BCsPoiUtils.createValueCell(
				secondRow,
				BCsBaselineBudgetPlanConsts.CAR_MODEL_BRAND_CODE_COLUMN_INDEX,
				"Bezeichnung",
				secondRowCenterStyle,
				1,
				3);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.UPE_COLUMN_INDEX, "ds UPE", secondRowCenterStyle);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.BUDGET_COLUMN_INDEX, "ds Budget Tacticals", secondRowCenterStyle);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.LEASING_RATE_INDEX, "Leasing", secondRowCenterStyle);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.FINANCING_RATE_COLUMN_INDEX, "Finanzierung", secondRowCenterStyle);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.SERVICE_RATE_COLUMN_INDEX, "Dienstleistung", secondRowCenterStyle);
		BCsPoiUtils.createValueCell(secondRow, BCsBaselineBudgetPlanConsts.MAINTENANCE_RATE_COLUMN_INDEX, "Wartung", secondRowCenterStyle);

		aSheet.getRow(BCsBaselineBudgetPlanConsts.VALID_FORMAT_CODE_ROW_NUM)
				.createCell(BCsBaselineBudgetPlanConsts.HIDDEN_COLUMN_INDEX)
				.setCellValue(BCsBaselineBudgetPlanConsts.VALID_FORMAT_CODE);

		aSheet.getRow(BCsBaselineBudgetPlanConsts.CUSTOMER_CATEGORY_CODE_ROW_NUM)
				.createCell(BCsBaselineBudgetPlanConsts.HIDDEN_COLUMN_INDEX)
				.setCellValue(aCustomerCategoryItemOTO.getCustomerCategoryCode());

	}

	private void createModelRow(
			Sheet aSheet,
			int aRowNum,
			BCiBaselineBudgetCarModelItemOTO aCarModelItem,
			Map<BCnCellType, CellStyle> aCellStyleMap) {

		boolean oddRow = aRowNum % 2 != 0;
		CellStyle cellStyle = oddRow ? aCellStyleMap.get(BCnCellType.MODEL_DARK) : aCellStyleMap.get(BCnCellType.MODEL);
		CellStyle euroCellStyle = oddRow ? aCellStyleMap.get(BCnCellType.MODEL_DARK_EURO) : aCellStyleMap.get(BCnCellType.MODEL_EURO);
		CellStyle percentCellStyle = oddRow ? aCellStyleMap.get(BCnCellType.MODEL_DARK_PERCENT) : aCellStyleMap.get(BCnCellType.MODEL_PERCENT);

		Row row = aSheet.createRow(aRowNum);

		BCsPoiUtils.createValueCell(
				row,
				BCsBaselineBudgetPlanConsts.CAR_MODEL_ORDER_COLUMN_INDEX,
				aRowNum - BCsBaselineBudgetPlanConsts.HEADER_HEIGHT + 1,
				cellStyle);
		BCsPoiUtils.createValueCell(row, BCsBaselineBudgetPlanConsts.CAR_BRAND_COLUMN_INDEX, aCarModelItem.getCarBrand(), cellStyle);
		BCsPoiUtils.createValueCell(
				row,
				BCsBaselineBudgetPlanConsts.CAR_MODEL_BRAND_CODE_COLUMN_INDEX,
				BCsCommonUtils.resolveCarModelCode(aCarModelItem.getCarBrand(), aCarModelItem.getCarModelCode()),
				cellStyle);
		BCsPoiUtils.createValueCell(row, BCsBaselineBudgetPlanConsts.CAR_MODEL_CODE_COLUMN_INDEX, aCarModelItem.getCarModelCode(), cellStyle);
		BCsPoiUtils.createValueCell(row, BCsBaselineBudgetPlanConsts.CAR_MODEL_NAME_COLUMN_INDEX, aCarModelItem.getCarModelName(), cellStyle);
		BCsPoiUtils.createValueCell(row, BCsBaselineBudgetPlanConsts.UPE_COLUMN_INDEX, aCarModelItem.getUpe(), euroCellStyle);
		BCsPoiUtils.createValueCell(row, BCsBaselineBudgetPlanConsts.BUDGET_COLUMN_INDEX, aCarModelItem.getBudget(), euroCellStyle);
		BCsPoiUtils.createValueCell(row, BCsBaselineBudgetPlanConsts.LEASING_RATE_INDEX, aCarModelItem.getLeasingRate(), percentCellStyle);
		BCsPoiUtils.createValueCell(
				row,
				BCsBaselineBudgetPlanConsts.FINANCING_RATE_COLUMN_INDEX,
				aCarModelItem.getFinancingRate(),
				percentCellStyle);
		BCsPoiUtils.createValueCell(
				row,
				BCsBaselineBudgetPlanConsts.SERVICE_RATE_COLUMN_INDEX,
				aCarModelItem.getServiceRate(),
				percentCellStyle);
		BCsPoiUtils.createValueCell(
				row,
				BCsBaselineBudgetPlanConsts.MAINTENANCE_RATE_COLUMN_INDEX,
				aCarModelItem.getMaintenanceRate(),
				percentCellStyle);
	}

	private Map<BCnCellType, CellStyle> createCellStyleMap(Workbook aWorkbook) {
		Font boldFont = aWorkbook.createFont();
		boldFont.setBold(true);

		CellStyle firstRow = aWorkbook.createCellStyle();
		firstRow.setFillForegroundColor(IndexedColors.RED.getIndex());
		firstRow.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		firstRow.setFont(boldFont);
		setBorder(firstRow);

		CellStyle firstRowCenter = aWorkbook.createCellStyle();
		firstRowCenter.setFillForegroundColor(IndexedColors.RED.getIndex());
		firstRowCenter.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		firstRowCenter.setFont(boldFont);
		firstRowCenter.setAlignment(HorizontalAlignment.CENTER);
		setBorder(firstRowCenter);

		CellStyle secondRow = aWorkbook.createCellStyle();
		secondRow.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
		secondRow.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		setBorder(secondRow);

		CellStyle secondRowCenter = aWorkbook.createCellStyle();
		secondRowCenter.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
		secondRowCenter.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		secondRowCenter.setAlignment(HorizontalAlignment.CENTER);
		setBorder(secondRowCenter);

		short euroFormat = aWorkbook.getCreationHelper().createDataFormat().getFormat("#,##0.00 €");
		short percentFormat = aWorkbook.getCreationHelper().createDataFormat().getFormat("0%");

		CellStyle model = aWorkbook.createCellStyle();
		setBorder(model);

		CellStyle modelEuro = aWorkbook.createCellStyle();
		modelEuro.setDataFormat(euroFormat);
		modelEuro.setLocked(false);
		setBorder(modelEuro);

		CellStyle modelPercent = aWorkbook.createCellStyle();
		modelPercent.setDataFormat(percentFormat);
		modelPercent.setLocked(false);
		setBorder(modelPercent);

		CellStyle modelDark = aWorkbook.createCellStyle();
		modelDark.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
		modelDark.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		modelDark.setLocked(false);
		setBorder(modelDark);

		CellStyle modelDarkEuro = aWorkbook.createCellStyle();
		modelDarkEuro.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		modelDarkEuro.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		modelDarkEuro.setDataFormat(euroFormat);
		modelDarkEuro.setLocked(false);
		setBorder(modelDarkEuro);

		CellStyle modelDarkPercent = aWorkbook.createCellStyle();
		modelDarkPercent.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		modelDarkPercent.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		modelDarkPercent.setDataFormat(percentFormat);
		modelDarkPercent.setLocked(false);
		setBorder(modelDarkPercent);

		return Map.of(
				BCnCellType.FIRST_ROW, firstRow,
				BCnCellType.FIRST_ROW_CENTER, firstRowCenter,
				BCnCellType.SECOND_ROW, secondRow,
				BCnCellType.SECOND_ROW_CENTER, secondRowCenter,
				BCnCellType.MODEL, model,
				BCnCellType.MODEL_EURO, modelEuro,
				BCnCellType.MODEL_PERCENT, modelPercent,
				BCnCellType.MODEL_DARK, modelDark,
				BCnCellType.MODEL_DARK_EURO, modelDarkEuro,
				BCnCellType.MODEL_DARK_PERCENT, modelDarkPercent
		);
	}

	void setBorder(CellStyle aCellStyle) {
		aCellStyle.setBorderBottom(BorderStyle.THIN);
		aCellStyle.setBorderTop(BorderStyle.THIN);
		aCellStyle.setBorderLeft(BorderStyle.THIN);
		aCellStyle.setBorderRight(BorderStyle.THIN);
	}

	void setColumnWidths(Sheet aSheet) {
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.CAR_MODEL_ORDER_COLUMN_INDEX, 5 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.CAR_BRAND_COLUMN_INDEX, 9 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.CAR_MODEL_BRAND_CODE_COLUMN_INDEX, 8 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.CAR_MODEL_CODE_COLUMN_INDEX, 8 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.CAR_MODEL_NAME_COLUMN_INDEX, 42 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.UPE_COLUMN_INDEX, 12 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.BUDGET_COLUMN_INDEX, 19 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.LEASING_RATE_INDEX, 14 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.FINANCING_RATE_COLUMN_INDEX, 14 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.MAINTENANCE_RATE_COLUMN_INDEX, 14 * 256);
		aSheet.setColumnWidth(BCsBaselineBudgetPlanConsts.SERVICE_RATE_COLUMN_INDEX, 14 * 256);

		aSheet.setColumnHidden(BCsBaselineBudgetPlanConsts.HIDDEN_COLUMN_INDEX, true);
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiBaselineBudgetPlanTemplateReportDataOTO> aDataCommand) {

		BCiBaselineBudgetPlanTemplateReportDataOTO baselineBudgetPlanTemplateReportDataOTO = aDataCommand.getData();

		return "Budgetrahmen " + baselineBudgetPlanTemplateReportDataOTO.getBaselineBudgetName() + "_"
				+ baselineBudgetPlanTemplateReportDataOTO.getVersionNumber();
	}

	private enum BCnCellType {
		FIRST_ROW,
		FIRST_ROW_CENTER,
		SECOND_ROW,
		SECOND_ROW_CENTER,
		MODEL,
		MODEL_EURO,
		MODEL_PERCENT,
		MODEL_DARK,
		MODEL_DARK_EURO,
		MODEL_DARK_PERCENT,
	}

}
