package com.bcpraha.prj.sdsc.bl.facade.participation;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdSalesmanRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdTocUserAgreementITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiSalesmanRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiUserBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdSalesmanRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCigdTocUserAgreementITO;

/**
 * <p>
 * Title: {@link BCtcParticipationFacadeTest}
 * </p>
 * <p>
 * Description: Participation facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2019 15:31
 */
public class BCtcParticipationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiParticipationFacade participationFacade;

	private final BCiParticipationTestParameter participationTestParameter;

	/**
	 * Constructs {@link BCtcParticipationFacadeTest}
	 *
	 * @param aParticipationTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsParticipationFacadeTestParameterProvider.class)
	public BCtcParticipationFacadeTest(BCiParticipationTestParameter aParticipationTestParameter) {
		super();
		participationTestParameter = aParticipationTestParameter;
	}

	/**
	 * Test {@link BCiParticipationFacade#modifyParticipationViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyParticipationViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = participationFacade.modifyParticipationViewConfiguration(
						BCsTestViewConfigurationHelper.createParticipationViewConfiguration());
				return viewConfigurationOTO;
			}, participationTestParameter.getExpectedParticipationWidgetList());

			return null;

		}, participationTestParameter.getExpectedException().getExpectedParticipationViewModificationException());

	}

	/**
	 * Test {@link BCiParticipationFacade#getTocUserAgreement()}
	 */
	@Test
	public void testGetTocUserAgreement() {

		BCsAssert.assertMethodCall(
				() -> participationFacade.getTocUserAgreement(),
				participationTestParameter.getExpectedException().getExpectedTocUserAgreementViewException());
	}

	/**
	 * Test {@link BCiParticipationFacade#getTocUserSummary()}
	 */
	@Test
	public void testGetTocUserSummary() {

		BCsAssert.assertMethodCall(
				() -> participationFacade.getTocUserSummary(),
				participationTestParameter.getExpectedException().getExpectedTocUserSummaryViewException());
	}

	/**
	 * Test {@link BCiParticipationFacade#registerSalesman(BCiSalesmanRegistrationITO)}
	 */
	@Test
	public void testRegisterSalesman() {

		BCiMethodCallResult<BCiTocUserAgreementOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> participationFacade.getTocUserAgreement(),
				participationTestParameter.getExpectedException().getExpectedTocUserAgreementViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiTocUserAgreementOTO tocUserAgreementOTO = methodCallResult.getResult();

		BCigdSalesmanRegistrationITO salesmanRegistrationITO = new BCcgdSalesmanRegistrationITO();
		salesmanRegistrationITO.setSalesmanType(participationTestParameter.getSalesmanType());
		salesmanRegistrationITO.setSaleCompetitionEmail(participationTestParameter.getSaleCompetitionEmail());
		salesmanRegistrationITO.setTocAccepted(true);
		salesmanRegistrationITO.setAgreementId(tocUserAgreementOTO.getAgreementId());
		salesmanRegistrationITO.setChangeTimestamp(tocUserAgreementOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> {
					participationFacade.registerSalesman(salesmanRegistrationITO);
					return null;
				},
				participationTestParameter.getExpectedException().getExpectedSalesmanRegistrationException());
	}

	/**
	 * Test {@link BCiParticipationFacade#acceptTermOfConditions(BCiTocUserAgreementITO)}
	 */
	@Test
	public void testAcceptTermOfConditions() {

		BCiMethodCallResult<BCiTocUserAgreementOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> participationFacade.getTocUserAgreement(),
				participationTestParameter.getExpectedException().getExpectedTocUserAgreementViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiTocUserAgreementOTO tocUserAgreementOTO = methodCallResult.getResult();

		BCigdTocUserAgreementITO tocUserAgreementITO = new BCcgdTocUserAgreementITO();
		tocUserAgreementITO.setSaleCompetitionEmail(participationTestParameter.getSaleCompetitionEmail());
		tocUserAgreementITO.setTocAccepted(true);
		tocUserAgreementITO.setAgreementId(tocUserAgreementOTO.getAgreementId());
		tocUserAgreementITO.setChangeTimestamp(tocUserAgreementOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> {
					participationFacade.acceptTermOfConditions(tocUserAgreementITO);
					return null;
				},
				participationTestParameter.getExpectedException().getExpectedTocAcceptanceException());
	}

	/**
	 * Test {@link BCiParticipationFacade#rejectTermOfConditions()}
	 */
	@Test
	public void testRejectTermOfConditions() {

		BCsAssert.assertMethodCall(
				() -> {
					participationFacade.rejectTermOfConditions();
					return null;
				},
				participationTestParameter.getExpectedException().getExpectedTocRejectionException());
	}

	/**
	 * Test {@link BCiParticipationFacade#modifySalesCompetitionEmail(String, Long)}
	 */
	@Test
	public void testModifySalesCompetitionEmail() {

		BCiMethodCallResult<BCiTocUserSummaryOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> participationFacade.getTocUserSummary(),
				participationTestParameter.getExpectedException().getExpectedTocUserSummaryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiTocUserSummaryOTO tocUserSummaryOTO = methodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					participationFacade.modifySalesCompetitionEmail(
							participationTestParameter.getSaleCompetitionEmail(),
							tocUserSummaryOTO.getChangeTimestamp());
					return null;
				},
				participationTestParameter.getExpectedException().getExpectedSalesCompetitionEmailModificationException());
	}

	/**
	 * Test {@link BCiParticipationFacade#modifyDealerParticipationViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyDealerParticipationViewConfiguration() {
		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = participationFacade.modifyDealerParticipationViewConfiguration(
						BCsTestViewConfigurationHelper.createDealerParticipationViewConfiguration());
				return viewConfigurationOTO;
			}, participationTestParameter.getExpectedDealerParticipationWidgetList());

			return null;

		}, participationTestParameter.getExpectedException().getExpectedDealerParticipationViewConfigurationModificationException());
	}

	/**
	 * Test {@link BCiParticipationFacade#getTocDealerAgreement()}
	 */
	@Test
	public void testGetTocDealerAgreement() {
		BCsAssert.assertMethodCall(
				() -> participationFacade.getTocDealerAgreement(),
				participationTestParameter.getExpectedException().getExpectedTocDealerAgreementViewException());
	}

	/**
	 * Tests {@link BCiParticipationFacade#acceptDealerTermOfConditions(BCcDataId)}
	 */
	@Test
	public void testAcceptDealerTermOfConditions() {

		BCcDataId agreementId = participationTestParameter.getAgreementId();
		if (agreementId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> participationFacade.rejectDealerTermOfConditions(agreementId),
				participationTestParameter.getExpectedException().getExpectedDealerTermOfConditionsRejectionException());

		BCsAssert.assertMethodCall(
				() -> participationFacade.acceptDealerTermOfConditions(agreementId),
				participationTestParameter.getExpectedException().getExpectedDealerTermOfConditionsAcceptingException());
	}

	/**
	 * Tests {@link BCiParticipationFacade#rejectDealerTermOfConditions(BCcDataId)}
	 */
	@Test
	public void testRejectDealerTermOfConditions() {

		BCcDataId agreementId = participationTestParameter.getAgreementId();
		if (agreementId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> participationFacade.rejectDealerTermOfConditions(agreementId),
				participationTestParameter.getExpectedException().getExpectedDealerTermOfConditionsRejectionException());
	}

	/**
	 * Tests {@link BCiParticipationFacade#getUserListReportAsyncProcess()}}
	 */
	@Test
	public void testGetUserListReportAsyncProcess() {

		assertDataGenerationAsyncMethodCall(
				() -> participationFacade.getUserListReportAsyncProcess(),
				participationTestParameter.getExpectedException().getExpectedUserListReportException());
	}

	/**
	 * Tests {@link BCiParticipationFacade#modifyUserListViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyUserListViewConfiguration() {
		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = participationFacade.modifyUserListViewConfiguration(
						BCsTestViewConfigurationHelper.createUserListViewConfiguration());
				return viewConfigurationOTO;
			}, participationTestParameter.getExpectedUserListWidgetList());

			return null;

		}, participationTestParameter.getExpectedException().getExpectedUserListViewModificationException());
	}

	/**
	 * Tests {@link BCiParticipationFacade#getUserBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetUserBrowseView() {
		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiUserBrowseViewOTO userBrowseViewOTO =
								participationFacade.getUserBrowseView(filter);
						return userBrowseViewOTO;

					}, participationTestParameter.getExpectedUserBrowseViewCount());
					return null;
				},
				participationTestParameter.getExpectedException().getExpectedUserBrowseViewException());
	}

	/**
	 * Tests {@link BCiParticipationFacade#getUserBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetUserBrowseExportAsyncProcess() {
		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.PARTICIPATION_USER_ITEM_OTO.USER_ID },
						null);

		Assert.assertNotNull(filter);

		assertDataGenerationAsyncMethodCall(
				() -> participationFacade.getUserBrowseExportAsyncProcess(filter),
				participationTestParameter.getExpectedException().getExpectedUserBrowseExportException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return participationTestParameter;
	}
}
