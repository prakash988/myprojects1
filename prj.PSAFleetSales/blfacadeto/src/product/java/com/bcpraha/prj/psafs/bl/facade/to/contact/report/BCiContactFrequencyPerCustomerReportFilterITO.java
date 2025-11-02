package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactType;

/**
 * <p>
 * Title: {@link BCiContactFrequencyPerCustomerReportFilterITO}
 * </p>
 * <p>
 * Description: Contact frequency per customer report setup data ITO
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
public interface BCiContactFrequencyPerCustomerReportFilterITO extends BCiInputDataObject {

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
	 * @return vehicle count comparison operator
	 */
	BCnComparisonOperator getVehicleCountComparisonOperator();

	/**
	 * @return vehicle count
	 */
	Integer getVehicleCount();

	/**
	 * @return car bonus application comparison operator
	 */
	BCnComparisonOperator getCarBonusApplicationCountComparisonOperator();

	/**
	 * @return car bonus application count
	 */
	Integer getCarBonusApplicationCount();

	/**
	 * @return the year
	 */
	Integer getYear();
}
