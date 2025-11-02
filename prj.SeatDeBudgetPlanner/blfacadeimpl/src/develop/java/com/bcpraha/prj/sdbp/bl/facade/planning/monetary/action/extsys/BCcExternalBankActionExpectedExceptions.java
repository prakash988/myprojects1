package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

/**
 * <p>
 * Title: {@link BCcExternalBankActionExpectedExceptions}
 * </p>
 * <p>
 * Description: External bank action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/9/2020 10:51 AM
 */
public class BCcExternalBankActionExpectedExceptions implements BCiExternalBankActionExpectedExceptions {

	private final Class<?> expectedExternalBankActionBrowseViewException;
	private final Class<?> expectedExternalBankActionBrowseExportException;

	/**
	 * Constructs {@link BCcExternalBankActionExpectedExceptions}
	 *
	 * @param aExpectedException expected exception
	 */
	public BCcExternalBankActionExpectedExceptions(Class<?> aExpectedException) {
		expectedExternalBankActionBrowseViewException = aExpectedException;
		expectedExternalBankActionBrowseExportException = aExpectedException;
	}

	/**
	 * Constructs {@link BCcExternalBankActionExpectedExceptions}
	 *
	 * @param aExpectedExternalBankActionBrowseViewException expected exception
	 * @param aExpectedExternalBankActionBrowseExportException expected exception
	 */
	public BCcExternalBankActionExpectedExceptions(
			Class<?> aExpectedExternalBankActionBrowseViewException,
			Class<?> aExpectedExternalBankActionBrowseExportException) {
		expectedExternalBankActionBrowseViewException = aExpectedExternalBankActionBrowseViewException;
		expectedExternalBankActionBrowseExportException = aExpectedExternalBankActionBrowseExportException;
	}

	@Override
	public Class<?> getExpectedExternalBankActionBrowseViewException() {
		return expectedExternalBankActionBrowseViewException;
	}

	@Override
	public Class<?> getExpectedExternalBankActionBrowseExportException() {
		return expectedExternalBankActionBrowseExportException;
	}
}
