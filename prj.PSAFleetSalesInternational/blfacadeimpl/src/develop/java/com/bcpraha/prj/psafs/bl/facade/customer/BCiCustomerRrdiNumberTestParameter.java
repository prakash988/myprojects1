package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCustomerRrdiNumberTestParameter}
 * </p>
 * <p>
 * Description: customer rrdi number test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/26/2020 4:24 PM
 */
public interface BCiCustomerRrdiNumberTestParameter extends BCiExpectedExceptionsProvider<BCiCustomerRrdiNumberExpectedExceptions> {

	/**
	 * @return Identifier of the customer rrdi number eo
	 */
	BCcDataId getCustomerRrdiNumberId();

	/**
	 * @return Identifier of the customer eo
	 */
	BCcDataId getCustomerId();

	/**
	 * @return identifier of the mandant eo
	 */
	BCcDataId getMandantId();

	/**
	 * @return rrdi number
	 */
	String getRrdiNumber();

	/**
	 * @return search pattern for the rrdi
	 */
	String getSearchPattern();

	/**
	 * @return expected number of rrdi number records as "search result"
	 */
	Integer getExpectedSearchResultCount();

	/**
	 * Gets expected number of found customer rrdi number relation's
	 *
	 * @return expected number of found customer rrdi number relation's
	 */
	Integer getExpectedCustomerRrdiNumberRelationCount();

}
