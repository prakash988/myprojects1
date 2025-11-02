package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetExpectedExceptions}
 * </p>
 * <p>
 * Description: Baseline budget expected e
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2021 10:09
 */
public interface BCiBaselineBudgetExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected view detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();

	/**
	 * @return expected copy exception
	 */
	Class<?> getExpectedCopyingException();

	/**
	 * @return expected baseline budget plan template generation exception
	 */
	Class<?> getExpectedBaselineBudgetPlanTemplateGenerationException();

	/**
	 * @return expected baseline budget overview viewing exception
	 */
	Class<?> getExpectedViewBaselineBudgetOverviewException();

}
