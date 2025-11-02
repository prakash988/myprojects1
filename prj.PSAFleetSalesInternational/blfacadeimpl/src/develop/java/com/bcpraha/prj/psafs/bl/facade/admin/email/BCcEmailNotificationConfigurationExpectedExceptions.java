package com.bcpraha.prj.psafs.bl.facade.admin.email;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcEmailNotificationConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: Email notification configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/12/2023 12:51 PM
 */
public class BCcEmailNotificationConfigurationExpectedExceptions extends BCcExpectedExceptions implements
		BCiEmailNotificationConfigurationExpectedExceptions {

	/**
	 * Constructs {@link BCcEmailNotificationConfigurationExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcEmailNotificationConfigurationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcEmailNotificationConfigurationExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass creation expected exception
	 * @param aModificationExceptionClass modification expected exception
	 * @param aDeletionExceptionClass deletion expected exception
	 */
	public BCcEmailNotificationConfigurationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
	}
}
