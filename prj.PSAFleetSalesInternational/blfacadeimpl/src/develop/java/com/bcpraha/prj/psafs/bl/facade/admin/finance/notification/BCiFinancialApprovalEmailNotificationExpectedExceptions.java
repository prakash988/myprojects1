package com.bcpraha.prj.psafs.bl.facade.admin.finance.notification;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalEmailNotificationExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 12:39
 */
public interface BCiFinancialApprovalEmailNotificationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for view detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();
}
