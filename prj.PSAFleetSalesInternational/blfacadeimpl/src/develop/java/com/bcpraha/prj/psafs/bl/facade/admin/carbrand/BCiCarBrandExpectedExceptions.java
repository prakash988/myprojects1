package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarBrandExpectedExceptions}
 * </p>
 * <p>
 * Description: Car brand expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:37
 */
public interface BCiCarBrandExpectedExceptions extends BCiExpectedExceptions {
	/**
	 * Expected exception for car brand view detail for new.
	 *
	 * @return expected car brand view detail for new exception
	 */
	Class<?> getExpectedDetailForNewException();
}
