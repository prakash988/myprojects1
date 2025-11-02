package com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Type Authorization Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30.06.2022 13:42
 */
public interface BCiFinancialApprovalTypeAuthorizationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedStartFinancialApprovalAuthorizationTransactionException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedRollbackFinancialApprovalAuthorizationTransactionException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedViewDetailForNewException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationUserBrowseViewException();
}
