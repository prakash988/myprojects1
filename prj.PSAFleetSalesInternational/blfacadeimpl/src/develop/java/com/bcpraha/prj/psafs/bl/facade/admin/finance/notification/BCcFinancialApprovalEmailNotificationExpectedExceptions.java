package com.bcpraha.prj.psafs.bl.facade.admin.finance.notification;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationExpectedExceptions}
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
 * @date 10.08.2022 12:33
 */
public class BCcFinancialApprovalEmailNotificationExpectedExceptions extends BCcExpectedExceptions implements
		BCiFinancialApprovalEmailNotificationExpectedExceptions {

	private final Class<?> viewDetailForNewException;

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcFinancialApprovalEmailNotificationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		viewDetailForNewException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcFinancialApprovalEmailNotificationExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aViewDetailForNewException view detail for new expected exception
	 */
	public BCcFinancialApprovalEmailNotificationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aViewDetailForNewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		viewDetailForNewException = aViewDetailForNewException;
	}

	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return viewDetailForNewException;
	}
}
