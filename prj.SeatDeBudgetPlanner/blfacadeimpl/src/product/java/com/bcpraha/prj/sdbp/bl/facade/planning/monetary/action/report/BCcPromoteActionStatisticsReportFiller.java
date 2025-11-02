package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.map.LinkedMap;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionStatisticsReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsReportFiller}
 * </p>
 * <p>
 * Description: Promote Action Statistics Report Filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 6/3/2020 4:18 PM
 */
public class BCcPromoteActionStatisticsReportFiller {

	private enum BCnColumnType {
		ITEM_NAME, COUNT, COUNT_AS_DECIMAL, AMOUNT, AMOUNT_PER_CAR
	}

	private enum BCnGroupColorType {
		GREY, BLUE
	}

	private static final int DATA_ROW_START = 3;
	private static final int TREE_LEVEL_SPACE_WIDTH = 2 * 256;
	private static final int TREE_ITEM_NAME_WIDTH = 25 * 256;
	private static final int SUBGROUP_WIDTH = 24 * 256;

	private static final BorderStyle STATISTICS_REPORT_BORDER_STYLE = BorderStyle.MEDIUM;

	private final Workbook workbook;

	private final Map<BCcGroupColorTypeCellStyleKey, CellStyle> groupColorTypeMap;

	/**
	 * Constructs {@link BCcPromoteActionStatisticsReportFiller}
	 *
	 * @param aWorkbook workbook to be filled
	 */
	public BCcPromoteActionStatisticsReportFiller(Workbook aWorkbook) {

		workbook = aWorkbook;
		groupColorTypeMap = createGroupColorTypeMap();
	}

	/**
	 * Fills the workbook with provided data
	 *
	 * @param aReportData data to fill the workbook with
	 * @return filled workbook
	 */
	public Workbook fill(BCiPromoteActionStatisticsReportDataOTO aReportData) {

		Sheet sheet = workbook.createSheet("Plan -Ist-Vergleich");
		workbook.setActiveSheet(0);
		sheet.setSelected(true);

		List<BCiPromoteActionStatisticsItemOTO> promoteActionStatisticsItemList = aReportData.getItemList();

		int numberOfColumns = createHeader(
				sheet,
				aReportData.getTreeHeight(),
				aReportData.getDataSourceType(),
				aReportData.isForecastIncluded(),
				aReportData.isForecastWithPrognosisIncluded());
		int numberOfRows = createPromoteActionReport(
				sheet,
				aReportData.getTreeHeight(),
				DATA_ROW_START,
				promoteActionStatisticsItemList.get(0),
				aReportData.isForecastIncluded(),
				aReportData.isForecastWithPrognosisIncluded());
		createExternalBorders(sheet, numberOfRows, numberOfColumns, aReportData.getTreeHeight());

		return workbook;
	}

