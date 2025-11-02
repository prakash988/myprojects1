package com.bcpraha.prj.psafs.bl.core.customer.contract.parser;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * <p>
 * Title: {@link BCcCitroenContractConditionParser}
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
public class BCcCitroenContractConditionParser implements BCiContractConditionParser<BCcCarModelNameKey> {

	@Override
	public BCiContractConditionData<BCcCarModelNameKey> parse(Workbook aWorkbook) {

		BCiContractConditionData<BCcCarModelNameKey> result = new BCcContractConditionData<>(
				BCcCarModelNameKey.class);

		Sheet sheet = aWorkbook.getSheetAt(0);

		List<String> contractTypeList = new LinkedList<>();

		int i = -1;
		for (Row row : sheet) {

			if (++i < 4) {
				if (i == 2) {
					boolean fst = true;
					for (Cell cell : row) {
						if (fst) {
							fst = false;
							continue;
						}
						if (!CellType.STRING.equals(cell.getCellTypeEnum())) {
							continue;
						}
						contractTypeList.add(cell.getStringCellValue());
					}
				}
				continue;
			}

			Iterator<Cell> cellIterator = row.cellIterator();
			if (!cellIterator.hasNext()) {
				continue;
			}

			Cell cell = cellIterator.next();
			String carModelName = cell.getStringCellValue();
			if (carModelName != null) {
				carModelName = carModelName.trim();
				if (carModelName.startsWith("-")) {
					carModelName = carModelName.substring(1).trim();
				}
			}
			if (StringUtils.isEmpty(carModelName)) {
				continue;
			}

			BCcCarModelNameKey carModelNameKey = new BCcCarModelNameKey(null, carModelName);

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
					result.put(contractType, carModelNameKey, 0.0, 0.0, null, null, false);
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
