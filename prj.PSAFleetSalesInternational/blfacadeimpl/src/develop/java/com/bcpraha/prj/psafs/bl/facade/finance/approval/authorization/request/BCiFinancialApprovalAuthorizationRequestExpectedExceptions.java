package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial approval authorization request expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 13:57
 */
public interface BCiFinancialApprovalAuthorizationRequestExpectedExceptions {

	/**
	 * @return expected exceptions
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationRequestSummaryListViewingException();

	/**
	 * @return expected exceptions
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationRequestListViewingException();

	/**
	 * @return expected exceptions
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationRequestViewingException();

}