	private Map<BCcGroupColorTypeCellStyleKey, CellStyle> createGroupColorTypeMap() {

		Map<IndexedColors, Font> fontMap = Stream.of(IndexedColors.BLACK, IndexedColors.RED)
				.collect(Collectors.toMap(k -> k, v -> {
					Font font = workbook.createFont();
					font.setColor(v.getIndex());
					return font;
				}));

		Map<BCnColumnType, Short> columnTypeDataFormatMap = Stream.of(BCnColumnType.values())
				.collect(Collectors.toMap(k -> k, v -> {
					short dataFormat;
					if (BCnColumnType.COUNT.equals(v)) {
						dataFormat = workbook.getCreationHelper().createDataFormat().getFormat("#,##0");
					}
					else if (BCnColumnType.COUNT_AS_DECIMAL.equals(v)) {
						dataFormat = workbook.getCreationHelper().createDataFormat().getFormat("#,##0.00");
					}
					else if (BCnColumnType.AMOUNT.equals(v)) {
						dataFormat = workbook.getCreationHelper().createDataFormat().getFormat("#,##0.00");
					}
					else if (BCnColumnType.AMOUNT_PER_CAR.equals(v)) {
						dataFormat = workbook.getCreationHelper().createDataFormat().getFormat("#,##0.00");
					}
					else {
						dataFormat = workbook.getCreationHelper().createDataFormat().getFormat("");
					}
					return dataFormat;
				}));

		Map<BCnGroupColorType, List<IndexedColors>> foregroundIndexedColorsMap = Stream.of(BCnGroupColorType.values())
				.collect(Collectors.toMap(
						k -> k,
						v -> {
							if (BCnGroupColorType.GREY.equals(v)) {
								return List.of(
										IndexedColors.WHITE,
										IndexedColors.GREY_25_PERCENT,
										IndexedColors.GREY_40_PERCENT,
										IndexedColors.GREY_50_PERCENT);
							}
							else if (BCnGroupColorType.BLUE.equals(v)) {
								return List.of(
										IndexedColors.WHITE,
										IndexedColors.LIGHT_CORNFLOWER_BLUE,
										IndexedColors.PALE_BLUE,
										IndexedColors.CORNFLOWER_BLUE);
							}
							else {
								return Collections.emptyList();
							}
						}));

		Map<BCcGroupColorTypeCellStyleKey, CellStyle> groupColorTypeKeyCellStyleMap = new HashMap<>();
		List.of(BCnGroupColorType.values()).forEach(
				groupColorType -> List.of(BCnColumnType.values()).forEach(
						columnType -> {

							List<IndexedColors> foregroundIndexedColorsList = foregroundIndexedColorsMap.get(groupColorType);

							AtomicInteger itemLevel = new AtomicInteger();
							foregroundIndexedColorsList.forEach(foregroundColor -> {
								fontMap.forEach((k, v) -> {

									CellStyle cellStyle = workbook.createCellStyle();

									cellStyle.setFillForegroundColor(foregroundColor.getIndex());
									cellStyle.setFont(v);
									cellStyle.setDataFormat(columnTypeDataFormatMap.get(columnType));
									cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

									groupColorTypeKeyCellStyleMap.put(
											new BCcGroupColorTypeCellStyleKey(groupColorType, columnType, itemLevel.get(), !IndexedColors.BLACK.equals(k)),
											cellStyle);
								});
								itemLevel.getAndIncrement();
							});
						}));

		return groupColorTypeKeyCellStyleMap;
	}

	private int createPromoteActionReport(
			Sheet aSheet,
			Integer aTreeHeight,
			Integer aRowIndex,
			BCiPromoteActionStatisticsItemOTO aPromoteActionStatisticsItemOTO,
			boolean aIsForecastIncluded,
			boolean aForecastWithPrognosisIncluded) {

		createPromoteActionStatisticsRow(
				aSheet,
				aTreeHeight,
				aRowIndex,
				aPromoteActionStatisticsItemOTO,
				aIsForecastIncluded,
				aForecastWithPrognosisIncluded);

		int rowIndex = aRowIndex;
		for (BCiPromoteActionStatisticsItemOTO node : aPromoteActionStatisticsItemOTO.getChildren()) {
			rowIndex = createPromoteActionReport(aSheet, aTreeHeight, rowIndex + 1, node, aIsForecastIncluded, aForecastWithPrognosisIncluded);
		}

		return rowIndex;
	}

