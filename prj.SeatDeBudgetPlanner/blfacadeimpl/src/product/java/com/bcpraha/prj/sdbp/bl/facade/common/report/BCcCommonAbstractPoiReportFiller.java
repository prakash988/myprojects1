package com.bcpraha.prj.sdbp.bl.facade.common.report;

import org.apache.poi.ss.usermodel.Workbook;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCcCommonAbstractPoiReportFiller}
 * </p>
 * <p>
 * Description: Common Abstract POI Report Filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 31.05.2022 17:14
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
