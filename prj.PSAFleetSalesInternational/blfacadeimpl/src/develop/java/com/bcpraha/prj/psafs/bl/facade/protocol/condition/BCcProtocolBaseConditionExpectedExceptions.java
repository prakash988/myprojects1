package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:21 AM
 */
public class BCcProtocolBaseConditionExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolBaseConditionExpectedExceptions {

	private final Class<?> expectedProtocolBaseConditionForNewException;
	private final Class<?> expectedProtocolBaseConditionDataUploadException;
	private final Class<?> expectedProtocolBaseConditionTemplateGenerationException;
	private final Class<?> expectedProtocolBaseConditionDataExportException;
	private final Class<?> expectedProtocolBaseConditionBaseDataViewingException;
	private final Class<?> expectedAvailablePromoCodeListException;
	private final Class<?> expectedAvailableProtocolTypeListException;
	private final Class<?> expectedAvailableCarModelSetListException;
	private final Class<?> expectedProtocolBaseConditionAttributesValidationException;
	private final Class<?> expectedProtocolBaseConditionStateModificationException;

	/**
	 * Constructs {@link com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCcProtocolBaseConditionExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolBaseConditionExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolBaseConditionForNewException = aExceptionClass;
		expectedProtocolBaseConditionDataUploadException = aExceptionClass;
		expectedProtocolBaseConditionTemplateGenerationException = aExceptionClass;
		expectedProtocolBaseConditionDataExportException = aExceptionClass;
		expectedProtocolBaseConditionBaseDataViewingException = aExceptionClass;
		expectedAvailablePromoCodeListException = aExceptionClass;
		expectedAvailableProtocolTypeListException = aExceptionClass;
		expectedAvailableCarModelSetListException = aExceptionClass;
		expectedProtocolBaseConditionAttributesValidationException = aExceptionClass;
		expectedProtocolBaseConditionStateModificationException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolBaseConditionForNewException exception class
	 * @param aExpectedProtocolBaseConditionDataUploadException exception class
	 * @param aExpectedProtocolBaseConditionTemplateGenerationException exception class
	 * @param aExpectedProtocolBaseConditionDataExportException exception class
	 * @param aExpectedProtocolBaseConditionBaseDataViewingException exception class
	 * @param aExpectedAvailablePromoCodeListException expected class
	 * @param aExpectedAvailableProtocolTypeListException expected class
	 * @param aExpectedAvailableCarModelSetListException expected class
	 * @param aExpectedProtocolBaseConditionAttributesValidationException expected class
	 * @param aExpectedProtocolBaseConditionStateModificationException expected class
	 */
	public BCcProtocolBaseConditionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolBaseConditionForNewException,
			Class<?> aExpectedProtocolBaseConditionDataUploadException,
			Class<?> aExpectedProtocolBaseConditionTemplateGenerationException,
			Class<?> aExpectedProtocolBaseConditionDataExportException,
			Class<?> aExpectedProtocolBaseConditionBaseDataViewingException,
			Class<?> aExpectedAvailablePromoCodeListException,
			Class<?> aExpectedAvailableProtocolTypeListException,
			Class<?> aExpectedAvailableCarModelSetListException,
			Class<?> aExpectedProtocolBaseConditionAttributesValidationException,
			Class<?> aExpectedProtocolBaseConditionStateModificationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolBaseConditionForNewException = aExpectedProtocolBaseConditionForNewException;
		expectedProtocolBaseConditionDataUploadException = aExpectedProtocolBaseConditionDataUploadException;
		expectedProtocolBaseConditionTemplateGenerationException = aExpectedProtocolBaseConditionTemplateGenerationException;
		expectedProtocolBaseConditionDataExportException = aExpectedProtocolBaseConditionDataExportException;
		expectedProtocolBaseConditionBaseDataViewingException = aExpectedProtocolBaseConditionBaseDataViewingException;
		expectedAvailablePromoCodeListException = aExpectedAvailablePromoCodeListException;
		expectedAvailableProtocolTypeListException = aExpectedAvailableProtocolTypeListException;
		expectedAvailableCarModelSetListException = aExpectedAvailableCarModelSetListException;
		expectedProtocolBaseConditionAttributesValidationException = aExpectedProtocolBaseConditionAttributesValidationException;
		expectedProtocolBaseConditionStateModificationException = aExpectedProtocolBaseConditionStateModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionForNewException() {
		return expectedProtocolBaseConditionForNewException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionDataUploadException() {
		return expectedProtocolBaseConditionDataUploadException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionTemplateGenerationException() {
		return expectedProtocolBaseConditionTemplateGenerationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionDataExportException() {
		return expectedProtocolBaseConditionDataExportException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionBaseDataViewingException() {
		return expectedProtocolBaseConditionBaseDataViewingException;
	}

	@Override
	public Class<?> getExpectedAvailablePromoCodeListException() {
		return expectedAvailablePromoCodeListException;
	}

	@Override
	public Class<?> getExpectedAvailableProtocolTypeListException() {
		return expectedAvailableProtocolTypeListException;
	}

	@Override
	public Class<?> getExpectedAvailableCarModelSetListException() {
		return expectedAvailableCarModelSetListException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionAttributesValidationException() {
		return expectedProtocolBaseConditionAttributesValidationException;
	}

	@Override
	public Class<?> getExpectedProtocolBaseConditionStateModificationException() {
		return expectedProtocolBaseConditionStateModificationException;
	}
}
