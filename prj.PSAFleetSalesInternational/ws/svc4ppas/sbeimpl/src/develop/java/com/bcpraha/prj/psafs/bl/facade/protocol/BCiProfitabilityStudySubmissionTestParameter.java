package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudySubmissionTestParameter}
 * </p>
 * <p>
 * Description: Profitability Study Submission Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.02.2022 18:07
 */
public interface BCiProfitabilityStudySubmissionTestParameter {

	/**
	 * @return the user ident
	 */
	String getUserIdent();

	/**
	 * @return market code
	 */
	String getMarketCode();

	/**
	 * @return the brand
	 */
	BCnStellantisBrand getBrand();

	/**
	 * @return study code
	 */
	String getStudyCode();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * Gets car model test parameter collection.
	 *
	 * @return the car model test parameter collection
	 */
	Collection<BCiProfitabilityStudyCarModelTestParameter> getProfitabilityStudyCarModelTestParameterCollection();

	/**
	 * Gets error code set.
	 *
	 * @return the error code set
	 */
	Set<BCnPpasStudySubmissionErrorType> getErrorCodeSet();

	/**
	 * Gets lcdv 16 code list
	 *
	 * @return lcdv 16 code list
	 */
	List<String> getLcdv16CodeList();

	/**
	 * Gets lcdv 16 error list
	 *
	 * @return lcdv 16 error list
	 */
	List<String> getLcdv16ErrorList();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedException();
}
