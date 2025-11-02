package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;

/**
 * <p>
 * Title: {@link BCiCustomerContactReportFilterITO}
 * </p>
 * <p>
 * Description: Customer contact report setup data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date May 20, 2014 12:22:47 PM
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContactReportFilterITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the contact responsible user
	 */
	BCcDataId getResponsibleUserId();

	/**
	 * @return array of contact types
	 */
	List<BCnContactType> getContactTypes();

	/**
	 * @return the identifier of selected customer classification; <code>null</code> stands for ALL
	 */
	BCcDataId getCustomerClassificationId();

	/**
	 * @return the isDirectCustomerCare
	 */
	Boolean getIsDirectCustomerCare();

	/**
	 * @return start date
	 */
	Date getDateFrom();

	/**
	 * @return end date
	 */
	Date getDateTo();
}
