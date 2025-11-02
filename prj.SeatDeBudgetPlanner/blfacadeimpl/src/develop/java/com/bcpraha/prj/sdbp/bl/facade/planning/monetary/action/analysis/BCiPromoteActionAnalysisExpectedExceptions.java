package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: Promote action analysis expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 31.3.2023
 */
public interface BCiPromoteActionAnalysisExpectedExceptions {

	/**
	 * @return expected get promote action analysis report
	 */
	Class<?> getExpectedGetPromoteActionAnalysisReportException();

	/**
	 * Gets promote action analysis data exception
	 *
	 * @return promote action analysis data exception
	 */
	Class<?> getPromoteActionAnalysisDataException();

}