	private void createExternalBorders(Sheet aSheet, int aNumberOfRows, int aNumberOfColumns, int aTreeHeight) {

		//Empty top left square.
		CellRangeAddress emptyTopLeftSquare = new CellRangeAddress(
				0,
				DATA_ROW_START - 1,
				0,
				aTreeHeight);

		// Tree Border.
		CellRangeAddress treeRegion = new CellRangeAddress(
				DATA_ROW_START,
				aNumberOfRows,
				0,
				aTreeHeight - 1);
		aSheet.setColumnWidth(aTreeHeight - 1, TREE_ITEM_NAME_WIDTH);

		// Data grid values.
		CellRangeAddress dataGridValuesRegion = new CellRangeAddress(
				DATA_ROW_START,
				aNumberOfRows,
				aTreeHeight,
				aNumberOfColumns + aTreeHeight - 1);

		CellStyle blankingCellStyle = workbook.createCellStyle();
		blankingCellStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex());
		blankingCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		Stream.of(emptyTopLeftSquare, treeRegion, dataGridValuesRegion)
				.forEach(e -> {
					if (!e.equals(dataGridValuesRegion)) {
						for (int rowIdx = e.getFirstRow(); rowIdx < e.getLastRow() + 1; rowIdx++) {
							Row row = aSheet.getRow(rowIdx);
							for (int colIdx = e.getFirstColumn(); colIdx < e.getLastColumn() + 1; colIdx++) {
								Cell cell = row.getCell(colIdx);
								if (cell == null) {
									cell = row.createCell(colIdx);
									cell.setCellStyle(blankingCellStyle);
								}
							}
						}
					}
					RegionUtil.setBorderTop(STATISTICS_REPORT_BORDER_STYLE, e, aSheet);
					RegionUtil.setBorderBottom(STATISTICS_REPORT_BORDER_STYLE, e, aSheet);
					RegionUtil.setBorderLeft(STATISTICS_REPORT_BORDER_STYLE, e, aSheet);
					RegionUtil.setBorderRight(STATISTICS_REPORT_BORDER_STYLE, e, aSheet);
				});
	}

	private CellStyle resolveStatisticsItemCellStyle(
			BCnGroupColorType aGroupColorType,
			BCnColumnType aColumnType,
			Integer aItemLevel,
			Boolean aIsValueNegative) {

		CellStyle cellStyle = groupColorTypeMap.get(new BCcGroupColorTypeCellStyleKey(
				aGroupColorType,
				aColumnType,
				aItemLevel,
				aIsValueNegative != null && aIsValueNegative));

		return cellStyle;
	}

	private int createHeader(
			Sheet aSheet,
			Integer aHeaderStartingColumn,
			BCnDataSourceType aDataSourceType,
			boolean aIsForecastIncluded,
			boolean aIsForecastWithPrognosisIncluded) {

		CellStyle headerStyle = aSheet.getWorkbook().createCellStyle();
		CellStyle headerSecondRowStyle = aSheet.getWorkbook().createCellStyle();

		Stream.of(headerStyle, headerSecondRowStyle).forEach(
				e -> {
					e.setAlignment(HorizontalAlignment.CENTER);
					e.setVerticalAlignment(VerticalAlignment.CENTER);
					e.setBorderBottom(STATISTICS_REPORT_BORDER_STYLE);
					e.setBorderTop(STATISTICS_REPORT_BORDER_STYLE);
					e.setBorderRight(STATISTICS_REPORT_BORDER_STYLE);
					e.setBorderLeft(STATISTICS_REPORT_BORDER_STYLE);
					Font font = workbook.createFont();
					font.setBold(e.equals(headerStyle));
					e.setFont(font);
				}
		);

		Row headerFirstRow = aSheet.createRow(0);
		Row headerSecondRow = aSheet.createRow(2);

		Map<String, List<String>> headerStructureMap = new LinkedMap<>(6);
		headerStructureMap.put(
				BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_PLANNING_D),
				List.of(
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_TOTAL_VOLU1),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_PLANNED_CA),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_TOTAL_VOLU),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_ACTUAL_VOL),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_PLANNED_UPE),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_ACTUAL_UPE),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_PLANNED_AM),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_ACTUAL_AMO)));
		headerStructureMap.put(
				BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_ACTUAL_DAT),
				List.of(
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_CAR_COUNT),
						"€",
						"Ø"));

		if (aIsForecastIncluded) {
			headerStructureMap.put(
					BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_FORECAST_D),
					List.of(
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_CAR_COUNT),
							"€",
							"Ø"));
