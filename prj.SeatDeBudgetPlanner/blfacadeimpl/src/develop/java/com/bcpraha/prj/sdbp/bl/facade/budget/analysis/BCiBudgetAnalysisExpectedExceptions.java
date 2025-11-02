package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisExpectedExceptions}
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
public interface BCiBudgetAnalysisExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected view budget analysis overview exception
	 */
	Class<?> getExpectedViewBudgetAnalysisOverviewException();

	/**
	 * @return expected modify budget analysis promote actions exception
	 */
	Class<?> getExpectedBudgetAnalysisPromoteActionsModificationException();

	/**
	 * @return expected budget analysis detail for new exceptions
	 */
	Class<?> getExpectedBudgetAnalysisDetailForNewException();

	/**
	 * @return expected budget analysis calculation exception
	 */
	Class<?> getExpectedBudgetAnalysisCalculationException();
}
