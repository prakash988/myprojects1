package com.bcpraha.prj.sdsc.bl.facade.participation;

/**
 * <p>
 * Title: {@link BCiParticipationExpectedException}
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
 * @date 16.01.2019 15:34
 */
public interface BCiParticipationExpectedException {

	/**
	 * @return expected exception for forum list view
	 */
	Class<?> getExpectedParticipationViewModificationException();

	/**
	 * @return expected toc user agreement view exception
	 */
	Class<?> getExpectedTocUserAgreementViewException();

	/**
	 * @return expected toc user summary view exception
	 */
	Class<?> getExpectedTocUserSummaryViewException();

	/**
	 * @return expected salesman ragistration exception
	 */
	Class<?> getExpectedSalesmanRegistrationException();

	/**
	 * @return expected toc acceptance exception
	 */
	Class<?> getExpectedTocAcceptanceException();

	/**
	 * @return expected toc rejection exception
	 */
	Class<?> getExpectedTocRejectionException();

	/**
	 * @return expected user list report
	 */
	Class<?> getExpectedUserListReportException();

	/**
	 * @return expected sales competition email modification exception
	 */
	Class<?> getExpectedSalesCompetitionEmailModificationException();

	/**
	 * @return expected dealer participation view configuration modification exception
	 */
	Class<?> getExpectedDealerParticipationViewConfigurationModificationException();

	/**
	 * @return expected toc dealer agreement view exception
	 */
	Class<?> getExpectedTocDealerAgreementViewException();

	/**
	 * @return expected dealer term of conditions accepting
	 */
	Class<?> getExpectedDealerTermOfConditionsAcceptingException();

	/**
	 * @return expected dealer term of conditions rejection exception
	 */
	Class<?> getExpectedDealerTermOfConditionsRejectionException();

	/**
	 * @return expected exception for forum list view
	 */
	Class<?> getExpectedUserListViewModificationException();

	/**
	 * @return expected user browse view exception
	 */
	Class<?> getExpectedUserBrowseViewException();

	/**
	 * @return expected user browse export exception
	 */
	Class<?> getExpectedUserBrowseExportException();
}
