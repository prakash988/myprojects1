package com.bcpraha.prj.psafs.bl.facade.admin.finance.request;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalRequestTypeExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.08.2022 11:57
 */
public interface BCiFinancialApprovalRequestTypeExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for view detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();
}
