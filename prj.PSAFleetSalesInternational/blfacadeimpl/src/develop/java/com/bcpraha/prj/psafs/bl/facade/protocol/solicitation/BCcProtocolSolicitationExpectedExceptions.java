package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol solicitation expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:42
 */
public class BCcProtocolSolicitationExpectedExceptions implements BCiProtocolSolicitationExpectedExceptions {

	private final Class<?> expectedProtocolSolicitationDataForNewViewingException;
	private final Class<?> expectedProtocolSolicitationDataApplyingException;
	private final Class<?> expectedProtocolSolicitationCarModelDataApplyingException;
	private final Class<?> expectedProtocolSolicitationCarPoolViewingException;
	private final Class<?> expectedProtocolSolicitationCarPoolModificationException;
	private final Class<?> expectedProtocolSolicitationCarModelBrowseViewingException;
	private final Class<?> expectedProtocolSolicitationRequestedCarModelCarCountModificationException;
	private final Class<?> expectedProtocolSolicitationRequestedCarModelDiscountModificationException;
	private final Class<?> expectedProtocolSolicitationRequestedCarModelCommentModificationException;

	/**
	 * @param aExpectedException exception
	 */
	public BCcProtocolSolicitationExpectedExceptions(
			Class<?> aExpectedException) {
		expectedProtocolSolicitationDataForNewViewingException = aExpectedException;
		expectedProtocolSolicitationCarModelDataApplyingException = aExpectedException;
		expectedProtocolSolicitationDataApplyingException = aExpectedException;
		expectedProtocolSolicitationCarPoolViewingException = aExpectedException;
		expectedProtocolSolicitationCarPoolModificationException = aExpectedException;
		expectedProtocolSolicitationCarModelBrowseViewingException = aExpectedException;
		expectedProtocolSolicitationRequestedCarModelCarCountModificationException = aExpectedException;
		expectedProtocolSolicitationRequestedCarModelDiscountModificationException = aExpectedException;
		expectedProtocolSolicitationRequestedCarModelCommentModificationException = aExpectedException;
	}

	/**
	 * @param aExpectedProtocolSolicitationDataForNewViewingException exception
	 * @param aExpectedProtocolSolicitationDataApplyingException exception
	 * @param aExpectedProtocolSolicitationCarModelDataApplyingException exception
	 * @param aExpectedProtocolSolicitationCarPoolViewingException exception
	 * @param aExpectedProtocolSolicitationCarPoolModificationException exception
	 * @param aExpectedProtocolSolicitationCarModelBrowseViewingException exception
	 * @param aExpectedProtocolSolicitationCarModelCarCountModificationException exception
	 * @param aExpectedProtocolSolicitationCarModelDiscountModificationException exception
	 * @param aExpectedProtocolSolicitationCarModelCommentModificationException exception
	 */
	public BCcProtocolSolicitationExpectedExceptions(
			Class<?> aExpectedProtocolSolicitationDataForNewViewingException,
			Class<?> aExpectedProtocolSolicitationDataApplyingException,
			Class<?> aExpectedProtocolSolicitationCarModelDataApplyingException,
			Class<?> aExpectedProtocolSolicitationCarPoolViewingException,
			Class<?> aExpectedProtocolSolicitationCarPoolModificationException,
			Class<?> aExpectedProtocolSolicitationCarModelBrowseViewingException,
			Class<?> aExpectedProtocolSolicitationCarModelCarCountModificationException,
			Class<?> aExpectedProtocolSolicitationCarModelDiscountModificationException,
			Class<?> aExpectedProtocolSolicitationCarModelCommentModificationException) {
		expectedProtocolSolicitationDataForNewViewingException = aExpectedProtocolSolicitationDataForNewViewingException;
		expectedProtocolSolicitationDataApplyingException = aExpectedProtocolSolicitationDataApplyingException;
		expectedProtocolSolicitationCarModelDataApplyingException = aExpectedProtocolSolicitationCarModelDataApplyingException;
		expectedProtocolSolicitationCarPoolViewingException = aExpectedProtocolSolicitationCarPoolViewingException;
		expectedProtocolSolicitationCarPoolModificationException = aExpectedProtocolSolicitationCarPoolModificationException;
		expectedProtocolSolicitationCarModelBrowseViewingException = aExpectedProtocolSolicitationCarModelBrowseViewingException;
		expectedProtocolSolicitationRequestedCarModelCarCountModificationException = aExpectedProtocolSolicitationCarModelCarCountModificationException;
		expectedProtocolSolicitationRequestedCarModelDiscountModificationException = aExpectedProtocolSolicitationCarModelDiscountModificationException;
		expectedProtocolSolicitationRequestedCarModelCommentModificationException = aExpectedProtocolSolicitationCarModelCommentModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationDataForNewViewingException() {
		return expectedProtocolSolicitationDataForNewViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationDataApplyingException() {
		return expectedProtocolSolicitationDataApplyingException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationCarModelDataApplyingException() {
		return expectedProtocolSolicitationCarModelDataApplyingException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationCarPoolViewingException() {
		return expectedProtocolSolicitationCarPoolViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationCarPoolModificationException() {
		return expectedProtocolSolicitationCarPoolModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationCarModelBrowseViewingException() {
		return expectedProtocolSolicitationCarModelBrowseViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationRequestedCarModelCarCountModificationException() {
		return expectedProtocolSolicitationRequestedCarModelCarCountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationRequestedCarModelDiscountModificationException() {
		return expectedProtocolSolicitationRequestedCarModelDiscountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolSolicitationRequestedCarModelCommentModificationException() {
		return expectedProtocolSolicitationRequestedCarModelCommentModificationException;
	}
}
