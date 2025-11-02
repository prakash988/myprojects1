package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast.report;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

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
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.IndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcCommonAbstractPoiReportFiller;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCarModelReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanCustomerCategoryReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report.BCiVolumeForecastPlanReportDataOTO;

/**
 * <p>
 * Title: {@link BCcVolumeForecastPlanReportFiller}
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
 * @author vojtech.foret
 * @date 07.06.2022 15:05
 */
public class BCcVolumeForecastPlanReportFiller extends
		BCcCommonAbstractPoiReportFiller<BCiVolumeForecastPlanReportDataOTO, XSSFWorkbook>
		implements BCiVolumeForecastPlanReportFiller {

	public static final int MONTH_ROW_INDEX = 4;

	private static final int DATA_NAME_COLUMN_INDEX = 0;

	private static final int VALUES_START_ROW_INDEX = 7;
	private static final int VALUES_START_COLUMN_INDEX = 1;

	private static final int TOTAL_COLUMN_INDEX = 14;
	private static final int TOTAL_IST_COLUMN_INDEX = 16;
	private static final int TOTAL_FC_COLUMN_INDEX = 18;

	private static final int SPACE_COLUMN_WIDTH = 300;

	private static final String ACTUAL_MONTH_TYPE_STRING = "IST";
	private static final String FORECAST_MONTH_TYPE_STRING = "FC";

	private final CellStyle titleCellStyle;
	private final CellStyle subtitleCellStyle;

	private final CellStyle forecastTypeCellStyle;
	private final CellStyle monthCellStyle;
	private final CellStyle monthTypeCellStyle;

	private final CellStyle sectionHeaderCellStyle;
	private final CellStyle sectionValueCellStyle;
	private final CellStyle sectionPercentageCellStyle;

	private final List<CellStyle> customerCategoryHeaderCellStyleList;
	private final List<CellStyle> customerCategoryValueCellStyleList;
	private final List<CellStyle> customerCategoryPercentageCellStyleList;

	protected BCcVolumeForecastPlanReportFiller(XSSFWorkbook aWorkbook) {
		super(aWorkbook);

		Font boldFont = createBoldFont(aWorkbook);
		Font boldWhiteFont = createBoldWhiteFont(aWorkbook);
		short percentDataFormat = aWorkbook.createDataFormat().getFormat("0.0%");

		subtitleCellStyle = createTitleCellStyle(aWorkbook, false);
		titleCellStyle = createTitleCellStyle(aWorkbook, true);

		forecastTypeCellStyle = createCellStyle(aWorkbook, boldFont, null, false, false);
		monthCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, boldWhiteFont, null, true, true);
		monthTypeCellStyle = createCellStyle(aWorkbook, IndexedColors.GOLD, boldFont, null, true, true);

		sectionHeaderCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, boldFont, null, true, false);
		sectionValueCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, null, null, true, false);
		sectionPercentageCellStyle = createCellStyle(aWorkbook, IndexedColors.RED, null, percentDataFormat, true, false);

		IndexedColorMap indexedColorMap = new DefaultIndexedColorMap();

		XSSFColor depth1Color = new XSSFColor(new Color(100, 100, 100), indexedColorMap);
		XSSFColor depth2Color = new XSSFColor(new Color(130, 130, 130), indexedColorMap);
		XSSFColor depth3Color = new XSSFColor(new Color(160, 160, 160), indexedColorMap);
		XSSFColor depth4Color = new XSSFColor(new Color(190, 190, 190), indexedColorMap);
		XSSFColor depth5Color = new XSSFColor(new Color(210, 210, 210), indexedColorMap);
		XSSFColor depth6Color = new XSSFColor(new Color(230, 230, 230), indexedColorMap);

		customerCategoryHeaderCellStyleList = List.of(
				createCellStyle(aWorkbook, depth1Color, boldFont, null, true, false),
				createCellStyle(aWorkbook, depth2Color, boldFont, null, true, false),
				createCellStyle(aWorkbook, depth3Color, boldFont, null, true, false),
				createCellStyle(aWorkbook, depth4Color, boldFont, null, true, false),
				createCellStyle(aWorkbook, depth5Color, boldFont, null, true, false),
				createCellStyle(aWorkbook, depth6Color, boldFont, null, true, false));

		customerCategoryValueCellStyleList = List.of(
				createCellStyle(aWorkbook, depth1Color, null, null, true, false),
				createCellStyle(aWorkbook, depth2Color, null, null, true, false),
				createCellStyle(aWorkbook, depth3Color, null, null, true, false),
				createCellStyle(aWorkbook, depth4Color, null, null, true, false),
				createCellStyle(aWorkbook, depth5Color, null, null, true, false),
				createCellStyle(aWorkbook, depth6Color, null, null, true, false));

		customerCategoryPercentageCellStyleList = List.of(
				createCellStyle(aWorkbook, depth1Color, null, percentDataFormat, true, false),
				createCellStyle(aWorkbook, depth2Color, null, percentDataFormat, true, false),
				createCellStyle(aWorkbook, depth3Color, null, percentDataFormat, true, false),
				createCellStyle(aWorkbook, depth4Color, null, percentDataFormat, true, false),
				createCellStyle(aWorkbook, depth5Color, null, percentDataFormat, true, false),
				createCellStyle(aWorkbook, depth6Color, null, percentDataFormat, true, false));
	}

	/**
	 * Fill in the report (workbook).
	 *
	 * @param aReportData report data
	 * @return filled workbook
	 */
	@Override
	public Workbook fill(BCiVolumeForecastPlanReportDataOTO aReportData) {
		Workbook workbook = getWorkbook();
		Sheet sheet = workbook.createSheet("VolumeForecastReport");
		sheet.setDisplayGridlines(false);
		sheet.createFreezePane(1, VALUES_START_ROW_INDEX - 1);
		sheet.protectSheet("54d6f54g6de468frvs48frsg6er");

		createHeader(sheet, aReportData);

		List<BCiVolumeForecastPlanCarModelReportItemOTO> carModelList = aReportData.getCarModelReportItemList();

		int rowNum = VALUES_START_ROW_INDEX;
		for (BCiVolumeForecastPlanCarModelReportItemOTO carModelItem : carModelList) {
			rowNum = createCarModelSection(
					sheet,
					rowNum,
					aReportData.getForecastPeriodType(),
					carModelItem);
			rowNum++;
		}

		int totalSectionStartRowNum = rowNum;
		rowNum = createTotalSection(sheet, rowNum, aReportData);
		rowNum++;

		createTotalPercentageSection(sheet, rowNum, aReportData, totalSectionStartRowNum);

		sheet.autoSizeColumn(DATA_NAME_COLUMN_INDEX);
		sheet.setColumnWidth(TOTAL_COLUMN_INDEX - 1, SPACE_COLUMN_WIDTH);
		if (!BCnForecastPeriodType.FORECAST_0_12.equals(aReportData.getForecastPeriodType())
				&& !BCnForecastPeriodType.FORECAST_12_0.equals(aReportData.getForecastPeriodType())) {

			sheet.setColumnWidth(TOTAL_IST_COLUMN_INDEX - 1, SPACE_COLUMN_WIDTH);
			sheet.setColumnWidth(TOTAL_FC_COLUMN_INDEX - 1, SPACE_COLUMN_WIDTH);
		}

		return workbook;
	}

	private void createHeader(Sheet aSheet, BCiVolumeForecastPlanReportDataOTO aReportData) {

		BCnForecastPeriodType forecastPeriodType = aReportData.getForecastPeriodType();

		Row titleRow = aSheet.createRow(0);
		BCsPoiUtils.createValueCell(
				titleRow,
				DATA_NAME_COLUMN_INDEX,
				aReportData.getPlanName(),
				titleCellStyle);

		Row subtitleRow = aSheet.createRow(1);
		BCsPoiUtils.createValueCell(
				subtitleRow,
				DATA_NAME_COLUMN_INDEX,
				aReportData.getDataSourceType(),
				subtitleCellStyle);

		Row forecastTypeHeaderRow = aSheet.createRow(MONTH_ROW_INDEX - 1);
		Row monthRow = aSheet.createRow(MONTH_ROW_INDEX);
		Row monthTypeRow = aSheet.createRow(MONTH_ROW_INDEX + 1);

		if (!aReportData.getActualMonthList().isEmpty()) {
			BCsPoiUtils.createValueCell(forecastTypeHeaderRow, VALUES_START_COLUMN_INDEX, "Actual", forecastTypeCellStyle);
		}

		if (!aReportData.getForecastMonthList().isEmpty()) {
			BCsPoiUtils.createValueCell(
					forecastTypeHeaderRow,
					VALUES_START_COLUMN_INDEX + aReportData.getActualMonthList().size(),
					"Forecast",
					forecastTypeCellStyle);
		}

		createMonthCells(
				VALUES_START_COLUMN_INDEX,
				aReportData.getActualMonthList(),
				monthRow,
				monthTypeRow,
				ACTUAL_MONTH_TYPE_STRING);
		createMonthCells(
				VALUES_START_COLUMN_INDEX + aReportData.getActualMonthList().size(),
				aReportData.getForecastMonthList(),
				monthRow,
				monthTypeRow,
				FORECAST_MONTH_TYPE_STRING);

		String totalColumnForecastTypeString = resolveTotalColumnMonthTypeString(forecastPeriodType);
		BCsPoiUtils.createValueCell(
				monthRow,
				TOTAL_COLUMN_INDEX,
				"Gesamt",
				monthCellStyle);
		BCsPoiUtils.createValueCell(
				monthTypeRow,
				TOTAL_COLUMN_INDEX,
				totalColumnForecastTypeString,
				monthTypeCellStyle);

		if (!BCnForecastPeriodType.FORECAST_0_12.equals(forecastPeriodType)
				&& !BCnForecastPeriodType.FORECAST_12_0.equals(forecastPeriodType)) {

			BCsPoiUtils.createValueCell(
					monthRow,
					TOTAL_IST_COLUMN_INDEX,
					resolveTotalMonthString(1, forecastPeriodType.getActualPeriod()),
					monthCellStyle);
			BCsPoiUtils.createValueCell(
					monthTypeRow,
					TOTAL_IST_COLUMN_INDEX,
					ACTUAL_MONTH_TYPE_STRING,
					monthTypeCellStyle);

			BCsPoiUtils.createValueCell(
					monthRow,
					TOTAL_FC_COLUMN_INDEX,
					resolveTotalMonthString(forecastPeriodType.getActualPeriod() + 1, 12),
					monthCellStyle);
			BCsPoiUtils.createValueCell(
					monthTypeRow,
					TOTAL_FC_COLUMN_INDEX,
					FORECAST_MONTH_TYPE_STRING,
					monthTypeCellStyle);

		}

	}

	private String resolveTotalColumnMonthTypeString(BCnForecastPeriodType aForecastPeriodType) {
		switch (aForecastPeriodType) {
		case FORECAST_0_12:
			return FORECAST_MONTH_TYPE_STRING;
		case FORECAST_12_0:
			return ACTUAL_MONTH_TYPE_STRING;
		default:
			return ACTUAL_MONTH_TYPE_STRING + "+" + FORECAST_MONTH_TYPE_STRING;
		}
	}

	private String resolveTotalMonthString(int aStartMonth, int aEndMonth) {
		return aStartMonth + " bis " + aEndMonth;
	}

	private void createMonthCells(
			int aStartColIdx,
			List<BCnPlanningMonth> aMonthList,
			Row aMonthRow,
			Row aMonthTypeRow,
			String aMonthTypeCellName) {

		for (int i = 0; i < aMonthList.size(); i++) {
			int columnIndex = aStartColIdx + i;
			BCnPlanningMonth month = aMonthList.get(i);

			BCsPoiUtils.createValueCell(aMonthRow, columnIndex, month.getShortName(), monthCellStyle);
			BCsPoiUtils.createValueCell(aMonthTypeRow, columnIndex, aMonthTypeCellName, monthTypeCellStyle);
		}
	}

	private int createCarModelSection(
			Sheet aSheet,
			int aRowNum,
			BCnForecastPeriodType aForecastPeriodType,
			BCiVolumeForecastPlanCarModelReportItemOTO aCarModelItem) {

		return createDocumentSection(
				aSheet,
				aRowNum,
				aForecastPeriodType,
				aCarModelItem.getCarModelName(),
				aCarModelItem.getValueMap(),
				aCarModelItem.getCustomerCategoryReportItemList());
	}

	private int createTotalSection(Sheet aSheet, int aRowNum, BCiVolumeForecastPlanReportDataOTO aReportDataOTO) {

		return createDocumentSection(
				aSheet,
				aRowNum,
				aReportDataOTO.getForecastPeriodType(),
				"Gesamt",
				aReportDataOTO.getTotalVolumeValueMap(),
				aReportDataOTO.getTotalCustomerCategoryReportItemList());
	}

	private int createTotalPercentageSection(
			Sheet aSheet,
			int aRowNum,
			BCiVolumeForecastPlanReportDataOTO aReportData,
			int aTotalSectionStartRowNum) {

		int rowNum = aRowNum;
		int totalSectionSize = rowNum - aTotalSectionStartRowNum + 1;

		Row carModelRow = aSheet.createRow(rowNum++);

		BCsPoiUtils.createValueCell(
				carModelRow,
				DATA_NAME_COLUMN_INDEX,
				"Gesamt",
				sectionHeaderCellStyle);

		for (int colIdx = VALUES_START_COLUMN_INDEX; colIdx < VALUES_START_COLUMN_INDEX + 12; colIdx++) {
			createPercentageCell(
					carModelRow,
					colIdx,
					aTotalSectionStartRowNum,
					aTotalSectionStartRowNum,
					sectionPercentageCellStyle);
		}

		createPercentageCell(
				carModelRow,
				TOTAL_COLUMN_INDEX,
				aTotalSectionStartRowNum,
				aTotalSectionStartRowNum,
				sectionPercentageCellStyle);

		if (!BCnForecastPeriodType.FORECAST_0_12.equals(aReportData.getForecastPeriodType())
				&& !BCnForecastPeriodType.FORECAST_12_0.equals(aReportData.getForecastPeriodType())) {

			createPercentageCell(
					carModelRow,
					TOTAL_IST_COLUMN_INDEX,
					aTotalSectionStartRowNum,
					aTotalSectionStartRowNum,
					sectionPercentageCellStyle);

			createPercentageCell(
					carModelRow,
					TOTAL_FC_COLUMN_INDEX,
					aTotalSectionStartRowNum,
					aTotalSectionStartRowNum,
					sectionPercentageCellStyle);
		}

		for (BCiVolumeForecastPlanCustomerCategoryReportItemOTO customerCategoryItemOTO : aReportData.getTotalCustomerCategoryReportItemList()) {
			rowNum = createPercentageCustomerCategorySection(
					aSheet,
					rowNum,
					aReportData.getForecastPeriodType(),
					customerCategoryItemOTO,
					aTotalSectionStartRowNum,
					totalSectionSize,
					1);
		}

		return rowNum;

	}

	private int createPercentageCustomerCategorySection(
			Sheet aSheet,
			int aRowNum,
			BCnForecastPeriodType aForecastPeriodType,
			BCiVolumeForecastPlanCustomerCategoryReportItemOTO aCustomerCategoryItemOTO,
			int aTotalSectionStartRowNum,
			int aTotalSectionSize,
			int aDepth) {

		int rowNum = aRowNum;
		Row row = aSheet.createRow(rowNum++);

		CellStyle headerCellStyle = customerCategoryHeaderCellStyleList.get(Math.min(
				aDepth - 1,
				customerCategoryHeaderCellStyleList.size() - 1));
		CellStyle valueCellStyle = customerCategoryPercentageCellStyleList.get(Math.min(
				aDepth - 1,
				customerCategoryPercentageCellStyleList.size() - 1));

		BCsPoiUtils.createValueCell(
				row,
				DATA_NAME_COLUMN_INDEX,
				"     ".repeat(aDepth) + aCustomerCategoryItemOTO.getCustomerCategoryName(),
				headerCellStyle);

		for (int colIdx = VALUES_START_COLUMN_INDEX; colIdx < VALUES_START_COLUMN_INDEX + 12; colIdx++) {
			createPercentageCell(
					row,
					colIdx,
					rowNum - aTotalSectionSize,
					aTotalSectionStartRowNum,
					valueCellStyle);
		}

		createPercentageCell(
				row,
				TOTAL_COLUMN_INDEX,
				rowNum - aTotalSectionSize,
				aTotalSectionStartRowNum,
				valueCellStyle);

		if (!BCnForecastPeriodType.FORECAST_0_12.equals(aForecastPeriodType)
				&& !BCnForecastPeriodType.FORECAST_12_0.equals(aForecastPeriodType)) {

			createPercentageCell(
					row,
					TOTAL_IST_COLUMN_INDEX,
					rowNum - aTotalSectionSize,
					aTotalSectionStartRowNum,
					valueCellStyle);

			createPercentageCell(
					row,
					TOTAL_FC_COLUMN_INDEX,
					rowNum - aTotalSectionSize,
					aTotalSectionStartRowNum,
					valueCellStyle);
		}

		if (aCustomerCategoryItemOTO.getChildCustomerCategoryList() != null) {
			for (BCiVolumeForecastPlanCustomerCategoryReportItemOTO childCustomerCategoryItemOTO : aCustomerCategoryItemOTO.getChildCustomerCategoryList()) {

				rowNum = createPercentageCustomerCategorySection(
						aSheet,
						rowNum,
						aForecastPeriodType,
						childCustomerCategoryItemOTO,
						aTotalSectionStartRowNum,
						aTotalSectionSize,
						aDepth + 1);
			}
		}

		return rowNum;

	}

	private int createDocumentSection(
			Sheet aSheet,
			int aRowNum,
			BCnForecastPeriodType aForecastPeriodType,
			String aSectionName,
			Map<BCnPlanningMonth, BigDecimal> aVolumeValueMap,
			List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> aCustomerCategoryReportItemList) {

		int rowNum = aRowNum;

		Row carModelRow = aSheet.createRow(rowNum++);

		BCsPoiUtils.createValueCell(
				carModelRow,
				DATA_NAME_COLUMN_INDEX,
				aSectionName,
				sectionHeaderCellStyle);

		int colIdx = 1;
		for (BCnPlanningMonth month : BCnPlanningMonth.values()) {

			BCsPoiUtils.createValueCell(
					carModelRow,
					colIdx++,
					aVolumeValueMap == null ? null : aVolumeValueMap.get(month),
					sectionValueCellStyle);

		}

		createSumCells(carModelRow, sectionValueCellStyle, aForecastPeriodType);

		for (BCiVolumeForecastPlanCustomerCategoryReportItemOTO customerCategoryItemOTO : aCustomerCategoryReportItemList) {
			rowNum = createCustomerCategorySection(
					aSheet,
					rowNum,
					aForecastPeriodType,
					customerCategoryItemOTO,
					1);
		}

		return rowNum;
	}

	private int createCustomerCategorySection(
			Sheet aSheet,
			int aRowNum,
			BCnForecastPeriodType aForecastPeriodType,
			BCiVolumeForecastPlanCustomerCategoryReportItemOTO aCustomerCategoryItemOTO,
			int aDepth) {

		int rowNum = aRowNum;
		Row row = aSheet.createRow(rowNum++);

		CellStyle headerCellStyle = customerCategoryHeaderCellStyleList.get(Math.min(
				aDepth - 1,
				customerCategoryHeaderCellStyleList.size() - 1));
		CellStyle valueCellStyle = customerCategoryValueCellStyleList.get(Math.min(aDepth - 1, customerCategoryValueCellStyleList.size() - 1));

		BCsPoiUtils.createValueCell(
				row,
				DATA_NAME_COLUMN_INDEX,
				"     ".repeat(aDepth) + aCustomerCategoryItemOTO.getCustomerCategoryName(),
				headerCellStyle);

		int colIdx = VALUES_START_COLUMN_INDEX;
		for (BCnPlanningMonth month : BCnPlanningMonth.values()) {

			BCsPoiUtils.createValueCell(
					row,
					colIdx++,
					aCustomerCategoryItemOTO.getValueMap() == null ? null : aCustomerCategoryItemOTO.getValueMap().get(month),
					valueCellStyle);

		}

		createSumCells(row, valueCellStyle, aForecastPeriodType);

		if (aCustomerCategoryItemOTO.getChildCustomerCategoryList() != null) {
			for (BCiVolumeForecastPlanCustomerCategoryReportItemOTO childCustomerCategoryItemOTO : aCustomerCategoryItemOTO.getChildCustomerCategoryList()) {

				rowNum = createCustomerCategorySection(
						aSheet,
						rowNum,
						aForecastPeriodType,
						childCustomerCategoryItemOTO,
						aDepth + 1);
			}
		}

		return rowNum;

	}

	private void createSumCells(Row aRow, CellStyle aCellStyle, BCnForecastPeriodType aForecastPeriodType) {
		createSumCell(
				aRow,
				TOTAL_COLUMN_INDEX,
				VALUES_START_COLUMN_INDEX,
				VALUES_START_COLUMN_INDEX + 11,
				aCellStyle);

		if (!BCnForecastPeriodType.FORECAST_0_12.equals(aForecastPeriodType)
				&& !BCnForecastPeriodType.FORECAST_12_0.equals(aForecastPeriodType)) {

			createSumCell(
					aRow,
					TOTAL_IST_COLUMN_INDEX,
					VALUES_START_COLUMN_INDEX,
					VALUES_START_COLUMN_INDEX + aForecastPeriodType.getActualPeriod() - 1,
					aCellStyle);

			createSumCell(
					aRow,
					TOTAL_FC_COLUMN_INDEX,
					VALUES_START_COLUMN_INDEX + aForecastPeriodType.getActualPeriod(),
					12,
					aCellStyle);
		}
	}

	private Cell createSumCell(Row aRow, int aColumnIndex, int aFirstColIndex, int aLastColIndex, CellStyle aCellStyle) {
		Cell cell = aRow.createCell(aColumnIndex);
		if (aCellStyle != null) {
			cell.setCellStyle(aCellStyle);
		}

		String startColName = CellReference.convertNumToColString(aFirstColIndex);
		String endColName = CellReference.convertNumToColString(aLastColIndex);
		String value = "SUM(" + startColName + (aRow.getRowNum() + 1) + ":" + endColName + (aRow.getRowNum() + 1) + ")";
		cell.setCellFormula(value);
		return cell;
	}

	private Cell createPercentageCell(
			Row aRow,
			int aColumnIndex,
			int aRowNum,
			int aTotalRowNum,
			CellStyle aCellStyle) {

		String value = BCsPoiUtils.resolveDivisionFormula(
				BCsPoiUtils.resolveReferenceCell(aRowNum + 1, aColumnIndex),
				BCsPoiUtils.resolveReferenceCell(aTotalRowNum + 1, aColumnIndex));
		Cell cell = BCsPoiUtils.createFormulaCell(aRow, aColumnIndex, value, aCellStyle);
		return cell;
	}

	private CellStyle createTitleCellStyle(Workbook aWorkbook, boolean aIsBold) {
		Font font = aWorkbook.createFont();
		font.setBold(aIsBold);
		font.setFontHeightInPoints((short) 24);

		CellStyle cellStyle = aWorkbook.createCellStyle();
		cellStyle.setFont(font);
		return cellStyle;
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			XSSFColor aColor,
			Font aFont,
			Short aDataFormat,
			boolean aBorders,
			boolean aCenter) {
		XSSFCellStyle cellStyle = createCellStyle(aWorkbook, aFont, aDataFormat, aBorders, aCenter);
		if (aColor != null) {
			cellStyle.setFillForegroundColor(aColor);
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}
		return cellStyle;
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			IndexedColors aColor,
			Font aFont,
			Short aDataFormat,
			boolean aBorders,
			boolean aCenter) {
		CellStyle cellStyle = createCellStyle(aWorkbook, aFont, aDataFormat, aBorders, aCenter);
		if (aColor != null) {
			cellStyle.setFillForegroundColor(aColor.getIndex());
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}
		return cellStyle;
	}

	private XSSFCellStyle createCellStyle(Workbook aWorkbook, Font aFont, Short aDataFormat, boolean aBorders, boolean aCenter) {
		XSSFCellStyle cellStyle = (XSSFCellStyle) aWorkbook.createCellStyle();

		if (aFont != null) {
			cellStyle.setFont(aFont);
		}
		if (aDataFormat != null) {
			cellStyle.setDataFormat(aDataFormat);
		}
		if (aBorders) {
			BCsPoiUtils.setBordersStyle(cellStyle, BorderStyle.THIN);
		}
		if (aCenter) {
			cellStyle.setAlignment(HorizontalAlignment.CENTER);
		}
		cellStyle.setLocked(true);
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
