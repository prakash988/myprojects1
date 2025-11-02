package com.bcpraha.prj.psafs.bl.common.report;

import org.apache.poi.ss.usermodel.Workbook;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonPoiReportFiller}
 * </p>
 * <p>
 * Description: Common POI report filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2018 8:13
 */
public interface BCiCommonPoiReportFiller<T extends BCiOutputDataObject> {

	/**
	 * Fills workbook
	 *
	 * @param aData data
	 * @return filled workbook
	 */
	Workbook fill(T aData);
}
