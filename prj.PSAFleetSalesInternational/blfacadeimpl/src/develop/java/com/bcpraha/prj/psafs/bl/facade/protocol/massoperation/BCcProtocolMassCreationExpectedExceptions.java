package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol mass creation expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:43
 */
public class BCcProtocolMassCreationExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolMassCreationExpectedExceptions {

	private final Class<?> expectedProtocolMassCreationDataImportTemplateException;
	private final Class<?> expectedProtocolMassCreationDataImportingException;
	private final Class<?> expectedProtocolMassCreationForCustomerCreationException;
	private final Class<?> expectedProtocolMassCreationForCustomerDefinitionDataViewingException;
	private final Class<?> expectedProtocolMassCreationForCustomerDefinitionModificationException;

	/**
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolMassCreationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolMassCreationDataImportTemplateException = aExceptionClass;
		expectedProtocolMassCreationDataImportingException = aExceptionClass;
		expectedProtocolMassCreationForCustomerCreationException = aExceptionClass;
		expectedProtocolMassCreationForCustomerDefinitionDataViewingException = aExceptionClass;
		expectedProtocolMassCreationForCustomerDefinitionModificationException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolMassCreationDataImportTemplateException exception class
	 * @param aExpectedProtocolMassCreationDataImportingException exception class
	 * @param aExpectedProtocolMassCreationForCustomerCreationException exception class
	 * @param aExpectedProtocolMassCreationForCustomerDefinitionDataViewingException exception class
	 * @param aExpectedProtocolMassCreationForCustomerDefinitionModificationException exception class
	 */
	public BCcProtocolMassCreationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolMassCreationDataImportTemplateException,
			Class<?> aExpectedProtocolMassCreationDataImportingException,
			Class<?> aExpectedProtocolMassCreationForCustomerCreationException,
			Class<?> aExpectedProtocolMassCreationForCustomerDefinitionDataViewingException,
			Class<?> aExpectedProtocolMassCreationForCustomerDefinitionModificationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolMassCreationDataImportTemplateException = aExpectedProtocolMassCreationDataImportTemplateException;
		expectedProtocolMassCreationDataImportingException = aExpectedProtocolMassCreationDataImportingException;
		expectedProtocolMassCreationForCustomerCreationException = aExpectedProtocolMassCreationForCustomerCreationException;
		expectedProtocolMassCreationForCustomerDefinitionDataViewingException = aExpectedProtocolMassCreationForCustomerDefinitionDataViewingException;
		expectedProtocolMassCreationForCustomerDefinitionModificationException = aExpectedProtocolMassCreationForCustomerDefinitionModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassCreationDataImportTemplateException() {
		return expectedProtocolMassCreationDataImportTemplateException;
	}

	@Override
	public Class<?> getExpectedProtocolMassCreationDataImportingException() {
		return expectedProtocolMassCreationDataImportingException;
	}

	@Override
	public Class<?> getExpectedProtocolMassCreationForCustomerCreationException() {
		return expectedProtocolMassCreationForCustomerCreationException;
	}

	@Override
	public Class<?> getExpectedProtocolMassCreationForCustomerDefinitionDataViewingException() {
		return expectedProtocolMassCreationForCustomerDefinitionDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolMassCreationForCustomerDefinitionModificationException() {
		return expectedProtocolMassCreationForCustomerDefinitionModificationException;
	}
}
