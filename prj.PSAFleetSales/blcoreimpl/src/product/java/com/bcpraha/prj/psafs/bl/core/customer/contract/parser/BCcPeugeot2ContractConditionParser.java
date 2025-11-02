package com.bcpraha.prj.psafs.bl.core.customer.contract.parser;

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
 * Title: {@link BCcPeugeot2ContractConditionParser}
 * </p>
 * <p>
 * Description: Contract condition parser for upgraded peugeot data format
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 29. 6. 2017 11:32:52
 */
public class BCcPeugeot2ContractConditionParser implements BCiContractConditionParser<BCcCarModelNameKey> {

	@Override
	public BCiContractConditionData<BCcCarModelNameKey> parse(Workbook aWorkbook) {

		BCiContractConditionData<BCcCarModelNameKey> result = new BCcContractConditionData<>(BCcCarModelNameKey.class);

		Sheet sheet = aWorkbook.getSheetAt(0);

		List<String> contractTypeList = new LinkedList<>();

		int i = -1;
		for (Row row : sheet) {
			if (++i < 3) {
				if (i == 1) {
					for (Cell cell : row) {
						if (!CellType.STRING.equals(cell.getCellTypeEnum())) {
							continue;
						}
						contractTypeList.add(cell.getStringCellValue());
					}
				}
				continue;
			}

			int cellIndex = 1;

			Cell cell = row.getCell(cellIndex++);
			if (cell == null) {
				continue;
			}

			String carModelName = cell.getStringCellValue();
			if (carModelName != null) {
				carModelName = carModelName.trim();
			}
			if (StringUtils.isEmpty(carModelName)) {
				continue;
			}

			BCcCarModelNameKey carModelNameKey = new BCcCarModelNameKey(null, carModelName);

			cellIndex++;

			for (String contractTypeItem : contractTypeList) {

				String contractType = contractTypeItem.trim();

				cell = row.getCell(cellIndex++);
				Double dependentValue = resolveValue(cell, -0.01);

				cell = row.getCell(cellIndex++);
				Double bonus = resolveValue(cell, null);

				result.put(contractType, carModelNameKey, dependentValue, bonus, null, null, true);

				cellIndex++;

				if (dependentValue != null && dependentValue > 0.0) {
					result.put(contractType, carModelNameKey, 0.0, 0.0, null, null, false);
				}
				if (dependentValue != null && (dependentValue >= 0.00) && (dependentValue < 99.0)) {
					result.put(contractType, carModelNameKey, Math.floor(dependentValue + 1.001), bonus, null, null,
							false);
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
