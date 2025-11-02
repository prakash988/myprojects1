package com.bcpraha.prj.psafs.bl.facade.to.system.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiKamSalesAreaReportItemOTO}
 * </p>
 * <p>
 * Description: Kam sales area report item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 1. 2. 2016 15:31:10
 * @version $Rev$
 */
public interface BCiKamSalesAreaReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return sales area name
	 */
	String getSalesAreaName();

	/**
	 * @return zip assigment rule
	 */
	String getZipAssignmentRule();

}
