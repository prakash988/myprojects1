package com.bcpraha.prj.psafs.bl.common.report;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.ss.util.RegionUtil;

import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;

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
			throw new IllegalArgumentException("Invalid column type [" + aValue + "]");
		}

		return cell;
	}

	/**
	 * Creates value cell
	 *
	 * @param aRow row
	 * @param aColumnIndex column index
	 * @param aValue value
	 * @param aCellStyle cell style
	 * @param aRowSpan row span
	 * @param aColumnSpan column span
	 * @param <S> value type
	 * @return the cell
	 */
	public static <S> Cell createValueCell(Row aRow, int aColumnIndex, S aValue, CellStyle aCellStyle, int aRowSpan, int aColumnSpan) {
		Cell cell = createValueCell(aRow, aColumnIndex, aValue, aCellStyle);
		mergeColumns(cell, aRowSpan, aColumnSpan);

		return cell;
	}

	/**
	 * Creates sum cell
	 *
	 * @param aRow row
	 * @param aColumnIndex column index
	 * @param aFirstRowIndex first row index
	 * @param aLastRowIndex last row index
	 * @param aCellStyle cell style
	 * @return sum cell
	 */
	public static Cell createSumCell(Row aRow, int aColumnIndex, int aFirstRowIndex, int aLastRowIndex, CellStyle aCellStyle) {

		Cell cell = aRow.createCell(aColumnIndex);

		if (aCellStyle != null) {
			cell.setCellStyle(aCellStyle);
		}

		String columnName = CellReference.convertNumToColString(aColumnIndex);
		String value = "SUBTOTAL(9," + columnName + aFirstRowIndex + ":" + columnName + aLastRowIndex + ")";

		cell.setCellFormula(value);
		cell.setCellType(CellType.FORMULA);

		return cell;
	}

	/**
	 * Merges the columns
	 *
	 * @param aCell the cell
	 * @param aRowSpan the row span
	 * @param aColumnSpan the column span
	 */
	public static void mergeColumns(Cell aCell, int aRowSpan, int aColumnSpan) {

		int rowIndex = aCell.getRowIndex();
		int columnIndex = aCell.getColumnIndex();
		Sheet sheet = aCell.getSheet();

		CellRangeAddress range = new CellRangeAddress(rowIndex, rowIndex + aRowSpan - 1, columnIndex, columnIndex
				+ aColumnSpan - 1);

		sheet.addMergedRegion(range);

		CellStyle cellStyle = aCell.getCellStyle();

		RegionUtil.setBorderBottom(cellStyle.getBorderBottomEnum(), range, sheet);
		RegionUtil.setBorderTop(cellStyle.getBorderTopEnum(), range, sheet);
		RegionUtil.setBorderLeft(cellStyle.getBorderLeftEnum(), range, sheet);
		RegionUtil.setBorderRight(cellStyle.getBorderRightEnum(), range, sheet);

		RegionUtil.setBottomBorderColor(cellStyle.getBottomBorderColor(), range, sheet);
		RegionUtil.setTopBorderColor(cellStyle.getTopBorderColor(), range, sheet);
		RegionUtil.setLeftBorderColor(cellStyle.getLeftBorderColor(), range, sheet);
		RegionUtil.setRightBorderColor(cellStyle.getRightBorderColor(), range, sheet);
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
