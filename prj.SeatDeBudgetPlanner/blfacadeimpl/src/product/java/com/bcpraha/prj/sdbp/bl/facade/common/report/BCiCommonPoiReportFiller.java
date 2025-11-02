package com.bcpraha.prj.sdbp.bl.facade.common.report;

import org.apache.poi.ss.usermodel.Workbook;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonPoiReportFiller}
 * </p>
 * <p>
 * Description: Common POI Report Filler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 31.05.2022 17:15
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
