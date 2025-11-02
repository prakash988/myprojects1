package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarBrandConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: Car brand configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 19:19
 */
public class BCcCarBrandConfigurationExpectedExceptions extends BCcExpectedExceptions
		implements BCiCarBrandConfigurationExpectedExceptions {

	private final Class<?> swapSortOrderException;
	private final Class<?> copyingException;

	/**
	 * Constructs {@link BCcCarBrandConfigurationExpectedExceptions}.
	 *
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcCarBrandConfigurationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		swapSortOrderException = aExceptionClass;
		copyingException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarBrandConfigurationExpectedExceptions}.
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
	public BCcCarBrandConfigurationExpectedExceptions(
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
