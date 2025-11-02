package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiExternalSystemLogTestParameter}
 * </p>
 * <p>
 * Description: External system log test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 4. 4. 2014 9:03:46
 */
public interface BCiExternalSystemLogTestParameter {

	/**
	 * Get expected log count
	 *
	 * @return expected log count
	 */
	Integer getExpectedExternalSystemLogCount();

	/**
	 * Get expected exception
	 *
	 * @return expected exception
	 */
	BCiExpectedExceptions getExpectedExceptions();

}
