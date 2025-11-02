package com.bcpraha.prj.psafs.bl.facade.protocol.request;

/**
 * <p>
 * Title: {@link BCcProtocolRequestAssignmentExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol request assignment expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2021 13:07
 */
public class BCcProtocolRequestAssignmentExpectedExceptions implements BCiProtocolRequestAssignmentExpectedExceptions {

	private final Class<?> expectedProtocolRequestAssignmentViewingException;
	private final Class<?> expectedProtocolRequestAssignmentModificationException;

	/**
	 * @param aExpectedException expected exception
	 */
	public BCcProtocolRequestAssignmentExpectedExceptions(Class<?> aExpectedException) {
		expectedProtocolRequestAssignmentViewingException = aExpectedException;
		expectedProtocolRequestAssignmentModificationException = aExpectedException;
	}

	/**
	 * @param aExpectedProtocolRequestAssignmentViewingException exception
	 * @param aExpectedProtocolRequestAssignmentModificationException exception
	 */
	public BCcProtocolRequestAssignmentExpectedExceptions(
			Class<?> aExpectedProtocolRequestAssignmentViewingException,
			Class<?> aExpectedProtocolRequestAssignmentModificationException) {
		expectedProtocolRequestAssignmentViewingException = aExpectedProtocolRequestAssignmentViewingException;
		expectedProtocolRequestAssignmentModificationException = aExpectedProtocolRequestAssignmentModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestAssignmentViewingException() {
		return expectedProtocolRequestAssignmentViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestAssignmentModificationException() {
		return expectedProtocolRequestAssignmentModificationException;
	}
}
