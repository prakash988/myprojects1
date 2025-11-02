package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.06.2022 9:19
 */
public interface BCiFinancialApprovalAuthorizationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected financial approval base data viewing exception
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationsUpdatingException();

	/**
	 * @return expected financial approval pending authorization notification exception
	 */
	Class<?> getExpectedFinancialApprovalPendingAuthorizationsNotificationException();
}
