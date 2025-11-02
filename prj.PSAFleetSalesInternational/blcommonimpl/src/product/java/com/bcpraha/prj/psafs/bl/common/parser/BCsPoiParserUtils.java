package com.bcpraha.prj.psafs.bl.common.parser;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCsPoiParserUtils}
 * </p>
 * <p>
 * Description: POI parser utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.10.2023 12:03
 */
public final class BCsPoiParserUtils {

	private BCsPoiParserUtils() {
	}

	/**
	 * Gets string value
	 *
	 * @param aRow row
	 * @param aColumn column
	 * @return string value
	 */
	public static String getStringValue(Row aRow, int aColumn) {

		Cell cell = aRow.getCell(aColumn);
		if (cell == null) {
			return null;
		}

		CellType cellType = cell.getCellType();
		String string;
		if (CellType.STRING.equals(cellType)) {
			string = cell.getStringCellValue();
		}
		else if (CellType.BLANK.equals(cellType)) {
			string = null;
		}
		else {
			DataFormatter dataFormatter = new DataFormatter();
			string = dataFormatter.formatCellValue(cell);
		}

		if (StringUtils.isEmpty(string) || StringUtils.isWhitespace(string)) {
			return null;
		}

		return string;
	}

	/**
	 * Gets date value
	 *
	 * @param aRow row
	 * @param aColumn column
	 * @return date value
	 */
	public static Date getDateValue(Row aRow, int aColumn) {

		Cell cell = aRow.getCell(aColumn);
		if (cell == null) {
			return null;
		}

		Date date;
		try {
			date = cell.getDateCellValue();
		}
		catch (IllegalStateException aE) {
			date = null;
		}
		return date;
	}

	/**
	 * Data id value
	 *
	 * @param aRow row
	 * @param aColumn column
	 * @return data id value
	 */
	public static BCcDataId getDataIdValue(Row aRow, int aColumn) {
		String stringValue = getStringValue(aRow, aColumn);
		if (stringValue == null) {
			return null;
		}
		return new BCcDataId(stringValue);
	}

}
