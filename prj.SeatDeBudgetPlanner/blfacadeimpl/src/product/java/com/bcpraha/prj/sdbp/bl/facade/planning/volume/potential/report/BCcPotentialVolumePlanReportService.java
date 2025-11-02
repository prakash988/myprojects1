package com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential.report;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.export.excel.BCsPoiUtils;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCiPotentialVolumePlanningReportDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report.BCiPotentialVolumePlanningSectionReportDataOTO;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanReportService}
 * </p>
 * <p>
 * Description: Potential Volume Plan Report Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 18.10.2021 10:52
 */
@Service
public class BCcPotentialVolumePlanReportService
		extends BCcAbstractSeatdebpPoiReportService<BCiPotentialVolumePlanningReportDataOTO>
		implements BCiPotentialVolumePlanReportService {

	/* HPTASK simon.kohout 23.10.2021 12:59 localizations? */

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aWorkbook,
			BCiPotentialVolumePlanningReportDataOTO aReportData) {

		Map<BCnCellType, CellStyle> cellStyleMap = resolveCellStyleMap(aWorkbook);

		resolveTotalSheet(aWorkbook, cellStyleMap, aReportData.getCarModelTotalData());
		for (BCiPotentialVolumePlanningSectionReportDataOTO sheetDataOTO : aReportData.getPotentialVolumePlanningSectionReportDataList()) {
			resolveSheet(aWorkbook, cellStyleMap, sheetDataOTO);
		}

		return aWorkbook;
	}

	private void resolveTotalSheet(
			Workbook aWorkbook,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO) {

		Sheet sheet = aWorkbook.createSheet("Gesamt");
		sheet.setColumnWidth(1, 4200);
		sheet.setDisplayZeros(true);

		resolveCarModelDataSection(sheet, 0, aCellStyleMap, aCarModelDataOTO);

	}

	private void resolveSheet(
			Workbook aWorkbook,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCiPotentialVolumePlanningSectionReportDataOTO aPlanningSectionReportDataOTO) {

		Sheet sheet = aWorkbook.createSheet(aPlanningSectionReportDataOTO.getName());
		sheet.setDisplayZeros(true);
		sheet.setColumnWidth(1, 4200);

		int rowNum = 0;

		CellStyle infoCellStyle = aCellStyleMap.get(BCnCellType.INFO);

		BCsPoiUtils.createValueCell(
				sheet.createRow(rowNum++),
				0,
				"Name: " + aPlanningSectionReportDataOTO.getName(),
				infoCellStyle);

		List<String> nadinActionCodeList = aPlanningSectionReportDataOTO.getNadinActionCodeList();
		BCnConditionAssignmentType nadinActionConditionAssignmentType = aPlanningSectionReportDataOTO.getNadinActionConditionAssignmentType();
		if (nadinActionCodeList != null && nadinActionConditionAssignmentType != null && !BCnConditionAssignmentType.IGNORE.equals(
				nadinActionConditionAssignmentType)) {
			BCsPoiUtils.createValueCell(
					sheet.createRow(rowNum++),
					0,
					"Aktionskennzeichen NADIN "
							+ (BCnConditionAssignmentType.INCLUDE.equals(nadinActionConditionAssignmentType)
							? "gehört zu: " : "gehört nicht zu: ")
							+ String.join("; ", nadinActionCodeList),
					infoCellStyle);
		}

		List<String> customerCategoryCodeList = aPlanningSectionReportDataOTO.getCustomerCategoryCodeList();
		BCnConditionAssignmentType customerCategoryConditionAssignmentType = aPlanningSectionReportDataOTO.getCustomerCategoryConditionAssignmentType();
		if (customerCategoryCodeList != null && customerCategoryConditionAssignmentType != null && !BCnConditionAssignmentType.IGNORE.equals(
				customerCategoryConditionAssignmentType)) {
			BCsPoiUtils.createValueCell(
					sheet.createRow(rowNum++),
					0,
					"Kundenkategorie "
							+ (BCnConditionAssignmentType.INCLUDE.equals(customerCategoryConditionAssignmentType)
							? "gehört zu: " : "gehört nicht zu: ")
							+ String.join("; ", customerCategoryCodeList),
					infoCellStyle);
		}

		List<String> sellingDealerNumberList = aPlanningSectionReportDataOTO.getSellingDealerNumberList();
		BCnConditionAssignmentType sellingDealerConditionAssignmentType = aPlanningSectionReportDataOTO.getSellingDealerConditionAssignmentType();
		if (sellingDealerNumberList != null && !sellingDealerNumberList.isEmpty() && sellingDealerConditionAssignmentType != null
				&& !BCnConditionAssignmentType.IGNORE.equals(
				sellingDealerConditionAssignmentType)) {
			BCsPoiUtils.createValueCell(
					sheet.createRow(rowNum++),
					0,
					"Verkaufender Händler "
							+ (BCnConditionAssignmentType.INCLUDE.equals(sellingDealerConditionAssignmentType)
							? "gehört zu: " : "gehört nicht zu: ")
							+ String.join("; ", sellingDealerNumberList),
					infoCellStyle);
		}

		List<String> supplierDealerNumberList = aPlanningSectionReportDataOTO.getSupplierDealerNumberList();
		BCnConditionAssignmentType supplierDealerConditionAssignmentType = aPlanningSectionReportDataOTO.getSupplierDealerConditionAssignmentType();
		if (supplierDealerNumberList != null && !supplierDealerNumberList.isEmpty() && supplierDealerConditionAssignmentType != null
				&& !BCnConditionAssignmentType.IGNORE.equals(
				supplierDealerConditionAssignmentType)) {
			BCsPoiUtils.createValueCell(
					sheet.createRow(rowNum++),
					0,
					"Beliefernder Händler "
							+ (BCnConditionAssignmentType.INCLUDE.equals(supplierDealerConditionAssignmentType)
							? "gehört zu: " : "gehört nicht zu: ")
							+ String.join("; ", supplierDealerNumberList),
					infoCellStyle);
		}

		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yyyy");

		Date stockArrivalDate = aPlanningSectionReportDataOTO.getStockArrivalDate();
		BCnComparisonOperator stockArrivalComparisonOperator = aPlanningSectionReportDataOTO.getStockArrivalDateComparisonOperator();
		if (stockArrivalDate != null && stockArrivalComparisonOperator != null) {
			BCsPoiUtils.createValueCell(
					sheet.createRow(rowNum++),
					0,
					"Ankunft HLB "
							+ (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(stockArrivalComparisonOperator)
							? "<= " : ">= ")
							+ simpleDateFormat.format(stockArrivalDate),
					infoCellStyle);
		}

		Date importerArrivalDate = aPlanningSectionReportDataOTO.getImporterArrivalDate();
		BCnComparisonOperator importerArrivalComparisonOperator = aPlanningSectionReportDataOTO.getImporterArrivalDateComparisonOperator();
		if (importerArrivalDate != null && importerArrivalComparisonOperator != null) {
			BCsPoiUtils.createValueCell(
					sheet.createRow(rowNum++),
					0,
					"Ankunft ILB "
							+ (BCnComparisonOperator.LESS_THAN_OR_EQUALS.equals(importerArrivalComparisonOperator)
							? "<= " : ">= ")
							+ simpleDateFormat.format(importerArrivalDate),
					infoCellStyle);
		}

		rowNum++;

		resolveCarModelDataSection(sheet, rowNum, aCellStyleMap, aPlanningSectionReportDataOTO.getCarModelData());

	}

	private void resolveCarModelDataSection(
			Sheet aSheet,
			int aRowNum,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO) {

		int rowNum = aRowNum;

		boolean isActualPlannedDeltaLast = false;
		boolean isActualVolumeValueLast = false;
		boolean isPlannedVolumeValueLast = false;
		if (aCarModelDataOTO.isActualPlannedDeltaSupported()) {
			isActualPlannedDeltaLast = true;
		}
		else if (aCarModelDataOTO.isActualVolumeValueSupported()) {
			isActualVolumeValueLast = true;
		}
		else {
			isPlannedVolumeValueLast = true;
		}

		resolveCarModelDataSectionHeader(
				aSheet,
				rowNum++,
				aCellStyleMap,
				aCarModelDataOTO,
				isActualPlannedDeltaLast,
				isActualVolumeValueLast,
				isPlannedVolumeValueLast);

		Map<BCnCarBrand, List<BCiPotentialVolumePlanCarModelItemOTO>> carModelMap = aCarModelDataOTO.getCarModelList().stream()
				.collect(Collectors.groupingBy(BCiPotentialVolumePlanCarModelItemOTO::getCarBrand));

		List<Integer> carModelBrandSumRowNumList = new ArrayList<>(BCnCarBrand.values().length);

		for (BCnCarBrand carBrand : BCnCarBrand.values()) {
			List<BCiPotentialVolumePlanCarModelItemOTO> carModelItemList = carModelMap.getOrDefault(carBrand, Collections.emptyList());
			resolveCarModelBrandSection(
					aSheet,
					rowNum,
					carBrand,
					carModelItemList,
					aCellStyleMap,
					aCarModelDataOTO,
					isActualPlannedDeltaLast,
					isActualVolumeValueLast,
					isPlannedVolumeValueLast);
			rowNum += carModelItemList.size() + 1;
			carModelBrandSumRowNumList.add(rowNum - 1);
		}

		resolveCarModelTotalRow(
				aSheet,
				rowNum,
				aCellStyleMap,
				carModelBrandSumRowNumList,
				aCarModelDataOTO,
				isActualPlannedDeltaLast,
				isActualVolumeValueLast,
				isPlannedVolumeValueLast);

	}

	private void resolveCarModelBrandSection(
			Sheet aSheet,
			int aRowNum,
			BCnCarBrand aCarBrand,
			List<BCiPotentialVolumePlanCarModelItemOTO> aCarModelItemList,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO,
			boolean aIsActualPlannedDeltaLast,
			boolean aIsActualVolumeValueLast,
			boolean aIsPlannedVolumeValueLast) {

		int rowNum = aRowNum;

		CellStyle blueCellStyle = aCellStyleMap.get(BCnCellType.CENTER_BLUE);
		CellStyle blueLastCellStyle = aCellStyleMap.get(BCnCellType.CENTER_BLUE_LAST);

		boolean initEven = rowNum % 2 == 0;

		for (BCiPotentialVolumePlanCarModelItemOTO carModelItemOTO : aCarModelItemList) {

			CellStyle leftCellStyle;
			CellStyle centerCellStyle;
			CellStyle lastCellStyle;
			if ((rowNum % 2 == 0) == initEven) {
				leftCellStyle = aCellStyleMap.get(BCnCellType.LEFT_LIGHT);
				centerCellStyle = aCellStyleMap.get(BCnCellType.CENTER_LIGHT);
				lastCellStyle = aCellStyleMap.get(BCnCellType.CENTER_LIGHT_LAST);
			}
			else {
				leftCellStyle = aCellStyleMap.get(BCnCellType.LEFT_DARK);
				centerCellStyle = aCellStyleMap.get(BCnCellType.CENTER_DARK);
				lastCellStyle = aCellStyleMap.get(BCnCellType.CENTER_DARK_LAST);
			}

			Row row = aSheet.createRow(rowNum++);
			int columnIndex = 0;

			BCsPoiUtils.createValueCell(row, columnIndex++, carModelItemOTO.getCarModelCode(), leftCellStyle);
			BCsPoiUtils.createValueCell(row, columnIndex++, carModelItemOTO.getCarModelName(), leftCellStyle);

			BCsPoiUtils.createValueCell(row, columnIndex++, carModelItemOTO.getPotentialVolumeValue(), centerCellStyle);

			if (aCarModelDataOTO.isActualVolumePortionSupported()) {
				BCsPoiUtils.createValueCell(row, columnIndex++, carModelItemOTO.getActualVolumePortion(), centerCellStyle);
			}
			if (aCarModelDataOTO.isPlannedVolumeRateSupported()) {
				BCsPoiUtils.createValueCell(row, columnIndex++, carModelItemOTO.getPlannedVolumeRate(), centerCellStyle);
			}
			if (aCarModelDataOTO.isPlannedVolumeValueSupported()) {
				BCsPoiUtils.createValueCell(
						row,
						columnIndex++,
						carModelItemOTO.getPlannedVolumeValue(),
						aIsPlannedVolumeValueLast ? lastCellStyle : centerCellStyle);
			}
			if (aCarModelDataOTO.isActualVolumeValueSupported()) {
				BCsPoiUtils.createValueCell(
						row,
						columnIndex++,
						carModelItemOTO.getActualVolumeValue(),
						aIsActualVolumeValueLast ? blueLastCellStyle : blueCellStyle);
			}
			if (aCarModelDataOTO.isActualPlannedDeltaSupported()) {
				BCsPoiUtils.createValueCell(
						row,
						columnIndex,
						carModelItemOTO.getActualPlannedDelta(),
						aIsActualPlannedDeltaLast ? blueLastCellStyle : blueCellStyle);
			}
		}

		resolveCarModelBrandTotalRow(
				aSheet,
				rowNum,
				aCellStyleMap,
				aCarBrand,
				aCarModelItemList.size(),
				aCarModelDataOTO,
				aIsActualPlannedDeltaLast,
				aIsActualVolumeValueLast,
				aIsPlannedVolumeValueLast);

	}

	private void resolveCarModelBrandTotalRow(
			Sheet aSheet,
			int aRowNum,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCnCarBrand aCarBrand,
			int aCarModelCount,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO,
			boolean aIsActualPlannedDeltaLast,
			boolean aIsActualVolumeValueLast,
			boolean aIsPlannedVolumeValueLast) {

		CellStyle headerCellStyle = aCellStyleMap.get(BCnCellType.HEADER_LEFT_LIGHT);
		CellStyle headerCenterCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_LIGHT);
		CellStyle headerLastCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_LIGHT_LAST);
		CellStyle headerBlueCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_BLUE_LIGHT);
		CellStyle headerBlueLastCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_BLUE_LIGHT_LAST);

		Row row = aSheet.createRow(aRowNum);
		int columnIndex = 0;

		BCsPoiUtils.createValueCell(row, columnIndex++, "Gesamt " + aCarBrand.getText(), headerCellStyle, 1, 2);
		columnIndex++;

		createFormulaCell(
				row,
				columnIndex,
				aCarModelCount == 0 ? null : resolveSumCellFormula(aRowNum - aCarModelCount, aRowNum - 1, columnIndex),
				headerCenterCellStyle);
		columnIndex++;

		if (aCarModelDataOTO.isActualVolumePortionSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					aCarModelCount == 0 ? null : resolveSumCellFormula(aRowNum - aCarModelCount, aRowNum - 1, columnIndex),
					headerCenterCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isPlannedVolumeRateSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					aCarModelCount == 0 ? null : resolveAverageCellFormula(aRowNum - aCarModelCount, aRowNum - 1, columnIndex),
					headerCenterCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isPlannedVolumeValueSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					aCarModelCount == 0 ? null : resolveSumCellFormula(aRowNum - aCarModelCount, aRowNum - 1, columnIndex),
					aIsPlannedVolumeValueLast ? headerLastCellStyle : headerCenterCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isActualVolumeValueSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					aCarModelCount == 0 ? null : resolveSumCellFormula(aRowNum - aCarModelCount, aRowNum - 1, columnIndex),
					aIsActualVolumeValueLast ? headerBlueLastCellStyle : headerBlueCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isActualPlannedDeltaSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					aCarModelCount == 0 ? null : resolveSumCellFormula(aRowNum - aCarModelCount, aRowNum - 1, columnIndex),
					aIsActualPlannedDeltaLast ? headerBlueLastCellStyle : headerBlueCellStyle);
		}
	}

	private void resolveCarModelTotalRow(
			Sheet aSheet,
			int aRowNum,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			List<Integer> aCarModelBrandTotalRowNumList,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO,
			boolean aIsActualPlannedDeltaLast,
			boolean aIsActualVolumeValueLast,
			boolean aIsPlannedVolumeValueLast) {

		CellStyle headerCellStyle = aCellStyleMap.get(BCnCellType.HEADER_LEFT_DARK);
		CellStyle headerCenterCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_DARK);
		CellStyle headerLastCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_DARK_LAST);
		CellStyle headerBlueCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_BLUE_DARK);
		CellStyle headerBlueLastCellStyle = aCellStyleMap.get(BCnCellType.HEADER_CENTER_BLUE_DARK_LAST);

		Row row = aSheet.createRow(aRowNum);
		int columnIndex = 0;

		BCsPoiUtils.createValueCell(row, columnIndex++, "Gesamt SEAT und Cupra", headerCellStyle, 1, 2);
		columnIndex++;

		createFormulaCell(
				row,
				columnIndex,
				resolveSumCellFormula(aCarModelBrandTotalRowNumList, columnIndex),
				headerCenterCellStyle);
		columnIndex++;

		if (aCarModelDataOTO.isActualVolumePortionSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					resolveSumCellFormula(aCarModelBrandTotalRowNumList, columnIndex),
					headerCenterCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isPlannedVolumeRateSupported()) {
			createValueCell(
					row,
					columnIndex,
					null,
					headerCenterCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isPlannedVolumeValueSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					resolveSumCellFormula(aCarModelBrandTotalRowNumList, columnIndex),
					aIsPlannedVolumeValueLast ? headerLastCellStyle : headerCenterCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isActualVolumeValueSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					resolveSumCellFormula(aCarModelBrandTotalRowNumList, columnIndex),
					aIsActualVolumeValueLast ? headerBlueLastCellStyle : headerBlueCellStyle);
			columnIndex++;
		}
		if (aCarModelDataOTO.isActualPlannedDeltaSupported()) {
			createFormulaCell(
					row,
					columnIndex,
					resolveSumCellFormula(aCarModelBrandTotalRowNumList, columnIndex),
					aIsActualPlannedDeltaLast ? headerBlueLastCellStyle : headerBlueCellStyle);
		}
	}

	private void resolveCarModelDataSectionHeader(
			Sheet aSheet,
			int aRowNum,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			BCiPotentialVolumePlanCarModelDataOTO aCarModelDataOTO,
			boolean aIsActualPlannedDeltaLast,
			boolean aIsActualVolumeValueLast,
			boolean aIsPlannedVolumeValueLast) {

		CellStyle headerCellStyle = aCellStyleMap.get(BCnCellType.HEADER_LEFT_LIGHT);
		CellStyle headerLastCellStyle = aCellStyleMap.get(BCnCellType.HEADER_LEFT_LIGHT_LAST);

		Row row = aSheet.createRow(aRowNum);
		row.setHeight((short) 600);
		int columnIndex = 0;

		BCsPoiUtils.createValueCell(row, columnIndex++, "Modelle", headerCellStyle, 1, 2);
		columnIndex++;
		BCsPoiUtils.createValueCell(row, columnIndex++, "Potential", headerCellStyle);

		if (aCarModelDataOTO.isActualVolumePortionSupported()) {
			BCsPoiUtils.createValueCell(row, columnIndex++, "davon Ist <=Vortag", headerCellStyle);
		}
		if (aCarModelDataOTO.isPlannedVolumeRateSupported()) {
			BCsPoiUtils.createValueCell(row, columnIndex++, "%", headerCellStyle);
		}
		if (aCarModelDataOTO.isPlannedVolumeValueSupported()) {
			BCsPoiUtils.createValueCell(row, columnIndex++, "geplant", aIsPlannedVolumeValueLast ? headerLastCellStyle : headerCellStyle);
		}
		if (aCarModelDataOTO.isActualVolumeValueSupported()) {
			BCsPoiUtils.createValueCell(row, columnIndex++, "Ist", aIsActualVolumeValueLast ? headerLastCellStyle : headerCellStyle);
		}
		if (aCarModelDataOTO.isActualPlannedDeltaSupported()) {
			BCsPoiUtils.createValueCell(row, columnIndex, "Delta", aIsActualPlannedDeltaLast ? headerLastCellStyle : headerCellStyle);
		}

	}

	private String resolveSumCellFormula(int aStartRowNum, int aEndRowNum, int aColumnIndex) {
		String columnLetter = CellReference.convertNumToColString(aColumnIndex);
		return "SUM(" + columnLetter + "" + (aStartRowNum + 1) + ":" + columnLetter + "" + (aEndRowNum + 1) + ")";
	}

	private String resolveAverageCellFormula(int aStartRowNum, int aEndRowNum, int aColumnIndex) {
		String columnLetter = CellReference.convertNumToColString(aColumnIndex);
		return "AVERAGE(" + columnLetter + "" + (aStartRowNum + 1) + ":" + columnLetter + "" + (aEndRowNum + 1) + ")";
	}

	private String resolveSumCellFormula(List<Integer> aRowNumbers, int aColumnIndex) {
		String columnLetter = CellReference.convertNumToColString(aColumnIndex);
		String args = aRowNumbers.stream()
				.map(i -> i + 1)
				.map(i -> columnLetter + "" + i)
				.collect(Collectors.joining(","));
		return "SUM(" + args + ")";
	}

	private Cell createFormulaCell(Row aRow, int aColumnIndex, String aValue, CellStyle aCellStyle) {

		Cell cell = createValueCell(aRow, aColumnIndex, null, aCellStyle);
		cell.setCellFormula(aValue);

		return cell;
	}

	private Map<BCnCellType, CellStyle> resolveCellStyleMap(Workbook aWorkbook) {

		Font normalFont = createFont(aWorkbook, IndexedColors.BLACK, false);
		Font boldFont = createFont(aWorkbook, IndexedColors.BLACK, true);

		byte[] lightBlueRgb = { (byte) 233, (byte) 245, (byte) 248 };
		XSSFColor lightBlue = new XSSFColor(lightBlueRgb, new DefaultIndexedColorMap());

		byte[] middleBlueRgb = { (byte) 173, (byte) 210, (byte) 237 };
		XSSFColor middleBlue = new XSSFColor(middleBlueRgb, new DefaultIndexedColorMap());

		byte[] darkBlueRgb = { (byte) 113, (byte) 187, (byte) 212 };
		XSSFColor darkBlue = new XSSFColor(darkBlueRgb, new DefaultIndexedColorMap());

		CellStyle infoCellStyle = createCellStyle(
				aWorkbook,
				(IndexedColors) null,
				normalFont,
				null,
				true,
				null);
		CellStyle headerLeftLightCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				boldFont,
				null,
				true,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		headerLeftLightCellStyle.setWrapText(true);
		CellStyle headerLeftDarkCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_50_PERCENT,
				boldFont,
				null,
				true,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerLeftLightLastCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				boldFont,
				null,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerLeftDarkLastCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_50_PERCENT,
				boldFont,
				null,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterLightCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterDarkCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_50_PERCENT,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterLightLastCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterDarkLastCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_50_PERCENT,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterBlueLightCellStyle = createCellStyle(
				aWorkbook,
				middleBlue,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterBlueDarkCellStyle = createCellStyle(
				aWorkbook,
				darkBlue,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterBlueLightLastCellStyle = createCellStyle(
				aWorkbook,
				middleBlue,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);
		CellStyle headerCenterBlueDarkLastCellStyle = createCellStyle(
				aWorkbook,
				darkBlue,
				boldFont,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.MEDIUM,
				BorderStyle.MEDIUM);

		CellStyle leftLightCellStyle = createCellStyle(
				aWorkbook,
				(IndexedColors) null,
				null,
				null,
				true,
				BorderStyle.THIN);
		CellStyle leftDarkCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				null,
				null,
				true,
				BorderStyle.THIN);
		CellStyle centerLightCellStyle = createCellStyle(
				aWorkbook,
				(IndexedColors) null,
				null,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN);
		CellStyle centerDarkCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				null,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN);
		CellStyle centerBlueCellStyle = createCellStyle(
				aWorkbook,
				lightBlue,
				null,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.THIN);
		CellStyle centerLightLastCellStyle = createCellStyle(
				aWorkbook,
				(IndexedColors) null,
				null,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.THIN);
		CellStyle centerDarkLastCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				null,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.THIN);
		CellStyle centerBlueLastCellStyle = createCellStyle(
				aWorkbook,
				lightBlue,
				null,
				HorizontalAlignment.CENTER,
				true,
				BorderStyle.MEDIUM,
				BorderStyle.THIN,
				BorderStyle.THIN,
				BorderStyle.THIN);

		HashMap<BCnCellType, CellStyle> cellStyleMap = new HashMap<>();

		cellStyleMap.put(BCnCellType.INFO, infoCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_LEFT_LIGHT, headerLeftLightCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_LEFT_DARK, headerLeftDarkCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_LEFT_LIGHT_LAST, headerLeftLightLastCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_LEFT_DARK_LAST, headerLeftDarkLastCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_LIGHT, headerCenterLightCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_DARK, headerCenterDarkCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_LIGHT_LAST, headerCenterLightLastCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_DARK_LAST, headerCenterDarkLastCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_BLUE_LIGHT, headerCenterBlueLightCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_BLUE_DARK, headerCenterBlueDarkCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_BLUE_LIGHT_LAST, headerCenterBlueLightLastCellStyle);
		cellStyleMap.put(BCnCellType.HEADER_CENTER_BLUE_DARK_LAST, headerCenterBlueDarkLastCellStyle);
		cellStyleMap.put(BCnCellType.LEFT_LIGHT, leftLightCellStyle);
		cellStyleMap.put(BCnCellType.LEFT_DARK, leftDarkCellStyle);
		cellStyleMap.put(BCnCellType.CENTER_LIGHT, centerLightCellStyle);
		cellStyleMap.put(BCnCellType.CENTER_DARK, centerDarkCellStyle);
		cellStyleMap.put(BCnCellType.CENTER_BLUE, centerBlueCellStyle);
		cellStyleMap.put(BCnCellType.CENTER_LIGHT_LAST, centerLightLastCellStyle);
		cellStyleMap.put(BCnCellType.CENTER_DARK_LAST, centerDarkLastCellStyle);
		cellStyleMap.put(BCnCellType.CENTER_BLUE_LAST, centerBlueLastCellStyle);

		return cellStyleMap;
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			IndexedColors aForegroundColor,
			Font aFont,
			HorizontalAlignment aHorizontalAlignment,
			boolean aLocked,
			BorderStyle aBorderStyle) {

		return createCellStyle(
				aWorkbook,
				aForegroundColor,
				aFont,
				aHorizontalAlignment,
				aLocked,
				aBorderStyle,
				aBorderStyle,
				aBorderStyle,
				aBorderStyle);
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			XSSFColor aForegroundColor,
			Font aFont,
			HorizontalAlignment aHorizontalAlignment,
			boolean aLocked,
			BorderStyle aBorderStyle) {

		return createCellStyle(
				aWorkbook,
				aForegroundColor,
				aFont,
				aHorizontalAlignment,
				aLocked,
				aBorderStyle,
				aBorderStyle,
				aBorderStyle,
				aBorderStyle);
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			IndexedColors aForegroundColor,
			Font aFont,
			HorizontalAlignment aHorizontalAlignment,
			boolean aLocked,
			BorderStyle aRightBorderStyle,
			BorderStyle aLeftBorderStyle,
			BorderStyle aTopBorderStyle,
			BorderStyle aBottomBorderStyle) {

		CellStyle cellStyle = aWorkbook.createCellStyle();

		if (aForegroundColor != null) {
			cellStyle.setFillForegroundColor(aForegroundColor.getIndex());
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}

		if (aFont != null) {
			cellStyle.setFont(aFont);
		}

		if (aHorizontalAlignment != null) {
			cellStyle.setAlignment(aHorizontalAlignment);
		}

		cellStyle.setLocked(aLocked);

		if (aRightBorderStyle != null) {
			cellStyle.setBorderRight(aRightBorderStyle);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		}

		if (aLeftBorderStyle != null) {
			cellStyle.setBorderLeft(aLeftBorderStyle);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		}

		if (aTopBorderStyle != null) {
			cellStyle.setBorderTop(aTopBorderStyle);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		if (aBottomBorderStyle != null) {
			cellStyle.setBorderBottom(aBottomBorderStyle);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		}

		return cellStyle;
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			XSSFColor aForegroundColor,
			Font aFont,
			HorizontalAlignment aHorizontalAlignment,
			boolean aLocked,
			BorderStyle aRightBorderStyle,
			BorderStyle aLeftBorderStyle,
			BorderStyle aTopBorderStyle,
			BorderStyle aBottomBorderStyle) {

		CellStyle cellStyle = aWorkbook.createCellStyle();

		XSSFCellStyle xssfCellStyle = (XSSFCellStyle) cellStyle;
		if (aForegroundColor != null) {
			xssfCellStyle.setFillForegroundColor(aForegroundColor);
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}

		if (aFont != null) {
			cellStyle.setFont(aFont);
		}

		if (aHorizontalAlignment != null) {
			cellStyle.setAlignment(aHorizontalAlignment);
		}

		cellStyle.setLocked(aLocked);

		if (aRightBorderStyle != null) {
			cellStyle.setBorderRight(aRightBorderStyle);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		}

		if (aLeftBorderStyle != null) {
			cellStyle.setBorderLeft(aLeftBorderStyle);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		}

		if (aTopBorderStyle != null) {
			cellStyle.setBorderTop(aTopBorderStyle);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		if (aBottomBorderStyle != null) {
			cellStyle.setBorderBottom(aBottomBorderStyle);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		}

		return cellStyle;
	}

	private Font createFont(Workbook aWorkbook, IndexedColors aIndexedColor, boolean aIsBold) {
		Font font = aWorkbook.createFont();
		font.setColor(aIndexedColor.getIndex());
		font.setBold(aIsBold);
		return font;
	}

	private enum BCnCellType {
		INFO,
		HEADER_LEFT_LIGHT,
		HEADER_LEFT_DARK,
		HEADER_LEFT_LIGHT_LAST,
		HEADER_LEFT_DARK_LAST,
		HEADER_CENTER_LIGHT,
		HEADER_CENTER_DARK,
		HEADER_CENTER_LIGHT_LAST,
		HEADER_CENTER_DARK_LAST,
		HEADER_CENTER_BLUE_LIGHT,
		HEADER_CENTER_BLUE_DARK,
		HEADER_CENTER_BLUE_LIGHT_LAST,
		HEADER_CENTER_BLUE_DARK_LAST,
		LEFT_LIGHT,
		LEFT_DARK,
		CENTER_LIGHT,
		CENTER_DARK,
		CENTER_BLUE,
		CENTER_LIGHT_LAST,
		CENTER_DARK_LAST,
		CENTER_BLUE_LAST
	}

	@Override
	protected String getReportTemplateFilePath() {
		return null;
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiPotentialVolumePlanningReportDataOTO> aDataCommand) {
		BCiPotentialVolumePlanningReportDataOTO promoteActionBudgetPlanTemplateReportDataOTO = aDataCommand.getData();

		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ddMMyyyy-HHmm");
		String timestampString = simpleDateFormat.format(BCsDateTimeUtils.createCurrentDate());

		return "Potenzialplanung " + promoteActionBudgetPlanTemplateReportDataOTO.getPlanName() + " " + timestampString;
	}

	@Override
	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.XLSX;
	}
}
