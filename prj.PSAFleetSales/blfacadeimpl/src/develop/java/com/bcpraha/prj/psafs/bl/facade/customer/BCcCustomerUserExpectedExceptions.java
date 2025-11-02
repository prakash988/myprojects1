package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerUserExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer user expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 8. 12. 2015 16:23:08
 */
public class BCcCustomerUserExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerUserExpectedExceptions {

	private final Class<?> expectedCustomerUserPasswordSendingException;
	private final Class<?> expectedCurrentUserDeletionException;
	private final Class<?> expectedCustomerUsersDeactivationException;

	/**
	 * Constructs {@link BCcCustomerUserExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcCustomerUserExpectedExceptions(Class<?> aExceptionClass) {

		super(aExceptionClass);
		// CSOFF: ALL
		this.expectedCustomerUserPasswordSendingException = aExceptionClass;
		this.expectedCurrentUserDeletionException = aExceptionClass;
		this.expectedCustomerUsersDeactivationException = aExceptionClass;
		// CSON: ALL
	}

	/**
	 * Constructs {@link BCcCustomerUserExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedCustomerUserPasswordSendingException expected customer other mandant linking exception
	 * @param aExpectedCurrentUserDeletionException expected current customer deletion exception
	 * @param aExpectedCustomerUsersDeactivationException expected customer users deactivation exception
	 */
	public BCcCustomerUserExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCustomerUserPasswordSendingException,
			Class<?> aExpectedCurrentUserDeletionException,
			Class<?> aExpectedCustomerUsersDeactivationException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		this.expectedCustomerUserPasswordSendingException = aExpectedCustomerUserPasswordSendingException;
		this.expectedCurrentUserDeletionException = aExpectedCurrentUserDeletionException;
		expectedCustomerUsersDeactivationException = aExpectedCustomerUsersDeactivationException;
	}

	@Override
	public Class<?> getExpectedCustomerUserPasswordSendingException() {
		return this.expectedCustomerUserPasswordSendingException;
	}

	@Override
	public Class<?> getExpectedCurrentUserDeletionException() {
		return this.expectedCurrentUserDeletionException;
	}

	@Override
	public Class<?> getExpectedCustomerUsersDeactivationException() {
		return expectedCustomerUsersDeactivationException;
	}
}
