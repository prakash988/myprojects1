package com.bcpraha.prj.psafs.bl.facade.admin.finance.request;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTypeExpectedExceptions}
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
public class BCcFinancialApprovalRequestTypeExpectedExceptions extends BCcExpectedExceptions implements
		BCiFinancialApprovalRequestTypeExpectedExceptions {

	private final Class<?> viewDetailForNewException;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestTypeExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcFinancialApprovalRequestTypeExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		viewDetailForNewException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcFinancialApprovalRequestTypeExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aViewDetailForNewException view detail for new expected exception
	 */
	public BCcFinancialApprovalRequestTypeExpectedExceptions(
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
