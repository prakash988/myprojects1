package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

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
 * Title: {@link BCcCarModelSetProtocolBaseConditionParser}
 * </p>
 * <p>
 * Description: Peugeot protocol base condition parser implementation.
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
public class BCcCarModelSetProtocolBaseConditionParser implements BCiProtocolBaseConditionParser<BCcCarModelCodeKey> {

	/**
	 *
	 */
	public BCcCarModelSetProtocolBaseConditionParser() {
	}

	@Override
	public BCiProtocolBaseConditionData<BCcCarModelCodeKey> parse(Workbook aWorkbook) {

		BCiProtocolBaseConditionData<BCcCarModelCodeKey> result = new BCcProtocolBaseConditionData<>(BCcCarModelCodeKey.class);

		Sheet sheet = aWorkbook.getSheetAt(0);

		List<String> protocolTypeList = new LinkedList<>();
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
								protocolTypeList.add(contractTypeName);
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

			for (String protocolTypeItem : protocolTypeList) {

				String protocolTypeName = protocolTypeItem.trim();

				Cell cell = row.getCell(cellIndex++);
				Double discount = resolveValue(cell, null, true);

				cell = row.getCell(cellIndex++);
				Double dealerRestMargin = resolveValue(cell, null, true);

				cell = row.getCell(cellIndex++);
				Double dealerRestMarginAmount = resolveValue(cell, null, false);

				result.put(protocolTypeName, carModelCodeKey, discount, dealerRestMargin, dealerRestMarginAmount);

				cellIndex++;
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

	private Double resolveValue(Cell aCell, Double aDefaultValue, boolean aPercentageType) {

		CellType cellType = aCell.getCellType();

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
		return d == null ? null : (aPercentageType ? (d * 100) : d);
	}

}
