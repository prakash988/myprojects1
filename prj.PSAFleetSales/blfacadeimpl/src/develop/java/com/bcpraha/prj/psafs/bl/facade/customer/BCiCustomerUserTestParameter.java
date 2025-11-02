package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerUserTestParameter}
 * </p>
 * <p>
 * Description: Customer user test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 5. 12. 2015 12:47:10
 */
public interface BCiCustomerUserTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCustomerUserExpectedExceptions> {

	/**
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets the customer user filtering condition
	 *
	 * @return the customer user filtering condition
	 */
	BCcFilterBinaryCondition<?> getCustomerUserFilterCondition();

	/**
	 * Gets expected number of customer users
	 *
	 * @return expected number of customer users
	 */
	Integer getExpectedCustomerUserCount();

	/**
	 * @return the identifier of the customer user
	 */
	BCcDataId getCustomerUserId();

	/**
	 * @return password max age
	 */
	int getPasswordMaxAge();
}
