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
 * Title: {@link BCcCarModelSetCitroenDsContractConditionParser}
 * </p>
 * <p>
 * Description: Citroen contract condition parser implementation.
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
 * @date Jul 18, 2014 11:01:10 AM
 */
public class BCcCarModelSetCitroenDsContractConditionParser implements BCiContractConditionParser<BCcCarModelCodeKey> {

	private final Map<String, Boolean> recommendedDiscountMap;

	/**
	 * @param aRecommendedDiscountMap recommendedDiscountMap
	 */
	public BCcCarModelSetCitroenDsContractConditionParser(Map<String, Boolean> aRecommendedDiscountMap) {
		recommendedDiscountMap = aRecommendedDiscountMap;
	}

	@Override
	public BCiContractConditionData<BCcCarModelCodeKey> parse(Workbook aWorkbook) {

		BCiContractConditionData<BCcCarModelCodeKey> result = new BCcContractConditionData<>(
				BCcCarModelCodeKey.class);

		Sheet sheet = aWorkbook.getSheetAt(0);

		List<String> contractTypeList = new LinkedList<>();
		String carModelSetCode = null;

		int i = -1;
		for (Row row : sheet) {

			if (++i < 3) {
				if (i == 1) {
					Cell cell = row.getCell(1);
					carModelSetCode = StringUtils.trim(cell.getStringCellValue());
				}

				if (i == 2) {
					Iterator<Cell> iterator = row.iterator();
					int columnIndex = 0;

					while (iterator.hasNext()) {
						Cell cell = iterator.next();
						columnIndex++;

						if (columnIndex < 3) {
							continue;
						}

						if (!CellType.STRING.equals(cell.getCellTypeEnum())) {
							continue;
						}
						String contractTypeName = cell.getStringCellValue();

						contractTypeList.add(contractTypeName);
						result.putCarModelSetCode(contractTypeName, carModelSetCode);
					}
				}
				continue;
			}

			Iterator<Cell> cellIterator = row.cellIterator();
			if (!cellIterator.hasNext()) {
				continue;
			}

			Cell cell = cellIterator.next();
			String carModelCode = StringUtils.trim(cell.getStringCellValue());
			cell = cellIterator.next();
			String carModelName = StringUtils.trim(cell.getStringCellValue());

			if (StringUtils.isEmpty(carModelCode)) {
				continue;
			}

			BCcCarModelCodeKey carModelNameKey = new BCcCarModelCodeKey(carModelCode, carModelName);

			for (String contractTypeItem : contractTypeList) {

				String contractType = contractTypeItem.trim();

				cell = cellIterator.next();
				Double dependentValue = resolveValue(cell, -0.01);

				cell = cellIterator.next();
				Double bonus = resolveValue(cell, null);

				cell = cellIterator.next();
				String actionCode = cell.getStringCellValue();
				if (StringUtils.isEmpty(actionCode) || "--".equals(actionCode.replaceAll("\\s", ""))) {
					actionCode = null;
				}

				cell = cellIterator.next();
				Double actionBonus = resolveValue(cell, null);

				result.put(contractType, carModelNameKey, dependentValue, bonus, actionCode, actionBonus, true);

				if (dependentValue != null && dependentValue > 0.0) {
					Boolean recommendedDiscount = recommendedDiscountMap.get(contractType);
					if (recommendedDiscount != null && recommendedDiscount) {
						result.put(contractType, carModelNameKey, 0.0, bonus, null, null, false);
					}
					else {
						result.put(contractType, carModelNameKey, 0.0, 0.0, null, null, false);
					}
				}
				if (dependentValue != null && (dependentValue >= 0.00) && (dependentValue < 99.0)) {
					result.put(contractType, carModelNameKey, Math.floor(dependentValue + 1.001), bonus, actionCode, actionBonus, false);
				}
			}
		}

		return result;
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
