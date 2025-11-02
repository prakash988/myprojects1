package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerRrdiNumberExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer Rrdi Number Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 28.10.2020 9:33
 */
public interface BCiCustomerRrdiNumberExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return  expected view detail for new exception
	 */
	Class<?> getExpectedViewDetailForNewException();

	/**
	 * @return expected rrdi number deactivation exception
	 */
	Class<?> getExpectedRrdiNumberDeactivationException();

	/**
	 * @return expected find rrdi numbers exception
	 */
	Class<?> getExpectedFindRrdiNumbersException();
}
