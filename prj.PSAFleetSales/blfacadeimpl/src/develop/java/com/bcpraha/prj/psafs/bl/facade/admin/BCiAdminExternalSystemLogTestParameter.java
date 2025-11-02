package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiAdminExternalSystemLogTestParameter}
 * </p>
 * <p>
 * Description: Admin external system log test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Simon Kohout
 * @date 4. 4. 2014 9:03:46
 * @version $Rev$
 */
public interface BCiAdminExternalSystemLogTestParameter {

	/**
	 * Get expected log count
	 * 
	 * @return expected log count
	 */
	Integer getExpectedExternalSystemLogCount();

	/**
	 * Get expecteed exception
	 * 
	 * @return expected exception
	 */
	BCiExpectedExceptions getExpectedExceptions();

}
