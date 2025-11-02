package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcContactExpectedExceptions}
 * </p>
 * <p>
 * Description: Contact expected exceptions implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 15:34:31
 */
public class BCcContactExpectedExceptions extends BCcExpectedExceptions implements BCiContactExpectedExceptions {

	/**
	 * Constructs {@link BCcContactExpectedExceptions}
	 *
	 * @param aExceptionClass expected contact other mandant linking exception
	 */
	public BCcContactExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		// CSOFF: ALL
		// CSON: ALL
	}

	/**
	 * Constructs {@link BCcContactExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 */
	public BCcContactExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
	}
}
