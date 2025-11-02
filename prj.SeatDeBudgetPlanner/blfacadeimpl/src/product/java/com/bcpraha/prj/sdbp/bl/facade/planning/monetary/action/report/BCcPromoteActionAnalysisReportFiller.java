package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report;

import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionAnalysisReportDataOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisReportFiller}
 * </p>
 * <p>
 * Description: Promote Action Analysis Report Filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2023 12:38
 */
public class BCcPromoteActionAnalysisReportFiller {

	private static final int DATA_ROW_START = 1;
	private static final int ITEM_NAME_COL_WIDTH = 25 * 256;
	private static final int VALUE_COL_WIDTH = 40 * 256;

	private static final BorderStyle HEADER_BORDER_STYLE = BorderStyle.MEDIUM;

	private final Workbook workbook;

	private final CellStyle headerCellStyle;

	private final CellStyle unitsCellStyle;
	private final CellStyle amountCellStyle;
	private final CellStyle unitsTotalCellStyle;
	private final CellStyle amountTotalCellStyle;

	private final CellStyle boldFontCellStyle;

	/**
	 * Constructs {@link BCcPromoteActionAnalysisReportFiller}
	 *
	 * @param aWorkbook workbook to be filled
	 */
	public BCcPromoteActionAnalysisReportFiller(Workbook aWorkbook) {

		workbook = aWorkbook;

		headerCellStyle = workbook.createCellStyle();

		Font boldFont = workbook.createFont();
		boldFont.setBold(true);

		headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
		headerCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerCellStyle.setBorderBottom(HEADER_BORDER_STYLE);
		headerCellStyle.setBorderTop(HEADER_BORDER_STYLE);
		headerCellStyle.setBorderRight(HEADER_BORDER_STYLE);
		headerCellStyle.setBorderLeft(HEADER_BORDER_STYLE);
		headerCellStyle.setFont(boldFont);

		short unitsFormat = workbook.getCreationHelper().createDataFormat().getFormat("#,##0");
		unitsCellStyle = workbook.createCellStyle();
		unitsCellStyle.setDataFormat(unitsFormat);

		short amountFormat = workbook.getCreationHelper().createDataFormat().getFormat("#,##0.00");
		amountCellStyle = workbook.createCellStyle();
		amountCellStyle.setDataFormat(amountFormat);

		unitsTotalCellStyle = workbook.createCellStyle();
		unitsTotalCellStyle.setDataFormat(unitsFormat);
		unitsTotalCellStyle.setFont(boldFont);

		amountTotalCellStyle = workbook.createCellStyle();
		amountTotalCellStyle.setDataFormat(amountFormat);
		amountTotalCellStyle.setFont(boldFont);

		boldFontCellStyle = workbook.createCellStyle();
		boldFontCellStyle.setFont(boldFont);
	}

	/**
	 * Fills the workbook with provided data
	 *
	 * @param aReportData data to fill the workbook with
	 * @return filled workbook
	 */
	public Workbook fill(BCiPromoteActionAnalysisReportDataOTO aReportData) {

		Sheet sheet = workbook.createSheet("Analysis");
		workbook.setActiveSheet(0);
		sheet.setSelected(true);

		sheet.setColumnWidth(0, ITEM_NAME_COL_WIDTH);
		for (int colIdx = 1; colIdx <= 16; colIdx++) {
			sheet.setColumnWidth(colIdx, VALUE_COL_WIDTH);
		}

		boolean isOverview = BCnPromoteActionAnalysisType.OVERALL_OVERVIEW.equals(aReportData.getPromoteActionAnalysisType());

		createHeader(sheet, isOverview);
		createPromoteActionReport(
				sheet,
				isOverview,
				aReportData);

		return workbook;
	}

	private void createPromoteActionReport(
			Sheet aSheet,
			boolean aIsOverview,
			BCiPromoteActionAnalysisReportDataOTO aReportData) {

		List<BCiPromoteActionAnalysisItemOTO> promoteActionAnalysisItemList = aReportData.getItemList();

		BCiPromoteActionAnalysisItemOTO totalItemOTO = aReportData.getTotalItem();

		int rowNum = DATA_ROW_START;
		for (BCiPromoteActionAnalysisItemOTO promoteActionAnalysisItemOTO : promoteActionAnalysisItemList) {

			createPromoteActionStatisticsRow(
					aSheet,
					rowNum++,
					aIsOverview,
					promoteActionAnalysisItemOTO,
					false);
		}

		createPromoteActionStatisticsRow(
				aSheet,
				rowNum,
				aIsOverview,
				totalItemOTO,
				true
		);
	}

