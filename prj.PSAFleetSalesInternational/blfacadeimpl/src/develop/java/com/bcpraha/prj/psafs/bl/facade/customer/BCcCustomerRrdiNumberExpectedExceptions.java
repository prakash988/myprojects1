package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerRrdiNumberExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer Rrdi Number Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 28.10.2020 9:34
 */
public class BCcCustomerRrdiNumberExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerRrdiNumberExpectedExceptions {

	private final Class<?> expectedViewDetailForNewException;
	private final Class<?> expectedRrdiNumberDeactivationException;
	private final Class<?> expectedFindRrdiNumbersException;

	/**
	 * @param aExceptionClass expected exception
	 */
	public BCcCustomerRrdiNumberExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedViewDetailForNewException = aExceptionClass;
		expectedRrdiNumberDeactivationException = aExceptionClass;
		expectedFindRrdiNumbersException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCustomerRrdiNumberExpectedExceptions}
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedViewDetailForNewException expected view detail for new exception
	 * @param aExpectedRrdiNumberDeactivationException expected rrdi number deactivation exception
	 * @param aExpectedFindRrdiNumbersException expected find rrdi number exceptions
	 */
	public BCcCustomerRrdiNumberExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedViewDetailForNewException,
			Class<?> aExpectedRrdiNumberDeactivationException,
			Class<?> aExpectedFindRrdiNumbersException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedViewDetailForNewException = aExpectedViewDetailForNewException;

		expectedRrdiNumberDeactivationException = aExpectedRrdiNumberDeactivationException;
		expectedFindRrdiNumbersException = aExpectedFindRrdiNumbersException;
	}

	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return expectedViewDetailForNewException;
	}

	@Override
	public Class<?> getExpectedRrdiNumberDeactivationException() {
		return expectedRrdiNumberDeactivationException;
	}

	@Override
	public Class<?> getExpectedFindRrdiNumbersException() {
		return expectedFindRrdiNumbersException;
	}
}
