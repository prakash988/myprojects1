package com.bcpraha.prj.psafs.bl.core.customer.contract;

import static java.awt.Color.BLUE;
import static java.awt.Color.GREEN;
import static java.awt.Color.ORANGE;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentOTO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datamng.exception.BCxDataParserException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiCarModelKey;
import com.bcpraha.prj.psafs.bl.core.customer.contract.parser.BCiContractConditionData;

/**
 * <p>
 * Title: {@link BCcContractConditionValidator}
 * </p>
 * <p>
 * Description: Contract condition validator.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jul 21, 2014 2:04:22 PM
 */
public class BCcContractConditionValidator implements BCiContractConditionValidator {

	private static final String NULL = "Ø";
	private static final String RIGHT_ARROW = " → ";
	private static final String DOWN_ARROW = "↓";
	private static final String UP_ARROW = "↑";

	private CellStyle newValueCellStyle;
	private CellStyle newDefaultValueCellStyle;
	private CellStyle changedValueCellStyle;
	private CellStyle changedDefaultValueCellStyle;
	private CellStyle oldValueCellStyle;
	private CellStyle oldDefaultValueCellStyle;
	private CellStyle defaultValueCellStyle;

	@Override
	public BCiDocumentOTO validateConditions(
			BCiContractConditionData<? extends BCiCarModelKey> aParsedData,
			BCiContractConditionData<? extends BCiCarModelKey> aActualData) {

		if (!BCsObjectUtils.objectsEqual(aParsedData.getCarModelKeyClass(), aActualData.getCarModelKeyClass())) {
			throw new IllegalArgumentException("Car model keys are not comparable!");
		}

		XSSFWorkbook workbook = new XSSFWorkbook();
		createCellStyles(workbook);

		Map<String, ? extends Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>>> parsedConditionMap = aParsedData.getConditionMap();
		Map<String, ? extends Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>>> actualConditionMap = aActualData.getConditionMap();

		for (Entry<String, ? extends Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>>> token : parsedConditionMap.entrySet()) {
			String contractType = token.getKey();
			XSSFSheet sheet = workbook.createSheet(contractType);

			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> parsedModelMap = token.getValue();
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> actualModelMap = actualConditionMap.remove(contractType);

			if (actualModelMap == null) {
				sheet.setTabColor(new XSSFColor(GREEN));
				fillMissingTypeConditionSheet(sheet, parsedModelMap);
			}
			else {
				sheet.setTabColor(new XSSFColor(BLUE));
				fillComparisonSheet(sheet, parsedModelMap, actualModelMap);
			}
		}

		if (!actualConditionMap.isEmpty()) {

			for (Entry<String, ? extends Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>>> token : actualConditionMap.entrySet()) {
				XSSFSheet sheet = workbook.createSheet(token.getKey());
				sheet.setTabColor(new XSSFColor(ORANGE));
				fillLeftOverTypeSheet(sheet, token.getValue());
			}
		}

		byte[] documentData;
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		try {
			workbook.write(baos);
			documentData = baos.toByteArray();
		}
		catch (IOException e) {
			throw new BCxDataParserException("The validation document could not have been assembled correctly!", e);
		}
		finally {
			BCsStreamUtils.closeStream(baos);
		}

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentData(documentData);
		documentOTO.setDocumentName("CustomerContractConditionValidationResult_"
				+ BCsCommonUtils.formatDateTime(new Date(), "yyyyMMdd-HHmmss", LocaleContextHolder.getTimeZone(), LocaleContextHolder.getLocale()));
		documentOTO.setDocumentExtension("xlsx");

		return documentOTO;
	}

	private void createCellStyles(Workbook aWorkbook) {

		Font font = aWorkbook.createFont();
		font.setColor(IndexedColors.GREEN.getIndex());
		newValueCellStyle = aWorkbook.createCellStyle();
		newValueCellStyle.setFont(font);

		font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.GREEN.getIndex());
		newDefaultValueCellStyle = aWorkbook.createCellStyle();
		newDefaultValueCellStyle.setFont(font);

		font = aWorkbook.createFont();
		font.setColor(IndexedColors.VIOLET.getIndex());
		changedValueCellStyle = aWorkbook.createCellStyle();
		changedValueCellStyle.setFont(font);

