package com.bcpraha.prj.sdsc.bl.facade.competition.trophy;

/**
 * <p>
 * Title: {@link BCiTrophyExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions for the test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:51 AM
 */
public interface BCiTrophyExpectedExceptions {

	/**
	 * @return e
	 */
	Class<?> getExpectedSalesmanTrophiesViewConfigurationModificationException();

	/**
	 * @return e
	 */
	Class<?> getExpectedTrophyOverviewException();

	/**
	 * @return e
	 */
	Class<?> getExpectedTrophyBrowseViewException();

}
