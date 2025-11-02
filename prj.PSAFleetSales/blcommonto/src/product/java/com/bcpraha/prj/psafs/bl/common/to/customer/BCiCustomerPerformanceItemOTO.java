package com.bcpraha.prj.psafs.bl.common.to.customer;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceItemOTO}
 * </p>
 * <p>
 * Description: Customer performance item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22. 11. 2016 9:26:44
 * @version $Rev$
 */
@PlTO(idProperty = "customerId")
@BlTO
public interface BCiCustomerPerformanceItemOTO extends BCiOutputDataObject {

	/**
	 * @return is total
	 */
	boolean getIsTotal();

	/**
	 * @return the customerId
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the businessCustomerNumber
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the dealerName
	 */
	String getCustomerName();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the street number
	 */
	String getStreetNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the responsibleSalesAreaUserName (KAM)
	 */
	String getResponsibleSalesAreaKamUserName();

	/**
	 * @return <code>true</code> if the customer is new or not
	 */
	Boolean getIsNewCustomer();

	/**
	 * @return the customerType
	 */
	BCnCustomerType getCustomerType();

	/**
	 * @return the isDirectCustomerCare
	 */
	Boolean getIsDirectCustomerCare();

	/**
	 * @return the customer classification name
	 */
	String getCustomerClassificationName();

	/**
	 * @return the customerRelationType
	 */
	BCnCustomerRelationType getCustomerRelationType();

	/**
	 * @return the name of the contract type
	 */
	String getContractTypeName();

	/**
	 * @return the contract usage type
	 */
	String getContractUsageType();

	/**
	 * @return the contract state
	 */
	BCnCustomerContractState getContractState();

	/**
	 * @return the end date of the contract
	 */
	Date getContractValidUntil();

	/**
	 * @return the previousYearFirstRegistrationDateBasedApplications
	 */
	Integer getPreviousYearFirstRegistrationDateBasedApplications();

	/**
	 * @return the previousYearSalesContractDateBasedApplications
	 */
	Integer getPreviousYearSalesContractDateBasedApplications();

	/**
	 * @return current quarter sales target
	 */
	Integer getCurrentQuarterSalesTarget();

	/**
	 * @return the currentQuarterFirstRegistrationDateBasedApplications
	 */
	Integer getCurrentQuarterFirstRegistrationDateBasedApplications();

	/**
	 * @return the currentQuarterSalesContractDateBasedApplications
	 */
	Integer getCurrentQuarterSalesContractDateBasedApplications();

	/**
	 * @return the currentQuarterFirstRegistrationDateBasedPercentage
	 */
	BigDecimal getCurrentQuarterFirstRegistrationDateBasedPercentage();

	/**
	 * @return the currentQuarterSalesContractDateBasedPercentage
	 */
	BigDecimal getCurrentQuarterSalesContractDateBasedPercentage();

	/**
	 * @return the currentYearSalesTarget
	 */
	Integer getCurrentYearSalesTarget();

	/**
	 * @return the currentYearFirstRegistrationDateBasedApplications
	 */
	Integer getCurrentYearFirstRegistrationDateBasedApplications();

	/**
	 * @return the currentYearSalesContractDateBasedApplications
	 */
	Integer getCurrentYearSalesContractDateBasedApplications();

	/**
	 * @return the currentYearFirstRegistrationDateBasedPercentage
	 */
	BigDecimal getCurrentYearFirstRegistrationDateBasedPercentage();

	/**
	 * @return the currentYearSalesContractDateBasedPercentage
	 */
	BigDecimal getCurrentYearSalesContractDateBasedPercentage();

	/**
	 * @return the nextYearSalesTarget
	 */
	Integer getNextYearSalesTarget();

}
