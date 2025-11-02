package com.bcpraha.prj.sdsc.bl.facade.common.report;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;

/**
 * <p>
 * Title: {@link BCsPoiReportUtils}
 * </p>
 * <p>
 * Description: Poi report utils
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
 * @date 10. 7. 2017 9:59:42
 */
public final class BCsPoiReportUtils {

	/**
	 * Creates value cell
	 *
	 * @param aRow row
	 * @param aColumnIndex column index
	 * @param aValue value
	 * @param aCellStyle cell style
	 * @param <S> value type
	 * @return cell
	 */
	public static <S> Cell createValueCell(Row aRow, int aColumnIndex, S aValue, CellStyle aCellStyle) {
		Cell cell = aRow.createCell(aColumnIndex);

		if (aCellStyle != null) {
			cell.setCellStyle(aCellStyle);
		}
		if (aValue instanceof String) {
			String val = (String) aValue;
			if (StringUtils.isNotEmpty(val)) {
				cell.setCellValue(val);
			}
		}
		else if (aValue instanceof Integer) {
			cell.setCellValue((Integer) aValue);
		}
		else if (aValue instanceof Long) {
			cell.setCellValue((Long) aValue);
		}
		else if (aValue instanceof BigDecimal) {
			cell.setCellValue(((BigDecimal) aValue).doubleValue());
		}
		else if (aValue instanceof Date) {
			cell.setCellValue((Date) aValue);
		}
		else if (aValue instanceof BCiLocalizedEnumItem) {
			cell.setCellValue(BCsLocalizator.getText(((BCiLocalizedEnumItem) aValue).getLocalizationKey()));
		}
		else if (aValue instanceof Boolean) {
			if (Boolean.TRUE.equals(aValue)) {
				cell.setCellValue("Ja");
			}
			else {
				cell.setCellValue("Nein");
			}
		}
		else if (aValue != null) {
			throw new BCxInvalidDataException("Invalid column type");
		}

		return cell;
	}

	/**
	 * Auto size all columns
	 *
	 * @param aSheet sheet
	 * @param aColumnCount column count
	 */
	public static void autoSizeAllColumns(Sheet aSheet, int aColumnCount) {
		for (int columnIndex = 0; columnIndex < aColumnCount; columnIndex++) {
			aSheet.autoSizeColumn(columnIndex);
		}

	}

}
