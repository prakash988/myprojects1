package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarSegmentConfigurationExpectedExceptions}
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
 * @date 26/02/2021 11:42
 */
public class BCcCarSegmentConfigurationExpectedExceptions extends BCcExpectedExceptions
		implements BCiCarSegmentConfigurationExpectedExceptions {

	private final Class<?> swapSortOrderException;
	private final Class<?> copyingException;

	/**
	 * Constructs {@link BCcCarSegmentConfigurationExpectedExceptions}.
	 *
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcCarSegmentConfigurationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		swapSortOrderException = aExceptionClass;
		copyingException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarSegmentConfigurationExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aSwapSortOrderException swap sortOrder expected exception
	 * @param aCopyingException copy expected exception
	 */
	public BCcCarSegmentConfigurationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aSwapSortOrderException,
			Class<?> aCopyingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		swapSortOrderException = aSwapSortOrderException;
		copyingException = aCopyingException;
	}

	@Override
	public Class<?> getExpectedSwapSortOrderException() {
		return swapSortOrderException;
	}

	@Override
	public Class<?> getExpectedCopyingException() {
		return copyingException;
	}
}
