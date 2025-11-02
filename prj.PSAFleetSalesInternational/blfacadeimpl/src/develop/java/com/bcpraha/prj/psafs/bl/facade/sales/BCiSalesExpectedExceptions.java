package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSalesExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2021 12:50
 */
public interface BCiSalesExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedSalesUpdatingException();

}
