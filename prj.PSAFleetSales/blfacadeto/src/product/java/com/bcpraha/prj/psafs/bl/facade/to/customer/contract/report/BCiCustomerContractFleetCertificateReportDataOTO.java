package com.bcpraha.prj.psafs.bl.facade.to.customer.contract.report;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractFleetCertificateReportDataOTO}
 * </p>
 * <p>
 * Description: Customer contract fleet certificate report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23. 2. 2017 11:41:20
 * @version $Rev$
 */
public interface BCiCustomerContractFleetCertificateReportDataOTO extends BCiOutputDataObject {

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
	 * @return the street and number
	 */
	String getCustomerStreetAndNumber();

	/**
	 * @return the zip and city
	 */
	String getCustomerZipAndCity();

	/* Dealer data */

	/**
	 * @return the dealerName
	 */
	String getDealerName();

	/**
	 *
	 * @return the name of the main customer person
	 */
	String getMainCustomerPersonName();

	/* Misc */

	/**
	 * @return current date
	 */
	Date getCurrentDate();

}
