package com.bcpraha.prj.psafs.bl.facade.admin.system;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcMarketMandantSystemConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: marketa mandant system configuration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.11.2022 11:16
 */
public class BCcMarketMandantSystemConfigurationExpectedExceptions extends BCcExpectedExceptions implements
		BCiMarketMandantSystemConfigurationExpectedExceptions{

	private final Class<?> validateMarketMandantSystemConfigurationAttributesException;

	/**
	 * Constructs {@link BCcMarketMandantSystemConfigurationExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcMarketMandantSystemConfigurationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		validateMarketMandantSystemConfigurationAttributesException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcMarketMandantSystemConfigurationExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aValidateMarketMandantSystemConfigurationAttributesException expected exception
	 */
	public BCcMarketMandantSystemConfigurationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aValidateMarketMandantSystemConfigurationAttributesException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		validateMarketMandantSystemConfigurationAttributesException = aValidateMarketMandantSystemConfigurationAttributesException;
	}

	@Override
	public Class<?> getExpectedValidateMarketMandantSystemConfigurationAttributesException() {
		return validateMarketMandantSystemConfigurationAttributesException;
	}
}
