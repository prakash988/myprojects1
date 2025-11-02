package com.bcpraha.prj.hdsm.bl.common.report;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCcCommonAbstractPoiReportFiller}
 * </p>
 * <p>
 * Description: Common abstract poi report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2018 8:15
 */
public abstract class BCcCommonAbstractPoiReportFiller<T extends BCiOutputDataObject, S extends Workbook>
		implements BCiCommonPoiReportFiller<T> {

	/**
	 * Jahr placeholder for REPORT archiv
	 */
	protected static final String REPORT_PLACEHOLDER_JAHR = "#JAHR#";

	/**
	 * Aktuell test datum place holder
	 */
	protected static final String REPORT_PLACEHOLDER_AKTUELL_TEST_DATUM = "#AKTUELL_TEST_DATUM#";

	private final S workbook;

	protected BCcCommonAbstractPoiReportFiller(S aWorkbook) {
		workbook = aWorkbook;

	}

	protected S getWorkbook() {
		return workbook;
	}

	protected CellStyle getCollStyle (Row aRow, int aColumnIndex) {
		return aRow.getCell(aColumnIndex) != null ? aRow.getCell(aColumnIndex).getCellStyle() : null;
	}
}
