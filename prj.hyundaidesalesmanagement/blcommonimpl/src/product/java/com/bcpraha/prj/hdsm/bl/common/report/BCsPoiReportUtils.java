package com.bcpraha.prj.hdsm.bl.common.report;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ooxml.POIXMLProperties;
import org.apache.poi.openxml4j.opc.internal.PackagePropertiesPart;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;

/**
 * <p>
 * Title: {@link BCsPoiReportUtils}
 * </p>
 * <p>
 * Description: POI report utils class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/22/2019 9:21 AM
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

	protected static final String REPORT_CREATOR = "Hyundai Motor Deutschland GmbH";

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
		else if (aValue instanceof Double) {
			cell.setCellValue((Double) aValue);
		}
		else if (aValue instanceof Float) {
			cell.setCellValue((Float) aValue);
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

	public static void setCreator(Workbook aWorkbook) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		XSSFWorkbook xssfWorkbook = (XSSFWorkbook) aWorkbook;
		POIXMLProperties xmlProps = xssfWorkbook.getProperties();
		POIXMLProperties.CoreProperties coreProps = xmlProps.getCoreProperties();
		coreProps.setCreator(REPORT_CREATOR);

	}

	public static void deleteModified(Workbook aWorkbook) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		XSSFWorkbook xssfWorkbook = (XSSFWorkbook) aWorkbook;
		POIXMLProperties xmlProps = xssfWorkbook.getProperties();
		POIXMLProperties.CoreProperties coreProps = xmlProps.getCoreProperties();
		PackagePropertiesPart ppropsPart = xmlProps.getCoreProperties().getUnderlyingProperties();

		ppropsPart.setLastModifiedByProperty("");
		//coreProps.setModified((Nullable<Date>)null);
	}

	public static String getCreator(Workbook aWorkbook) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		XSSFWorkbook xssfWorkbook = (XSSFWorkbook) aWorkbook;
		POIXMLProperties xmlProps = xssfWorkbook.getProperties();
		POIXMLProperties.CoreProperties coreProps = xmlProps.getCoreProperties();
		return coreProps.getCreator();
	}

	public static Boolean isCommonCreator(Workbook aWorkbook) {
		if (!(aWorkbook instanceof XSSFWorkbook)) {
			throw new IllegalArgumentException("Unsupported workbook class. XSSFWorkbook is required!");
		}

		XSSFWorkbook xssfWorkbook = (XSSFWorkbook) aWorkbook;
		POIXMLProperties xmlProps = xssfWorkbook.getProperties();
		POIXMLProperties.CoreProperties coreProps = xmlProps.getCoreProperties();

		return coreProps.getCreator().equals(REPORT_CREATOR);
	}
}
