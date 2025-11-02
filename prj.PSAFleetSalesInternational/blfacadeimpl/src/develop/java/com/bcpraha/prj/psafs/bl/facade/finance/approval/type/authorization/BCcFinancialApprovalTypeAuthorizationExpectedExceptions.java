package com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeAuthorizationExpectedExceptions}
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
 * @date 30.06.2022 14:41
 */
public class BCcFinancialApprovalTypeAuthorizationExpectedExceptions extends BCcExpectedExceptions
		implements BCiFinancialApprovalTypeAuthorizationExpectedExceptions {

	private final Class<?> expectedStartFinancialApprovalAuthorizationTransactionException;
	private final Class<?> expectedRollbackFinancialApprovalAuthorizationTransactionException;
	private final Class<?> expectedViewDetailForNewException;
	private final Class<?> expectedFinancialApprovalAuthorizationUserBrowseViewException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcFinancialApprovalTypeAuthorizationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedStartFinancialApprovalAuthorizationTransactionException = aExceptionClass;
		expectedRollbackFinancialApprovalAuthorizationTransactionException = aExceptionClass;
		expectedViewDetailForNewException = aExceptionClass;
		expectedFinancialApprovalAuthorizationUserBrowseViewException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedStartFinancialApprovalAuthorizationTransactionException e
	 * @param aExpectedRollbackFinancialApprovalAuthorizationTransactionException e
	 * @param aExpectedViewDetailForNewException e
	 * @param aExpectedFinancialApprovalAuthorizationUserBrowseViewException e
	 */
	public BCcFinancialApprovalTypeAuthorizationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedStartFinancialApprovalAuthorizationTransactionException,
			Class<?> aExpectedRollbackFinancialApprovalAuthorizationTransactionException,
			Class<?> aExpectedViewDetailForNewException, Class<?> aExpectedFinancialApprovalAuthorizationUserBrowseViewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedStartFinancialApprovalAuthorizationTransactionException = aExpectedStartFinancialApprovalAuthorizationTransactionException;
		expectedRollbackFinancialApprovalAuthorizationTransactionException = aExpectedRollbackFinancialApprovalAuthorizationTransactionException;
		expectedViewDetailForNewException = aExpectedViewDetailForNewException;
		expectedFinancialApprovalAuthorizationUserBrowseViewException = aExpectedFinancialApprovalAuthorizationUserBrowseViewException;
	}

	@Override
	public Class<?> getExpectedStartFinancialApprovalAuthorizationTransactionException() {
		return expectedStartFinancialApprovalAuthorizationTransactionException;
	}

	@Override
	public Class<?> getExpectedRollbackFinancialApprovalAuthorizationTransactionException() {
		return expectedRollbackFinancialApprovalAuthorizationTransactionException;
	}

	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return expectedViewDetailForNewException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationUserBrowseViewException() {
		return expectedFinancialApprovalAuthorizationUserBrowseViewException;
	}
}
