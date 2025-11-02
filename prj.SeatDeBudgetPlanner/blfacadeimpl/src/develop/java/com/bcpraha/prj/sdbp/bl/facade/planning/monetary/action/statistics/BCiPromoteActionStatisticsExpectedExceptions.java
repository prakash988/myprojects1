package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsExpectedExceptions}
 * </p>
 * <p>
 * Description: Promote action statistics expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 10:00 AM
 */
public interface BCiPromoteActionStatisticsExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected the promote action statistics overview viewing
	 */
	Class<?> getExpectedPromoteActionStatisticsOverviewViewingException();

	/**
	 * @return expected the promote action statistics report generation
	 */
	Class<?> getExpectedPromoteActionStatisticsReportGenerationException();

}
