package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:01
 */
public class BCcFinancialApprovalExpectedExceptions extends BCcExpectedExceptions implements BCiFinancialApprovalExpectedExceptions {

	private final Class<?> expectedFinancialApprovalAuthorizationOverviewViewingException;
	private final Class<?> expectedFinancialApprovalAuthorizationGroupsFindingException;
	private final Class<?> expectedFinancialApprovalReportGenerationException;
	private final Class<?> expectedFinancialApprovalDetailForNewViewingException;
	private final Class<?> expectedFinancialApprovalBaseDataViewingException;
	private final Class<?> expectedFinancialApprovalValidationException;
	private final Class<?> expectedFinancialApprovalStateModificationException;
	private final Class<?> expectedGetAvailableMandantListException;
	private final Class<?> expectedGetAvailableResponsibleUserListException;
	private final Class<?> expectedGetAvailableFinancialApprovalSalesTypeListException;
	private final Class<?> expectedGetAvailableFinancialApprovalGroupListException;
	private final Class<?> expectedGetAvailableProtocolFinancingTypeListException;
	private final Class<?> expectedGetAvailableFinancialApprovalCustomerCategoryListException;
	private final Class<?> expectedGetAvailableFinancialApprovalCarSegmentListException;
	private final Class<?> expectedGetAvailableFilterMarketNameListException;

	private final Class<?> expectedGetAvailableFilterMandantListException;

