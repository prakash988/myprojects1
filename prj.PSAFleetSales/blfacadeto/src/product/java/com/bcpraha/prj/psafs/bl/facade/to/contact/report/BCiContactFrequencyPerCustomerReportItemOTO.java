package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiContactFrequencyPerCustomerReportItemOTO}
 * </p>
 * <p>
 * Description: The contact frequency per customer report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 19. 6. 2014 13:53:15
 * @version $Rev$
 */
@BlTO
public interface BCiContactFrequencyPerCustomerReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return responsible user name
	 */
	String getResponsibleUserName();

	/**
	 * @return business customer number
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return name of the customer
	 */
	String getCustomerName();

	/**
	 * @return the isDirectCustomerCare
	 */
	Boolean getIsDirectCustomerCare();

	/**
	 * @return the customer classification name
	 */
	String getCustomerClassificationName();

	/**
	 * @return the customerType
	 */
	String getCustomerTypeName();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the number of cars in customer's vehicle profile
	 */
	Integer getTotalVehicleCount();

	/**
	 * @return Q1 contact count
	 */
	Integer getQ1Count();

	/**
	 * @return Q1 car bonus application count
	 */
	Integer getQ1CarBonusApplicationCount();

	/**
	 * @return Q2 contact count
	 */
	Integer getQ2Count();

	/**
	 * @return Q2 car bonus application count
	 */
	Integer getQ2CarBonusApplicationCount();

	/**
	 * @return Q3 contact count
	 */
	Integer getQ3Count();

	/**
	 * @return Q3 car bonus application count
	 */
	Integer getQ3CarBonusApplicationCount();

	/**
	 * @return Q4 contact count
	 */
	Integer getQ4Count();

	/**
	 * @return Q4 car bonus application count
	 */
	Integer getQ4CarBonusApplicationCount();

	/**
	 * Gets the total
	 * 
	 * @return the total number of contacts
	 */
	Integer getTotal();

	/**
	 * Gets the total car bonus application count
	 * 
	 * @return the total number of car bonus applications
	 */
	Integer getCarBonusApplicationTotal();

}
