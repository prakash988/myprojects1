package com.bcpraha.prj.sdbp.bl.facade.car.parser;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCcCarCommissionNumberAndYearParser}
 * </p>
 * <p>
 * Description: Car Commission Year and Number Parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24/01/2022 7:16 PM
 */
@Component
public class BCcCarCommissionNumberAndYearParser implements BCiCarCommissionNumberAndYearParser {

	private static final String SEPARATOR = "/";

	private final List<String> possibleCommissionNumberColumnNameList = List.of("Komm-no.", "KOM-Nr.", "KOMM", "KOM");
	private final List<String> possibleCommissionYearColumnNameList = List.of("Komm-year", "KOM-Jahr", "KOMM JAHR", "KOM JAHR");
	private final List<String> possibleCommissionNumberAndYearColumnNameList = possibleCommissionNumberColumnNameList.stream()
			.flatMap(commissionNumberColumnName ->
					possibleCommissionYearColumnNameList.stream()
							.map(commissionYearColumnName -> commissionNumberColumnName + SEPARATOR + commissionYearColumnName))
			.collect(Collectors.toList());

	@Override
	public void parse(InputStream aInputStream, Consumer<List<BCiCommissionNumberAndYearPair>> aVinListConsumer, int aBufferSize) {
		try (Workbook workbook = WorkbookFactory.create(aInputStream)) {

			Map<Sheet, Pair<Integer, Integer>> commissionNumberAndYearColumnStartPairPositionMap = new HashMap<>();
			Map<Sheet, Integer> commissionNumberAndYearColumnStartPositionMap = new HashMap<>();

			for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
				Sheet sheet = workbook.getSheetAt(i);

				Integer commissionNumberColumnPosition = findColumnIndex(sheet, possibleCommissionNumberColumnNameList);
				Integer commissionYearColumnPosition = findColumnIndex(sheet, possibleCommissionYearColumnNameList);
				if (commissionNumberColumnPosition != null && commissionYearColumnPosition != null) {
					commissionNumberAndYearColumnStartPairPositionMap.put(
							sheet,
							Pair.of(commissionNumberColumnPosition, commissionYearColumnPosition));
				}

				Integer commissionNumberAndYearColumnPosition = findColumnIndex(sheet, possibleCommissionNumberAndYearColumnNameList);
				if (commissionNumberAndYearColumnPosition != null) {
					commissionNumberAndYearColumnStartPositionMap.put(sheet, commissionNumberAndYearColumnPosition);
				}

			}

			if (commissionNumberAndYearColumnStartPairPositionMap.isEmpty() && commissionNumberAndYearColumnStartPositionMap.isEmpty()) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgSDBPBundle.CAR_FACADE_NOCOMMISSIONNUMBERANDYEARCOLUMNS),
						BCnMessageType.WARNING);
			}

			List<BCiCommissionNumberAndYearPair> commissionNumberAndYearPairList = new ArrayList<>();
			for (Map.Entry<Sheet, Pair<Integer, Integer>> entry : commissionNumberAndYearColumnStartPairPositionMap.entrySet()) {
				Sheet sheet = entry.getKey();
				int commissionNumberColumnIndex = entry.getValue().getLeft();
				int commissionYearColumnIndex = entry.getValue().getRight();

				for (Row row : sheet) {
					if (row.getRowNum() == 0) {
						continue;
					}

					Cell commissionNumberCell = row.getCell(commissionNumberColumnIndex);
					String commissionNumber = getStringCellValue(commissionNumberCell);
					if (StringUtils.isEmpty(commissionNumber)) {
						continue;
					}

					Cell commissionYearCell = row.getCell(commissionYearColumnIndex);
					Integer commissionYear = getIntegerCellValue(commissionYearCell);
					if (commissionYear == null) {
						continue;
					}

					commissionNumberAndYearPairList.add(new BCcCommissionNumberAndYearPair(commissionNumber, commissionYear));
					if (commissionNumberAndYearPairList.size() >= aBufferSize) {
						aVinListConsumer.accept(commissionNumberAndYearPairList);
						commissionNumberAndYearPairList.clear();
					}
				}
			}

			for (Map.Entry<Sheet, Integer> entry : commissionNumberAndYearColumnStartPositionMap.entrySet()) {
				Sheet sheet = entry.getKey();
				int commissionNumberAndYearColumnIndex = entry.getValue();

				for (Row row : sheet) {
					if (row.getRowNum() == 0) {
						continue;
					}

					Cell commissionNumberAndYearCell = row.getCell(commissionNumberAndYearColumnIndex);
					String commissionNumberAndYear = commissionNumberAndYearCell.getStringCellValue();
					if (commissionNumberAndYear.isEmpty()) {
						continue;
					}
					int separatorIndex = commissionNumberAndYear.lastIndexOf(SEPARATOR);
					String commissionNumber = commissionNumberAndYear.substring(0, separatorIndex);
					int commissionYear;
					try {
						commissionYear = Integer.parseInt(commissionNumberAndYear.substring(separatorIndex + 1));
					}
					catch (NumberFormatException e) {
						continue;
					}

					commissionNumberAndYearPairList.add(new BCcCommissionNumberAndYearPair(commissionNumber, commissionYear));
					if (commissionNumberAndYearPairList.size() >= aBufferSize) {
						aVinListConsumer.accept(commissionNumberAndYearPairList);
						commissionNumberAndYearPairList.clear();
					}
				}
			}

			aVinListConsumer.accept(commissionNumberAndYearPairList);
		}
		catch (IOException ex) {
			throw new IllegalStateException("Something wrong with the input stream", ex);
		}
	}

	/**
	 * @param aSheet the sheet
	 * @return column index or null in case that there is no column
	 */
	private Integer findColumnIndex(Sheet aSheet, List<String> aPossibleColumnNameList) {
		Row headerRow = aSheet.getRow(0);
		if (headerRow == null) {
			return null;
		}
		Integer ret = null;

		for (Cell cell : headerRow) {
			if (!cell.getStringCellValue().isEmpty() && aPossibleColumnNameList.contains(cell.getStringCellValue())) {
				if (ret != null) {
					ret = null;
					break;
				}
				else {
					ret = cell.getColumnIndex();
				}
			}
		}
		return ret;
	}

	private Integer getIntegerCellValue(Cell aCell) {
		if (CellType.STRING.equals(aCell.getCellType())) {
			String stringCellValue = aCell.getStringCellValue();
			try {
				Integer integerValue = Integer.parseInt(stringCellValue);
				return integerValue;
			}
			catch (NumberFormatException e) {
				return null;
			}
		}
		else if (CellType.NUMERIC.equals(aCell.getCellType())) {
			double numericCellValue = aCell.getNumericCellValue();
			int intValue = (int) Math.round(numericCellValue);
			return intValue;
		}
		else {
			return null;
		}
	}

	private String getStringCellValue(Cell aCell) {
		if (CellType.STRING.equals(aCell.getCellType())) {
			return aCell.getStringCellValue();
		}
		else if (CellType.NUMERIC.equals(aCell.getCellType())) {
			double numericCellValue = aCell.getNumericCellValue();
			int intValue = (int) Math.round(numericCellValue);
			return Integer.toString(intValue);
		}
		else {
			return null;
		}
	}

	public static class BCcCommissionNumberAndYearPair implements BCiCommissionNumberAndYearPair {

		private final String commissionNumber;
		private final Integer commissionYear;

		BCcCommissionNumberAndYearPair(String aCommissionNumber, Integer aCommissionYear) {
			commissionNumber = aCommissionNumber;
			commissionYear = aCommissionYear;
		}

		@Override
		public String getCommissionNumber() {
			return commissionNumber;
		}

		@Override
		public Integer getCommissionYear() {
			return commissionYear;
		}
	}
}