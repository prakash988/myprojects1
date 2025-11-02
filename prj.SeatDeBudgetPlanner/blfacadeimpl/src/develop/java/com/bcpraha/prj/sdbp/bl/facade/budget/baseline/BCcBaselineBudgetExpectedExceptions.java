package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2021 10:15
 */
public class BCcBaselineBudgetExpectedExceptions extends BCcExpectedExceptions implements BCiBaselineBudgetExpectedExceptions {

	private final Class<?> expectedViewDetailForNewException;
	private final Class<?> expectedCopyingException;
	private final Class<?> expectedBaselineBudgetPlanTemplateGenerationException;
	private final Class<?> expectedViewBaselineBudgetOverviewException;

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedViewDetailForNewException e
	 * @param aExpectedCopyingException e
	 * @param aExpectedBaselineBudgetPlanTemplateGenerationException e
	 * @param aExpectedViewBaselineBudgetOverviewException e
	 */
	public BCcBaselineBudgetExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedViewDetailForNewException,
			Class<?> aExpectedCopyingException,
			Class<?> aExpectedBaselineBudgetPlanTemplateGenerationException,
			Class<?> aExpectedViewBaselineBudgetOverviewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedViewDetailForNewException = aExpectedViewDetailForNewException;
		expectedCopyingException = aExpectedCopyingException;
		expectedBaselineBudgetPlanTemplateGenerationException = aExpectedBaselineBudgetPlanTemplateGenerationException;
		expectedViewBaselineBudgetOverviewException = aExpectedViewBaselineBudgetOverviewException;
	}

	/**
	 * @param aExceptionClass the exception class
	 */
	public BCcBaselineBudgetExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedViewDetailForNewException = aExceptionClass;
		expectedCopyingException = aExceptionClass;
		expectedBaselineBudgetPlanTemplateGenerationException = aExceptionClass;
		expectedViewBaselineBudgetOverviewException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return expectedViewDetailForNewException;
	}

	@Override
	public Class<?> getExpectedCopyingException() {
		return expectedCopyingException;
	}

	@Override
	public Class<?> getExpectedBaselineBudgetPlanTemplateGenerationException() {
		return expectedBaselineBudgetPlanTemplateGenerationException;
	}

	@Override
	public Class<?> getExpectedViewBaselineBudgetOverviewException() {
		return expectedViewBaselineBudgetOverviewException;
	}
}
