package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateReportDataOTO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 9.12.2015 8:00:39
 * @version $Rev$
 */
public interface BCiCustomerContractEmployeeCertificateReportDataOTO extends BCiOutputDataObject {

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
	 * @return customer phone
	 */
	String getCustomerPhone();

	/**
	 * @return customer fax
	 */
	String getCustomerFax();

	/**
	 * @return the street and number
	 */
	String getCustomerStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	String getCustomerZipAndCity();

	/* Employee certificate */

	/**
	 * @return the number of the certificate
	 */
	String getEmployeeCerticateNumber();

	/**
	 * @return the date of certificate generation
	 */
	Date getGeneratedAt();

	/**
	 * @return the name of the user who generated the certificate
	 */
	String getGeneratedByUserName();

	/**
	 * @return the certificate validity
	 */
	Date getValidUntil();

	/**
	 * @return the name of employee
	 */
	String getEmployeeName();

	/**
	 * @return the street and number
	 */
	String getEmployeeStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	String getEmployeeZipAndCity();

	/* Misc */

	/**
	 * @return current date
	 */
	Date getCurrentDate();

}
