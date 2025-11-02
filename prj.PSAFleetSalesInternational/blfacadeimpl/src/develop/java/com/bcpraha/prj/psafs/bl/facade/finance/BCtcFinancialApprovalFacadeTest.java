package com.bcpraha.prj.psafs.bl.facade.finance;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.internal.Function;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalMarketType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalSalesType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalRequestTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCiFinancialApprovalTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.BCsFinancialApprovalFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.BCiFinancialApprovalAuthorizationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCcgdFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.BCiFinancialApprovalAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdChangedFinancialApprovalBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCcgdNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiAvailableFinancialApprovalCarSegmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiChangedFinancialApprovalBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiFinancialApprovalValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCiNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base.BCigdNewFinancialApprovalITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdNewFinancialApprovalRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCcgdNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiFinancialApprovalRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.request.BCiNewFinancialApprovalRequestMessageITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 15:51
 */
public class BCtcFinancialApprovalFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalFacade financialApprovalFacade;

	private final BCiFinancialApprovalFacadeTestParameter financialApprovalFacadeTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalFacadeTest}
	 *
	 * @param aFinancialApprovalFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalFacadeTest(BCiFinancialApprovalFacadeTestParameter aFinancialApprovalFacadeTestParameter) {
		financialApprovalFacadeTestParameter = aFinancialApprovalFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalBrowseView() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		testBrowseViewMethod(
				financialApprovalFacade::getFinancialApprovalBrowseView,
				financialApprovalTestParameter.getFinancialApprovalFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MANDANT,
				financialApprovalTestParameter.getExpectedFinancialApprovalCount(),
				financialApprovalTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#getFinancialApprovalBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalBrowseExportAsyncProcess() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();
		testBrowseExportAsyncMethod(
				financialApprovalFacade::getFinancialApprovalBrowseExportAsyncProcess,
				financialApprovalTestParameter.getFinancialApprovalFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.class,
				financialApprovalTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#getFinancialApprovalAuthorizationOverview(BCcDataId, boolean)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationOverview() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalOverviewOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalAuthorizationOverview(
						financialApprovalTestParameter.getFinancialApprovalAuthorizationGroupId(),
						financialApprovalTestParameter.getUseDefaultOverview()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationOverviewViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalOverviewOTO financialApprovalOverviewOTO = result.getResult();
		Assert.assertNotNull(financialApprovalOverviewOTO);
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#findFinancialApprovalAuthorizationGroups(String)}
	 */
	@Test
	public void testFindFinancialApprovalAuthorizationGroups() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.findFinancialApprovalAuthorizationGroups(null),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationGroupsFindingException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> financialApprovalAuthorizationGroups = result.getResult();
		Assert.assertNotNull(financialApprovalAuthorizationGroups);
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#getFinancialApprovalReportAsyncProcess(BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalReportExportAsyncProcess() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalReportAsyncProcess(BCsFilterUtils.createDefaultExportDataFilter(new String[] {
						BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_ID,
						BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MANDANT
				}, null)),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalReportGenerationException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalDetail(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalDetail() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();
		testViewDetailMethod(
				financialApprovalTestParameter.getFinancialApprovalId(),
				financialApprovalFacade::getFinancialApprovalDetail,
				financialApprovalTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalDetailForNew(BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalDetailForNew() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalDetailOTO> result = BCsAssert.assertMethodCall(
				/* HPTASK simon.kohout 12.05.2022 13:28 use parametrized value + profitability study */
				() -> financialApprovalFacade.getFinancialApprovalDetailForNew(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalDetailForNewViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalBrowseView(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalBrowseView() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		testBrowseViewMethod(
				(aFilter) -> financialApprovalFacade.getAvailableFinancialApprovalBrowseView(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(),
						financialApprovalTestParameter.getMandantId(),
						aFilter),
				null,
				null,
				BCcgTOMetadata.FINANCE_APPROVAL_AVAILABLE_FINANCIAL_APPROVAL_ITEM_OTO.FINANCIAL_APPROVAL_ID,
				financialApprovalTestParameter.getExpectedAvailableFinancialApprovalCount(),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#createFinancialApproval(BCiNewFinancialApprovalITO, List)}
	 */
	@Test
	public void testCreateFinancialApproval() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalBaseDataOTO> financialApprovalBaseDataForNewResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalBaseDataForNew(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(),
						financialApprovalTestParameter.getFinancialApprovalId(),
						financialApprovalTestParameter.getCopySourceFinancialApprovalDocuments()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (financialApprovalBaseDataForNewResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalBaseDataOTO financialApprovalBaseDataOTO = financialApprovalBaseDataForNewResult.getResult();

		final BCigdNewFinancialApprovalITO newFinancialApprovalITO = new BCcgdNewFinancialApprovalITO();
		newFinancialApprovalITO.setCustomerId(financialApprovalTestParameter.getCustomerId());
		newFinancialApprovalITO.setProtocolId(financialApprovalTestParameter.getProtocolId());
		newFinancialApprovalITO.setProtocolRequestId(financialApprovalTestParameter.getProtocolRequestId());
		newFinancialApprovalITO.setProfitabilityStudyId(financialApprovalTestParameter.getProfitabilityStudyId());
		newFinancialApprovalITO.setMandantId(financialApprovalTestParameter.getMandantId());
		fillFinancialApprovalITO(
				newFinancialApprovalITO,
				financialApprovalBaseDataOTO,
				financialApprovalTestParameter.getUserId(),
				financialApprovalTestParameter.getFinancialApprovalCustomerCategoryId(),
				financialApprovalTestParameter.getFinancialApprovalCarSegmentId());

		BCiMethodCallResult<BCiFinancialApprovalCreationResultOTO> createFinancialApprovalResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.createFinancialApproval(newFinancialApprovalITO, null),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createFinancialApprovalResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalCreationResultOTO creationResultOTO = createFinancialApprovalResult.getResult();
		Assert.assertNotNull(creationResultOTO);
		Assert.assertNotNull(creationResultOTO.getFinancialApprovalId());

		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = financialApprovalFacade.getFinancialApprovalDetail(creationResultOTO.getFinancialApprovalId());
		Assert.assertNotNull(financialApprovalDetailOTO);
	}

	private void fillFinancialApprovalITO(
			BCigdFinancialApprovalITO aFinancialApprovalITO,
			BCiFinancialApprovalBaseDataOTO aFinancialApprovalBaseDataOTO,
			BCcDataId aResponsibleUserId,
			BCcDataId aFinancialApprovalCustomerCategoryId,
			BCcDataId aFinancialApprovalCarSegmentId) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCnFinancialApprovalBuybackType buybackType = aFinancialApprovalBaseDataOTO != null
				? aFinancialApprovalBaseDataOTO.getBuybackType() != null ? aFinancialApprovalBaseDataOTO.getBuybackType() : BCnFinancialApprovalBuybackType.NONE
				: BCnFinancialApprovalBuybackType.NONE;
		boolean isBuyback = !BCnFinancialApprovalBuybackType.NONE.equals(buybackType);

		aFinancialApprovalITO.setResponsibleUserId(
				aFinancialApprovalBaseDataOTO != null && aFinancialApprovalBaseDataOTO.getResponsibleUser() != null
						? aFinancialApprovalBaseDataOTO.getResponsibleUser().getId()
						: aResponsibleUserId);
		aFinancialApprovalITO.setProfitabilityStudyCode(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getProfitabilityStudyCode, "test123"));
		aFinancialApprovalITO.setConfidential(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::isConfidential, false));
		aFinancialApprovalITO.setTotalCarCount(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getTotalCarCount, 0));
		aFinancialApprovalITO.setRequestedTotalCarCount(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getRequestedTotalCarCount, 0));
		aFinancialApprovalITO.setBevPercentage(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getBevPercentage, BigDecimal.ZERO));
		aFinancialApprovalITO.setPhevPercentage(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getPhevPercentage, BigDecimal.ZERO));
		aFinancialApprovalITO.setGrossProfitPerCar(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getGrossProfitPerCar, BigDecimal.ZERO));
		aFinancialApprovalITO.setGrossProfitRatio(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getGrossProfitRatio, BigDecimal.ZERO));
		aFinancialApprovalITO.setGrossProfitGap(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getGrossProfitGap, BigDecimal.ZERO));
		aFinancialApprovalITO.setCo2Ice(getValueOrDefault(
				aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getCo2Ice,
				BigDecimal.ZERO));
		aFinancialApprovalITO.setFinancialApprovalCustomerCategoryId(getValueOrDefault(
				aFinancialApprovalBaseDataOTO,
				aBCiFinancialApprovalBaseDataOTO -> aBCiFinancialApprovalBaseDataOTO.getFinancialApprovalCustomerCategory() != null
						? aBCiFinancialApprovalBaseDataOTO.getFinancialApprovalCustomerCategory().getId()
						: null,
				aFinancialApprovalCustomerCategoryId));

		aFinancialApprovalITO.setSalesType(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getSalesType, BCnFinancialApprovalSalesType.CENTRALIZED));
		aFinancialApprovalITO.setFinancingType(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getFinancingType, BCnProtocolFinancingType.F2M_PROTOCOL));
		aFinancialApprovalITO.setAdditionalF2mMargin(getValueOrDefault(
				aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getAdditionalF2mMargin,
				BCnProtocolFinancingType.F2M_PROTOCOL.equals(aFinancialApprovalITO.getFinancingType()) ? BigDecimal.ZERO : null));
		aFinancialApprovalITO.setIsForcedInternationalValidation(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getIsForcedInternationalValidation, false));
		aFinancialApprovalITO.setPaymentTermLeadTimeInDays(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getPaymentTermLeadTimeInDays, 0));
		aFinancialApprovalITO.setPaymentTermLeadTimeTypeName(getValueOrDefault(
				aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getPaymentTermLeadTimeTypeName,
				"test"));
		aFinancialApprovalITO.setPriceGuaranteeInMonths(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getPriceGuaranteeInMonths, 0));
		aFinancialApprovalITO.setDiscountGuaranteeInMonths(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getDiscountGuaranteeInMonths, 0));
		aFinancialApprovalITO.setEnvisagedReturnSince(isBuyback ? getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getEnvisagedReturnSince, BCsDateTimeUtils.createCurrentDate()) : null);
		aFinancialApprovalITO.setEnvisagedReturnUntil(isBuyback ? getValueOrDefault(
				aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getEnvisagedReturnUntil,
				BCsDateTimeUtils.createCurrentDate()) : null);
		aFinancialApprovalITO.setIsInternationalCorporateCustomer(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getIsInternationalCorporateCustomer, false));
		aFinancialApprovalITO.setIsInternationalLongTermLeaser(
				aFinancialApprovalBaseDataOTO != null ? BCsCommonUtils.coalesce(aFinancialApprovalBaseDataOTO.getIsInternationalLongTermLeaser(), false) : false);
		aFinancialApprovalITO.setFinancialApprovalCarSegmentIdList(
				aFinancialApprovalBaseDataOTO != null
						&& aFinancialApprovalBaseDataOTO.getFinancialApprovalCarSegmentList() != null
						&& !aFinancialApprovalBaseDataOTO.getFinancialApprovalCarSegmentList().isEmpty()
						? aFinancialApprovalBaseDataOTO.getFinancialApprovalCarSegmentList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList())
						: aFinancialApprovalCarSegmentId != null ? List.of(aFinancialApprovalCarSegmentId) : List.of());
		aFinancialApprovalITO.setExchangeRate(aFinancialApprovalBaseDataOTO != null
				? aFinancialApprovalBaseDataOTO.getExchangeRate() != null ? aFinancialApprovalBaseDataOTO.getExchangeRate() : BigDecimal.ZERO
				: BigDecimal.ZERO);
		aFinancialApprovalITO.setBuybackType(buybackType);
		aFinancialApprovalITO.setAverageMonthlyHoldingCost(isBuyback ? getValueOrDefault(
				aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getAverageMonthlyHoldingCost,
				BigDecimal.TEN) : null);
		aFinancialApprovalITO.setIsLatePaymentPenalty(
				aFinancialApprovalBaseDataOTO != null ? BCsCommonUtils.coalesce(aFinancialApprovalBaseDataOTO.getIsLatePaymentPenalty(), false) : false);
		aFinancialApprovalITO.setIsPaymentTerms(aFinancialApprovalBaseDataOTO != null ? BCsCommonUtils.coalesce(aFinancialApprovalBaseDataOTO.getIsPaymentTerms(), false) : false);
		aFinancialApprovalITO.setScheduledDeliverySince(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getScheduledDeliverySince, currentDate));
		aFinancialApprovalITO.setScheduledDeliveryUntil(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getScheduledDeliveryUntil, currentDate));
		aFinancialApprovalITO.setMaximalMileage(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getMaximalMileage, null));
		aFinancialApprovalITO.setMinimalRetentionInMonths(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getMinimalRetentionInMonths, null));
		aFinancialApprovalITO.setMarketType(getValueOrDefault(aFinancialApprovalBaseDataOTO,
				BCiFinancialApprovalBaseDataOTO::getMarketType, BCnFinancialApprovalMarketType.CONQUEST));
		aFinancialApprovalITO.setIsDeliveredFromInventory(
				aFinancialApprovalBaseDataOTO != null ? BCsCommonUtils.coalesce(aFinancialApprovalBaseDataOTO.getIsDeliveredFromInventory(), false) : false);
		aFinancialApprovalITO.setIsDecreaseOfCars(aFinancialApprovalBaseDataOTO != null ? BCsCommonUtils.coalesce(aFinancialApprovalBaseDataOTO.getIsDecreaseOfCars(), false) : false);
		aFinancialApprovalITO.setTotalCustomerInventory(
				getValueOrDefault(aFinancialApprovalBaseDataOTO, BCiFinancialApprovalBaseDataOTO::getTotalCustomerInventory, 0));
		aFinancialApprovalITO.setSharePerBrandInPercentage(aFinancialApprovalBaseDataOTO != null
				? aFinancialApprovalBaseDataOTO.getSharePerBrandInPercentage()
				: BigDecimal.ZERO);
		aFinancialApprovalITO.setComment(aFinancialApprovalBaseDataOTO != null
				? aFinancialApprovalBaseDataOTO.getComment() != null ? aFinancialApprovalBaseDataOTO.getComment() : "Test"
				: "Test");

		aFinancialApprovalITO.setDocumentList(Collections.emptyList());
	}

	private <T> T getValueOrDefault(
			BCiFinancialApprovalBaseDataOTO aFinancialApprovalBaseDataOTO,
			Function<BCiFinancialApprovalBaseDataOTO, T> aFunction,
			T aDefault) {

		if (aFinancialApprovalBaseDataOTO != null) {
			T value = aFunction.apply(aFinancialApprovalBaseDataOTO);
			if (value != null) {
				return value;
			}
		}
		return aDefault;
	}


	/**
	 * Tests {@link BCiFinancialApprovalFacade#deleteFinancialApproval(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteFinancialApproval() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();
		testDeleteMethod(
				financialApprovalTestParameter.getFinancialApprovalId(),
				financialApprovalFacade::deleteFinancialApproval,
				financialApprovalFacade::getFinancialApprovalDetail,
				financialApprovalTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalBaseData(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalBaseData() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalBaseData(financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalBaseDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalBaseDataOTO financialApprovalBaseDataOTO = result.getResult();
		Assert.assertNotNull(financialApprovalBaseDataOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#modifyFinancialApprovalBaseData(BCiChangedFinancialApprovalBaseDataITO)}
	 */
	@Test
	public void testModifyFinancialApprovalBaseData() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		final BCcDataId financialApprovalId = financialApprovalTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalBaseData(financialApprovalId),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalBaseDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalBaseDataOTO financialApprovalBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(financialApprovalBaseDataOTO);

		BCcgdChangedFinancialApprovalBaseDataITO changedFinancialApprovalBaseDataITO = new BCcgdChangedFinancialApprovalBaseDataITO();
		changedFinancialApprovalBaseDataITO.setChangeTimestamp(financialApprovalBaseDataOTO.getChangeTimestamp());
		changedFinancialApprovalBaseDataITO.setFinancialApprovalId(financialApprovalId);
		changedFinancialApprovalBaseDataITO.setMandantId(financialApprovalBaseDataOTO.getMandant().getId());
		fillFinancialApprovalITO(
				changedFinancialApprovalBaseDataITO,
				financialApprovalBaseDataOTO,
				null,
				null,
				null);

		BCiMethodCallResult<Void> modifyFinancialApprovalResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.modifyFinancialApprovalBaseData(changedFinancialApprovalBaseDataITO),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalResult.isTestSkipped()) {
			return;
		}

		financialApprovalBaseDataOTO = financialApprovalFacade.getFinancialApprovalBaseData(financialApprovalId);
		Assert.assertNotNull(financialApprovalBaseDataOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#validateFinancialApprovalAttributes(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId, Integer, Integer, BigDecimal, BigDecimal, BCnProtocolFinancingType, BigDecimal, BCnFinancialApprovalBuybackType, BigDecimal, Date, Date, Integer, Integer)}
	 */
	@Test
	public void testValidateFinancialApprovalAttributes() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		final BCcDataId financialApprovalId = financialApprovalTestParameter.getFinancialApprovalId();
		final BCcDataId mandantId = financialApprovalTestParameter.getMandantId();

		if (financialApprovalId == null || mandantId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalValidationResultOTO> validationMethodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.validateFinancialApprovalAttributes(
						null,
						mandantId,
						null,
						null,
						null,
						financialApprovalId,
						100,
						null,
						BigDecimal.TEN,
						BigDecimal.TEN,
						BCnProtocolFinancingType.CASH_PROTOCOL,
						BigDecimal.ONE, BCnFinancialApprovalBuybackType.NONE, null, null,
						null, 10000, 6),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalValidationException());

		if (validationMethodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(validationMethodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#modifyFinancialApprovalState(BCcDataId, BCnFinancialApprovalState, Boolean, Long)}
	 */
	@Test
	public void testModifyFinancialApprovalState() {

		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		if (financialApprovalTestParameter.getFinancialApprovalId() == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalDetail(financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalDetailOTO financialApprovalDetailOTO = detailMethodCallResult.getResult();
		BCiMethodCallResult<BCiFinancialApprovalStateModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.modifyFinancialApprovalState(
						financialApprovalTestParameter.getFinancialApprovalId(),
						BCnFinancialApprovalState.RUNNING,
						null,
						financialApprovalDetailOTO.getChangeTimestamp()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedFinancialApprovalStateModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalAuthorizationBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationBrowseView() {

		BCiFinancialApprovalAuthorizationTestParameter financialApprovalAuthorizationTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalAuthorizationTestParameter();

		final BCcDataId financialApprovalId = financialApprovalAuthorizationTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}
		testBrowseViewMethod(
				(aDataFilterITO) -> financialApprovalFacade.getFinancialApprovalAuthorizationBrowseView(
						financialApprovalId,
						aDataFilterITO),
				financialApprovalAuthorizationTestParameter.getFinancialApprovalAuthorizationFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				financialApprovalAuthorizationTestParameter.getExpectedFinancialApprovalAuthorizationCount(),
				financialApprovalAuthorizationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#getFinancialApprovalAuthorizationBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationBrowseExportAsyncProcess() {

		BCiFinancialApprovalAuthorizationTestParameter financialApprovalAuthorizationTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalAuthorizationTestParameter();

		final BCcDataId financialApprovalId = financialApprovalAuthorizationTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				(aDataFilterITO) -> financialApprovalFacade.getFinancialApprovalAuthorizationBrowseExportAsyncProcess(
						financialApprovalId,
						aDataFilterITO),
				financialApprovalAuthorizationTestParameter.getFinancialApprovalAuthorizationFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_FINANCIAL_APPROVAL_AUTHORIZATION_FLAT_ITEM_OTO.class,
				financialApprovalAuthorizationTestParameter.getExpectedExceptions());
	}

	/**
	 * {@link BCiFinancialApprovalFacade#modifyFinancialApprovalAuthorization(BCiFinancialApprovalAuthorizationITO)}
	 */
	@Test
	public void testModifyFinancialApprovalAuthorization() {

		BCiFinancialApprovalAuthorizationTestParameter financialApprovalAuthorizationTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalAuthorizationTestParameter();
		final BCcDataId financialApprovalAuthorizationId = financialApprovalAuthorizationTestParameter.getFinancialApprovalAuthorizationId();
		if (financialApprovalAuthorizationId == null) {
			return;
		}

		BCcgdFinancialApprovalAuthorizationITO financialApprovalAuthorizationITO = new BCcgdFinancialApprovalAuthorizationITO();
		financialApprovalAuthorizationITO.setFinancialApprovalAuthorizationId(financialApprovalAuthorizationId);
		financialApprovalAuthorizationITO.setApproved(true);
		financialApprovalAuthorizationITO.setComment("Test");

		BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.modifyFinancialApprovalAuthorization(financialApprovalAuthorizationITO),
				financialApprovalAuthorizationTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * {@link BCiFinancialApprovalFacade#updateFinancialApprovalAuthorizations()}
	 */
	@Test
	public void testUpdateFinancialApprovalAuthorizations() {
		BCiFinancialApprovalAuthorizationTestParameter financialApprovalAuthorizationTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalAuthorizationTestParameter();

		BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.updateFinancialApprovalAuthorizations(),
				financialApprovalAuthorizationTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationsUpdatingException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalRequestBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalRequestBrowseView() {

		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		final BCcDataId financialApprovalId = financialApprovalRequestTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}
		testBrowseViewMethod(
				(aDataFilterITO) -> financialApprovalFacade.getFinancialApprovalRequestBrowseView(
						financialApprovalId,
						aDataFilterITO),
				financialApprovalRequestTestParameter.getFinancialApprovalRequestFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_REQUEST_FINANCIAL_APPROVAL_REQUEST_ITEM_OTO.SUBJECT,
				financialApprovalRequestTestParameter.getExpectedFinancialApprovalRequestCount(),
				financialApprovalRequestTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalFacade#getFinancialApprovalRequestBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalRequestBrowseExportAsyncProcess() {

		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		final BCcDataId financialApprovalId = financialApprovalRequestTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				(aDataFilterITO) -> financialApprovalFacade.getFinancialApprovalRequestBrowseExportAsyncProcess(
						financialApprovalId,
						aDataFilterITO),
				financialApprovalRequestTestParameter.getFinancialApprovalRequestFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.class,
				financialApprovalRequestTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalRequestDetail(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalRequestDetail() {
		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		final BCcDataId financialApprovalRequestId = financialApprovalRequestTestParameter.getFinancialApprovalRequestId();

		if (financialApprovalRequestId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalRequestDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalRequestDetail(financialApprovalRequestId),
				financialApprovalRequestTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(financialApprovalRequestDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getFinancialApprovalRequestDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalRequestDetailForNew() {
		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		final BCcDataId financialApprovalId = financialApprovalRequestTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalRequestDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalRequestDetailForNew(financialApprovalId),
				financialApprovalRequestTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(financialApprovalRequestDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#createFinancialApprovalRequest(BCiNewFinancialApprovalRequestITO)}
	 */
	@Test
	public void testCreateFinancialApprovalRequest() {
		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		final BCcDataId financialApprovalId = financialApprovalRequestTestParameter.getFinancialApprovalId();
		final BCcDataId financialApprovalRequestTypeId = financialApprovalRequestTestParameter.getFinancialApprovalRequestTypeId();

		if (financialApprovalId == null || financialApprovalRequestTypeId == null) {
			return;
		}

		BCcgdNewFinancialApprovalRequestITO newFinancialApprovalRequestITO = new BCcgdNewFinancialApprovalRequestITO();
		newFinancialApprovalRequestITO.setFinancialApprovalId(financialApprovalId);
		newFinancialApprovalRequestITO.setFinancialApprovalRequestMessage(null);
		newFinancialApprovalRequestITO.setFinancialApprovalRequestTypeId(financialApprovalRequestTypeId);
		newFinancialApprovalRequestITO.setFinancialApprovalAuthorizationGroupIdList(Collections.emptyList());
		newFinancialApprovalRequestITO.setSubject("subject");

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.createFinancialApprovalRequest(newFinancialApprovalRequestITO),
				financialApprovalRequestTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());

		BCiMethodCallResult<BCiFinancialApprovalRequestDetailOTO> callResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getFinancialApprovalRequestDetail(methodCallResult.getResult()),
				financialApprovalRequestTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (callResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalRequestDetailOTO financialApprovalRequestDetailOTO = callResult.getResult();
		Assert.assertNotNull(financialApprovalRequestDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#createFinancialApprovalRequestMessage(BCiNewFinancialApprovalRequestMessageITO)}
	 */
	@Test
	public void testCreateFinancialApprovalRequestMessage() {
		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		final BCcDataId financialApprovalRequestId = financialApprovalRequestTestParameter.getFinancialApprovalRequestId();

		if (financialApprovalRequestId == null) {
			return;
		}

		BCcgdNewFinancialApprovalRequestMessageITO newFinancialApprovalRequestMessageITO = new BCcgdNewFinancialApprovalRequestMessageITO();
		newFinancialApprovalRequestMessageITO.setFinancialApprovalRequestId(financialApprovalRequestId);
		newFinancialApprovalRequestMessageITO.setMessage("message");
		newFinancialApprovalRequestMessageITO.setDocumentIdList(Collections.emptyList());

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.createFinancialApprovalRequestMessage(newFinancialApprovalRequestMessageITO),
				financialApprovalRequestTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#notifyPendingFinancialApprovalAuthorizations()}
	 */
	@Test
	public void testNotifyPendingFinancialApprovalAuthorizations() {
		BCiFinancialApprovalAuthorizationTestParameter testParameter = financialApprovalFacadeTestParameter.getFinancialApprovalAuthorizationTestParameter();

		BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.notifyPendingFinancialApprovalAuthorizations(),
				testParameter.getExpectedExceptions().getExpectedFinancialApprovalPendingAuthorizationsNotificationException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableMandantList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiMandantKeyValueOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableMandantList(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(),
						financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableMandantListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableResponsibleUserList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId, boolean, String)}
	 */
	@Test
	public void testGetAvailableResponsibleUserList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableResponsibleUserList(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(),
						financialApprovalTestParameter.getFinancialApprovalId(),
						false,
						null),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableResponsibleUserListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalSalesTypeList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalSalesTypeList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCnFinancialApprovalSalesType>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFinancialApprovalSalesTypeList(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(), financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFinancialApprovalSalesTypeListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalRequestTypeList()}
	 */
	@Test
	public void testGetAvailableFinancialApprovalRequestTypeList() {
		BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalRequestTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFinancialApprovalRequestTypeList(),
				financialApprovalRequestTestParameter.getExpectedExceptions().getExpectedGetAvailableFinancialApprovalRequestTypeListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalGroupList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalGroupList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		final BCcDataId financialApprovalId = financialApprovalTestParameter.getFinancialApprovalId();

		if (financialApprovalId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFinancialApprovalGroupList(financialApprovalId),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFinancialApprovalGroupListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableProtocolFinancingTypeList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableProtocolFinancingTypeList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCnProtocolFinancingType>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableProtocolFinancingTypeList(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(), financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableProtocolFinancingTypeListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalCustomerCategoryList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalCustomerCategoryList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFinancialApprovalCustomerCategoryList(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(), financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFinancialApprovalCustomerCategoryListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalCarSegmentList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalCarSegmentList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFinancialApprovalCarSegmentList(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(), financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFinancialApprovalCarSegmentListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalCarSegmentList2(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalCarSegmentList2() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiAvailableFinancialApprovalCarSegmentOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFinancialApprovalCarSegmentList2(
						financialApprovalTestParameter.getCustomerId(),
						financialApprovalTestParameter.getProtocolId(),
						financialApprovalTestParameter.getProtocolRequestId(),
						financialApprovalTestParameter.getProfitabilityStudyId(), financialApprovalTestParameter.getFinancialApprovalId()),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFinancialApprovalCarSegmentListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFinancialApprovalBuybackTypeList(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalBuybackTypeList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		List<BCnFinancialApprovalBuybackType> financialApprovalBuybackTypeList = financialApprovalFacade.getAvailableFinancialApprovalBuybackTypeList(
				financialApprovalTestParameter.getCustomerId(),
				financialApprovalTestParameter.getProtocolId(),
				financialApprovalTestParameter.getProtocolRequestId(),
				financialApprovalTestParameter.getProfitabilityStudyId(),
				financialApprovalTestParameter.getFinancialApprovalId());

		Assert.assertNotNull(financialApprovalBuybackTypeList);
		Assert.assertFalse(financialApprovalBuybackTypeList.isEmpty());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<String, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFilterMarketNameList(),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFilterMarketNameListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {
		BCiFinancialApprovalTestParameter financialApprovalTestParameter = financialApprovalFacadeTestParameter.getFinancialApprovalTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<String, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalFacade.getAvailableFilterMandantList(),
				financialApprovalTestParameter.getExpectedExceptions().getExpectedGetAvailableFilterMandantListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}
}
