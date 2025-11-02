package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcDealerExpectedExceptions}
 * </p>
 * <p>
 * Description: Dealer expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 28. 11. 2013 18:57:08
 */
public class BCcDealerExpectedExceptions extends BCcExpectedExceptions implements BCiDealerExpectedExceptions {

	private final Class<?> expectedDealerInfoViewExceptionClass;
	private final Class<?> expectedDealersUpdatingException;

	/**
	 * Constructs {@link BCcDealerExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcDealerExpectedExceptions(Class<?> aExceptionClass) {

		super(aExceptionClass);
		// CSOFF: ALL
		this.expectedDealerInfoViewExceptionClass = aExceptionClass;
		this.expectedDealersUpdatingException = aExceptionClass;
		// CSON: ALL
	}

	/**
	 * Constructs {@link BCcDealerExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aDealerInfoViewExceptionClass expected view
	 * @param aExpectedDealersUpdatingException exception
	 */
	public BCcDealerExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aDealerInfoViewExceptionClass, Class<?> aExpectedDealersUpdatingException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		this.expectedDealerInfoViewExceptionClass = aDealerInfoViewExceptionClass;
		this.expectedDealersUpdatingException = aExpectedDealersUpdatingException;
	}

	@Override
	public Class<?> getExpectedDealerInfoViewException() {
		return this.expectedDealerInfoViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedDealersUpdatingException() {
		return expectedDealersUpdatingException;
	}
}
