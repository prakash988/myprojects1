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
 * @date 28. 11. 2013 18:57:08
 * @version $Rev$
 */
public class BCcDealerExpectedExceptions extends BCcExpectedExceptions implements BCiDealerExpectedExceptions {

	private final Class<?> expectedDealerInfoViewExceptionClass;

	/**
	 * Constructs {@link BCcDealerExpectedExceptions}
	 * 
	 * @param aExceptionClass exception class
	 */
	public BCcDealerExpectedExceptions(Class<?> aExceptionClass) {

		super(aExceptionClass);
		// CSOFF: ALL
		this.expectedDealerInfoViewExceptionClass = aExceptionClass;
		// CSON: ALL
	}

	/**
	 * Constructs {@link BCcDealerExpectedExceptions}
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aDealerInfoViewExceptionClass expected view 
	 */
	public BCcDealerExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aDealerInfoViewExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		this.expectedDealerInfoViewExceptionClass = aDealerInfoViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedDealerInfoViewException() {
		return this.expectedDealerInfoViewExceptionClass;
	}
}
