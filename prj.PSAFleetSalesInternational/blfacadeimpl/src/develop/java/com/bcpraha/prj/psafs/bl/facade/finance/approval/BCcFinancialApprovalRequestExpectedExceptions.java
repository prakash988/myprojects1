package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestExpectedExceptions}
 * </p>
 * <p>
 * Description: financial approval request expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 24.05.2022 11:52
 */
public class BCcFinancialApprovalRequestExpectedExceptions extends BCcExpectedExceptions implements BCiFinancialApprovalRequestExpectedExceptions{

	private final Class<?> expectedGetAvailableFinancialApprovalRequestTypeListException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcFinancialApprovalRequestExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedGetAvailableFinancialApprovalRequestTypeListException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aExpectedGetAvailableFinancialApprovalRequestTypeListException ...
	 */
	public BCcFinancialApprovalRequestExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedGetAvailableFinancialApprovalRequestTypeListException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedGetAvailableFinancialApprovalRequestTypeListException = aExpectedGetAvailableFinancialApprovalRequestTypeListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFinancialApprovalRequestTypeListException() {
		return expectedGetAvailableFinancialApprovalRequestTypeListException;
	}
}
