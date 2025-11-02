package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcUserAccountGroupExpectedExceptions}
 * </p>
 * <p>
 * Description: user account group expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/4/2019 6:02 PM
 */

public class BCcUserAccountGroupExpectedExceptions extends BCcExpectedExceptions implements BCiUserAccountGroupExpectedExceptions {

	private final Class<?> expectedUserAccountGroupCreationAvailableSalesmanListException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcUserAccountGroupExpectedExceptions(
			Class<?> aExceptionClass) {

		super(aExceptionClass);
		expectedUserAccountGroupCreationAvailableSalesmanListException = aExceptionClass;
	}

	/**
	 * @param aExpectedUserAccountGroupListViewException exception
	 * @param aExpectedUserAccountGroupListExportException exception
	 * @param aExpectedUserAccountGroupCreationException exception
	 * @param aExpectedUserAccountGroupDeletionException exception
	 * @param aExpectedUserAccountGroupCreationAvailableSalesmanListException exception
	 */
	public BCcUserAccountGroupExpectedExceptions(
			Class<?> aExpectedUserAccountGroupListViewException,
			Class<?> aExpectedUserAccountGroupListExportException,
			Class<?> aExpectedUserAccountGroupCreationException,
			Class<?> aExpectedUserAccountGroupDeletionException,
			Class<?> aExpectedUserAccountGroupCreationAvailableSalesmanListException) {

		super(
				aExpectedUserAccountGroupListViewException,
				aExpectedUserAccountGroupListExportException,
				null,
				aExpectedUserAccountGroupCreationException,
				null,
				aExpectedUserAccountGroupDeletionException);
		expectedUserAccountGroupCreationAvailableSalesmanListException = aExpectedUserAccountGroupCreationAvailableSalesmanListException;
	}

	@Override
	public Class<?> getExpectedUserAccountGroupCreationAvailableSalesmanListException() {
		return expectedUserAccountGroupCreationAvailableSalesmanListException;
	}
}
