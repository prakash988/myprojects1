package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

/**
 * <p>
 * Title: {@link BCcExternalActionExpectedExceptions}
 * </p>
 * <p>
 * Description: external action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/19/2020 3:12 PM
 */
public class BCcExternalActionExpectedExceptions implements BCiExternalActionExpectedExceptions {

	private final Class<?> expectedExternalActionDataUpdateException;
	private final Class<?> expectedAllExternalActiveDataUpdatingException;

	/**
	 * @param aExpectedExternalActionDataUpdateException e
	 * @param aExpectedAllExternalActiveDataUpdatingException e
	 */
	public BCcExternalActionExpectedExceptions(
			Class<?> aExpectedExternalActionDataUpdateException,
			Class<?> aExpectedAllExternalActiveDataUpdatingException) {
		expectedExternalActionDataUpdateException = aExpectedExternalActionDataUpdateException;
		expectedAllExternalActiveDataUpdatingException = aExpectedAllExternalActiveDataUpdatingException;
	}

	/**
	 * Constructs {@link BCcExternalActionExpectedExceptions}
	 *
	 * @param aExpectedException expected exception
	 */
	public BCcExternalActionExpectedExceptions(Class<?> aExpectedException) {
		expectedExternalActionDataUpdateException = aExpectedException;
		expectedAllExternalActiveDataUpdatingException = aExpectedException;
	}

	/**
	 * @return the expectedExternalActionDataUpdateException
	 */
	@Override
	public Class<?> getExpectedExternalActionDataUpdateException() {
		return expectedExternalActionDataUpdateException;
	}

	@Override
	public Class<?> getExpectedAllExternalActiveDataUpdatingException() {
		return expectedAllExternalActiveDataUpdatingException;
	}

}
