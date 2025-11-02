package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarModelSetExpectedExceptions}
 * </p>
 * <p>
 * Description: Car model set expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2018 16:15
 */
public class BCcCarModelSetExpectedExceptions extends BCcExpectedExceptions implements BCiCarModelSetExpectedExceptions {

	private final Class<?> viewDetailForNewException;
	private final Class<?> carModelSetConditionTemplateGenerationException;

	/**
	 * Constructs {@link BCcExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aViewDetailForNewException e
	 * @param aCarModelSetConditionTemplateGenerationException e
	 */
	public BCcCarModelSetExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aViewDetailForNewException,
			Class<?> aCarModelSetConditionTemplateGenerationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		viewDetailForNewException = aViewDetailForNewException;
		carModelSetConditionTemplateGenerationException = aCarModelSetConditionTemplateGenerationException;
	}

	/**
	 * Constructs {@link BCcExpectedExceptions}
	 *
	 * @param aExceptionClass exception to be set to all of the expected exceptions at once
	 */
	public BCcCarModelSetExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		viewDetailForNewException = aExceptionClass;
		carModelSetConditionTemplateGenerationException = aExceptionClass;
	}

	/**
	 * @return expected exception for view detail for new
	 */
	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return viewDetailForNewException;
	}

	/**
	 * @return expected generation exception
	 */
	@Override
	public Class<?> getExpectedCarModelSetConditionTemplateGenerationException() {
		return carModelSetConditionTemplateGenerationException;
	}
}
