package com.bcpraha.prj.psafs.bl.common.report;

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

	private final S workbook;

	protected BCcCommonAbstractPoiReportFiller(S aWorkbook) {
		workbook = aWorkbook;

	}

	protected S getWorkbook() {
		return workbook;
	}

}
