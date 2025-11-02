package com.bcpraha.prj.psafs.bl.facade.admin.customerorigin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerOriginExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer Origin Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:26
 */
public interface BCiCustomerOriginExpectedExceptions extends BCiExpectedExceptions {
	/**
	 * @return Expected exception for customer origin view detail for new.
	 */
	Class<?> getExpectedDetailForNewException();
}
