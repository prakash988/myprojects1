package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCiAdminConsoleTestParameter}
 * </p>
 * <p>
 * Description: admin console test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 4:07 PM
 */
public interface BCiAdminConsoleTestParameter {

	/**
	 * @return expected exceptions
	 */
	BCiAdminConsoleExpectedExceptions getExpectedExceptions();
}
