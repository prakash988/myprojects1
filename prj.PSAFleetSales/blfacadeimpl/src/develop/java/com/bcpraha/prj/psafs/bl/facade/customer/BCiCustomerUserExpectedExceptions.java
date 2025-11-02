package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerUserExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer user expected exceptions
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
 * @date 8. 12. 2015 16:07:10
 */
public interface BCiCustomerUserExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected customer user password sending exception
	 */
	Class<?> getExpectedCustomerUserPasswordSendingException();

	/**
	 * @return expected current user deletion expected exception
	 */
	Class<?> getExpectedCurrentUserDeletionException();

	/**
	 * @return expected customer users deactivation exception
	 */
	Class<?> getExpectedCustomerUsersDeactivationException();
}
