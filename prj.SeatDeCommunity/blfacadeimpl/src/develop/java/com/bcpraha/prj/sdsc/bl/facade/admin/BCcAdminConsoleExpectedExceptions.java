package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCcAdminConsoleExpectedExceptions}
 * </p>
 * <p>
 * Description: admin console expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 4:10 PM
 */
public class BCcAdminConsoleExpectedExceptions implements BCiAdminConsoleExpectedExceptions {

	private final Class<?> expectedAdminConsoleViewException;

	/**
	 * @param aExpectedAdminConsoleViewException exception
	 */
	public BCcAdminConsoleExpectedExceptions(Class<?> aExpectedAdminConsoleViewException) {
		expectedAdminConsoleViewException = aExpectedAdminConsoleViewException;
	}

	@Override
	public Class<?> getExpectedAdminConsoleViewException() {
		return expectedAdminConsoleViewException;
	}
}
