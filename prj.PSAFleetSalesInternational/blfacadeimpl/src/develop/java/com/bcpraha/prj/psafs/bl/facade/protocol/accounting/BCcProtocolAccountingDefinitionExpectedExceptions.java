package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol accounting definition expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.05.2023 11:20
 */
public class BCcProtocolAccountingDefinitionExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolAccountingDefinitionExpectedExceptions{

	private final Class<?> expectedProtocolAccountingDefinitionDataImportTemplateException;
	private final Class<?> expectedProtocolAccountingDefinitionDataImportingException;
	private final Class<?> expectedProtocolAccountingDefinitionTerminatingException;

	/**
	 * Constructs {@link BCcProtocolAccountingDefinitionExpectedExceptions}
	 *
	 * @param aExceptionClass ...
	 */
	public BCcProtocolAccountingDefinitionExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolAccountingDefinitionDataImportTemplateException = aExceptionClass;
		expectedProtocolAccountingDefinitionDataImportingException = aExceptionClass;
		expectedProtocolAccountingDefinitionTerminatingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aExpectedProtocolAccountingDefinitionDataImportTemplateException ...
	 * @param aExpectedProtocolAccountingDefinitionDataImportingException ...
	 * @param aExpectedProtocolAccountingDefinitionTerminatingException ...
	 */
	public BCcProtocolAccountingDefinitionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolAccountingDefinitionDataImportTemplateException,
			Class<?> aExpectedProtocolAccountingDefinitionDataImportingException,
			Class<?> aExpectedProtocolAccountingDefinitionTerminatingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolAccountingDefinitionDataImportTemplateException = aExpectedProtocolAccountingDefinitionDataImportTemplateException;
		expectedProtocolAccountingDefinitionDataImportingException = aExpectedProtocolAccountingDefinitionDataImportingException;
		expectedProtocolAccountingDefinitionTerminatingException = aExpectedProtocolAccountingDefinitionTerminatingException;
	}

	/**
	 * @return the expectedProtocolAccountingDefinitionDataImportTemplateException
	 */
	@Override
	public Class<?> getExpectedProtocolAccountingDefinitionDataImportTemplateException() {
		return expectedProtocolAccountingDefinitionDataImportTemplateException;
	}

	/**
	 * @return the expectedProtocolAccountingDefinitionDataImportingException
	 */
	@Override
	public Class<?> getExpectedProtocolAccountingDefinitionDataImportingException() {
		return expectedProtocolAccountingDefinitionDataImportingException;
	}

	@Override
	public Class<?> getExpectedProtocolAccountingDefinitionTerminatingException() {
		return expectedProtocolAccountingDefinitionTerminatingException;
	}
}
