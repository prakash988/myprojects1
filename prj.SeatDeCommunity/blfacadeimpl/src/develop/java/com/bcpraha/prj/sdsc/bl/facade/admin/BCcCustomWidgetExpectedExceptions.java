package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCcCustomWidgetExpectedExceptions}
 * </p>
 * <p>
 * Description:  custom widget expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 3:04 PM
 */
public class BCcCustomWidgetExpectedExceptions implements BCiCustomWidgetExpectedExceptions {

	private final Class<?> expectedCustomWidgetConfigurationViewException;
	private final Class<?> expectedCustomWidgetConfigurationModificationException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcCustomWidgetExpectedExceptions(
			Class<?> aExceptionClass) {
		expectedCustomWidgetConfigurationViewException = aExceptionClass;
		expectedCustomWidgetConfigurationModificationException = aExceptionClass;
	}

	/**
	 * @param aExpectedCustomWidgetConfigurationViewException exception
	 * @param aExpectedCustomWidgetConfigurationModificationException exception
	 */
	public BCcCustomWidgetExpectedExceptions(
			Class<?> aExpectedCustomWidgetConfigurationViewException,
			Class<?> aExpectedCustomWidgetConfigurationModificationException) {
		expectedCustomWidgetConfigurationViewException = aExpectedCustomWidgetConfigurationViewException;
		expectedCustomWidgetConfigurationModificationException = aExpectedCustomWidgetConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedCustomWidgetConfigurationViewException() {
		return expectedCustomWidgetConfigurationViewException;
	}

	@Override
	public Class<?> getExpectedCustomWidgetConfigurationModificationException() {
		return expectedCustomWidgetConfigurationModificationException;
	}
}
