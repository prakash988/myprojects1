package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

/**
 * <p>
 * Title: {@link BCcExternalIncentiveActionExpectedExceptions}
 * </p>
 * <p>
 * Description: External incentive action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/9/2020 10:30 AM
 */
public class BCcExternalIncentiveActionExpectedExceptions implements BCiExternalIncentiveActionExpectedExceptions {

	private final Class<?> expectedExternalIncentiveActionBrowseViewException;
	private final Class<?> expectedExternalIncentiveActionBrowseExportException;

	/**
	 * Constructs {@link BCcExternalIncentiveActionExpectedExceptions}
	 *
	 * @param aExpectedException expected exception
	 */
	public BCcExternalIncentiveActionExpectedExceptions(Class<?> aExpectedException) {
		expectedExternalIncentiveActionBrowseExportException = aExpectedException;
		expectedExternalIncentiveActionBrowseViewException = aExpectedException;
	}

	/**
	 * Constructs {@link BCcExternalIncentiveActionExpectedExceptions}
	 *
	 * @param aExpectedExternalIncentiveActionBrowseViewException expected exception
	 * @param aExpectedExternalIncentiveActionBrowseExportException expected exception
	 */
	public BCcExternalIncentiveActionExpectedExceptions(
			Class<?> aExpectedExternalIncentiveActionBrowseViewException,
			Class<?> aExpectedExternalIncentiveActionBrowseExportException) {
		expectedExternalIncentiveActionBrowseExportException = aExpectedExternalIncentiveActionBrowseExportException;
		expectedExternalIncentiveActionBrowseViewException = aExpectedExternalIncentiveActionBrowseViewException;
	}

	@Override
	public Class<?> getExpectedExternalIncentiveActionBrowseViewException() {
		return expectedExternalIncentiveActionBrowseViewException;
	}

	@Override
	public Class<?> getExpectedExternalIncentiveActionBrowseExportException() {
		return expectedExternalIncentiveActionBrowseExportException;
	}

}
