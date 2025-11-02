package com.bcpraha.prj.psafs.bl.facade.to.system.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiKamSalesAreaReportDataOTO}
 * </p>
 * <p>
 * Description: Kam sales area report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 1. 2. 2016 14:18:18
 */
public interface BCiKamSalesAreaReportDataOTO extends BCiOutputDataObject {

	/* basic data */

	/**
	 * @return mandant code
	 */
	String getMandantCode();

	/**
	 * @return sales area list
	 */
	List<BCiKamSalesAreaReportItemOTO> getSalesAreaList();

	/* Misc */

	/**
	 * @return current date
	 */
	Date getCurrentDate();

}
