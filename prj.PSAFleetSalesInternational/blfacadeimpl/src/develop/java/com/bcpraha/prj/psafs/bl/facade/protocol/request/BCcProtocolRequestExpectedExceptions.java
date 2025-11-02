package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolRequestExpectedExceptions}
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
 * @date 11/20/2020 10:30 AM
 */
public class BCcProtocolRequestExpectedExceptions extends BCcExpectedExceptions implements BCiProtocolRequestExpectedExceptions {

	private final Class<?> expectedProtocolRequestPortletViewingException;
	private final Class<?> expectedProtocolRequestResponsibilityPortletViewingException;
	private final Class<?> expectedProtocolRequestDataViewingException;
	private final Class<?> expectedGetProtocolRequestDetailException;
	private final Class<?> expectedProtocolRequestValidSinceModificationException;
	private final Class<?> expectedProtocolRequestStateModificationException;
	private final Class<?> expectedProtocolRequestResponsibleUserGroupModificationException;
	private final Class<?> expectedProtocolRequestFinancingTypeModificationException;
	private final Class<?> expectedGetAvailableFilterMarketNameListException;
	private final Class<?> expectedGetAvailableFilterMandantListException;
	private final Class<?> expectedGetAvailableFilterProtocolTypeNameListException;
	private final Class<?> expectedProtocolRequestProtocolDataViewingException;
	private final Class<?> expectedProtocolRequestProtocolDataModificationException;
	private final Class<?> expectedProtocolRequestSolicitationScoringAdoptionException;
	private final Class<?> expectedProtocolRequestSolicitationCarPoolTotalCountModificationException;

