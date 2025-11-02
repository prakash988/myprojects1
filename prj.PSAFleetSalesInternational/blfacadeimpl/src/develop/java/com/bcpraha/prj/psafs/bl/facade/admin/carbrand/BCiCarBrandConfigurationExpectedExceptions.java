package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarBrandConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: Car brand configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:32
 */
public interface BCiCarBrandConfigurationExpectedExceptions extends BCiExpectedExceptions {
	/**
	 * @return expected exception for swap sort order
	 */
	Class<?> getExpectedSwapSortOrderException();

	/**
	 * @return expected exception for copying
	 */
	Class<?> getExpectedCopyingException();
}
