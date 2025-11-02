package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarSegmentConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: Car segment configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:36
 */
public interface BCiCarSegmentConfigurationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for swap sort order
	 */
	Class<?> getExpectedSwapSortOrderException();

	/**
	 * @return expected exception for copying
	 */
	Class<?> getExpectedCopyingException();
}
