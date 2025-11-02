package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerPersonReportItemOTO}
 * </p>
 * <p>
 * Description: customer person report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2022 13:27
 */
public interface BCiCustomerPersonReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return a salutation
	 */
	String getSalutation();

	/**
	 * @return a first name
	 */
	String getFirstName();

	/**
	 * @return a last name
	 */
	String getLastName();

	/**
	 * @return a email
	 */
	String getEmail();

	/**
	 * @return a phone
	 */
	String getPhone();

	/**
	 * @return a fax
	 */
	String getFax();

	/**
	 * @return a job name
	 */
	String getJobName();
}
