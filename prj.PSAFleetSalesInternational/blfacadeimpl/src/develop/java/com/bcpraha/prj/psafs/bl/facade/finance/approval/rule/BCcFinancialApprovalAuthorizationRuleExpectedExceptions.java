package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleExpectedExceptions}
 * </p>
 * <p>
 * Description: financial approval authorization rule expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 30.06.2022 6:54
 */
public class BCcFinancialApprovalAuthorizationRuleExpectedExceptions extends BCcExpectedExceptions
		implements BCiFinancialApprovalAuthorizationRuleExpectedExceptions {

	private final Class<?> expectedFinancialApprovalAuthorizationRuleDetailForNewViewingException;
	private final Class<?> expectedFinancialApprovalAuthorizationRuleAttributesValidationException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcFinancialApprovalAuthorizationRuleExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedFinancialApprovalAuthorizationRuleDetailForNewViewingException = aExceptionClass;
		expectedFinancialApprovalAuthorizationRuleAttributesValidationException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedFinancialApprovalRuleDetailForNewViewingException e
	 * @param aExpectedFinancialApprovalRuleAttributesValidationException e
	 */
	public BCcFinancialApprovalAuthorizationRuleExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedFinancialApprovalRuleDetailForNewViewingException,
			Class<?> aExpectedFinancialApprovalRuleAttributesValidationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedFinancialApprovalAuthorizationRuleDetailForNewViewingException = aExpectedFinancialApprovalRuleDetailForNewViewingException;
		expectedFinancialApprovalAuthorizationRuleAttributesValidationException = aExpectedFinancialApprovalRuleAttributesValidationException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationRuleDetailForNewViewingException() {
		return expectedFinancialApprovalAuthorizationRuleDetailForNewViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationRuleAttributesValidationException() {
		return expectedFinancialApprovalAuthorizationRuleAttributesValidationException;
	}
}