//			headerStructureMap.put(
//			BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("planning.monetary.action.statistics.report.title.TOTAL_ACTUAL|||Verkaufsförderung Gesamt-Ist")),
//			List.of(
//			BCsLocalizator.getText(BCsResourceManagementUtils.createDummyResourceKey("planning.monetary.action.statistics.report.title.NUMBER|||Anzahl")),
//			"€",
//			"Ø"));
		}

		headerStructureMap.put(
				BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_FORECAST_W),
				List.of(
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_WITHOUT_PR),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_WITHOUT_PR1),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_PLANNED_BU),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_FORECAST_A),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_ACTUAL_AMO1),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_DELTA_FORE),
						BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_DELTA_ACTU)));
		if (aIsForecastWithPrognosisIncluded) {
			headerStructureMap.put(
					BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_FORECAST_W1),
					List.of(
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_WITH_PROGN),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_WITH_PROGN1),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_WITH_PROGN2),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_PLANNED_BU),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_FORECAST_A),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_ACTUAL_AMO1),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_DELTA_FORE),
							BCsLocalizator.getText(BCrgSDBPBundle.PLANNING_MONETARY_ACTION_STATISTICS_REPORT_TITLE_DELTA_ACTU)));
		}

		AtomicInteger cellIdx = new AtomicInteger(aHeaderStartingColumn);

		headerStructureMap.forEach((key, value) -> {

			Cell headerFirstRowCell = headerFirstRow.createCell(cellIdx.get());
			headerFirstRowCell.setCellValue(key);
			headerFirstRowCell.setCellStyle(headerStyle);

			createMergedRegion(
					aSheet,
					STATISTICS_REPORT_BORDER_STYLE,
					0,
					1,
					cellIdx.get(),
					cellIdx.get() + (value.size()) - 1);

			value.forEach(f -> {
				Cell headerSecondRowCell = headerSecondRow.createCell(cellIdx.get());
				headerSecondRowCell.setCellValue(f);
				headerSecondRowCell.setCellStyle(headerSecondRowStyle);
				aSheet.setColumnWidth(cellIdx.get(), SUBGROUP_WIDTH);
				cellIdx.getAndIncrement();
			});

		});

		return cellIdx.get() - aHeaderStartingColumn;

	}

	private void createMergedRegion(Sheet aSheet, BorderStyle aBorderStyle, int aFirstRow, int aLastRow, int aFirstColumn, int aLastColumn) {

		CellRangeAddress cellRangeAddress = new CellRangeAddress(
				aFirstRow,
				aLastRow,
				aFirstColumn,
				aLastColumn
		);

		if (aBorderStyle != null) {
			RegionUtil.setBorderTop(aBorderStyle, cellRangeAddress, aSheet);
			RegionUtil.setBorderLeft(aBorderStyle, cellRangeAddress, aSheet);
			RegionUtil.setBorderRight(aBorderStyle, cellRangeAddress, aSheet);
			RegionUtil.setBorderBottom(aBorderStyle, cellRangeAddress, aSheet);
		}

		aSheet.addMergedRegion(cellRangeAddress);
	}

	private void createPromoteActionStatisticsRow(
			Sheet aSheet,
			int aTreeHeight,
			int aRowIndex,
			BCiPromoteActionStatisticsItemOTO aPromoteActionStatisticsItemOTO,
			boolean aIsForecastIncluded,
			boolean aIsForecastWithPrognosisIncluded) {

		Row row = aSheet.createRow(aRowIndex);

		int itemNameColumnIdx = aTreeHeight - aPromoteActionStatisticsItemOTO.getItemLevel() - 1;
		int valueGridColumnIdx = aTreeHeight;

		if (valueGridColumnIdx - itemNameColumnIdx > 1) {
			createMergedRegion(aSheet, null, aRowIndex, aRowIndex, itemNameColumnIdx, valueGridColumnIdx - 1);
			aSheet.setColumnWidth(itemNameColumnIdx, TREE_LEVEL_SPACE_WIDTH);
		}

		BCsPoiUtils.createValueCell(
				row,
				itemNameColumnIdx,
				aPromoteActionStatisticsItemOTO.getItemName(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.ITEM_NAME,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						false));

		// Planungsparameter
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getTotalVolumeValue(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.COUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getTotalVolumeValue() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getPlannedCarCount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.COUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getPlannedCarCount() < 0));

		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getTotalVolumeValueRate(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getTotalVolumeValueRate().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getActualVolumeValueRate(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getActualVolumeValueRate().signum() < 0));

		BigDecimal plannedUpe = aPromoteActionStatisticsItemOTO.getPlannedUpe();
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				plannedUpe,
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						plannedUpe != null && plannedUpe.signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getActualUpe(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getActualUpe().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getPlannedAmountPerCar(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT_PER_CAR,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getPlannedAmountPerCar().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getActualAmountPerCar(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT_PER_CAR,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getActualAmountPerCar().signum() < 0));

		// Actual
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getActualCarCount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.COUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getActualCarCount() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getActualAmount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getActualAmount().signum() < 0));

		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getActualAmountPerCar(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.GREY,
						BCnColumnType.AMOUNT_PER_CAR,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getActualAmountPerCar().signum() < 0));

		if (aIsForecastIncluded) {
			// Forecast
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastCarCount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.GREY,
							BCnColumnType.COUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastCarCount() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastAmount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.GREY,
							BCnColumnType.AMOUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastAmount().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastAmountPerCar(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.GREY,
							BCnColumnType.AMOUNT_PER_CAR,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastAmountPerCar().signum() < 0));

			//Total
