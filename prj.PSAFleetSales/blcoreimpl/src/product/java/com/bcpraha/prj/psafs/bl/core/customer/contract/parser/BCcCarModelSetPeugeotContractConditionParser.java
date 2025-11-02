package com.bcpraha.prj.psafs.bl.core.customer.contract.parser;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * <p>
 * Title: {@link BCcCarModelSetPeugeotContractConditionParser}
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
public class BCcCarModelSetPeugeotContractConditionParser implements BCiContractConditionParser<BCcCarModelNameKey> {

	@Override
	public BCiContractConditionData<BCcCarModelNameKey> parse(Workbook aWorkbook) {

		BCiContractConditionData<BCcCarModelNameKey> result = new BCcContractConditionData<>(BCcCarModelNameKey.class);

		boolean defaultCol = false;
		int numberOfSheets = aWorkbook.getNumberOfSheets();
		for (int i = 0; i < numberOfSheets; i++) {

			Sheet sheet = aWorkbook.getSheetAt(i);
			String contractType = sheet.getSheetName().trim();
			List<Double> dependentValueList = new ArrayList<>(100);

			Iterator<Row> rowIterator = sheet.iterator();

			int rowIndex = -1;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowIndex++;

				String carModelSetCode;

				if (rowIndex == 1) {
					Cell cell = row.getCell(1);
					carModelSetCode = StringUtils.trim(cell.getStringCellValue());

					result.putCarModelSetCode(contractType, carModelSetCode);
				}
				else if (rowIndex == 2) {

					Iterator<Cell> cellIterator = row.cellIterator();
					cellIterator.next();
					cellIterator.next();

					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();
						CellType cellType = cell.getCellTypeEnum();
						if (!CellType.NUMERIC.equals(cellType)) {
							defaultCol = CellType.STRING.equals(cellType) && "d".equalsIgnoreCase(cell.getStringCellValue());
							break;
						}
						dependentValueList.add(cell.getNumericCellValue());
					}
				}
				else if (rowIndex > 2) {
					String carModelName = null;
					String carModelCode = null;
					BCcCarModelNameKey carModelNameKey = null;

					int k = -1;
					for (Cell cell : row) {

						if (++k - 2 == dependentValueList.size()) {
							if (defaultCol) {
								Double val = null;
								if (CellType.NUMERIC.equals(cell.getCellTypeEnum())) {
									val = cell.getNumericCellValue();
								}
								else {
									String v = cell.getStringCellValue().trim();
									if (StringUtils.isNotEmpty(v)) {
										val = Double.parseDouble(v);
									}
								}
								if (val != null) {
									result.putDefaultDependentValue(contractType, carModelNameKey, val);
								}
							}
							break;
						}

						if (k == 0) {
							carModelCode = StringUtils.trim(cell.getStringCellValue());
							continue;
						}

						if (k == 1) {
							carModelName = StringUtils.trim(cell.getStringCellValue());
							continue;
						}

						carModelNameKey = new BCcCarModelNameKey(carModelCode, carModelName);

						Double dependentValue = dependentValueList.get(k - 2);
						Double bonus = cell.getNumericCellValue();

						if (k == 2 && dependentValue > 0.0) {
							result.put(contractType, carModelNameKey, 0.0, 0.0, null, null, false);
						}

						result.put(contractType, carModelNameKey, dependentValue, bonus, null, null, false);

						if (k - 2 == dependentValueList.size() - 1 && dependentValue < 99.0) {
							result.put(contractType, carModelNameKey, Math.floor(dependentValue + 1.001), bonus, null, null, false);
						}
					}
				}
			}
		}
		return result;
	}

}
