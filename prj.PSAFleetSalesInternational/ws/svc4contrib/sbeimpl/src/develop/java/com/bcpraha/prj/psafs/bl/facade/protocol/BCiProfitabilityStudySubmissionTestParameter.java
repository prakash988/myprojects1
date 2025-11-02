package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;
import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudySubmissionErrorCode;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudySubmissionTestParameter}
 * </p>
 * <p>
 * Description: Profitability study submission test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.07.2021 10:57
 */
public interface BCiProfitabilityStudySubmissionTestParameter {

	/**
	 * Gets brand.
	 *
	 * @return the brand
	 */
	BCnPsaBrand getBrand();

	/**
	 * @return customer code
	 */
	String getCustomerCode();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * Gets the property
	 *
	 * @return property value
	 */
	String getCountryIso2Code();

	/**
	 * Gets car model code list.
	 *
	 * @return the car model code list
	 */
	List<String> getCarModelCodeList();

	/**
	 * Gets error code set.
	 *
	 * @return the error code set
	 */
	Set<BCnProfitabilityStudySubmissionErrorCode> getErrorCodeSet();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedException();

}
