package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarSegmentExpectedExceptions}
 * </p>
 * <p>
 * Description: Car segment expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:37
 */
public interface BCiCarSegmentExpectedExceptions extends BCiExpectedExceptions {
	/**
	 * Expected exception for car segment view detail for new.
	 *
	 * @return expected car segment view detail for new exception
	 */
	Class<?> getExpectedDetailForNewException();
}
