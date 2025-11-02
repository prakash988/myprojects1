package com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcKamDistrictExpectedExceptions}
 * </p>
 * <p>
 * Description: KAM district expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23/12/2020 23:02
 */
public class BCcKamDistrictExpectedExceptions extends BCcExpectedExceptions implements BCiKamDistrictExpectedExceptions {

	/**
	 * Constructs {@link BCcKamDistrictExpectedExceptions}.
	 *
	 * @param aExceptionClass exception to be set to all of the expected exceptions at once
	 */
	public BCcKamDistrictExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcKamDistrictExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 */
	public BCcKamDistrictExpectedExceptions(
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
