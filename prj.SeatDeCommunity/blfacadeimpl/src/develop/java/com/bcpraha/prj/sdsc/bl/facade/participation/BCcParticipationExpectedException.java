package com.bcpraha.prj.sdsc.bl.facade.participation;

/**
 * <p>
 * Title: {@link BCcParticipationExpectedException}
 * </p>
 * <p>
 * Description: Participation expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2019 15:38
 */
public class BCcParticipationExpectedException implements BCiParticipationExpectedException {

	private final Class<?> expectedParticipationViewModificationException;
	private final Class<?> expectedTocUserAgreementViewException;
	private final Class<?> expectedTocUserSummaryViewException;
	private final Class<?> expectedSalesmanRegistrationException;
	private final Class<?> expectedTocAcceptanceException;
	private final Class<?> expectedTocRejectionException;
	private final Class<?> expectedSalesCompetitionEmailModificationException;
	private final Class<?> expectedDealerParticipationViewConfigurationModificationException;
	private final Class<?> expectedTocDealerAgreementViewException;
	private final Class<?> expectedDealerTermOfConditionsAcceptingException;
	private final Class<?> expectedDealerTermOfConditionsRejectionException;
	private final Class<?> expectedUserListReportException;
	private final Class<?> expectedUserListViewModificationException;
	private final Class<?> expectedUserBrowseViewException;
	private final Class<?> expectedUserBrowseExportException;

	/**
	 * @param aExpectedParticipationViewModificationException exception
	 * @param aExpectedTocUserAgreementViewException exception
	 * @param aExpectedTocUserSummaryViewException exception
	 * @param aExpectedSalesmanRegistrationException exception
	 * @param aExpectedTocAcceptanceException exception
	 * @param aExpectedTocRejectionException exception
	 * @param aExpectedSalesCompetitionEmailModificationException exception
	 * @param aExpectedDealerParticipationViewConfigurationModificationException exception
	 * @param aExpectedTocDealerAgreementViewException exception
	 * @param aExpectedDealerTermOfConditionsAcceptingException exception
	 * @param aExpectedDealerTermOfConditionsRejectionException exception
	 * @param aExpectedUserListReportException expected user list report exception.
	 * @param aExpectedUserListViewModificationException expected user list view modification exception.
	 * @param aExpectedUserBrowseViewException expected user browser view exception.
	 * @param aExpectedUserBrowseExportException expected user browse export exception.
	 */
	public BCcParticipationExpectedException(
			Class<?> aExpectedParticipationViewModificationException,
			Class<?> aExpectedTocUserAgreementViewException,
			Class<?> aExpectedTocUserSummaryViewException,
			Class<?> aExpectedSalesmanRegistrationException,
			Class<?> aExpectedTocAcceptanceException,
			Class<?> aExpectedTocRejectionException,
			Class<?> aExpectedSalesCompetitionEmailModificationException,
			Class<?> aExpectedDealerParticipationViewConfigurationModificationException,
			Class<?> aExpectedTocDealerAgreementViewException,
			Class<?> aExpectedDealerTermOfConditionsAcceptingException,
			Class<?> aExpectedDealerTermOfConditionsRejectionException,
			Class<?> aExpectedUserListReportException,
			Class<?> aExpectedUserListViewModificationException,
			Class<?> aExpectedUserBrowseViewException,
			Class<?> aExpectedUserBrowseExportException) {
		expectedParticipationViewModificationException = aExpectedParticipationViewModificationException;
		expectedTocUserAgreementViewException = aExpectedTocUserAgreementViewException;
		expectedTocUserSummaryViewException = aExpectedTocUserSummaryViewException;
		expectedSalesmanRegistrationException = aExpectedSalesmanRegistrationException;
		expectedTocAcceptanceException = aExpectedTocAcceptanceException;
		expectedTocRejectionException = aExpectedTocRejectionException;
		expectedSalesCompetitionEmailModificationException = aExpectedSalesCompetitionEmailModificationException;
		expectedDealerParticipationViewConfigurationModificationException = aExpectedDealerParticipationViewConfigurationModificationException;
		expectedTocDealerAgreementViewException = aExpectedTocDealerAgreementViewException;
		expectedDealerTermOfConditionsAcceptingException = aExpectedDealerTermOfConditionsAcceptingException;
		expectedDealerTermOfConditionsRejectionException = aExpectedDealerTermOfConditionsRejectionException;
		expectedUserListReportException = aExpectedUserListReportException;
		expectedUserListViewModificationException = aExpectedUserListViewModificationException;
		expectedUserBrowseViewException = aExpectedUserBrowseViewException;
		expectedUserBrowseExportException = aExpectedUserBrowseExportException;
	}

	/**
	 * @param aExpectedException expected exception
	 */
	public BCcParticipationExpectedException(Class<?> aExpectedException) {
		expectedParticipationViewModificationException = aExpectedException;
		expectedTocUserAgreementViewException = aExpectedException;
		expectedTocUserSummaryViewException = aExpectedException;
		expectedSalesmanRegistrationException = aExpectedException;
		expectedTocAcceptanceException = aExpectedException;
		expectedTocRejectionException = aExpectedException;
		expectedSalesCompetitionEmailModificationException = aExpectedException;
		expectedDealerParticipationViewConfigurationModificationException = aExpectedException;
		expectedTocDealerAgreementViewException = aExpectedException;
		expectedDealerTermOfConditionsAcceptingException = aExpectedException;
		expectedDealerTermOfConditionsRejectionException = aExpectedException;
		expectedUserListReportException = aExpectedException;
		expectedUserListViewModificationException = aExpectedException;
		expectedUserBrowseViewException = aExpectedException;
		expectedUserBrowseExportException = aExpectedException;
	}

	@Override
	public Class<?> getExpectedParticipationViewModificationException() {
		return expectedParticipationViewModificationException;
	}

	@Override
	public Class<?> getExpectedTocUserAgreementViewException() {
		return expectedTocUserAgreementViewException;
	}

	@Override
	public Class<?> getExpectedTocUserSummaryViewException() {
		return expectedTocUserSummaryViewException;
	}

	@Override
	public Class<?> getExpectedSalesmanRegistrationException() {
		return expectedSalesmanRegistrationException;
	}

	@Override
	public Class<?> getExpectedTocAcceptanceException() {
		return expectedTocAcceptanceException;
	}

	@Override
	public Class<?> getExpectedTocRejectionException() {
		return expectedTocRejectionException;
	}

	@Override
	public Class<?> getExpectedUserListReportException() {
		return expectedUserListReportException;
	}

	@Override
	public Class<?> getExpectedSalesCompetitionEmailModificationException() {
		return expectedSalesCompetitionEmailModificationException;
	}

	@Override
	public Class<?> getExpectedDealerParticipationViewConfigurationModificationException() {
		return expectedDealerParticipationViewConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedTocDealerAgreementViewException() {
		return expectedTocDealerAgreementViewException;
	}

	@Override
	public Class<?> getExpectedDealerTermOfConditionsAcceptingException() {
		return expectedDealerTermOfConditionsAcceptingException;
	}

	@Override
	public Class<?> getExpectedDealerTermOfConditionsRejectionException() {
		return expectedDealerTermOfConditionsRejectionException;
	}

	@Override
	public Class<?> getExpectedUserListViewModificationException() {
		return expectedUserListViewModificationException;
	}

	@Override
	public Class<?> getExpectedUserBrowseViewException() {
		return expectedUserBrowseViewException;
	}

	@Override
	public Class<?> getExpectedUserBrowseExportException() {
		return expectedUserBrowseExportException;
	}
}
