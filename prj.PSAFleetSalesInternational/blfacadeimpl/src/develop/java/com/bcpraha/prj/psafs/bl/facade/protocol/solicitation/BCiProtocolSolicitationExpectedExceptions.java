package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:38
 */
public interface BCiProtocolSolicitationExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?> getExpectedProtocolSolicitationDataForNewViewingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedProtocolSolicitationDataApplyingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedProtocolSolicitationCarModelDataApplyingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedProtocolSolicitationCarPoolViewingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedProtocolSolicitationCarPoolModificationException();

	/**
	 * @return protocol solicitation car model browse viewing
	 */
	Class<?> getExpectedProtocolSolicitationCarModelBrowseViewingException();

	/**
	 * @return protocol solicitation data modification exception
	 */
	Class<?> getExpectedProtocolSolicitationRequestedCarModelCarCountModificationException();

	/**
	 * @return protocol solicitation data modification exception
	 */
	Class<?> getExpectedProtocolSolicitationRequestedCarModelDiscountModificationException();

	/**
	 * @return protocol solicitation data modification exception
	 */
	Class<?> getExpectedProtocolSolicitationRequestedCarModelCommentModificationException();
}
