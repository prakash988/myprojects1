package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Type Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 14:50
 */
public class BCcFinancialApprovalTypeExpectedExceptions extends BCcExpectedExceptions
		implements BCiFinancialApprovalTypeExpectedExceptions {

	private final Class<?> expectedFinancialApprovalTypeDetailForNewViewingException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcFinancialApprovalTypeExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedFinancialApprovalTypeDetailForNewViewingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aExpectedFinancialApprovalTypeDetailForNewViewingException ...
	 */
	public BCcFinancialApprovalTypeExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedFinancialApprovalTypeDetailForNewViewingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedFinancialApprovalTypeDetailForNewViewingException = aExpectedFinancialApprovalTypeDetailForNewViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalTypeDetailForNewViewingException() {
		return expectedFinancialApprovalTypeDetailForNewViewingException;
	}
}