		font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.VIOLET.getIndex());
		changedDefaultValueCellStyle = aWorkbook.createCellStyle();
		changedDefaultValueCellStyle.setFont(font);

		font = aWorkbook.createFont();
		font.setColor(IndexedColors.RED.getIndex());
		oldValueCellStyle = aWorkbook.createCellStyle();
		oldValueCellStyle.setFont(font);

		font = aWorkbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.RED.getIndex());
		oldDefaultValueCellStyle = aWorkbook.createCellStyle();
		oldDefaultValueCellStyle.setFont(font);

		font = aWorkbook.createFont();
		font.setBold(true);
		defaultValueCellStyle = aWorkbook.createCellStyle();
		defaultValueCellStyle.setFont(font);
	}

	private void fillMissingTypeConditionSheet(
			Sheet aSheet,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aModelMap) {

		Map<BigDecimal, Integer> ordMap = createDependentValueRow(aSheet, aModelMap);
		fillOneSidedSheet(aSheet, aModelMap, ordMap, false, 1);
	}

	private void fillComparisonSheet(
			Sheet aSheet,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aParsedMap,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aActualMap) {

		Map<BigDecimal, Integer> ordMap = createDependentValueRow(aSheet, aParsedMap, aActualMap);

		int i = 1;
		for (Entry<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> parsedEntry : aParsedMap.entrySet()) {

			BCiCarModelKey parsedKey = parsedEntry.getKey();
			String carModelText = resolveCarModelText(parsedKey);

			Row row = aSheet.createRow(i++);
			Cell cell = row.createCell(0);
			cell.setCellValue(carModelText);

			Map<BigDecimal, BCiContractConditionBonusValue> parsedMap = parsedEntry.getValue();
			Map<BigDecimal, BCiContractConditionBonusValue> actualMap = aActualMap.remove(parsedKey);

			for (Entry<BigDecimal, Integer> ordEntry : ordMap.entrySet()) {

				BigDecimal dependentValue = ordEntry.getKey();
				boolean isDefault;

				BCiContractConditionBonusValue parsedBonusValue = parsedMap.get(dependentValue);
				BCiContractConditionBonusValue actualBonusValue = actualMap == null ? null : actualMap.get(dependentValue);

				BigDecimal parsedBonus = null;
				BigDecimal parsedActionBonus = null;
				if (parsedBonusValue != null) {
					parsedBonus = parsedBonusValue.getBonus();
					parsedActionBonus = parsedBonusValue.getActionBonus();
					isDefault = parsedBonusValue.isDefault();
				}
				else {
					isDefault = false;
				}

				BigDecimal actualBonus = null;
				if (actualBonusValue != null) {
					actualBonus = actualBonusValue.getBonus();
					isDefault |= actualBonusValue.isDefault();
				}

				cell = row.createCell(ordEntry.getValue());
				setCellValue(cell, actualBonus, parsedBonus, parsedActionBonus, isDefault);
			}
		}

		if (!aActualMap.isEmpty()) {
			aSheet.createRow(i++);
			fillOneSidedSheet(aSheet, aActualMap, ordMap, true, i);
		}
	}

	private String resolveCarModelText(BCiCarModelKey aCarModelKey) {
		String text = "";
		if (StringUtils.isNotEmpty(aCarModelKey.getCarModelName())) {
			text += aCarModelKey.getCarModelName();
		}
		if (StringUtils.isNotEmpty(aCarModelKey.getCarModelCode())) {
			text += "(" + aCarModelKey.getCarModelCode() + ")";
		}

		return text;
	}

	private void fillLeftOverTypeSheet(
			Sheet aSheet,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aModelMap) {

		Map<BigDecimal, Integer> ordMap = createDependentValueRow(aSheet, aModelMap);
		fillOneSidedSheet(aSheet, aModelMap, ordMap, true, 1);
	}

	private void fillOneSidedSheet(
			Sheet aSheet,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aModelMap,
			Map<BigDecimal, Integer> aOrdMap,
			boolean aIsLeft,
			int aRowIdx) {

		int i = aRowIdx;
		for (Entry<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> modelEntry : aModelMap.entrySet()) {

			BCiCarModelKey carModelKey = modelEntry.getKey();
			String carModelText = resolveCarModelText(carModelKey);

			Row row = aSheet.createRow(i++);
			Cell cell = row.createCell(0);
			cell.setCellValue(carModelText);

			Map<BigDecimal, BCiContractConditionBonusValue> valueMap = modelEntry.getValue();

			for (Entry<BigDecimal, Integer> ordEntry : aOrdMap.entrySet()) {

				cell = row.createCell(ordEntry.getValue());
				BigDecimal dependentValue = ordEntry.getKey();
				BCiContractConditionBonusValue bonusValue = valueMap.get(dependentValue);

				BigDecimal bonus = null;
				BigDecimal actionBonus = null;
				boolean isDefault = false;
				if (bonusValue != null) {
					bonus = bonusValue.getBonus();
					actionBonus = bonusValue.getActionBonus();
					isDefault = bonusValue.isDefault();
				}

				if (aIsLeft) {
					setCellValue(cell, bonus, null, actionBonus, isDefault);
				}
				else {
					setCellValue(cell, null, bonus, actionBonus, isDefault);
				}
			}
		}
	}

	private void setCellValue(Cell aCell, BigDecimal aOldValue, BigDecimal aNewValue, BigDecimal aAdditionalValue, boolean aDefault) {

		String additionalInfo = StringUtils.EMPTY;
		if (aAdditionalValue != null) {
			additionalInfo = " (" + aAdditionalValue + ")";
		}

		if (aOldValue == null && aNewValue == null) {
			aCell.setCellValue(additionalInfo);
		}
		else if (aOldValue == null) {
			aCell.setCellValue(UP_ARROW + aNewValue + additionalInfo);
			aCell.setCellStyle(aDefault ? newDefaultValueCellStyle : newValueCellStyle);
		}
		else if (aNewValue == null) {
			aCell.setCellValue(DOWN_ARROW + aOldValue + additionalInfo);
			aCell.setCellStyle(aDefault ? oldDefaultValueCellStyle : oldValueCellStyle);
		}
		else if (aOldValue.equals(aNewValue)) {
			aCell.setCellValue(aOldValue + additionalInfo);
			if (aDefault) {
				aCell.setCellStyle(defaultValueCellStyle);
			}
		}
		else {
			aCell.setCellValue(aOldValue + RIGHT_ARROW + aNewValue + additionalInfo);
			aCell.setCellStyle(aDefault ? changedDefaultValueCellStyle : changedValueCellStyle);
		}
	}

	private Map<BigDecimal, Integer> createDependentValueRow(
			Sheet aSheet,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aModelMap) {

		Set<BigDecimal> dependentValueSet = resolveDependentValueSet(aModelMap, null);
		return createDependentValueRow(aSheet, dependentValueSet);
	}

	private Map<BigDecimal, Integer> createDependentValueRow(
			Sheet aSheet,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aParsedMap,
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aActualMap) {

		Set<BigDecimal> dependentValueSet = resolveDependentValueSet(aParsedMap, null);
		dependentValueSet = resolveDependentValueSet(aActualMap, dependentValueSet);
		return createDependentValueRow(aSheet, dependentValueSet);
	}

	private Map<BigDecimal, Integer> createDependentValueRow(Sheet aSheet, Set<BigDecimal> aDependentValueSet) {

		List<BigDecimal> dependentValueList = new ArrayList<>(aDependentValueSet);
		Collections.sort(dependentValueList);

		Map<BigDecimal, Integer> ordMap = new LinkedHashMap<>();

		Row row = aSheet.createRow(0);
		for (int i = 0; i < dependentValueList.size(); i++) {
			BigDecimal dependentValue = dependentValueList.get(i);
			Cell cell = row.createCell(i + 1);
			cell.setCellValue(dependentValue == null || dependentValue.doubleValue() < 0 ? NULL : String.valueOf(dependentValue));
			ordMap.put(dependentValue, i + 1);
		}

		aSheet.createFreezePane(1, 1);

		return ordMap;
	}

	private Set<BigDecimal> resolveDependentValueSet(
			Map<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> aModelMap,
			Set<BigDecimal> aMergeSet) {

		Set<BigDecimal> dependentValueSet = aMergeSet != null ? aMergeSet : new HashSet<>();
		for (Entry<? extends BCiCarModelKey, Map<BigDecimal, BCiContractConditionBonusValue>> modelEntry : aModelMap.entrySet()) {
			dependentValueSet.addAll(modelEntry.getValue().keySet());
		}
		return dependentValueSet;
	}
}
