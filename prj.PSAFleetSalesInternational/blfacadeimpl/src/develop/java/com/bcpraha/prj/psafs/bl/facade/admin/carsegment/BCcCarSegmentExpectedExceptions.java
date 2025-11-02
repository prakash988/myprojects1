package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarSegmentExpectedExceptions}
 * </p>
 * <p>
 * Description: Car segment configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/02/2021 23:11
 */
public class BCcCarSegmentExpectedExceptions extends BCcExpectedExceptions implements BCiCarSegmentExpectedExceptions {

	private final Class<?> expectedDetailForNewException;

	/**
	 * Constructs {@link BCcCarSegmentExpectedExceptions}
	 *
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcCarSegmentExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedDetailForNewException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarSegmentExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedDetailForNewException e
	 */
	public BCcCarSegmentExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedDetailForNewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedDetailForNewException = aExpectedDetailForNewException;
	}

	@Override
	public Class<?> getExpectedDetailForNewException() {
		return expectedDetailForNewException;
	}
}
