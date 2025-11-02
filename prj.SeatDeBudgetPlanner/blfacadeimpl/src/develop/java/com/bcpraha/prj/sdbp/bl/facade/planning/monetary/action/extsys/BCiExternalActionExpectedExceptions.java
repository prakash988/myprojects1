package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

/**
 * <p>
 * Title: {@link BCiExternalActionExpectedExceptions}
 * </p>
 * <p>
 * Description: external action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/19/2020 3:08 PM
 */
public interface BCiExternalActionExpectedExceptions {

	/**
	 * @return expected external action data update exception
	 */
	Class<?> getExpectedExternalActionDataUpdateException();

	/**
	 * @return expected all external active data updating exception
	 */
	Class<?> getExpectedAllExternalActiveDataUpdatingException();
}
