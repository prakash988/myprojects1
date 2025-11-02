package com.bcpraha.prj.psafs.bl.core.customer.contract.parser;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * <p>
 * Title: {@link BCcCarModelSetPeugeot2ContractConditionParser}
 * </p>
 * <p>
 * Description: Peugeot contract condition parser implementation.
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
 * @date Jul 18, 2014 11:00:32 AM
 */
public class BCcCarModelSetPeugeot2ContractConditionParser implements BCiContractConditionParser<BCcCarModelCodeKey> {

	private final Map<String, Boolean> recommendedDiscountMap;

	/**
	 * @param aRecommendedDiscountMap recommendedDiscountMap
	 */
	public BCcCarModelSetPeugeot2ContractConditionParser(Map<String, Boolean> aRecommendedDiscountMap) {
		recommendedDiscountMap = aRecommendedDiscountMap;
	}

	@Override
	public BCiContractConditionData<BCcCarModelCodeKey> parse(Workbook aWorkbook) {

		BCiContractConditionData<BCcCarModelCodeKey> result = new BCcContractConditionData<>(BCcCarModelCodeKey.class);

		Sheet sheet = aWorkbook.getSheetAt(0);

		List<String> contractTypeList = new LinkedList<>();
		int i = -1;
		for (Row row : sheet) {

			if (++i < 3) {
				if (i == 1) {

					Iterator<Cell> iterator = row.cellIterator();
					int cellIndex = -1;
					String carModelSetCode = null;
					while (iterator.hasNext()) {
						Cell cell = iterator.next();
						cellIndex++;

						if (cellIndex == 1) {
							carModelSetCode = StringUtils.trim(cell.getStringCellValue());
						}
						else if (cellIndex > 1) {
							String contractTypeName = StringUtils.trim(cell.getStringCellValue());

							if (StringUtils.isNotEmpty(contractTypeName)) {
								contractTypeList.add(contractTypeName);
								result.putCarModelSetCode(contractTypeName, carModelSetCode);
							}
						}
					}
				}

				continue;
			}

			int cellIndex = 0;

			String carModelCode = resolveStringValue(row, cellIndex++);

			if (StringUtils.isEmpty(carModelCode)) {
				continue;
			}

			String carModelName = resolveStringValue(row, cellIndex++);

			BCcCarModelCodeKey carModelCodeKey = new BCcCarModelCodeKey(carModelCode, carModelName);

			cellIndex++;

			for (String contractTypeItem : contractTypeList) {

				String contractType = contractTypeItem.trim();

				Cell cell = row.getCell(cellIndex++);
				Double dependentValue = resolveValue(cell, -0.01);

				cell = row.getCell(cellIndex++);
				Double bonus = resolveValue(cell, null);

				result.put(contractType, carModelCodeKey, dependentValue, bonus, null, null, true);

				cellIndex++;

				if (dependentValue != null && dependentValue > 0.0) {
					Boolean recommendedDiscount = recommendedDiscountMap.get(contractType);
					if (recommendedDiscount != null && recommendedDiscount) {
						result.put(contractType, carModelCodeKey, 0.0, bonus, null, null, false);
					}
					else {
						result.put(contractType, carModelCodeKey, 0.0, 0.0, null, null, false);
					}
				}
				if (dependentValue != null && (dependentValue >= 0.00) && (dependentValue < 99.0)) {
					result.put(contractType, carModelCodeKey, Math.floor(dependentValue + 1.001), bonus, null, null,
							false);
				}
			}

		}

		return result;
	}

	private String resolveStringValue(Row aRow, int aCellIndex) {

		Cell cell = aRow.getCell(aCellIndex);

		if (cell == null) {
			return null;
		}

		String value = StringUtils.trim(cell.getStringCellValue());

		return value;
	}

	private Double resolveValue(Cell aCell, Double aDefaultValue) {

		CellType cellType = aCell.getCellTypeEnum();

		Double d = null;
		if (CellType.NUMERIC.equals(cellType) || CellType.FORMULA.equals(cellType)) {
			d = aCell.getNumericCellValue();
		}
		else {
			String val = aCell.getStringCellValue().trim();
			if (StringUtils.isNotEmpty(val)) {
				d = Double.parseDouble(aCell.getStringCellValue());
			}
		}
		if (d == null) {
			d = aDefaultValue;
		}
		return d == null ? null : (d * 100);
	}

}