	private void createHeader(Sheet aSheet, boolean aIsOverview) {

		Row headerFirstRow = aSheet.createRow(0);

		int colIdx = 1;
		String headerText;

		//units
		headerText = BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_UNITS);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
								? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNEDUNITS)
								: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNED)),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
						? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECASTUNIT)
						: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECAST)),
				headerCellStyle);
		if (!aIsOverview) {
			BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_ACTUAL)), headerCellStyle);
		}
		BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_DELTA)), headerCellStyle);

		//UPE
		headerText = BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_UPE);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
						? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNEDUPE_F)
						: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNED)),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
						? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECASTUPE_)
						: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECAST)),
				headerCellStyle);
		BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_DELTA)), headerCellStyle);

		//Kosten/Einheiten
		headerText = BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_AMOUNT_PER_U);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
						? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNEDAMOUN)
						: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNED)),
				headerCellStyle);
		if (aIsOverview) {
			BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_ACTUALAMOUNT)),headerCellStyle);
		}
		else {
			BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECAST)), headerCellStyle);
		}

		BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_DELTA)), headerCellStyle);

		//GesamtKosten
		headerText = BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_AMOUNT);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
						? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNEDAMOUN1)
						: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_PLANNED)),
				headerCellStyle);
		BCsPoiUtils.createValueCell(
				headerFirstRow,
				colIdx++,
				resolveHeader(
						headerText,
						aIsOverview
						? BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECASTAMOU)
						: BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_FORECAST)),
				headerCellStyle);
		if (!aIsOverview) {
			BCsPoiUtils.createValueCell(headerFirstRow, colIdx++, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_ACTUAL)), headerCellStyle);
		}
		BCsPoiUtils.createValueCell(headerFirstRow, colIdx, resolveHeader(headerText, BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_DELTA)), headerCellStyle);
	}

	private String resolveHeader(String aGroup, String aColumn){
		return String.join(" - ", aGroup, aColumn);
	}

	private void createPromoteActionStatisticsRow(
			Sheet aSheet,
			int aRowNum,
			boolean aIsOverview,
			BCiPromoteActionAnalysisItemOTO aPromoteActionAnalysisItemOTO,
			boolean aIsTotalRow) {

		Row row = aSheet.createRow(aRowNum);
		int colIdx = 0;

		CellStyle unitsCellStyle;
		CellStyle amountCellStyle;
		CellStyle nameCellStyle;
		String itemName;
		if (aIsTotalRow){
			unitsCellStyle = this.unitsTotalCellStyle;
			amountCellStyle = this.amountTotalCellStyle;
			nameCellStyle = this.boldFontCellStyle;
			itemName = BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_ANALYSIS_REPORT_TITLE_TOTAL);
		} else {
			unitsCellStyle = this.unitsCellStyle;
			amountCellStyle = this.amountCellStyle;
			nameCellStyle = null;
			itemName = aPromoteActionAnalysisItemOTO.getItemName();
		}

		BCsPoiUtils.createValueCell(row, colIdx++, itemName, nameCellStyle);

		//units
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getPlannedUnits(), unitsCellStyle);
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getForecastUnits(), unitsCellStyle);
		if (!aIsOverview) {
			BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getActualUnits(), unitsCellStyle);
		}
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getDeltaUnits(), unitsCellStyle);

		//UPE
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getPlannedUpe(), amountCellStyle);
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getForecastUpe(), amountCellStyle);
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getDeltaUpe(), amountCellStyle);

		//Kosten/Einheiten
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getPlannedAmountPerUnit(), amountCellStyle);
		if (aIsOverview) {
			BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getActualAmountPerUnit(), amountCellStyle);
		}
		else {
			BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getForecastAmountPerUnit(), amountCellStyle);
		}
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getDeltaAmountPerUnit(), amountCellStyle);

		//GesamtKosten
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getPlannedAmount(), amountCellStyle);
		BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getForecastAmount(), amountCellStyle);
		if (!aIsOverview) {
			BCsPoiUtils.createValueCell(row, colIdx++, aPromoteActionAnalysisItemOTO.getActualAmount(), amountCellStyle);
		}
		BCsPoiUtils.createValueCell(row, colIdx, aPromoteActionAnalysisItemOTO.getDeltaAmount(), amountCellStyle);

	}

}