package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcMarketSystemConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: market system configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 03.11.2022 15:34
 */
public class BCcMarketSystemConfigurationExpectedExceptions extends BCcExpectedExceptions implements
		BCiMarketSystemConfigurationExpectedExceptions{

	private final Class<?> viewMarketSystemConfigurationBaseDataException;

	/**
	 * Constructs {@link BCcMarketSystemConfigurationExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcMarketSystemConfigurationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		viewMarketSystemConfigurationBaseDataException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcMarketSystemConfigurationExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aViewMarketSystemConfigurationBaseDataException expected exception
	 */
	public BCcMarketSystemConfigurationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aViewMarketSystemConfigurationBaseDataException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		viewMarketSystemConfigurationBaseDataException = aViewMarketSystemConfigurationBaseDataException;
	}

	@Override
	public Class<?> getExpectedViewMarketSystemConfigurationBaseDataException() {
		return viewMarketSystemConfigurationBaseDataException;
	}
}
