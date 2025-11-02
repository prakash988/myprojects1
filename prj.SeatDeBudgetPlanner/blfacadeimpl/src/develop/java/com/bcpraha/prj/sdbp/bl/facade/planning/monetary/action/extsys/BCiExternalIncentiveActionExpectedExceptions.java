package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

/**
 * <p>
 * Title: {@link BCiExternalIncentiveActionExpectedExceptions}
 * </p>
 * <p>
 * Description: External incentive action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/9/2020 10:29 AM
 */
public interface BCiExternalIncentiveActionExpectedExceptions {

	/**
	 * @return expected external incentive action browse view exception
	 */
	Class<?> getExpectedExternalIncentiveActionBrowseViewException();

	/**
	 * @return expected external incentive action browse export exception
	 */
	Class<?> getExpectedExternalIncentiveActionBrowseExportException();

}
