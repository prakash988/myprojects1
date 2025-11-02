package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolRequestExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol request expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 10:18 AM
 */
public interface BCiProtocolRequestExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol request view portlet exception
	 */
	Class<?> getExpectedProtocolRequestPortletViewingException();

	/**
	 * @return expected protocol request responsibility view portlet exception
	 */
	Class<?> getExpectedProtocolRequestResponsibilityPortletViewingException();

	/**
	 * @return expected protocol request data viewing exception
	 */
	Class<?> getExpectedProtocolRequestDataViewingException();

	/**
	 * @return expected get protocol request detail exception
	 */
	Class<?> getExpectedGetProtocolRequestDetailException();

	/**
	 * @return expected protocol request valid since modification exception
	 */
	Class<?> getExpectedProtocolRequestValidSinceModificationException();

	/**
	 * @return expected protocol request state modification exception
	 */
	Class<?> getExpectedProtocolRequestStateModificationException();

	/**
	 * @return expected protocol request responsible user modification exception
	 */
	Class<?> getExpectedProtocolRequestResponsibleUserGroupModificationException();

	/**
	 * @return expected protocol request financing type modification exception
	 */
	Class<?> getExpectedProtocolRequestFinancingTypeModificationException();

	/**
	 * @return expected get available filter market name list exception
	 */
	Class<?> getExpectedGetAvailableFilterMarketNameListException();

	/**
	 * @return expected get available filter mandant list exception
	 */
	Class<?> getExpectedGetAvailableFilterMandantListException();

	/**
	 * @return expected get available filter protocol type name list exception
	 */
	Class<?> getExpectedGetAvailableFilterProtocolTypeNameListException();

	/**
	 * @return expected protocol request protocol data viewing exception
	 */
	Class<?> getExpectedProtocolRequestProtocolDataViewingException();

	/**
	 * @return expected protocol request protocol data modification exception
	 */
	Class<?> getExpectedProtocolRequestProtocolDataModificationException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolRequestSolicitationScoringAdoptionException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedProtocolRequestSolicitationCarPoolTotalCountModificationException();

}