//			BCsPoiUtils.createValueCell(
//					row,
//					valueGridColumnIdx++,
//					aPromoteActionStatisticsItemOTO.getTotalCarCount(),
//					resolveStatisticsItemCellStyle(
//							BCnGroupColorType.GREY,
//							BCnColumnType.COUNT,
//							aPromoteActionStatisticsItemOTO.getItemLevel(),
//							aPromoteActionStatisticsItemOTO.getTotalCarCount() < 0));
//			BCsPoiUtils.createValueCell(
//					row,
//					valueGridColumnIdx++,
//					aPromoteActionStatisticsItemOTO.getTotalAmount(),
//					resolveStatisticsItemCellStyle(
//							BCnGroupColorType.GREY,
//							BCnColumnType.AMOUNT,
//							aPromoteActionStatisticsItemOTO.getItemLevel(),
//							aPromoteActionStatisticsItemOTO.getTotalAmount().signum() < 0));
//			BCsPoiUtils.createValueCell(
//					row,
//					valueGridColumnIdx++,
//					aPromoteActionStatisticsItemOTO.getTotalAmountPerCar(),
//					resolveStatisticsItemCellStyle(
//							BCnGroupColorType.GREY,
//							BCnColumnType.AMOUNT_PER_CAR,
//							aPromoteActionStatisticsItemOTO.getItemLevel(),
//							aPromoteActionStatisticsItemOTO.getTotalAmountPerCar().signum() < 0));
		}

		// Forecast without prognosis
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisCarCount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.COUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisCarCount() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisPlannedCarCount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.COUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisPlannedCarCount() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisPlannedBudget(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisPlannedBudget().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisForecastAmount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisForecastAmount().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisActualAmount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisActualAmount().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisDeltaForecastAmount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisDeltaForecastAmount().signum() < 0));
		BCsPoiUtils.createValueCell(
				row,
				valueGridColumnIdx++,
				aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisDeltaActualAmount(),
				resolveStatisticsItemCellStyle(
						BCnGroupColorType.BLUE,
						BCnColumnType.AMOUNT,
						aPromoteActionStatisticsItemOTO.getItemLevel(),
						aPromoteActionStatisticsItemOTO.getForecastWithoutPrognosisDeltaActualAmount().signum() < 0));

		if (aIsForecastWithPrognosisIncluded) {
			// Forecast with prognosis
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisCarCount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.COUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisCarCount() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisPlannedCarCount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.COUNT_AS_DECIMAL,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisPlannedCarCount().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisActualCarCount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.COUNT_AS_DECIMAL,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisActualCarCount().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisPlannedBudget(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.AMOUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisPlannedBudget().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisForecastAmount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.AMOUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisForecastAmount().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisActualAmount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.AMOUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisActualAmount().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx++,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisDeltaForecastAmount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.AMOUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisDeltaForecastAmount().signum() < 0));
			BCsPoiUtils.createValueCell(
					row,
					valueGridColumnIdx,
					aPromoteActionStatisticsItemOTO.getForecastWithPrognosisDeltaActualAmount(),
					resolveStatisticsItemCellStyle(
							BCnGroupColorType.BLUE,
							BCnColumnType.AMOUNT,
							aPromoteActionStatisticsItemOTO.getItemLevel(),
							aPromoteActionStatisticsItemOTO.getForecastWithPrognosisDeltaActualAmount().signum() < 0));
		}

		//Planned
//		BCsPoiUtils.createValueCell(
//				row,
//				valueGridColumnIdx++,
//				aPromoteActionStatisticsItemOTO.getPlannedCarCount(),
//				resolveStatisticsItemCellStyle(
//						BCnGroupColorType.BLUE,
//						BCnColumnType.COUNT,
//						aPromoteActionStatisticsItemOTO.getItemLevel(),
//						aPromoteActionStatisticsItemOTO.getPlannedCarCount() < 0));
//		BCsPoiUtils.createValueCell(
//				row,
//				valueGridColumnIdx++,
//				aPromoteActionStatisticsItemOTO.getPlannedAmount(),
//				resolveStatisticsItemCellStyle(
//						BCnGroupColorType.BLUE,
//						BCnColumnType.AMOUNT,
//						aPromoteActionStatisticsItemOTO.getItemLevel(),
//						aPromoteActionStatisticsItemOTO.getPlannedAmount().signum() < 0));
//		BCsPoiUtils.createValueCell(
//				row,
//				valueGridColumnIdx++,
//				aPromoteActionStatisticsItemOTO.getPlannedAmountPerCar(),
//				resolveStatisticsItemCellStyle(
//						BCnGroupColorType.BLUE,
//						BCnColumnType.AMOUNT_PER_CAR,
//						aPromoteActionStatisticsItemOTO.getItemLevel(),
//						aPromoteActionStatisticsItemOTO.getPlannedAmountPerCar().signum() < 0));

		//Delta
