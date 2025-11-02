package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationExpectedExceptions}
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
 * @author simon.kohout
 * @date 13.06.2023 12:35
 */
public interface BCiProtocolMassOperationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationExecutionDataException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationExecutionException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationsExecutionException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationsUpdatingException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationRejectionException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolOperationDescriptorMessageListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationMarkAsReadyForExecutionException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolMassOperationUnmarkAsReadyForExecutionException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedScheduledProtocolMassOperationExecutionCancellingException();
}
