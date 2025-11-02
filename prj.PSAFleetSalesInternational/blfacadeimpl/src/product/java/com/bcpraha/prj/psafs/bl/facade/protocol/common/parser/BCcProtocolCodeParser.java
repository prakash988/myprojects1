package com.bcpraha.prj.psafs.bl.facade.protocol.common.parser;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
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
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCcProtocolCodeParser}
 * </p>
 * <p>
 * Description: BCcProtocolCodeParser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 31.01.2023 11:34
 */
@Component
public class BCcProtocolCodeParser implements BCiProtocolCodeParser {

	private final List<String> possibleProtocolCodeColumnNames = List.of("Protocol code", "Protocol-ID");

	@Override
	public void parse(InputStream aInputStream, Consumer<List<String>> aProtocolCodeListConsumer, int aBufferSize) {
		try (Workbook workbook = WorkbookFactory.create(aInputStream)) {

			Map<Sheet, BCcPositionInSheet> protocolCodeColumnStartPositionMap = new HashMap<>();

			for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
				Sheet sheet = workbook.getSheetAt(i);

				BCcPositionInSheet protocolCodeColumnStartPosition = findProtocolCodeColumnIndex(sheet);
				if (protocolCodeColumnStartPosition != null) {
					protocolCodeColumnStartPositionMap.put(sheet, protocolCodeColumnStartPosition);
				}
			}

			if (protocolCodeColumnStartPositionMap.isEmpty()) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOL_FASADE_NOPROTOCOLCODECOLUMN),
						BCnMessageType.WARNING);
			}

			List<String> protocolCodeList = new ArrayList<>();

			for (Map.Entry<Sheet, BCcPositionInSheet> entry : protocolCodeColumnStartPositionMap.entrySet()) {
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
					protocolCodeList.add(vin);
					if (protocolCodeList.size() >= aBufferSize) {
						aProtocolCodeListConsumer.accept(protocolCodeList);
						protocolCodeList.clear();
					}
				}
			}

			aProtocolCodeListConsumer.accept(protocolCodeList);
		}
		catch (IOException ex) {
			throw new IllegalStateException("Something wrong with the input stream", ex);
		}

	}

	/**
	 * @param aSheet the sheet
	 * @return protocol code column index or null in case that there is no column containing protocol code
	 */
	private BCcPositionInSheet findProtocolCodeColumnIndex(Sheet aSheet) {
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
				else if (possibleProtocolCodeColumnNames.contains(cell.getStringCellValue())) {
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

			if (possibleProtocolCodeColumnNames.contains(cell.getStringCellValue())) {
				if (ret != null) {

					throw BCsExceptionFactory.localizableException(

							BCsLocalizator.getText(
									BCrgPSAFSBundle.PROTOCOL_FASADE_MULTIPLEPROTOCOLCODECOLUMNS),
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