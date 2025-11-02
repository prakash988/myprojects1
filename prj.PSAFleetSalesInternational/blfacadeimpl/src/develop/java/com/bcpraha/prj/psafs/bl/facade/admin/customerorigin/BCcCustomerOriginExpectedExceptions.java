package com.bcpraha.prj.psafs.bl.facade.admin.customerorigin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerOriginExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer Origin Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 21:24
 */
public class BCcCustomerOriginExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerOriginExpectedExceptions {

	private final Class<?> detailForNewException;

	/**
	 * Constructs {@link BCcCustomerOriginExpectedExceptions}.
	 *
	 * @param aExceptionClass exception to be set to all of the expected exceptions at once
	 * @param aDetailForNewException detail for new expected exception
	 */
	public BCcCustomerOriginExpectedExceptions(Class<?> aExceptionClass, Class<?> aDetailForNewException) {
		super(aExceptionClass);
		detailForNewException = aDetailForNewException;
	}

	/**
	 * Constructs {@link BCcCustomerOriginExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aDetailForNewException detail for new expected exception
	 */
	public BCcCustomerOriginExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aDetailForNewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		detailForNewException = aDetailForNewException;
	}

	@Override
	public Class<?> getExpectedDetailForNewException() {
		return detailForNewException;
	}
}
