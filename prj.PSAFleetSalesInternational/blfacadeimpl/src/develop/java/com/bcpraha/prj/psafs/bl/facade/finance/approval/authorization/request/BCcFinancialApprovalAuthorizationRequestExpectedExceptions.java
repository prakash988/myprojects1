package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.request;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRequestExpectedExceptions}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2022 14:33
 */
public class BCcFinancialApprovalAuthorizationRequestExpectedExceptions
		implements BCiFinancialApprovalAuthorizationRequestExpectedExceptions {

	private final Class<?> expectedFinancialApprovalAuthorizationRequestSummaryListViewingException;
	private final Class<?> expectedFinancialApprovalAuthorizationRequestListViewingException;
	private final Class<?> expectedFinancialApprovalAuthorizationRequestViewingException;

	/**
	 * @param aExpectedException e
	 */
	public BCcFinancialApprovalAuthorizationRequestExpectedExceptions(
			Class<?> aExpectedException) {
		expectedFinancialApprovalAuthorizationRequestSummaryListViewingException = aExpectedException;
		expectedFinancialApprovalAuthorizationRequestListViewingException = aExpectedException;
		expectedFinancialApprovalAuthorizationRequestViewingException = aExpectedException;
	}

	/**
	 * @param aExpectedFinancialApprovalAuthorizationRequestSummaryListViewingEx e
	 * @param aExpectedFinancialApprovalAuthorizationRequestListViewingException e
	 * @param aExpectedFinancialApprovalAuthorizationRequestViewingException e
	 */
	public BCcFinancialApprovalAuthorizationRequestExpectedExceptions(
			Class<?> aExpectedFinancialApprovalAuthorizationRequestSummaryListViewingEx,
			Class<?> aExpectedFinancialApprovalAuthorizationRequestListViewingException,
			Class<?> aExpectedFinancialApprovalAuthorizationRequestViewingException) {
		expectedFinancialApprovalAuthorizationRequestSummaryListViewingException = aExpectedFinancialApprovalAuthorizationRequestSummaryListViewingEx;
		expectedFinancialApprovalAuthorizationRequestListViewingException = aExpectedFinancialApprovalAuthorizationRequestListViewingException;
		expectedFinancialApprovalAuthorizationRequestViewingException = aExpectedFinancialApprovalAuthorizationRequestViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationRequestSummaryListViewingException() {
		return expectedFinancialApprovalAuthorizationRequestSummaryListViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationRequestListViewingException() {
		return expectedFinancialApprovalAuthorizationRequestListViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationRequestViewingException() {
		return expectedFinancialApprovalAuthorizationRequestViewingException;
	}
}