//		BCsPoiUtils.createValueCell(
//				row,
//				valueGridColumnIdx++,
//				aPromoteActionStatisticsItemOTO.getDeltaCarCount(),
//				resolveStatisticsItemCellStyle(
//						BCnGroupColorType.BLUE,
//						BCnColumnType.COUNT,
//						aPromoteActionStatisticsItemOTO.getItemLevel(),
//						aPromoteActionStatisticsItemOTO.getDeltaCarCount() < 0));
//		BCsPoiUtils.createValueCell(
//				row,
//				valueGridColumnIdx++,
//				aPromoteActionStatisticsItemOTO.getDeltaAmount(),
//				resolveStatisticsItemCellStyle(
//						BCnGroupColorType.BLUE,
//						BCnColumnType.AMOUNT,
//						aPromoteActionStatisticsItemOTO.getItemLevel(),
//						aPromoteActionStatisticsItemOTO.getDeltaAmount().signum() < 0));
//		BCsPoiUtils.createValueCell(
//				row,
//				valueGridColumnIdx,
//				aPromoteActionStatisticsItemOTO.getDeltaAmountPerCar(),
//				resolveStatisticsItemCellStyle(
//						BCnGroupColorType.BLUE,
//						BCnColumnType.AMOUNT_PER_CAR,
//						aPromoteActionStatisticsItemOTO.getItemLevel(),
//						aPromoteActionStatisticsItemOTO.getDeltaAmountPerCar().signum() < 0));
	}

	private static final class BCcGroupColorTypeCellStyleKey {

		private final BCnGroupColorType groupColorType;

		private final BCnColumnType columnType;

		private final Integer itemLevel;

		private final Boolean isValueNegative;

		private BCcGroupColorTypeCellStyleKey(
				BCnGroupColorType aGroupColorType,
				BCnColumnType aColumnType,
				Integer aItemLevel,
				Boolean aIsValueNegative) {
			groupColorType = aGroupColorType;
			columnType = aColumnType;
			itemLevel = aItemLevel;
			isValueNegative = aIsValueNegative;
		}

		/**
		 * @return the groupColorType
		 */
		public BCnGroupColorType getGroupColorType() {
			return groupColorType;
		}

		/**
		 * @return the columnType
		 */
		public BCnColumnType getColumnType() {
			return columnType;
		}

		/**
		 * @return the itemLevel
		 */
		public Integer getItemLevel() {
			return itemLevel;
		}

		/**
		 * @return the valueNegative
		 */
		public Boolean getValueNegative() {
			return isValueNegative;
		}

		@Override
		public boolean equals(Object aObj) {

			if (aObj == this) {
				return true;
			}
			if (aObj == null) {
				return false;
			}
			if (!(this.getClass().equals(aObj.getClass()))) {
				return false;
			}

			BCcGroupColorTypeCellStyleKey obj = (BCcGroupColorTypeCellStyleKey) aObj;
			return BCsObjectUtils.objectsEqual(groupColorType, obj.getGroupColorType())
					&& BCsObjectUtils.objectsEqual(columnType, obj.getColumnType())
					&& BCsObjectUtils.objectsEqual(itemLevel, obj.getItemLevel())
					&& BCsObjectUtils.objectsEqual(isValueNegative, obj.getValueNegative());
		}

		@Override
		public int hashCode() {
			BCcHashCodeBuilder builder = new BCcHashCodeBuilder();
			builder.append(groupColorType);
			builder.append(columnType);
			builder.append(itemLevel);
			builder.append(isValueNegative);
			return builder.toHashCode();
		}
	}

}