	/**
	 * @param aExceptionClass ...
	 */
	public BCcFinancialApprovalExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedFinancialApprovalAuthorizationOverviewViewingException = aExceptionClass;
		expectedFinancialApprovalAuthorizationGroupsFindingException = aExceptionClass;
		expectedFinancialApprovalReportGenerationException = aExceptionClass;
		expectedFinancialApprovalDetailForNewViewingException = aExceptionClass;
		expectedFinancialApprovalBaseDataViewingException = aExceptionClass;
		expectedFinancialApprovalValidationException = aExceptionClass;
		expectedFinancialApprovalStateModificationException = aExceptionClass;
		expectedGetAvailableMandantListException = aExceptionClass;
		expectedGetAvailableResponsibleUserListException = aExceptionClass;
		expectedGetAvailableFinancialApprovalSalesTypeListException = aExceptionClass;
		expectedGetAvailableFinancialApprovalGroupListException = aExceptionClass;
		expectedGetAvailableProtocolFinancingTypeListException = aExceptionClass;
		expectedGetAvailableFinancialApprovalCustomerCategoryListException = aExceptionClass;
		expectedGetAvailableFinancialApprovalCarSegmentListException = aExceptionClass;
		expectedGetAvailableFilterMarketNameListException = aExceptionClass;
		expectedGetAvailableFilterMandantListException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass ...
	 * @param aBrowseExportExceptionClass ...
	 * @param aViewDetailExceptionClass ...
	 * @param aCreationExceptionClass ...
	 * @param aModificationExceptionClass ...
	 * @param aDeletionExceptionClass ...
	 * @param aExpectedFinancialApprovalAuthorizationOverviewViewingException ...
	 * @param aExpectedFinancialApprovalAuthorizationGroupsFindingException ...
	 * @param aExpectedFinancialApprovalReportGenerationException ...
	 * @param aExpectedFinancialApprovalDetailForNewViewingException ...
	 * @param aExpectedFinancialApprovalBaseDataViewingException ...
	 * @param aExpectedFinancialApprovalValidationException ...
	 * @param aExpectedFinancialApprovalStateModificationException ...
	 * @param aExpectedGetAvailableMandantListException ...
	 * @param aExpectedGetAvailableResponsibleUserListException ...
	 * @param aExpectedGetAvailableFinancialApprovalSalesTypeListException ...
	 * @param aExpectedGetAvailableFinancialApprovalGroupListException ...
	 * @param aExpectedGetAvailableProtocolFinancingTypeListException ...
	 * @param aExpectedGetAvailableFinancialApprovalCustomerCategoryListException ...
	 * @param aExpectedGetAvailableFinancialApprovalCarSegmentListException ...
	 * @param aExpectedGetAvailableFilterMarketNameListException ...
	 * @param aExpectedGetAvailableFilterMandantListException ...
	 */
	public BCcFinancialApprovalExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedFinancialApprovalAuthorizationOverviewViewingException,
			Class<?> aExpectedFinancialApprovalAuthorizationGroupsFindingException,
			Class<?> aExpectedFinancialApprovalReportGenerationException,
			Class<?> aExpectedFinancialApprovalDetailForNewViewingException,
			Class<?> aExpectedFinancialApprovalBaseDataViewingException,
			Class<?> aExpectedFinancialApprovalValidationException,
			Class<?> aExpectedFinancialApprovalStateModificationException,
			Class<?> aExpectedGetAvailableMandantListException,
			Class<?> aExpectedGetAvailableResponsibleUserListException,
			Class<?> aExpectedGetAvailableFinancialApprovalSalesTypeListException,
			Class<?> aExpectedGetAvailableFinancialApprovalGroupListException,
			Class<?> aExpectedGetAvailableProtocolFinancingTypeListException,
			Class<?> aExpectedGetAvailableFinancialApprovalCustomerCategoryListException,
			Class<?> aExpectedGetAvailableFinancialApprovalCarSegmentListException,
			Class<?> aExpectedGetAvailableFilterMarketNameListException,
			Class<?> aExpectedGetAvailableFilterMandantListException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedFinancialApprovalAuthorizationOverviewViewingException = aExpectedFinancialApprovalAuthorizationOverviewViewingException;
		expectedFinancialApprovalAuthorizationGroupsFindingException = aExpectedFinancialApprovalAuthorizationGroupsFindingException;
		expectedFinancialApprovalReportGenerationException = aExpectedFinancialApprovalReportGenerationException;
		expectedFinancialApprovalDetailForNewViewingException = aExpectedFinancialApprovalDetailForNewViewingException;
		expectedFinancialApprovalBaseDataViewingException = aExpectedFinancialApprovalBaseDataViewingException;
		expectedFinancialApprovalValidationException = aExpectedFinancialApprovalValidationException;
		expectedFinancialApprovalStateModificationException = aExpectedFinancialApprovalStateModificationException;
		expectedGetAvailableMandantListException = aExpectedGetAvailableMandantListException;
		expectedGetAvailableResponsibleUserListException = aExpectedGetAvailableResponsibleUserListException;
		expectedGetAvailableFinancialApprovalSalesTypeListException = aExpectedGetAvailableFinancialApprovalSalesTypeListException;
		expectedGetAvailableFinancialApprovalGroupListException = aExpectedGetAvailableFinancialApprovalGroupListException;
		expectedGetAvailableProtocolFinancingTypeListException = aExpectedGetAvailableProtocolFinancingTypeListException;
		expectedGetAvailableFinancialApprovalCustomerCategoryListException = aExpectedGetAvailableFinancialApprovalCustomerCategoryListException;
		expectedGetAvailableFinancialApprovalCarSegmentListException = aExpectedGetAvailableFinancialApprovalCarSegmentListException;
		expectedGetAvailableFilterMarketNameListException = aExpectedGetAvailableFilterMarketNameListException;
		expectedGetAvailableFilterMandantListException = aExpectedGetAvailableFilterMandantListException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationOverviewViewingException() {
		return expectedFinancialApprovalAuthorizationOverviewViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalAuthorizationGroupsFindingException() {
		return expectedFinancialApprovalAuthorizationGroupsFindingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalReportGenerationException() {
		return expectedFinancialApprovalReportGenerationException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalDetailForNewViewingException() {
		return expectedFinancialApprovalDetailForNewViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalBaseDataViewingException() {
		return expectedFinancialApprovalBaseDataViewingException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalValidationException() {
		return expectedFinancialApprovalValidationException;
	}

	@Override
	public Class<?> getExpectedFinancialApprovalStateModificationException() {
		return expectedFinancialApprovalStateModificationException;
	}

	@Override
	public Class<?> getExpectedGetAvailableMandantListException() {
		return expectedGetAvailableMandantListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableResponsibleUserListException() {
		return expectedGetAvailableResponsibleUserListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFinancialApprovalSalesTypeListException() {
		return expectedGetAvailableFinancialApprovalSalesTypeListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFinancialApprovalGroupListException() {
		return expectedGetAvailableFinancialApprovalGroupListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableProtocolFinancingTypeListException() {
		return expectedGetAvailableProtocolFinancingTypeListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFinancialApprovalCustomerCategoryListException() {
		return expectedGetAvailableFinancialApprovalCustomerCategoryListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFinancialApprovalCarSegmentListException() {
		return expectedGetAvailableFinancialApprovalCarSegmentListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFilterMarketNameListException() {
		return expectedGetAvailableFilterMarketNameListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableFilterMandantListException() {
		return expectedGetAvailableFilterMandantListException;
	}
}
