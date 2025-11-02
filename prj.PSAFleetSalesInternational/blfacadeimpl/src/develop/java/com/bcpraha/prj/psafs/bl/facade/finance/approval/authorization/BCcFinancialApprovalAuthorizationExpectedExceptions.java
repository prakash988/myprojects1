package com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationExpectedExceptions}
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
public class BCcFinancialApprovalAuthorizationExpectedExceptions extends BCcExpectedExceptions
		implements BCiFinancialApprovalAuthorizationExpectedExceptions {

	private final Class<?> expectedFinancialApprovalAuthorizationsUpdatingException;
	private final Class<?> expectedFinancialApprovalPendingAuthorizationsNotificationException;

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationExpectedExceptions}
	 *
	 * @param aExceptionClass the expected exception
	 */
	public BCcFinancialApprovalAuthorizationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedFinancialApprovalAuthorizationsUpdatingException = aExceptionClass;
		expectedFinancialApprovalPendingAuthorizationsNotificationException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcFinancialApprovalAuthorizationExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass the expected exception
	 * @param aBrowseExportExceptionClass the expected exception
	 * @param aViewDetailExceptionClass the expected exception
	 * @param aCreationExceptionClass the expected exception
	 * @param aModificationExceptionClass the expected exception
	 * @param aDeletionExceptionClass the expected exception
	 * @param aExpectedFinancialApprovalAuthorizationsUpdatingException the expected exception
	 * @param aExpectedFinancialApprovalPendingAuthorizationsNotificationException the expected exception
	 */
	public BCcFinancialApprovalAuthorizationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedFinancialApprovalAuthorizationsUpdatingException,
			Class<?> aExpectedFinancialApprovalPendingAuthorizationsNotificationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedFinancialApprovalAuthorizationsUpdatingException = aExpectedFinancialApprovalAuthorizationsUpdatingException;
		expectedFinancialApprovalPendingAuthorizationsNotificationException = aExpectedFinancialApprovalPendingAuthorizationsNotificationException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationsUpdatingException() {
		return expectedFinancialApprovalAuthorizationsUpdatingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalPendingAuthorizationsNotificationException() {
		return expectedFinancialApprovalPendingAuthorizationsNotificationException;
	}
}
