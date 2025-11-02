package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol mass operation expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/19/2023 2:43 PM
 */
public class BCcProtocolMassOperationExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolMassOperationExpectedExceptions {

	private final Class<?> expectedProtocolMassOperationExecutionDataException;
	private final Class<?> expectedProtocolMassOperationExecutionException;
	private final Class<?> expectedProtocolMassOperationsExecutionException;
	private final Class<?> expectedProtocolMassOperationsUpdatingException;
	private final Class<?> expectedProtocolMassOperationRejectionException;
	private final Class<?> expectedProtocolOperationDescriptorMessageListException;
	private final Class<?> expectedProtocolMassOperationMarkAsReadyForExecutionException;
	private final Class<?> expectedProtocolMassOperationUnmarkAsReadyForExecutionException;
	private final Class<?> expectedScheduledProtocolMassOperationExecutionCancellingException;

	/**
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolMassOperationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolMassOperationExecutionDataException = aExceptionClass;
		expectedProtocolMassOperationExecutionException = aExceptionClass;
		expectedProtocolMassOperationsExecutionException = aExceptionClass;
		expectedProtocolMassOperationsUpdatingException = aExceptionClass;
		expectedProtocolMassOperationRejectionException = aExceptionClass;
		expectedProtocolOperationDescriptorMessageListException = aExceptionClass;
		expectedProtocolMassOperationMarkAsReadyForExecutionException = aExceptionClass;
		expectedProtocolMassOperationUnmarkAsReadyForExecutionException = aExceptionClass;
		expectedScheduledProtocolMassOperationExecutionCancellingException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcProtocolMassOperationExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view exception class
	 * @param aBrowseExportExceptionClass browse export exception class
	 * @param aViewDetailExceptionClass view detail exception class
	 * @param aCreationExceptionClass creation exception class
	 * @param aModificationExceptionClass modification exception class
	 * @param aDeletionExceptionClass delete exception class
	 * @param aExpectedProtocolMassOperationExecutionDataException exception class
	 * @param aExpectedProtocolMassOperationExecutionException exception class
	 * @param aExpectedProtocolMassOperationsExecutionException exception class
	 * @param aExpectedProtocolMassOperationsUpdatingException exception class
	 * @param aExpectedProtocolMassOperationRejectionException exception class
	 * @param aExpectedProtocolOperationDescriptorMessageListException exception class
	 * @param aExpectedProtocolMassOperationMarkAsReadyForExecutionException exception class
	 * @param aExpectedProtocolMassOperationUnmarkAsReadyForExecutionException exception class
	 * @param aExpectedScheduledProtocolMassOperationExecutionCancellingException exception class
	 */
	public BCcProtocolMassOperationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolMassOperationExecutionDataException,
			Class<?> aExpectedProtocolMassOperationExecutionException,
			Class<?> aExpectedProtocolMassOperationsExecutionException,
			Class<?> aExpectedProtocolMassOperationsUpdatingException,
			Class<?> aExpectedProtocolMassOperationRejectionException,
			Class<?> aExpectedProtocolOperationDescriptorMessageListException,
			Class<?> aExpectedProtocolMassOperationMarkAsReadyForExecutionException,
			Class<?> aExpectedProtocolMassOperationUnmarkAsReadyForExecutionException,
			Class<?> aExpectedScheduledProtocolMassOperationExecutionCancellingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolMassOperationExecutionDataException = aExpectedProtocolMassOperationExecutionDataException;
		expectedProtocolMassOperationExecutionException = aExpectedProtocolMassOperationExecutionException;
		expectedProtocolMassOperationsExecutionException = aExpectedProtocolMassOperationsExecutionException;
		expectedProtocolMassOperationsUpdatingException = aExpectedProtocolMassOperationsUpdatingException;
		expectedProtocolMassOperationRejectionException = aExpectedProtocolMassOperationRejectionException;
		expectedProtocolOperationDescriptorMessageListException = aExpectedProtocolOperationDescriptorMessageListException;
		expectedProtocolMassOperationMarkAsReadyForExecutionException = aExpectedProtocolMassOperationMarkAsReadyForExecutionException;
		expectedProtocolMassOperationUnmarkAsReadyForExecutionException = aExpectedProtocolMassOperationUnmarkAsReadyForExecutionException;
		expectedScheduledProtocolMassOperationExecutionCancellingException = aExpectedScheduledProtocolMassOperationExecutionCancellingException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationExecutionDataException() {
		return expectedProtocolMassOperationExecutionDataException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationExecutionException() {
		return expectedProtocolMassOperationExecutionException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationsExecutionException() {
		return expectedProtocolMassOperationsExecutionException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationsUpdatingException() {
		return expectedProtocolMassOperationsUpdatingException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationRejectionException() {
		return expectedProtocolMassOperationRejectionException;
	}

	@Override
	public Class<?> getExpectedProtocolOperationDescriptorMessageListException() {
		return expectedProtocolOperationDescriptorMessageListException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationMarkAsReadyForExecutionException() {
		return expectedProtocolMassOperationMarkAsReadyForExecutionException;
	}

	@Override
	public Class<?> getExpectedProtocolMassOperationUnmarkAsReadyForExecutionException() {
		return expectedProtocolMassOperationUnmarkAsReadyForExecutionException;
	}

	@Override
	public Class<?> getExpectedScheduledProtocolMassOperationExecutionCancellingException() {
		return expectedScheduledProtocolMassOperationExecutionCancellingException;
	}

}