	/**
	 * Constructs {@link BCcProtocolRequestExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolRequestExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolRequestPortletViewingException = aExceptionClass;
		expectedProtocolRequestResponsibilityPortletViewingException = aExceptionClass;
		expectedProtocolRequestDataViewingException = aExceptionClass;
		expectedGetProtocolRequestDetailException = aExceptionClass;
		expectedProtocolRequestValidSinceModificationException = aExceptionClass;
		expectedProtocolRequestStateModificationException = aExceptionClass;
		expectedProtocolRequestResponsibleUserGroupModificationException = aExceptionClass;
		expectedProtocolRequestFinancingTypeModificationException = aExceptionClass;
		expectedGetAvailableFilterMarketNameListException = aExceptionClass;
		expectedGetAvailableFilterMandantListException = aExceptionClass;
		expectedGetAvailableFilterProtocolTypeNameListException = aExceptionClass;
		expectedProtocolRequestProtocolDataViewingException = aExceptionClass;
		expectedProtocolRequestProtocolDataModificationException = aExceptionClass;
		expectedProtocolRequestSolicitationScoringAdoptionException = aExceptionClass;
		expectedProtocolRequestSolicitationCarPoolTotalCountModificationException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolRequestPortletViewingException exception class
	 * @param aExpectedProtocolRequestResponsibilityPortletViewingException exception class
	 * @param aExpectedProtocolRequestDataViewingException exception class
	 * @param aExpectedGetProtocolRequestDetailException exception class
	 * @param aExpectedProtocolRequestValidSinceModificationException exception class
	 * @param aExpectedProtocolRequestStateModificationException exception class
	 * @param aExpectedProtocolRequestResponsibleUserGroupModificationException exception class
	 * @param aExpectedProtocolRequestFinancingTypeModificationException exception class
	 * @param aExpectedGetAvailableFilterMarketNameListException exception class
	 * @param aExpectedGetAvailableFilterMandantListException exception class
	 * @param aExpectedGetAvailableFilterProtocolTypeNameListException exception class
	 * @param aExpectedProtocolRequestProtocolDataViewingException exception class
	 * @param aExpectedProtocolRequestProtocolDataModificationException exception class
	 * @param aExpectedProtocolRequestSolicitationScoringAdoptionException exception class
	 * @param aExpectedProtocolRequestSolicitationCarPoolTotalCountModificationException exception class
	 */
	public BCcProtocolRequestExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolRequestPortletViewingException,
			Class<?> aExpectedProtocolRequestResponsibilityPortletViewingException,
			Class<?> aExpectedProtocolRequestDataViewingException,
			Class<?> aExpectedGetProtocolRequestDetailException,
			Class<?> aExpectedProtocolRequestValidSinceModificationException,
			Class<?> aExpectedProtocolRequestStateModificationException,
			Class<?> aExpectedProtocolRequestResponsibleUserGroupModificationException,
			Class<?> aExpectedProtocolRequestFinancingTypeModificationException,
			Class<?> aExpectedGetAvailableFilterMarketNameListException,
			Class<?> aExpectedGetAvailableFilterMandantListException,
			Class<?> aExpectedGetAvailableFilterProtocolTypeNameListException,
			Class<?> aExpectedProtocolRequestProtocolDataViewingException,
			Class<?> aExpectedProtocolRequestProtocolDataModificationException,
			Class<?> aExpectedProtocolRequestSolicitationScoringAdoptionException,
			Class<?> aExpectedProtocolRequestSolicitationCarPoolTotalCountModificationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolRequestPortletViewingException = aExpectedProtocolRequestPortletViewingException;
		expectedProtocolRequestResponsibilityPortletViewingException = aExpectedProtocolRequestResponsibilityPortletViewingException;
		expectedProtocolRequestDataViewingException = aExpectedProtocolRequestDataViewingException;
		expectedGetProtocolRequestDetailException = aExpectedGetProtocolRequestDetailException;
		expectedProtocolRequestValidSinceModificationException = aExpectedProtocolRequestValidSinceModificationException;
		expectedProtocolRequestStateModificationException = aExpectedProtocolRequestStateModificationException;
		expectedProtocolRequestResponsibleUserGroupModificationException = aExpectedProtocolRequestResponsibleUserGroupModificationException;
		expectedProtocolRequestFinancingTypeModificationException = aExpectedProtocolRequestFinancingTypeModificationException;
		expectedGetAvailableFilterMarketNameListException = aExpectedGetAvailableFilterMarketNameListException;
		expectedGetAvailableFilterMandantListException = aExpectedGetAvailableFilterMandantListException;
		expectedGetAvailableFilterProtocolTypeNameListException = aExpectedGetAvailableFilterProtocolTypeNameListException;
		expectedProtocolRequestProtocolDataViewingException = aExpectedProtocolRequestProtocolDataViewingException;
		expectedProtocolRequestProtocolDataModificationException = aExpectedProtocolRequestProtocolDataModificationException;
		expectedProtocolRequestSolicitationScoringAdoptionException = aExpectedProtocolRequestSolicitationScoringAdoptionException;
		expectedProtocolRequestSolicitationCarPoolTotalCountModificationException = aExpectedProtocolRequestSolicitationCarPoolTotalCountModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestPortletViewingException() {
		return expectedProtocolRequestPortletViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestResponsibilityPortletViewingException() {
		return expectedProtocolRequestResponsibilityPortletViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestDataViewingException() {
		return expectedProtocolRequestDataViewingException;
	}

	@Override
	public Class<?> getExpectedGetProtocolRequestDetailException() {
		return expectedGetProtocolRequestDetailException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestValidSinceModificationException() {
		return expectedProtocolRequestValidSinceModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestStateModificationException() {
		return expectedProtocolRequestStateModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestResponsibleUserGroupModificationException() {
		return expectedProtocolRequestResponsibleUserGroupModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestFinancingTypeModificationException() {
		return expectedProtocolRequestFinancingTypeModificationException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFilterMarketNameListException() {
		return expectedGetAvailableFilterMarketNameListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFilterMandantListException() {
		return expectedGetAvailableFilterMandantListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFilterProtocolTypeNameListException() {
		return expectedGetAvailableFilterProtocolTypeNameListException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestProtocolDataViewingException() {
		return expectedProtocolRequestProtocolDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestProtocolDataModificationException() {
		return expectedProtocolRequestProtocolDataModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestSolicitationScoringAdoptionException() {
		return expectedProtocolRequestSolicitationScoringAdoptionException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestSolicitationCarPoolTotalCountModificationException() {
		return expectedProtocolRequestSolicitationCarPoolTotalCountModificationException;
	}
}
