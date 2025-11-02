package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonContactReportDataOTO}
 * </p>
 * <p>
 * Description: Common contact report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jun 26, 2014 1:38:25 PM
 * @version $Rev$
 */
public interface BCiCommonContactReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * @return concatenated contact type names, separated with ","
	 */
	String getContactTypeNamesString();

	/**
	 * @return customer classification name
	 */
	String getCustomerClassificationName();

	/**
	 * @return is direct customer care?
	 */
	Boolean getIsDirectCustomerCare();

	/**
	 * @return export date
	 */
	Date getExportDate();
}
