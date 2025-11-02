package com.bcpraha.prj.psafs.bl.facade.admin.benefit;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcBenefitExpectedExceptions}
 * </p>
 * <p>
 * Description: Benefit expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 28/05/2021 09:33
 */
public class BCcBenefitExpectedExceptions extends BCcExpectedExceptions implements BCiBenefitExpectedExceptions {

	/**
	 * Constructs {@link BCcBenefitExpectedExceptions}.
	 *
	 * @param aExceptionClass exception to be set to all of the expected exceptions at once
	 */
	public BCcBenefitExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcBenefitExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 */
	public BCcBenefitExpectedExceptions(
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
