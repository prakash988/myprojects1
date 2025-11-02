package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarBrandExpectedExceptions}
 * </p>
 * <p>
 * Description: Car brand expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 19:28
 */
public class BCcCarBrandExpectedExceptions extends BCcExpectedExceptions implements BCiCarBrandExpectedExceptions {

	private final Class<?> expectedDetailForNewException;

	/**
	 * Constructs {@link BCcCarBrandExpectedExceptions}
	 *
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcCarBrandExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedDetailForNewException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarBrandExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedDetailForNewException detail for new expected exception
	 */
	public BCcCarBrandExpectedExceptions(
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
