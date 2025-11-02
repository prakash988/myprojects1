package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.report;

import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcCommonAbstractPoiReportFiller;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.BCsVolumeForecastPlanConsts;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanTemplateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanTemplateReportFiller}
 * </p>
 * <p>
 * Description: Volume Forecast Plan Template Report Filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 31.05.2022 16:38
 */
public class BCcVolumeForecastPlanTemplateReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiVolumeForecastPlanTemplateReportDataOTO, XSSFWorkbook>
		implements BCiVolumeForecastPlanTemplateReportFiller {

	private final CellStyle sheetSubtitleCellStyle;
	private final CellStyle sheetTitleCellStyle;
	private final CellStyle carModelCellStyle;
	private final CellStyle customerCategoryHeaderStyle;
	private final CellStyle planningValueStyle;
	private final CellStyle monthCellStyle;
	private final CellStyle monthTypeCellStyle;
	private final CellStyle totalHeaderCellStyle;
	private final CellStyle totalValueCellStyle;
	private final CellStyle totalCustomerCategoryValueCellStyle;

	protected BCcVolumeForecastPlanTemplateReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);

		Font boldFont = createBoldFont(aWorkbook);
		Font boldWhiteFont = createBoldWhiteFont(aWorkbook);

		sheetSubtitleCellStyle = createTitleCellStyle(aWorkbook, false);
		sheetTitleCellStyle = createTitleCellStyle(aWorkbook, true);

		carModelCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, boldFont, true, false);

		customerCategoryHeaderStyle = createCellStyle(aWorkbook, IndexedColors.GREY_25_PERCENT, boldFont, true, false);
		planningValueStyle = createCellStyle(aWorkbook, IndexedColors.YELLOW, null, true, false);
		planningValueStyle.setLocked(false);

		monthCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, boldWhiteFont, true, true);
		monthTypeCellStyle = createCellStyle(aWorkbook, IndexedColors.GOLD, boldFont, true, true);

		totalHeaderCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, boldWhiteFont, true, false);
		totalValueCellStyle = createCellStyle(aWorkbook, IndexedColors.GREY_25_PERCENT, boldFont, true, false);
		totalCustomerCategoryValueCellStyle = createCellStyle(aWorkbook, IndexedColors.GREY_25_PERCENT, null, true, false);
	}

	/**
	 * Fill in the report (workbook).
	 *
	 * @param aReportData report data
	 * @return filled workbook
	 */
	@Override
	public Workbook fill(BCiVolumeForecastPlanTemplateReportDataOTO aReportData) {
		Workbook workbook = getWorkbook();

		Sheet sheet = workbook.createSheet("Upload-Template");
		sheet.setDisplayGridlines(false);
		sheet.createFreezePane(1, BCsVolumeForecastPlanConsts.VALUES_START_ROW_INDEX);
		sheet.setColumnHidden(BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX, true);  // codes used for parser
		sheet.setColumnHidden(BCsVolumeForecastPlanConsts.CAR_BRAND_COLUMN_INDEX, true);  // codes used for parser
		sheet.setColumnWidth(BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX - 1, 1000); // empty (separating) column
		sheet.protectSheet("Tohle heslo snad nikdo neuhodne... 125Fpfo45f5TR61Lu548FFGTy78");

		createHeader(sheet, aReportData);

		boolean isActualDataEnabled = aReportData.isActualDataEnabled();
		BCnForecastPeriodType forecastPeriodType = aReportData.getForecastPeriodType();
		int period = isActualDataEnabled
				? forecastPeriodType.getActualPeriod() + forecastPeriodType.getPlannedPeriod() : forecastPeriodType.getPlannedPeriod();
		List<BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO> customerCategoryList = aReportData.getCustomerCategoryTemplateReportItemList();
		List<BCiVolumeForecastPlanCarModelTemplateReportItemOTO> carModelList = aReportData.getCarModelReportItemList();

		int rowNum = BCsVolumeForecastPlanConsts.VALUES_START_ROW_INDEX;
		for (BCiVolumeForecastPlanCarModelTemplateReportItemOTO carModelItem : carModelList) {
			rowNum = resolveCarModelSection(sheet, rowNum, period, carModelItem, customerCategoryList);
			rowNum++;
		}

		rowNum++;
		resolveTotalSection(sheet, rowNum, period, customerCategoryList);

		sheet.autoSizeColumn(BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX);

		return workbook;
	}

	private void createHeader(
			Sheet aSheet,
			BCiVolumeForecastPlanTemplateReportDataOTO aReportData) {

		Row firstRow = aSheet.createRow(0);
		BCsPoiUtils.createValueCell(
				firstRow,
				BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX,
				aReportData.getPlanName(),
				sheetTitleCellStyle);
		BCsPoiUtils.createValueCell(
				firstRow,
				BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX,
				BCsVolumeForecastPlanConsts.VALID_FORMAT_CODE,
				sheetTitleCellStyle);

		Row secondRow = aSheet.createRow(1);
		BCsPoiUtils.createValueCell(
				secondRow,
				BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX,
				aReportData.getDataSourceType(),
				sheetSubtitleCellStyle);

		Row monthRow = aSheet.createRow(BCsVolumeForecastPlanConsts.MONTH_ROW_INDEX);
		Row underMonthRow = aSheet.createRow(BCsVolumeForecastPlanConsts.MONTH_ROW_INDEX + 1);

		List<BCnPlanningMonth> actualMonthList = aReportData.getActualMonthList();
		List<BCnPlanningMonth> forecastMonthList = aReportData.getForecastMonthList();

		if (aReportData.isActualDataEnabled()) {
			createMonthCells(
					BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX,
					actualMonthList,
					monthRow,
					underMonthRow,
					"IST"
			);
			createMonthCells(
					BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX + actualMonthList.size(),
					forecastMonthList,
					monthRow,
					underMonthRow,
					"FC"
			);
		}
		else {
			createMonthCells(
					BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX,
					forecastMonthList,
					monthRow,
					underMonthRow,
					"FC"
			);
		}
	}

	private void createMonthCells(
			int aStartColIdx,
			List<BCnPlanningMonth> aMonthList,
			Row aMonthRow,
			Row aUnderMonthRow,
			String aUnderMonthCellName) {

		for (int i = 0; i < aMonthList.size(); i++) {
			int columnIndex = aStartColIdx + i;
			BCnPlanningMonth month = aMonthList.get(i);

			BCsPoiUtils.createValueCell(aMonthRow, columnIndex, month.getShortName(), monthCellStyle);
			BCsPoiUtils.createValueCell(aUnderMonthRow, columnIndex, aUnderMonthCellName, monthTypeCellStyle);
		}
	}

	private int resolveCarModelSection(
			Sheet aSheet,
			int aRowNum,
			int aPeriod,
			BCiVolumeForecastPlanCarModelTemplateReportItemOTO aCarModelItem,
			List<BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO> aCustomerCategoryList) {

		int rowNum = aRowNum;

		Row carModelRow = aSheet.createRow(rowNum++);

		BCsPoiUtils.createValueCell(
				carModelRow,
				BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX,
				aCarModelItem.getCarModelName(),
				carModelCellStyle);
		BCsPoiUtils.createValueCell(
				carModelRow,
				BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX,
				aCarModelItem.getCarModelCode(),
				carModelCellStyle);
		BCsPoiUtils.createValueCell(
				carModelRow,
				BCsVolumeForecastPlanConsts.CAR_BRAND_COLUMN_INDEX,
				aCarModelItem.getCarBrand().getItemCode(),
				carModelCellStyle);

		for (int i = 0; i < aPeriod; i++) {
			int columnIndex = BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX + i;

			BCsPoiUtils.createSumCell(carModelRow, columnIndex, rowNum + 1, rowNum + aCustomerCategoryList.size(), carModelCellStyle);
		}
		for (BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO customerCategoryItem : aCustomerCategoryList) {
			Row customerCategoryRow = aSheet.createRow(rowNum++);

			BCsPoiUtils.createValueCell(
					customerCategoryRow,
					BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX,
					customerCategoryItem.getCustomerCategoryName(),
					customerCategoryHeaderStyle);
			BCsPoiUtils.createValueCell(
					customerCategoryRow,
					BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX,
					customerCategoryItem.getCustomerCategoryCode(),
					customerCategoryHeaderStyle);

			for (int i = 0; i < aPeriod; i++) {
				int columnIndex = BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX + i;
				BCsPoiUtils.createValueCell(customerCategoryRow, columnIndex, null, planningValueStyle);
			}
		}

		return rowNum;
	}

	private int resolveTotalSection(
			Sheet aSheet,
			int aRowNum,
			int aPeriod,
			List<BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO> aCustomerCategoryList) {

		int rowNum = aRowNum;

		Row totalRow = aSheet.createRow(rowNum++);
		BCsPoiUtils.createValueCell(totalRow, BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX, "GESAMT", totalHeaderCellStyle);
		BCsPoiUtils.createValueCell(
				totalRow,
				BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX,
				BCsVolumeForecastPlanConsts.TOTAL_CUSTOMER_CATEGORIES_SECTION_CODE,
				totalHeaderCellStyle);

		for (int i = 0; i < aPeriod; i++) {
			int columnIndex = BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX + i;

			BCsPoiUtils.createSumCell(totalRow, columnIndex, rowNum + 1, rowNum + aCustomerCategoryList.size(), totalValueCellStyle);
		}

		for (BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO customerCategoryItem : aCustomerCategoryList) {
			Row totalCustomerCategoryRow = aSheet.createRow(rowNum++);

			BCsPoiUtils.createValueCell(
					totalCustomerCategoryRow,
					BCsVolumeForecastPlanConsts.DATA_NAME_COLUMN_INDEX,
					customerCategoryItem.getCustomerCategoryName(),
					customerCategoryHeaderStyle);
			BCsPoiUtils.createValueCell(
					totalCustomerCategoryRow,
					BCsVolumeForecastPlanConsts.DATA_CODE_COLUMN_INDEX,
					customerCategoryItem.getCustomerCategoryCode(),
					customerCategoryHeaderStyle);

			for (int i = 0; i < aPeriod; i++) {
				int columnIndex = BCsVolumeForecastPlanConsts.VALUES_START_COLUMN_INDEX + i;

				Cell cell = BCsPoiUtils.createValueCell(totalCustomerCategoryRow, columnIndex, null, totalCustomerCategoryValueCellStyle);

				String formula = getCustomerCategorySumFormula(columnIndex, rowNum, aCustomerCategoryList.size());
				cell.setCellFormula(formula);
			}
		}

		return rowNum;
	}

	private String getCustomerCategorySumFormula(int aColumnIndex, int aRowNum, int aLength) {
		String colString = CellReference.convertNumToColString(aColumnIndex);
		StringBuilder formulaBuilder = new StringBuilder("SUM(");
		for (int j = aRowNum - aLength - 3; j >= BCsVolumeForecastPlanConsts.VALUES_START_ROW_INDEX; j -= aLength + 2) {
			if (j < aRowNum - aLength - 3) {
				formulaBuilder.append(",");
			}
			formulaBuilder.append(colString).append(j);
		}
		formulaBuilder.append(")");

		return formulaBuilder.toString();
	}

	private CellStyle createTitleCellStyle(Workbook aWorkbook, boolean aIsBold) {
		Font font = aWorkbook.createFont();
		font.setBold(aIsBold);
		font.setFontHeightInPoints((short) 24);

		CellStyle cellStyle = aWorkbook.createCellStyle();
		cellStyle.setFont(font);
		return cellStyle;
	}

	private CellStyle createCellStyle(Workbook aWorkbook, IndexedColors aColor, Font aFont, boolean aBorders, boolean aCenter) {
		XSSFCellStyle cellStyle = (XSSFCellStyle) aWorkbook.createCellStyle();

		if (aColor != null) {
			cellStyle.setFillForegroundColor(aColor.getIndex());
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}

		if (aFont != null) {
			cellStyle.setFont(aFont);
		}

		if (aBorders) {
			BCsPoiUtils.setBordersStyle(cellStyle, BorderStyle.THIN);
		}
		if (aCenter) {
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
		}
		return cellStyle;
	}

	private Font createBoldFont(Workbook aWorkbook) {
		Font font = aWorkbook.createFont();
		font.setBold(true);
		return font;
	}

	private Font createBoldWhiteFont(Workbook aWorkbook) {
		Font font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());
		return font;
	}

}
