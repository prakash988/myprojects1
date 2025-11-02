package com.bcpraha.prj.psafs.bl.facade.admin.customerbranch;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerBranchExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer branch expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/04/2021 12:58
 */
public interface BCiCustomerBranchExpectedExceptions extends BCiExpectedExceptions {
	/**
	 * @return Expected exception for customer branch view detail for new.
	 */
	Class<?> getExpectedDetailForNewException();
}
