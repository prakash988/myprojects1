package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report;

import static com.bcpraha.common.util.export.excel.BCsPoiUtils.createValueCell;
import static com.bcpraha.common.util.export.excel.BCsPoiUtils.mergeColumns;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellReference;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.report.BCiReportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.common.report.BCcAbstractSeatdebpPoiReportService;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCsPromoteActionBudgetPlanConsts;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report.BCiPromoteActionBudgetPlanTemplateReportDataOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionBudgetPlanTemplateReportService}
 * </p>
 * <p>
 * Description: Promote action plan template report service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.08.2019 11:52
 */
@Service
public class BCcPromoteActionBudgetPlanTemplateReportService
		extends BCcAbstractSeatdebpPoiReportService<BCiPromoteActionBudgetPlanTemplateReportDataOTO>
		implements BCiPromoteActionBudgetPlanTemplateReportService {

	@Override
	protected Workbook fillTemplateWorkbook(
			Workbook aWorkbook,
			BCiPromoteActionBudgetPlanTemplateReportDataOTO aReportData) {

		Sheet sheet = aWorkbook.getSheetAt(0);
		sheet.setDisplayZeros(true);
		sheet.protectSheet("this is a really really long password that no one is ever going to guess... 1234");
		sheet.setColumnHidden(BCsPromoteActionBudgetPlanConsts.DATA_CODE_COLUMN_INDEX, true);
		sheet.setColumnHidden(BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX, true);

		Map<BCnCellType, CellStyle> cellStyleMap = resolveCellStyleMap(aWorkbook);

		BCnDataSourceType dataSourceType = aReportData.getDataSourceType();
		List<BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO> categoryItemList = aReportData.getCustomerCategoryReportItemList();

		sheet.getRow(0).createCell(BCsPromoteActionBudgetPlanConsts.DATA_CODE_COLUMN_INDEX).setCellValue(BCsPromoteActionBudgetPlanConsts.VALID_FORMAT_CODE);

		int rowIndex = BCsPromoteActionBudgetPlanConsts.ROW_OFFSET;
		sheet.getRow(rowIndex).getCell(BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX).setCellValue(dataSourceType.getText());
		sheet.getRow(rowIndex).getCell(BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_PERCENT_COLUMN_INDEX).setCellValue(
				dataSourceType.getText() + " in %");
		sheet.getRow(rowIndex++).getCell(BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX).setCellValue(
				"Einheiten " + dataSourceType.getText());

		String taxMultiplier = resolveTaxMultiplier(aReportData.getVatRate());
		List<Integer> totalRowNums = new ArrayList<>();
		for (BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO categoryItem : categoryItemList) {
			rowIndex++;
			rowIndex = resolveCustomerCategorySection(sheet, cellStyleMap, taxMultiplier, rowIndex, categoryItem);
			totalRowNums.add(rowIndex);
		}

		if (categoryItemList.size() > 1) {
			rowIndex++;
			resolveTotalSection(sheet, cellStyleMap, rowIndex, totalRowNums);
		}

		FormulaEvaluator evaluator = aWorkbook.getCreationHelper().createFormulaEvaluator();
		evaluator.evaluateAll();

		return aWorkbook;
	}

	private String resolveTaxMultiplier(BigDecimal aVatRate) {
		if (aVatRate == null) {
			return "1";
		}

		BigDecimal percentageValue = BCsCommonUtils.multiplyBigDecimals(BigDecimal.ONE, aVatRate, 2, true);
		BigDecimal multiplier = percentageValue.add(BigDecimal.ONE);
		return multiplier.toString();
	}

	private int resolveTotalSection(Sheet aSheet, Map<BCnCellType, CellStyle> aCellStyleMap, int aRowIndex, List<Integer> aTotalRowNums) {

		int rowIndex = aRowIndex;
		resolveCustomerCategorySectionNameRow(
				aCellStyleMap,
				aSheet.createRow(rowIndex++),
				"Alle Kanäle",
				BCsPromoteActionBudgetPlanConsts.TOTAL_CUSTOMER_CATEGORIES_SECTION_CODE);
		resolveCustomerCategorySectionTotalRow(aCellStyleMap, aSheet.createRow(rowIndex++), aTotalRowNums);
		return rowIndex;
	}

	private int resolveCustomerCategorySection(
			Sheet aSheet,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			String aTaxMultiplier,
			int aRowIndex,
			BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO aCategoryItem) {

		String categoryName = aCategoryItem.getCustomerCategoryName();
		String categoryCode = aCategoryItem.getCustomerCategoryCode();
		List<BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO> carBrandItemList = aCategoryItem.getCarBrandReportItemList();

		List<Integer> totalRowNums = new ArrayList<>();
		int rowIndex = aRowIndex;

		resolveCustomerCategorySectionNameRow(aCellStyleMap, aSheet.createRow(rowIndex++), categoryName, categoryCode);

		for (BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO carBrandItem : carBrandItemList) {
			rowIndex = resolveCarBrandSection(aSheet, aCellStyleMap, aTaxMultiplier, rowIndex, carBrandItem);
			totalRowNums.add(rowIndex);
		}

		resolveCustomerCategorySectionTotalRow(aCellStyleMap, aSheet.createRow(rowIndex++), totalRowNums);

		return rowIndex;
	}

	private int resolveCarBrandSection(
			Sheet aSheet,
			Map<BCnCellType, CellStyle> aCellStyleMap,
			String aTaxMultiplier,
			int aRowIndex,
			BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO aCarBrandItem) {

		BCnCarBrand carBrand = aCarBrandItem.getCarBrand();
		List<BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO> carModelItemList = aCarBrandItem.getCarModelReportItemList();

		int carModelCount = carModelItemList.size();
		int rowIndex = aRowIndex;

		for (BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO carModelItem : carModelItemList) {
			resolveCarModelRow(aCellStyleMap, aTaxMultiplier, aSheet.createRow(rowIndex++), carModelItem);
		}
		resolveCarBrandSectionTotalRow(aCellStyleMap, aSheet.createRow(rowIndex++), carModelCount);

		Cell categoryTypeCell = createValueCell(
				aSheet.getRow(rowIndex - carModelItemList.size() - 1),
				BCsPromoteActionBudgetPlanConsts.CAR_BRAND_NAME_COLUMN_INDEX,
				carBrand.toString(),
				aCellStyleMap.get(BCnCellType.CATEGORY_TYPE));
		mergeColumns(categoryTypeCell, carModelItemList.size() + 1, 1);

		return rowIndex;

	}

	private void resolveCustomerCategorySectionNameRow(
			Map<BCnCellType, CellStyle> aCellStyleMap,
			Row aRow,
			String aCategoryName,
			String aCategoryCode) {

		Cell cell = createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.CAR_BRAND_NAME_COLUMN_INDEX,
				aCategoryName,
				aCellStyleMap.get(BCnCellType.CATEGORY_SECTION_NAME));
		mergeColumns(cell, BCsPromoteActionBudgetPlanConsts.CAR_BRAND_NAME_COLUMN_INDEX, 14);
		createValueCell(aRow, BCsPromoteActionBudgetPlanConsts.DATA_CODE_COLUMN_INDEX, aCategoryCode, null);
	}

	private void resolveCarModelRow(
			Map<BCnCellType, CellStyle> aCellStyleMap,
			String aTaxMultiplier,
			Row aRow,
			BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO aCarModelItem) {

		String carModelName = aCarModelItem.getCarModelName();
		String carModelCode = aCarModelItem.getCarModelCode();
		BigDecimal averageUpe = aCarModelItem.getAverageUpe();
		Integer volumeValue = aCarModelItem.getVolumeValue();

		int rowNumber = aRow.getRowNum() + 1;

		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.CAR_MODEL_NAME_COLUMN_INDEX,
				carModelName,
				aCellStyleMap.get(BCnCellType.CAR_MODEL_NAME));
		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.AVERAGE_UPE_STATIC_COLUMN_INDEX,
				averageUpe,
				aCellStyleMap.get(BCnCellType.COMPUTED_EURO));
		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.AVERAGE_UPE_COLUMN_INDEX,
				averageUpe,
				aCellStyleMap.get(BCnCellType.INSERTED_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.UPE_WITH_TAX_COLUMN_INDEX,
				resolveUpeBruttoCellValue(rowNumber, aTaxMultiplier),
				aCellStyleMap.get(BCnCellType.COMPUTED_EURO));
		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX,
				volumeValue,
				aCellStyleMap.get(BCnCellType.COMPUTED));
		createValueCell(aRow, BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX, volumeValue, aCellStyleMap.get(BCnCellType.INSERTED));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_RATE_COLUMN_INDEX,
				resolvePlannedPricePerCarRateCellValue(rowNumber),
				aCellStyleMap.get(BCnCellType.COMPUTED_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_COLUMN_INDEX,
				resolvePlannedPricePerCarCellValue(rowNumber),
				aCellStyleMap.get(BCnCellType.COMPUTED_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_PERCENT_COLUMN_INDEX,
				resolvePlannedVolumeValueRateCellValue(rowNumber),
				aCellStyleMap.get(BCnCellType.COMPUTED_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX,
				resolvePlannedVolumeValueCellValue(rowNumber),
				aCellStyleMap.get(BCnCellType.COMPUTED));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX,
				resolvePlannedBudgetCellValue(rowNumber),
				aCellStyleMap.get(BCnCellType.COMPUTED_EURO));
		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_RATE_COLUMN_INDEX,
				null,
				aCellStyleMap.get(BCnCellType.INSERTED_PERCENT));
		createValueCell(aRow, BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_COLUMN_INDEX, null, aCellStyleMap.get(BCnCellType.INSERTED_EURO));
		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_RATE_COLUMN_INDEX,
				null,
				aCellStyleMap.get(BCnCellType.INSERTED_PERCENT));
		createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_COLUMN_INDEX,
				null,
				aCellStyleMap.get(BCnCellType.INSERTED));

		createValueCell(aRow, BCsPromoteActionBudgetPlanConsts.DATA_CODE_COLUMN_INDEX, carModelCode, null);
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX,
				resolveMultiplicationCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.AVERAGE_UPE_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX)
				),
				null);
	}

	private void resolveCarBrandSectionTotalRow(Map<BCnCellType, CellStyle> aCellStyleMap, Row aRow, int aCarModelCount) {
		int rowNumber = aRow.getRowNum() + 1;
		int sumRowStart = rowNumber - aCarModelCount;
		int sumRowEnd = rowNumber - 1;
		Cell cell = createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.CAR_MODEL_NAME_COLUMN_INDEX,
				"GESAMT",
				aCellStyleMap.get(BCnCellType.TOTAL));
		mergeColumns(cell, 1, 4);
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX,
				resolveSumCellFormula(sumRowStart, sumRowEnd, BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL));
		List<Integer> rowNumList = IntStream.range(sumRowStart, sumRowEnd + 1).boxed().collect(Collectors.toList());
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX,
				resolveSumCellFormula(rowNumList, BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX, true),
				aCellStyleMap.get(BCnCellType.TOTAL));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_RATE_COLUMN_INDEX,
				resolveDivisionCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX)
				),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_COLUMN_INDEX,
				resolveDivisionCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX)),
				aCellStyleMap.get(BCnCellType.TOTAL_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_PERCENT_COLUMN_INDEX,
				resolveDivisionCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX)
				),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX,
				resolveSumCellFormula(sumRowStart, sumRowEnd, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX,
				resolveSumCellFormula(sumRowStart, sumRowEnd, BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_RATE_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_RATE_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_RATE_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_PERCENT_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL));

		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX,
				resolveSumCellFormula(sumRowStart, sumRowEnd, BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL));
	}

	private void resolveCustomerCategorySectionTotalRow(Map<BCnCellType, CellStyle> aCellStyleMap, Row aRow, List<Integer> aTotalRowNumbers) {
		int rowNumber = aRow.getRowNum() + 1;
		Cell cell = createValueCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.CAR_BRAND_NAME_COLUMN_INDEX,
				"GESAMT",
				aCellStyleMap.get(BCnCellType.TOTAL));
		mergeColumns(cell, 1, 5);
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX,
				resolveSumCellFormula(aTotalRowNumbers, BCsPromoteActionBudgetPlanConsts.TOTAL_VOLUME_VALUE_COLUMN_INDEX, false),
				aCellStyleMap.get(BCnCellType.TOTAL));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX,
				resolveSumCellFormula(aTotalRowNumbers, BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX, false),
				aCellStyleMap.get(BCnCellType.TOTAL));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_RATE_COLUMN_INDEX,
				resolveDivisionCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX)
				),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_COLUMN_INDEX,
				resolveDivisionCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX)),
				aCellStyleMap.get(BCnCellType.TOTAL_EURO));

		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_PERCENT_COLUMN_INDEX,
				resolveDivisionCellFormula(
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX),
						resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.VOLUME_VALUE_COLUMN_INDEX)
				),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX,
				resolveSumCellFormula(aTotalRowNumbers, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX, false),
				aCellStyleMap.get(BCnCellType.TOTAL));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX,
				resolveSumCellFormula(aTotalRowNumbers, BCsPromoteActionBudgetPlanConsts.PLANNED_BUDGET_COLUMN_INDEX, false),
				aCellStyleMap.get(BCnCellType.TOTAL_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_RATE_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_RATE_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.BUDGET_PER_CAR_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.PLANNED_PRICE_PER_CAR_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_EURO));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_RATE_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_PERCENT_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL_PERCENT));
		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.PLANNED_VOLUME_VALUE_COLUMN_INDEX,
				resolveReferenceCellFormula(rowNumber, BCsPromoteActionBudgetPlanConsts.DATA_SOURCE_IN_UNITS_COLUMN_INDEX),
				aCellStyleMap.get(BCnCellType.TOTAL));

		createFormulaCell(
				aRow,
				BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX,
				resolveSumCellFormula(aTotalRowNumbers, BCsPromoteActionBudgetPlanConsts.WEIGHTED_UPE_COLUMN_INDEX, false),
				aCellStyleMap.get(BCnCellType.TOTAL));
	}

	private String resolveUpeBruttoCellValue(int aRowNum, String aTaxMultiplier) {
		return "E" + aRowNum + "*" + aTaxMultiplier;
	}

	private String resolvePlannedPricePerCarRateCellValue(int aRowNum) {
		return iff(
				and(
						isEmpty("Q" + aRowNum),
						isEmpty("r" + aRowNum)),
				"",
				iff(
						isEmpty("Q" + aRowNum),
						"R" + aRowNum + "/E" + aRowNum,
						"Q" + aRowNum));
	}

	private String resolvePlannedPricePerCarCellValue(int aRowNum) {
		return iff(
				and(
						isEmpty("Q" + aRowNum),
						isEmpty("R" + aRowNum)),
				"",
				iff(
						isEmpty("R" + aRowNum),
						"Q" + aRowNum + "*E" + aRowNum,
						"R" + aRowNum));
	}

	private String resolvePlannedVolumeValueCellValue(int aRowNum) {
		return iff(
				and(
						isEmpty("S" + aRowNum),
						isEmpty("T" + aRowNum)),
				"",
				iff(
						isEmpty("T" + aRowNum),
						round("S" + aRowNum + "*" + round("I" + aRowNum)),
						round("T" + aRowNum)));
	}

	private String resolvePlannedVolumeValueRateCellValue(int aRowNum) {
		return iff(
				and(
						isEmpty("S" + aRowNum),
						isEmpty("T" + aRowNum)),
				"",
				iff(
						isEmpty("S" + aRowNum),
						round("T" + aRowNum) + "/" + round("I" + aRowNum),
						"S" + aRowNum));
	}

	private String resolvePlannedBudgetCellValue(int aRowNum) {
		return "L" + aRowNum + "*N" + aRowNum;
	}

	private String resolveSumCellFormula(int aStartRowNum, int aEndRowNum, int aColumnIndex) {
		String columnLetter = CellReference.convertNumToColString(aColumnIndex);
		return "SUM(" + columnLetter + "" + aStartRowNum + ":" + columnLetter + "" + aEndRowNum + ")";
	}

	private String resolveSumCellFormula(List<Integer> aRowNumbers, int aColumnIndex, boolean aRound) {
		String columnLetter = CellReference.convertNumToColString(aColumnIndex);
		String args = aRowNumbers.stream()
				.map(i -> columnLetter + "" + i)
				.map(i -> aRound ? round(i) : i)
				.collect(Collectors.joining(","));
		return "SUM(" + args + ")";
	}

	private String resolveReferenceCellFormula(int aRowNum, int aColumnIndex) {
		String columnLetter = CellReference.convertNumToColString(aColumnIndex);
		return columnLetter + "" + aRowNum;
	}

	private String resolveDivisionCellFormula(String aDividend, String aDivisor) {
		return iff(
				aDivisor + "=0",
				"",
				aDividend + "/" + aDivisor
		);
	}

	private String resolveMultiplicationCellFormula(String aMultiplicand, String aMultiplier) {
		return aMultiplicand + "*" + aMultiplier;
	}

	private String isEmpty(String aCell) {
		return or(
				"ISBLANK(" + aCell + ")",
				"LEN(" + aCell + ")=0");
	}

	private String iff(String aCondition, String aTrueStatement, String aFalseStatement) {
		return "IF(" + aCondition + "," + aTrueStatement + "," + aFalseStatement + ")";
	}

	private String and(String... aArgs) {
		String args = String.join(",", Arrays.asList(aArgs));
		return "AND(" + args + ")";
	}

	private String or(String... aArgs) {
		String args = String.join(",", Arrays.asList(aArgs));
		return "OR(" + args + ")";
	}

	private String round(String aCell) {
		return "ROUND(" + aCell + ",0)";
	}

	private String roundDown(String aCell) {
		return "ROUNDDOWN(" + aCell + ",0)";
	}

	private Cell createFormulaCell(Row aRow, int aColumnIndex, String aValue, CellStyle aCellStyle) {

		Cell cell = createValueCell(aRow, aColumnIndex, null, aCellStyle);
		cell.setCellFormula(aValue);

		return cell;
	}

	private Map<BCnCellType, CellStyle> resolveCellStyleMap(Workbook aWorkbook) {
		Font whiteBoldFont = createFont(aWorkbook, IndexedColors.WHITE, true);
		Font blackBoldFont = createFont(aWorkbook, IndexedColors.BLACK, true);

		short percentDataFormat = aWorkbook.createDataFormat().getFormat("0.0%");
		short euroDataFormat = aWorkbook.createDataFormat().getFormat("#,##0 €");
		short normalDataFormat = aWorkbook.createDataFormat().getFormat("#,##0");

		CellStyle categorySectionNameCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.LIGHT_BLUE,
				IndexedColors.BLACK,
				whiteBoldFont,
				null,
				true);
		CellStyle carModelNameCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				blackBoldFont,
				null,
				true);
		CellStyle insertedEuroCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.YELLOW,
				IndexedColors.GREY_50_PERCENT,
				null,
				euroDataFormat,
				false);
		CellStyle computedEuroCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				null,
				euroDataFormat,
				true);
		CellStyle totalEuroCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				blackBoldFont,
				euroDataFormat,
				true);
		CellStyle insertedPercentCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.YELLOW,
				IndexedColors.GREY_50_PERCENT,
				null,
				percentDataFormat,
				false);
		CellStyle computedPercentCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				null,
				percentDataFormat,
				true);
		CellStyle totalPercentCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				blackBoldFont,
				percentDataFormat,
				true);
		CellStyle insertedCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.YELLOW,
				IndexedColors.GREY_50_PERCENT,
				null,
				normalDataFormat,
				false);
		CellStyle computedCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				null,
				normalDataFormat,
				true);
		CellStyle totalCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				blackBoldFont,
				normalDataFormat,
				true);
		CellStyle categoryTypeCellStyle = createCellStyle(
				aWorkbook,
				IndexedColors.GREY_25_PERCENT,
				IndexedColors.GREY_50_PERCENT,
				blackBoldFont,
				null,
				true);
		categoryTypeCellStyle.setRotation((short) 90);
		categoryTypeCellStyle.setAlignment(HorizontalAlignment.CENTER);
		categoryTypeCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

		HashMap<BCnCellType, CellStyle> cellStyleMap = new HashMap<>();

		cellStyleMap.put(BCnCellType.CATEGORY_SECTION_NAME, categorySectionNameCellStyle);
		cellStyleMap.put(BCnCellType.CATEGORY_TYPE, categoryTypeCellStyle);
		cellStyleMap.put(BCnCellType.CAR_MODEL_NAME, carModelNameCellStyle);
		cellStyleMap.put(BCnCellType.INSERTED_EURO, insertedEuroCellStyle);
		cellStyleMap.put(BCnCellType.COMPUTED_EURO, computedEuroCellStyle);
		cellStyleMap.put(BCnCellType.TOTAL_EURO, totalEuroCellStyle);
		cellStyleMap.put(BCnCellType.INSERTED_PERCENT, insertedPercentCellStyle);
		cellStyleMap.put(BCnCellType.COMPUTED_PERCENT, computedPercentCellStyle);
		cellStyleMap.put(BCnCellType.TOTAL_PERCENT, totalPercentCellStyle);
		cellStyleMap.put(BCnCellType.INSERTED, insertedCellStyle);
		cellStyleMap.put(BCnCellType.COMPUTED, computedCellStyle);
		cellStyleMap.put(BCnCellType.TOTAL, totalCellStyle);

		return cellStyleMap;
	}

	private CellStyle createCellStyle(
			Workbook aWorkbook,
			IndexedColors aForegroundColor,
			IndexedColors aBorderColor,
			Font aFont,
			Short aDataFormat,
			boolean aLocked) {
		CellStyle cellStyle = aWorkbook.createCellStyle();

		if (aForegroundColor != null) {
			cellStyle.setFillForegroundColor(aForegroundColor.getIndex());
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}

		if (aFont != null) {
			cellStyle.setFont(aFont);
		}

		if (aDataFormat != null) {
			cellStyle.setDataFormat(aDataFormat);
		}

		cellStyle.setLocked(aLocked);

		if (aBorderColor != null) {
			cellStyle.setBorderRight(BorderStyle.THIN);
			cellStyle.setBorderLeft(BorderStyle.THIN);
			cellStyle.setBorderTop(BorderStyle.THIN);
			cellStyle.setBorderBottom(BorderStyle.THIN);

			cellStyle.setRightBorderColor(aBorderColor.getIndex());
			cellStyle.setLeftBorderColor(aBorderColor.getIndex());
			cellStyle.setTopBorderColor(aBorderColor.getIndex());
			cellStyle.setBottomBorderColor(aBorderColor.getIndex());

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
		CATEGORY_SECTION_NAME,
		CATEGORY_TYPE,
		CAR_MODEL_NAME,
		INSERTED_EURO,
		INSERTED_PERCENT,
		COMPUTED_EURO,
		COMPUTED_PERCENT,
		INSERTED,
		COMPUTED,
		TOTAL,
		TOTAL_EURO,
		TOTAL_PERCENT
	}

	@Override
	protected String getReportTemplateFilePath() {
		return "com/bcpraha/prj/sdbp/bl/facade/planning/monetary/promote_action_plan_template_report_template.xlsm";
	}

	@Override
	protected String getReportName(BCiReportDataCommand<BCiPromoteActionBudgetPlanTemplateReportDataOTO> aDataCommand) {
		BCiPromoteActionBudgetPlanTemplateReportDataOTO promoteActionBudgetPlanTemplateReportDataOTO = aDataCommand.getData();
		return promoteActionBudgetPlanTemplateReportDataOTO.getPromoteActionName() + "_"
				+ promoteActionBudgetPlanTemplateReportDataOTO.getPromoteActionVersionNumber();
	}

	@Override
	protected BCnReportDescriptor getReportDescriptor() {
		return BCnReportDescriptor.XLSM;
	}
}
