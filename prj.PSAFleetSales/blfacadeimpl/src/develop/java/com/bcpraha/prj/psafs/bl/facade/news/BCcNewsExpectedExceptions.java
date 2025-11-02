package com.bcpraha.prj.psafs.bl.facade.news;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcNewsExpectedExceptions}
 * </p>
 * <p>
 * Description: News expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 30. 11. 2015 22:22:08
 * @version $Rev$
 */
public class BCcNewsExpectedExceptions extends BCcExpectedExceptions implements BCiNewsExpectedExceptions {

	private final Class<?> expectedNewsOverviewViewExceptionClass;

	/**
	 * Constructs {@link BCcNewsExpectedExceptions}
	 * 
	 * @param aExceptionClass exception class
	 */
	public BCcNewsExpectedExceptions(Class<?> aExceptionClass) {

		super(aExceptionClass);
		// CSOFF: ALL
		this.expectedNewsOverviewViewExceptionClass = aExceptionClass;
		// CSON: ALL
	}

	/**
	 * Constructs {@link BCcNewsExpectedExceptions}
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aNewsOverviewViewExceptionClass expected view 
	 */
	public BCcNewsExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aNewsOverviewViewExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		this.expectedNewsOverviewViewExceptionClass = aNewsOverviewViewExceptionClass;
	}

	@Override
	public Class<?> getExpectedNewsOverviewViewException() {
		return this.expectedNewsOverviewViewExceptionClass;
	}

}
