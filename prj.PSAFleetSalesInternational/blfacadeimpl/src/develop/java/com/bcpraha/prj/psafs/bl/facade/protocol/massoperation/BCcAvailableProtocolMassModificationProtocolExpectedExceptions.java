package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcAvailableProtocolMassModificationProtocolExpectedExceptions}
 * </p>
 * <p>
 * Description: Available Protocol Mass Modification Protocol Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 03.05.2024 13:47
 */
public class BCcAvailableProtocolMassModificationProtocolExpectedExceptions extends BCcExpectedExceptions
		implements BCiAvailableProtocolMassModificationProtocolExpectedExceptions {

	private final Class<?> expectedSelectAvailableProtocolMassModificationProtocolException;
	private final Class<?> expectedDeselectAvailableProtocolMassModificationProtocolException;
	private final Class<?> expectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException;
	private final Class<?> expectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException;
	private final Class<?> expectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException;
	private final Class<?> expectedProtocolModificationDescriptorCreationException;
	private final Class<?> expectedRollbackAvailableProtocolMassModificationProtocolTransactionException;

	/**
	 * @param aExceptionClass expected exception class
	 */
	public BCcAvailableProtocolMassModificationProtocolExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedSelectAvailableProtocolMassModificationProtocolException = aExceptionClass;
		expectedDeselectAvailableProtocolMassModificationProtocolException = aExceptionClass;
		expectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException = aExceptionClass;
		expectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException = aExceptionClass;
		expectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException = aExceptionClass;
		expectedProtocolModificationDescriptorCreationException = aExceptionClass;
		expectedRollbackAvailableProtocolMassModificationProtocolTransactionException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass expected exception class
	 * @param aBrowseExportExceptionClass expected exception class
	 * @param aViewDetailExceptionClass expected exception class
	 * @param aCreationExceptionClass expected exception class
	 * @param aModificationExceptionClass expected exception class
	 * @param aDeletionExceptionClass expected exception class
	 * @param aExpectedSelectAvailableProtocolMassModificationProtocolException expected exception class
	 * @param aExpectedDeselectAvailableProtocolMassModificationProtocolException expected exception class
	 * @param aExpectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException expected exception class
	 * @param aExpectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException expected exception class
	 * @param aExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException expected exception class
	 * @param aExpectedProtocolModificationDescriptorCreationException expected exception class
	 * @param aExpectedRollbackAvailableProtocolMassModificationProtocolTransactionException expected exception class
	 */
	public BCcAvailableProtocolMassModificationProtocolExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedSelectAvailableProtocolMassModificationProtocolException,
			Class<?> aExpectedDeselectAvailableProtocolMassModificationProtocolException,
			Class<?> aExpectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException,
			Class<?> aExpectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException,
			Class<?> aExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException,
			Class<?> aExpectedProtocolModificationDescriptorCreationException,
			Class<?> aExpectedRollbackAvailableProtocolMassModificationProtocolTransactionException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedSelectAvailableProtocolMassModificationProtocolException = aExpectedSelectAvailableProtocolMassModificationProtocolException;
		expectedDeselectAvailableProtocolMassModificationProtocolException = aExpectedDeselectAvailableProtocolMassModificationProtocolException;
		expectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException = aExpectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException;
		expectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException = aExpectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException;
		expectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException = aExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException;
		expectedProtocolModificationDescriptorCreationException = aExpectedProtocolModificationDescriptorCreationException;
		expectedRollbackAvailableProtocolMassModificationProtocolTransactionException = aExpectedRollbackAvailableProtocolMassModificationProtocolTransactionException;
	}

	@Override
	public Class<?> getExpectedSelectAvailableProtocolMassModificationProtocolException() {
		return expectedSelectAvailableProtocolMassModificationProtocolException;
	}

	@Override
	public Class<?> getExpectedDeselectAvailableProtocolMassModificationProtocolException() {
		return expectedDeselectAvailableProtocolMassModificationProtocolException;
	}

	@Override
	public Class<?> getExpectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException() {
		return expectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException;
	}

	@Override
	public Class<?> getExpectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException() {
		return expectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException;
	}

	@Override
	public Class<?> getExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException() {
		return expectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException;
	}

	@Override
	public Class<?> getExpectedProtocolModificationDescriptorCreationException() {
		return expectedProtocolModificationDescriptorCreationException;
	}

	@Override
	public Class<?> getExpectedRollbackAvailableProtocolMassModificationProtocolTransactionException() {
		return expectedRollbackAvailableProtocolMassModificationProtocolTransactionException;
	}
}
