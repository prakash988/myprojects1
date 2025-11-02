package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: budget analysis expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 10:25
 */
public class BCcBudgetAnalysisExpectedExceptions extends BCcExpectedExceptions implements BCiBudgetAnalysisExpectedExceptions {

	private final Class<?> expectedViewBudgetAnalysisOverviewException;
	private final Class<?> expectedBudgetAnalysisPromoteActionsModificationException;
	private final Class<?> expectedBudgetAnalysisDetailForNewException;
	private final Class<?> expectedBudgetAnalysisCalculationException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcBudgetAnalysisExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedViewBudgetAnalysisOverviewException = aExceptionClass;
		expectedBudgetAnalysisPromoteActionsModificationException = aExceptionClass;
		expectedBudgetAnalysisDetailForNewException = aExceptionClass;
		expectedBudgetAnalysisCalculationException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedViewBudgetAnalysisOverviewException e
	 * @param aExpectedBudgetAnalysisPromoteActionsModificationException e
	 * @param aExpectedBudgetAnalysisDetailForNewException e
	 * @param aExpectedBudgetAnalysisCalculationException e
	 */
	public BCcBudgetAnalysisExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedViewBudgetAnalysisOverviewException,
			Class<?> aExpectedBudgetAnalysisPromoteActionsModificationException,
			Class<?> aExpectedBudgetAnalysisDetailForNewException, Class<?> aExpectedBudgetAnalysisCalculationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedViewBudgetAnalysisOverviewException = aExpectedViewBudgetAnalysisOverviewException;
		expectedBudgetAnalysisPromoteActionsModificationException = aExpectedBudgetAnalysisPromoteActionsModificationException;
		expectedBudgetAnalysisDetailForNewException = aExpectedBudgetAnalysisDetailForNewException;
		expectedBudgetAnalysisCalculationException = aExpectedBudgetAnalysisCalculationException;
	}

	@Override
	public Class<?> getExpectedViewBudgetAnalysisOverviewException() {
		return expectedViewBudgetAnalysisOverviewException;
	}

	@Override
	public Class<?> getExpectedBudgetAnalysisPromoteActionsModificationException() {
		return expectedBudgetAnalysisPromoteActionsModificationException;
	}

	@Override
	public Class<?> getExpectedBudgetAnalysisDetailForNewException() {
		return expectedBudgetAnalysisDetailForNewException;
	}

	@Override
	public Class<?> getExpectedBudgetAnalysisCalculationException() {
		return expectedBudgetAnalysisCalculationException;
	}
}
