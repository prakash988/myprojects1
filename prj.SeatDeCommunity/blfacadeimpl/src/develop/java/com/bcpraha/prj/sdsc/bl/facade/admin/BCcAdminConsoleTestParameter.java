package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCcAdminConsoleTestParameter}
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
 * @date 12/5/2019 4:13 PM
 */
public class BCcAdminConsoleTestParameter implements BCiAdminConsoleTestParameter {

	private final BCiAdminConsoleExpectedExceptions adminConsoleExpectedExceptions;

	/**
	 * @param aAdminConsoleExpectedExceptions expected exceptions
	 */
	public BCcAdminConsoleTestParameter(BCiAdminConsoleExpectedExceptions aAdminConsoleExpectedExceptions) {
		adminConsoleExpectedExceptions = aAdminConsoleExpectedExceptions;
	}

	@Override
	public BCiAdminConsoleExpectedExceptions getExpectedExceptions() {
		return adminConsoleExpectedExceptions;
	}
}
