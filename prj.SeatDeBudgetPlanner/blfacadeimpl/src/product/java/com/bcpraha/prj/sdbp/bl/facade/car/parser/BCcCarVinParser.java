package com.bcpraha.prj.sdbp.bl.facade.car.parser;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.apache.poi.ss.usermodel.Cell;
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
 * Title: {@link BCcCarVinParser}
 * </p>
 * <p>
 * Description: car vin parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/24/2021 2:40 PM
 */
@Component
public class BCcCarVinParser implements BCiCarVinParser {

	private final List<String> possibleVinColumnNames = Arrays.asList("VIN", "FGN", "Fahrgestellnummer");

	@Override
	public void parse(InputStream aInputStream, Consumer<List<String>> aVinListConsumer, int aBufferSize) {
		try (Workbook workbook = WorkbookFactory.create(aInputStream)) {

			Map<Sheet, BCcPositionInSheet> vinColumnStartPositionMap = new HashMap<>();

			for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
				Sheet sheet = workbook.getSheetAt(i);

				BCcPositionInSheet vinColumnStartPosition = findVinColumnIndex(sheet);
				if (vinColumnStartPosition != null) {
					vinColumnStartPositionMap.put(sheet, vinColumnStartPosition);
				}
			}

			if (vinColumnStartPositionMap.isEmpty()) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgSDBPBundle.CAR_FACADE_NOVINCOLUMN),
						BCnMessageType.WARNING);
			}

			List<String> vinList = new ArrayList<>();

			for (Map.Entry<Sheet, BCcPositionInSheet> entry : vinColumnStartPositionMap.entrySet()) {
				Sheet sheet = entry.getKey();
				int rowIndex = entry.getValue().getRowIndex();
				int columnIndex = entry.getValue().getColumnIndex();

				for (Row row : sheet) {
					if (row.getRowNum() < rowIndex) {
						continue;
					}

					Cell vinCell = row.getCell(columnIndex);
					String vin = vinCell.getStringCellValue();
					if (vin.isEmpty()) {
						continue;
					}
					vinList.add(vin);
					if (vinList.size() >= aBufferSize) {
						aVinListConsumer.accept(vinList);
						vinList.clear();
					}
				}
			}

			aVinListConsumer.accept(vinList);
		}
		catch (IOException ex) {
			throw new IllegalStateException("Something wrong with the input stream", ex);
		}

	}

	/**
	 * @param aSheet the sheet
	 * @return vin column index or null in case that there is no column containing vin code
	 */
	private BCcPositionInSheet findVinColumnIndex(Sheet aSheet) {
		Row headerRow = aSheet.getRow(0);
		if (headerRow == null) {
			return null;
		}
		BCcPositionInSheet ret = null;

		for (Cell cell : headerRow) {
			if (!cell.getStringCellValue().isEmpty()) {
				if (ret != null) {
					ret = null;
					break;
				}
				else if (possibleVinColumnNames.contains(cell.getStringCellValue())) {
					ret = new BCcPositionInSheet(1, cell.getColumnIndex());
				}
				else {
					ret = new BCcPositionInSheet(0, cell.getColumnIndex());
				}
			}
		}

		if (ret != null) {
			return ret;
		}

		for (Cell cell : headerRow) {

			if (possibleVinColumnNames.contains(cell.getStringCellValue())) {
				if (ret != null) {

					throw BCsExceptionFactory.localizableException(
							BCsLocalizator.getText(BCrgSDBPBundle.CAR_FACADE_MULTIPLEVINCODECOLUMNS),
							BCnMessageType.WARNING);
				}
				ret = new BCcPositionInSheet(1, cell.getColumnIndex());
			}
		}
		return ret;
	}

	private static class BCcPositionInSheet {

		private final int rowIndex;
		private final int columnIndex;

		BCcPositionInSheet(int aRowIndex, int aColumnIndex) {
			rowIndex = aRowIndex;
			columnIndex = aColumnIndex;
		}

		/**
		 * @return the rowIndex
		 */
		public int getRowIndex() {
			return rowIndex;
		}

		/**
		 * @return the columnIndex
		 */
		public int getColumnIndex() {
			return columnIndex;
		}
	}
}
