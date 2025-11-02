package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetTestParameter}
 * </p>
 * <p>
 * Description: The baseline budget facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2021 20:38
 */
public interface BCiBaselineBudgetTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiBaselineBudgetExpectedExceptions> {

	/**
	 * @return baseline budget id
	 */
	BCcDataId getBaselineBudgetId();

	/**
	 * @return source baseline budget id
	 */
	BCcDataId getSourceBaselineBudgetId();

	/**
	 * @return expected baseline budget count
	 */
	Integer getExpectedBaselineBudgetCount();

	/**
	 * @return baseline budget plan document path
	 */
	String getBaselineBudgetPlanDocumentPath();

}
