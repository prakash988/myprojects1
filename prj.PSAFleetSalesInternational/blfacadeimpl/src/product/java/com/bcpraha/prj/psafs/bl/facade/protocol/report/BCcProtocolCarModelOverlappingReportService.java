package com.bcpraha.prj.psafs.bl.facade.protocol.report;

import java.util.Date;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.report.BCcAbstractPsafsPoiReportService;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolCarModelOverlappingReportItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolCarModelOverlappingReportOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelOverlappingReportService}
 * </p>
 * <p>
 * Description: Protocol car model overlapping report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2023 13:00
 */
@Service
public class BCcProtocolCarModelOverlappingReportService extends BCcAbstractPsafsPoiReportService<BCiProtocolCarModelOverlappingReportOTO>
		implements BCiProtocolCarModelOverlappingReportService {

	private static final int MARKET_NAME_COLUMN_INDEX = 0;
	private static final int MANDANT_COLUMN_INDEX = 1;
	private static final int CUSTOMER_CODE_COLUMN_INDEX = 2;
	private static final int CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX = 3;
	private static final int CUSTOMER_LEGAL_NAME_COLUMN_INDEX = 4;
	private static final int PROTOCOL_CODE_COLUMN_INDEX = 5;
	private static final int PROTOCOL_STATE_COLUMN_INDEX = 6;
	private static final int VALID_SINCE_COLUMN_INDEX = 7;
	private static final int VALID_UNTIL_COLUMN_INDEX = 8;
	private static final int CAR_MODEL_CODE_COLUMN_INDEX = 9;
	private static final int CAR_MODEL_NAME_COLUMN_INDEX = 10;
	private static final int CAR_LINE_CODE_COLUMN_INDEX = 11;
	private static final int CAR_BODY_CONDITION_COLUMN_INDEX = 12;
	private static final int CAR_DESIGN_CONDITION_COLUMN_INDEX = 13;
	private static final int CAR_ENGINE_CONDITION_COLUMN_INDEX = 14;
	private static final int CAR_GEARBOX_CONDITION_COLUMN_INDEX = 15;
	private static final int CAR_COUNTRY_CONDITION_COLUMN_INDEX = 16;
	private static final int CAR_CUSTOMER_SEGMENT_CONDITION_COLUMN_INDEX = 17;
	private static final int CAR_MODEL_YEAR_CONDITION_COLUMN_INDEX = 18;
	private static final int CAR_FUEL_CONDITION_COLUMN_INDEX = 19;
	private static final int CAR_UTILIZATION_CONDITION_COLUMN_INDEX = 20;

	@Override
	protected Workbook fillTemplateWorkbook(Workbook aWorkbook, BCiProtocolCarModelOverlappingReportOTO aReportData) {

		Sheet sheet = aWorkbook.createSheet();

		Font headerFont = aWorkbook.createFont();
		headerFont.setBold(true);
		CellStyle headerCellStyle = aWorkbook.createCellStyle();
		headerCellStyle.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
		headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerCellStyle.setFont(headerFont);
		headerCellStyle.setBorderBottom(BorderStyle.MEDIUM);

		createHeader(headerCellStyle, sheet);

		CellStyle dateCellStyle = aWorkbook.createCellStyle();
		dateCellStyle.setDataFormat(aWorkbook.createDataFormat().getFormat("dd/mm/yyyy;@"));

		Font negativeConditionFont = aWorkbook.createFont();
		negativeConditionFont.setStrikeout(true);
		CellStyle negativeConditionCellStyle = aWorkbook.createCellStyle();
		negativeConditionCellStyle.setFont(negativeConditionFont);

		int rowNum = 1;
		for (BCiProtocolCarModelOverlappingReportItemOTO reportItemOTO : aReportData.getReportItemList()) {
			Row row = sheet.createRow(rowNum++);
			BCsPoiUtils.createValueCell(row, CUSTOMER_CODE_COLUMN_INDEX, reportItemOTO.getCustomerCode(), null);
			BCsPoiUtils.createValueCell(row, CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX, reportItemOTO.getCustomerNationalIdent(), null);
			BCsPoiUtils.createValueCell(row, CUSTOMER_LEGAL_NAME_COLUMN_INDEX, reportItemOTO.getCustomerLegalName(), null);
			BCsPoiUtils.createValueCell(row, MARKET_NAME_COLUMN_INDEX, reportItemOTO.getMarketName(), null);
			BCsPoiUtils.createValueCell(row, MANDANT_COLUMN_INDEX, reportItemOTO.getMandant(), null);
			BCsPoiUtils.createValueCell(row, PROTOCOL_CODE_COLUMN_INDEX, reportItemOTO.getProtocolCode(), null);
			BCsPoiUtils.createValueCell(row, PROTOCOL_STATE_COLUMN_INDEX, reportItemOTO.getProtocolState(), null);
			BCsPoiUtils.createValueCell(row, VALID_SINCE_COLUMN_INDEX, normalizeDate(reportItemOTO.getValidSince()), dateCellStyle);
			BCsPoiUtils.createValueCell(row, VALID_UNTIL_COLUMN_INDEX, normalizeDate(reportItemOTO.getValidUntil()), dateCellStyle);
			BCsPoiUtils.createValueCell(row, CAR_MODEL_CODE_COLUMN_INDEX, reportItemOTO.getCarModelCode(), null);
			BCsPoiUtils.createValueCell(row, CAR_MODEL_NAME_COLUMN_INDEX, reportItemOTO.getCarModelName(), null);
			BCsPoiUtils.createValueCell(row, CAR_LINE_CODE_COLUMN_INDEX, reportItemOTO.getCarLineCode(), null);
			createCarModelConditionCell(
					row,
					CAR_BODY_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarBodyConditionIncluded(),
					reportItemOTO.getCarBodyCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_DESIGN_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarDesignConditionIncluded(),
					reportItemOTO.getCarDesignCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_ENGINE_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarEngineConditionIncluded(),
					reportItemOTO.getCarEngineCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_GEARBOX_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarGearBoxConditionIncluded(),
					reportItemOTO.getCarGearBoxCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_COUNTRY_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCountryConditionIncluded(),
					reportItemOTO.getCountryCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_CUSTOMER_SEGMENT_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCustomerSegmentConditionIncluded(),
					reportItemOTO.getCustomerSegmentCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_MODEL_YEAR_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarModelYearConditionIncluded(),
					reportItemOTO.getCarModelYearCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_FUEL_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarFuelTypeConditionIncluded(),
					reportItemOTO.getCarFuelTypeCondition(),
					negativeConditionCellStyle);
			createCarModelConditionCell(
					row,
					CAR_UTILIZATION_CONDITION_COLUMN_INDEX,
					reportItemOTO.getIsCarUtilizationTypeConditionIncluded(),
					reportItemOTO.getCarUtilizationCondition(),
					negativeConditionCellStyle);
		}

		BCsPoiUtils.autoSizeAllColumns(sheet, CAR_UTILIZATION_CONDITION_COLUMN_INDEX + 1);
		return aWorkbook;
	}

	private void createCarModelConditionCell(
			Row aRow,
			int aColumnIndex,
			Boolean aIsIncluded,
			String aCondition,
			CellStyle aNegativeConditionCellStyle) {
		if (aIsIncluded == null) {
			return;
		}
		BCsPoiUtils.createValueCell(
				aRow,
				aColumnIndex,
				aCondition,
				aIsIncluded ? null : aNegativeConditionCellStyle);
	}

	private void createHeader(CellStyle aCellStyle, Sheet aSheet) {

		Row aRow = aSheet.createRow(0);

		BCsPoiUtils.createValueCell(aRow, CUSTOMER_CODE_COLUMN_INDEX, "Fleet-ID", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CUSTOMER_NATIONAL_IDENT_COLUMN_INDEX, "National ID", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CUSTOMER_LEGAL_NAME_COLUMN_INDEX, "Customer Name", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, PROTOCOL_CODE_COLUMN_INDEX, "Protocol ID", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, MARKET_NAME_COLUMN_INDEX, "Market", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, MANDANT_COLUMN_INDEX, "Brand", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, PROTOCOL_STATE_COLUMN_INDEX, "State", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, VALID_SINCE_COLUMN_INDEX, "Valid Since", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, VALID_UNTIL_COLUMN_INDEX, "Valid Until", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_MODEL_CODE_COLUMN_INDEX, "Model ID", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_MODEL_NAME_COLUMN_INDEX, "Model Description", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_LINE_CODE_COLUMN_INDEX, "Car family", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_BODY_CONDITION_COLUMN_INDEX, "Body design", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_DESIGN_CONDITION_COLUMN_INDEX, "Trim-level", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_ENGINE_CONDITION_COLUMN_INDEX, "Engine", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_GEARBOX_CONDITION_COLUMN_INDEX, "Gearbox", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_COUNTRY_CONDITION_COLUMN_INDEX, "Vehicle Design Group", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_CUSTOMER_SEGMENT_CONDITION_COLUMN_INDEX, "Customer Target Variance", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_MODEL_YEAR_CONDITION_COLUMN_INDEX, "Model year", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_FUEL_CONDITION_COLUMN_INDEX, "Energy", aCellStyle);
		BCsPoiUtils.createValueCell(aRow, CAR_UTILIZATION_CONDITION_COLUMN_INDEX, "Category", aCellStyle);

		Cell firstCell = aRow.getCell(aRow.getFirstCellNum());
		Cell lastCell = aRow.getCell(aRow.getLastCellNum() - 1);
		aSheet.setAutoFilter(new CellRangeAddress(0, 0, firstCell.getColumnIndex(), lastCell.getColumnIndex()));

	}

	private Date normalizeDate(Date aDate) {
		if (aDate == null) {
			return null;
		}
		return BCsDateTimeUtils.resolveStartOfDay(aDate, BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiProtocolCarModelOverlappingReportOTO> aDataCommand) {

		return BCsCommonUtils.concatenateValues(
				"_",
				"Overlapping models",
				BCsCommonUtils.formatDateTime(
						BCsDateTimeUtils.createCurrentDate(),
						"yyyyMMdd",
						BCsLocaleContextHolder.getTimeZone(),
						BCsLocaleContextHolder.getLocale())
		);
	}
}
