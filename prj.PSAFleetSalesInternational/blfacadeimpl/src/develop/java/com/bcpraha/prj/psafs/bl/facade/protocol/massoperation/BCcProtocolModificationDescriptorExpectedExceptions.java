package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol modification descriptor expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.04.2024 14:00
 */
public class BCcProtocolModificationDescriptorExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolModificationDescriptorExpectedExceptions {

	private final Class<?> expectedStartTransactionException;
	private final Class<?> expectedSelectProtocolModificationDescriptorException;
	private final Class<?> expectedDeselectProtocolModificationDescriptorException;
	private final Class<?> expectedSelectAllProtocolModificationDescriptorsException;
	private final Class<?> expectedDeselectAllProtocolModificationDescriptorsException;
	private final Class<?> expectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException;
	private final Class<?> expectedGetProtocolModificationDescriptorMessageListException;
	private final Class<?> expectedRollbackProtocolModificationDescriptorTransactionException;
	private final Class<?> expectedProtocolModificationDescriptorCarModelBrowseViewException;
	private final Class<?> expectedProtocolModificationDescriptorCarModelExportException;

	/**
	 * Constructs {@link BCcProtocolModificationDescriptorExpectedExceptions}
	 *
	 * @param aExceptionClass expected exception
	 */
	public BCcProtocolModificationDescriptorExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedStartTransactionException = aExceptionClass;
		expectedSelectProtocolModificationDescriptorException = aExceptionClass;
		expectedDeselectProtocolModificationDescriptorException = aExceptionClass;
		expectedSelectAllProtocolModificationDescriptorsException = aExceptionClass;
		expectedDeselectAllProtocolModificationDescriptorsException = aExceptionClass;
		expectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException = aExceptionClass;
		expectedGetProtocolModificationDescriptorMessageListException = aExceptionClass;
		expectedRollbackProtocolModificationDescriptorTransactionException = aExceptionClass;
		expectedProtocolModificationDescriptorCarModelBrowseViewException = aExceptionClass;
		expectedProtocolModificationDescriptorCarModelExportException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcProtocolModificationDescriptorExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass expected browse view exception
	 * @param aBrowseExportExceptionClass expected browse export exception
	 * @param aViewDetailExceptionClass expected view detail exception
	 * @param aCreationExceptionClass expected creation exception
	 * @param aModificationExceptionClass expected modification exception
	 * @param aDeletionExceptionClass expected deletion exception
	 * @param aExpectedStartTransactionException expected exception
	 * @param aExpectedSelectProtocolModificationDescriptorException expected exception
	 * @param aExpectedDeselectProtocolModificationDescriptorException expected exception
	 * @param aExpectedSelectAllProtocolModificationDescriptorsException expected exception
	 * @param aExpectedDeselectAllProtocolModificationDescriptorsException expected exception
	 * @param aExpectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException expected exception
	 * @param aExpectedGetProtocolModificationDescriptorMessageListException expected exception
	 * @param aExpectedRollbackProtocolModificationDescriptorTransactionException expected exception
	 * @param aExpectedProtocolModificationDescriptorCarModelBrowseViewException expected exception
	 * @param aExpectedProtocolModificationDescriptorCarModelExportException expected exception
	 */
	public BCcProtocolModificationDescriptorExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedStartTransactionException,
			Class<?> aExpectedSelectProtocolModificationDescriptorException,
			Class<?> aExpectedDeselectProtocolModificationDescriptorException,
			Class<?> aExpectedSelectAllProtocolModificationDescriptorsException,
			Class<?> aExpectedDeselectAllProtocolModificationDescriptorsException,
			Class<?> aExpectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException,
			Class<?> aExpectedGetProtocolModificationDescriptorMessageListException,
			Class<?> aExpectedRollbackProtocolModificationDescriptorTransactionException,
			Class<?> aExpectedProtocolModificationDescriptorCarModelBrowseViewException,
			Class<?> aExpectedProtocolModificationDescriptorCarModelExportException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedStartTransactionException = aExpectedStartTransactionException;
		expectedSelectProtocolModificationDescriptorException = aExpectedSelectProtocolModificationDescriptorException;
		expectedDeselectProtocolModificationDescriptorException = aExpectedDeselectProtocolModificationDescriptorException;
		expectedSelectAllProtocolModificationDescriptorsException = aExpectedSelectAllProtocolModificationDescriptorsException;
		expectedDeselectAllProtocolModificationDescriptorsException = aExpectedDeselectAllProtocolModificationDescriptorsException;
		expectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException = aExpectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException;
		expectedGetProtocolModificationDescriptorMessageListException = aExpectedGetProtocolModificationDescriptorMessageListException;
		expectedRollbackProtocolModificationDescriptorTransactionException = aExpectedRollbackProtocolModificationDescriptorTransactionException;
		expectedProtocolModificationDescriptorCarModelBrowseViewException = aExpectedProtocolModificationDescriptorCarModelBrowseViewException;
		expectedProtocolModificationDescriptorCarModelExportException = aExpectedProtocolModificationDescriptorCarModelExportException;
	}

	@Override
	public Class<?> getExpectedStartTransactionException() {
		return expectedStartTransactionException;
	}

	@Override
	public Class<?> getExpectedSelectProtocolModificationDescriptorException() {
		return expectedSelectProtocolModificationDescriptorException;
	}

	@Override
	public Class<?> getExpectedDeselectProtocolModificationDescriptorException() {
		return expectedDeselectProtocolModificationDescriptorException;
	}

	@Override
	public Class<?> getExpectedSelectAllProtocolModificationDescriptorsException() {
		return expectedSelectAllProtocolModificationDescriptorsException;
	}

	@Override
	public Class<?> getExpectedDeselectAllProtocolModificationDescriptorsException() {
		return expectedDeselectAllProtocolModificationDescriptorsException;
	}

	@Override
	public Class<?> getExpectedGetInvertProtocolModificationDescriptorSelectionAsyncProcess() {
		return expectedGetInvertProtocolModificationDescriptorSelectionAsyncProcessException;
	}
	@Override
	public Class<?> getExpectedGetProtocolModificationDescriptorMessageListException() {
		return expectedGetProtocolModificationDescriptorMessageListException;
	}

	@Override
	public Class<?> getExpectedRollbackProtocolModificationDescriptorTransactionException() {
		return expectedRollbackProtocolModificationDescriptorTransactionException;
	}

	@Override
	public Class<?> getExpectedProtocolModificationDescriptorCarModelBrowseViewException() {
		return expectedProtocolModificationDescriptorCarModelBrowseViewException;
	}

	@Override
	public Class<?> getExpectedProtocolModificationDescriptorCarModelExportException() {
		return expectedProtocolModificationDescriptorCarModelExportException;
	}
}
