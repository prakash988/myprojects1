package com.bcpraha.prj.psafs.bl.facade.admin.customerorigin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerOriginTestParameter}
 * </p>
 * <p>
 * Description: Customer Origin Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:27
 */
public interface BCiCustomerOriginTestParameter extends BCiCommonTestParameter,
		BCiExpectedExceptionsProvider<BCiCustomerOriginExpectedExceptions> {

	/**
	 * @return Customer origin id
	 */
	BCcDataId getCustomerOriginId();

	/**
	 * @return Customer origin name
	 */
	String getNewCustomerOriginName();

	/**
	 * @return Customer origin code
	 */
	String getNewCustomerOriginCode();

	/**
	 * @return Customer origin external code
	 */
	String getNewCustomerOriginExternalCode();

	/**
	 * @return Customer origin "is active" flag
	 */
	boolean getNewActive();

	/**
	 * @return Customer care type
	 */
	BCnCustomerCareType getNewCustomerCareType();

	/**
	 * @return market id
	 */
	BCcDataId getNewMarketId();

	/**
	 * @return Customer origin name
	 */
	String getCustomerOriginName();

	/**
	 * @return Customer origin code
	 */
	String getCustomerOriginCode();

	/**
	 * @return Customer origin external code
	 */
	String getCustomerOriginExternalCode();

	/**
	 * @return Customer origin "is active" flag
	 */
	boolean getActive();

	/**
	 * @return Customer care type
	 */
	BCnCustomerCareType getCustomerCareType();

	/**
	 * @return expected number of found Customer origins
	 */
	int getExpectedCustomerOriginCount();
}
