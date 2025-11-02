package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractAppendixBReportDataOTO}
 * </p>
 * <p>
 * Description: Customer contract report data (Appendix B)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 20. 10. 2015 14:44:39
 * @version $Rev$
 */
public interface BCiCustomerContractAppendixBReportDataOTO extends BCiOutputDataObject {

	/* Customer data */
	/**
	 * @return the number of the business customer
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the name of customer
	 */
	String getCustomerName();

	/**
	 * @return the customer's city
	 */
	String getCustomerCity();
	
	/* Customer contract data */

	/**
	 * @return the start date of the contract
	 */
	Date getValidSince();

	/**
	 * @return the start date of the contract
	 */
	Date getValidUntil();

	/* Advertising subsidy steps */

	/**
	 * @return the type of the advertising subsidy
	 */
	String getAdvertisingSubsidyTypeCode();

	/**
	 * @return the minimal number of applications for all steps formatted like AA/BB/CC ..
	 */
	String getAdvertisingSubsidySteps();

	/**
	 * @return the list of advertising subsidy steps
	 */
	List<BCiCustomerContractAdvertisingSubsidyReportDataOTO> getAdvertisingSubsidyList();

	/* Misc */

	/**
	 * @return current date
	 */
	Date getCurrentDate();

}
