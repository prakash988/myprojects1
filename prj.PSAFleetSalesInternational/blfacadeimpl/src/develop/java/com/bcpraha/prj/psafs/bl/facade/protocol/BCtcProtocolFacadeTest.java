package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCcgdProtocolStateModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverlappingFixConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolStateModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCigdProtocolStateModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolPromoCodeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdNewProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCigdProtocolBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCcgdChangedProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCcgdProtocolDealerAccessItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiChangedProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCiProtocolDealerAccessItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCigdChangedProtocolDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.dealer.BCigdProtocolDealerAccessItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCcgdChangedProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCcgdProtocolLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiChangedProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCiProtocolLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCigdChangedProtocolLeaserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.leaser.BCigdProtocolLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcProtocolFacadeTest}
 * </p>
 * <p>
 * Description: protocol facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 5:42 PM
 */
public class BCtcProtocolFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolFacade protocolFacade;

	private final BCiProtocolFacadeTestParameter protocolFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolFacadeTest}
	 *
	 * @param aProtocolFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolFacadeTestParameterProvider.class)
	public BCtcProtocolFacadeTest(BCiProtocolFacadeTestParameter aProtocolFacadeTestParameter) {
		super();
		protocolFacadeTestParameter = aProtocolFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBrowseView() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> protocolFacade.getProtocolBrowseView(protocolTestParameter.getCustomerId(), aDataFilterITO),
				e -> protocolFacade.getProtocolBrowseTotalCount(protocolTestParameter.getCustomerId(), e),
				protocolTestParameter.getProtocolFilterCondition(),
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.VALID_SINCE,
				protocolTestParameter.getExpectedProtocolCount(),
				protocolTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBrowseExportAsyncProcess() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolFacade.getProtocolBrowseExportAsyncProcess(protocolTestParameter.getCustomerId(), e),
				protocolTestParameter.getProtocolFilterCondition(),
				BCcgTOMetadata.PROTOCOL_PROTOCOL_ITEM_OTO.class,
				protocolTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolOverview(com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareUserRole, BCcDataId, boolean)} (BCcDataId, boolean, boolean)}
	 */
	@Test
	public void testGetUserProtocolOverview() {

		BCiMethodCallResult<BCiProtocolOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {

					BCiProtocolOverviewOTO userProtocolOverviewOTO = protocolFacade.getProtocolOverview(
							null,
							null,
							true);

					BCnCustomerCareUserRole customerCareUserRole = userProtocolOverviewOTO.getCustomerCareUserRole();

					List<BCiKeyValueOTO<BCcDataId, String>> protocolOverviewUserList = protocolFacade.findProtocolOverviewUsers(
							customerCareUserRole, null);

					if (protocolOverviewUserList.isEmpty()) {
						return userProtocolOverviewOTO;
					}

					BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleUserOTO = protocolOverviewUserList.get(0);

					userProtocolOverviewOTO = protocolFacade.getProtocolOverview(
							customerCareUserRole,
							salesAreaResponsibleUserOTO.getId(),
							false);

					return userProtocolOverviewOTO;
				},
				protocolFacadeTestParameter.getProtocolTestParameter().getExpectedExceptions().getExpectedProtocolPortletViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolOverviewOTO userProtocolOverviewOTO = methodCallResult.getResult();

		Assert.assertNotNull(userProtocolOverviewOTO);

	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolDetail(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolDetail() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		testViewDetailMethod(
				protocolTestParameter.getProtocolId(),
				protocolId -> protocolFacade.getProtocolDetail(protocolId, null),
				protocolTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetProtocolDetailForNew() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolDetailOTO> result = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolDetailForNew(protocolTestParameter.getNewCustomerId()),
				protocolTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolDetailOTO protocolDetailOTO = result.getResult();
		Assert.assertNotNull(protocolDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolFacade#createProtocol(BCiNewProtocolITO)}
	 */
	@Test
	public void testCreateProtocol() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		List<BCiProtocolBenefitITO> protocolBenefitList = resolveProtocolBenefitList();

		final BCigdNewProtocolITO newProtocolITO = new BCcgdNewProtocolITO();
		newProtocolITO.setCustomerId(protocolTestParameter.getNewCustomerId());
		newProtocolITO.setMandantId(protocolTestParameter.getMandantId());
		newProtocolITO.setProtocolOwnerAreaId(protocolTestParameter.getNewProtocolOwnerAreaId());
		newProtocolITO.setValidSince(protocolTestParameter.getNewValidSince());
		newProtocolITO.setValidUntil(protocolTestParameter.getNewValidUntil());
		newProtocolITO.setProtocolTypeId(protocolTestParameter.getNewProtocolTypeId());
		newProtocolITO.setPromoCodeList(protocolTestParameter.getNewPromoCodeList());
		newProtocolITO.setProtocolFinancingType(BCnProtocolFinancingType.CASH_PROTOCOL);
		newProtocolITO.setProtocolState(protocolTestParameter.getNewProtocolState());
		newProtocolITO.setResponsibleUserGroup(protocolTestParameter.getNewResponsibleUserGroup());
		newProtocolITO.setTcoCode(null);
		newProtocolITO.setCashCcbCode(null);
		newProtocolITO.setLeaserCcbCode(null);
		newProtocolITO.setSentToCustomer(false);
		newProtocolITO.setSigned(false);
		newProtocolITO.setComment(null);
		newProtocolITO.setInternalComment(null);
		newProtocolITO.setConfidential(false);
		newProtocolITO.setProtocolBenefitList(protocolBenefitList);
		newProtocolITO.setOpportunityId(null);

		BCiMethodCallResult<BCiProtocolCreationResultOTO> createProtocolResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.createProtocol(newProtocolITO),
				protocolTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createProtocolResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCreationResultOTO protocolCreationResultOTO = createProtocolResult.getResult();
		BCcDataId protocolId = protocolCreationResultOTO.getProtocolId();

		BCiProtocolDetailOTO protocolDetailOTO = protocolFacade.getProtocolDetail(protocolId, null);
		Assert.assertNotNull(protocolDetailOTO);

		BCiProtocolBaseDataOTO protocolBaseDataOTO = protocolFacade.getProtocolBaseData(protocolId);
		Assert.assertNotNull(protocolBaseDataOTO);

		Assert.assertEquals(protocolBaseDataOTO.getProtocolBenefitList().size(), protocolBenefitList.size());
	}

	/**
	 * Tests {@link BCiProtocolFacade#deleteProtocol(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteProtocol() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		testDeleteMethod(
				protocolTestParameter.getProtocolId(),
				protocolFacade::deleteProtocol,
				protocolId -> protocolFacade.getProtocolDetail(protocolId, null),
				protocolTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolFacade#scheduleExternalSystemProtocolDataExport(BCcDataId)}
	 */
	@Test
	public void testScheduleExternalSystemProtocolDataExport() {

		final BCcDataId protocolId = protocolFacadeTestParameter.getProtocolTestParameter().getProtocolId();

		BCsAssert.assertMethodCall(
				() -> protocolFacade.scheduleExternalSystemProtocolDataExport(protocolId),
				protocolFacadeTestParameter.getProtocolTestParameter().getExpectedExceptions().getExpectedExternalSystemProtocolDataExportSchedulingException());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolBaseData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseData() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolBaseData(protocolTestParameter.getProtocolId()),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolBaseDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseDataOTO protocolBaseDataOTO = result.getResult();
		Assert.assertNotNull(protocolBaseDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolBaseDataForNew(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseDataForNew() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolBaseDataForNew(protocolTestParameter.getNewCustomerId()),
				protocolTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseDataOTO protocolBaseDataOTO = result.getResult();
		Assert.assertNotNull(protocolBaseDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolFacade#modifyProtocolBaseData(BCiChangedProtocolBaseDataITO, List)} m
	 */
	@Test
	public void testModifyProtocolBaseData() {
		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		final BCcDataId protocolId = protocolTestParameter.getProtocolId();

		if (protocolId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolBaseData(protocolId),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolBaseDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseDataOTO protocolBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolBaseDataOTO);

		BCiAreaAssigmentOTO protocolOwnerAreaOTO = protocolBaseDataOTO.getProtocolOwnerArea();

		List<BCcDataId> promoCodeIdList = protocolBaseDataOTO.getPromoCodeList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		List<BCiProtocolBenefitITO> benefitList = protocolBaseDataOTO.getProtocolBenefitList().stream().map(e -> {
			BCcgdProtocolBenefitITO protocolBenefitITO = new BCcgdProtocolBenefitITO();
			protocolBenefitITO.setBenefitId(e.getBenefitId());
			protocolBenefitITO.setBenefitName(e.getBenefitId() != null ? null : e.getBenefitName());
			protocolBenefitITO.setDescription(e.getDescription());

			return protocolBenefitITO;
		}).collect(Collectors.toList());

		BCcgdChangedProtocolBaseDataITO changedProtocolBaseDataITO = new BCcgdChangedProtocolBaseDataITO();
		changedProtocolBaseDataITO.setChangeTimestamp(protocolBaseDataOTO.getChangeTimestamp());
		changedProtocolBaseDataITO.setProtocolId(protocolBaseDataOTO.getProtocolId());
		changedProtocolBaseDataITO.setProtocolOwnerAreaId(protocolOwnerAreaOTO == null ? null : protocolOwnerAreaOTO.getId());
		changedProtocolBaseDataITO.setValidSince(protocolBaseDataOTO.getValidSince());
		changedProtocolBaseDataITO.setValidUntil(protocolBaseDataOTO.getValidUntil());
		changedProtocolBaseDataITO.setProtocolTypeId(protocolBaseDataOTO.getProtocolType().getId());
		changedProtocolBaseDataITO.setPromoCodeList(promoCodeIdList);
		changedProtocolBaseDataITO.setProtocolFinancingType(protocolBaseDataOTO.getProtocolFinancingType());
		changedProtocolBaseDataITO.setProtocolState(protocolBaseDataOTO.getProtocolState());
		changedProtocolBaseDataITO.setResponsibleUserGroup(protocolBaseDataOTO.getResponsibleUserGroup());
		changedProtocolBaseDataITO.setTcoCode(null);
		changedProtocolBaseDataITO.setCashCcbCode(null);
		changedProtocolBaseDataITO.setLeaserCcbCode(null);
		changedProtocolBaseDataITO.setSentToCustomer(protocolBaseDataOTO.isSentToCustomer());
		changedProtocolBaseDataITO.setSigned(protocolBaseDataOTO.isSigned());
		changedProtocolBaseDataITO.setComment(protocolBaseDataOTO.getComment());
		changedProtocolBaseDataITO.setInternalComment(protocolBaseDataOTO.getInternalComment());
		changedProtocolBaseDataITO.setConfidential(protocolBaseDataOTO.isConfidential());
		changedProtocolBaseDataITO.setProtocolBenefitList(benefitList);
		changedProtocolBaseDataITO.setOpportunityId(null);

		BCiMethodCallResult<BCiProtocolModificationResultOTO> modifyProtocolResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.modifyProtocolBaseData(changedProtocolBaseDataITO, null),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolBaseDataModificationException());

		if (modifyProtocolResult.isTestSkipped()) {
			return;
		}

		protocolBaseDataOTO = protocolFacade.getProtocolBaseData(protocolId);
		Assert.assertNotNull(protocolBaseDataOTO);
	}

	private List<BCiProtocolBenefitITO> resolveProtocolBenefitList() {

		List<BCiProtocolBenefitITO> protocolBenefitList = new ArrayList<>();
		protocolBenefitList.add(createProtocolBenefitITO(null, "Winter tires", "Test"));
		protocolBenefitList.add(createProtocolBenefitITO(null, "10% discount", "Test"));

		return protocolBenefitList;
	}

	private BCiProtocolBenefitITO createProtocolBenefitITO(
			BCcDataId aBenefitId,
			String aBenefitName,
			String aDescription) {

		BCigdProtocolBenefitITO protocolBenefitItemITO = new BCcgdProtocolBenefitITO();
		protocolBenefitItemITO.setBenefitId(aBenefitId);
		protocolBenefitItemITO.setBenefitName(aBenefitName);
		protocolBenefitItemITO.setDescription(aDescription);

		return protocolBenefitItemITO;
	}

	/**
	 * Tests {@link BCiProtocolFacade#validateProtocolAttributes(BCcDataId, BCcDataId, BCcDataId, BCcDataId, Date, Date, BCcDataId, List, BCnProtocolState, BCcDataId, BCnProtocolFinancingType, boolean, String, String, String, Long)}
	 */
	@Test
	public void testValidateProtocolAttributes() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		BCiProtocolValidationResultOTO protocolValidationResultOTO = protocolFacade.validateProtocolAttributes(
				protocolTestParameter.getNewCustomerId(),
				protocolTestParameter.getMandantId(),
				null,
				null,
				protocolTestParameter.getNewValidSince(),
				protocolTestParameter.getNewValidUntil(),
				protocolTestParameter.getNewProtocolTypeId(),
				protocolTestParameter.getNewPromoCodeList(),
				protocolTestParameter.getNewProtocolState(),
				null,
				null,
				false,
				null,
				null,
				null,
				null);

		Assert.assertNotNull(protocolValidationResultOTO);
		Assert.assertTrue(protocolValidationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolFacade#modifyProtocolState(BCiProtocolStateModificationDataITO, List)}
	 */
	@Test
	public void tesModifyProtocolState() {
		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		final BCcDataId protocolId = protocolTestParameter.getProtocolId();

		if (protocolId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolStateModificationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolStateModificationData(protocolId),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolStateModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolStateModificationDataOTO protocolStateModificationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolStateModificationDataOTO);

		BCigdProtocolStateModificationDataITO protocolStateModificationDataITO = new BCcgdProtocolStateModificationDataITO();
		protocolStateModificationDataITO.setProtocolId(protocolStateModificationDataOTO.getProtocolId());
		protocolStateModificationDataITO.setChangeTimestamp(protocolStateModificationDataOTO.getChangeTimestamp());
		protocolStateModificationDataITO.setProtocolState(BCnProtocolState.CANCELED);
		protocolStateModificationDataITO.setResponsibleUserGroup(BCnProtocolResponsibleUserGroup.OWNER);
		protocolStateModificationDataITO.setInternalComment("Test");
		protocolStateModificationDataITO.setOpportunityId(null);

		BCiMethodCallResult<BCiProtocolStateModificationResultOTO> protocolStateModificationResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.modifyProtocolState(
						protocolStateModificationDataITO,
						null),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolStateModificationException());

		if (protocolStateModificationResult.isTestSkipped()) {
			return;
		}

		BCiProtocolStateModificationResultOTO protocolStateModificationResultOTO = protocolStateModificationResult.getResult();
		Assert.assertTrue(protocolStateModificationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolDealerAccessData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolDealerAccessData() {

		BCiMethodCallResult<BCiProtocolDealerAccessDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = protocolFacade.getProtocolDealerAccessData(
							protocolFacadeTestParameter.getProtocolTestParameter().getProtocolId());
					return protocolDealerAccessDataOTO;
				},
				protocolFacadeTestParameter.getProtocolTestParameter().getExpectedExceptions().getExpectedProtocolDealerAccessDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolDealerAccessDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#modifyProtocolDealerAccessData(BCiChangedProtocolDealerAccessDataITO, boolean)}
	 */
	@Test
	public void testModifyProtocolDealerAccessData() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolDealerAccessDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = protocolFacade.getProtocolDealerAccessData(
							protocolTestParameter.getProtocolId());
					return protocolDealerAccessDataOTO;
				},
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolDealerAccessDataOTO);

		List<BCiProtocolDealerAccessItemITO> dealerList = protocolTestParameter.getProtocolDealerIdList().stream()
				.map(e -> {

					BCiProtocolDealerAccessItemOTO newDealerAccessItemOTO = protocolFacade.getProtocolDealerAccessItemForNewDealerAccess(
							protocolTestParameter.getProtocolId(),
							e);

					BCigdProtocolDealerAccessItemITO itemOTO = new BCcgdProtocolDealerAccessItemITO();
					itemOTO.setDealerId(e);
					itemOTO.setValidSince(newDealerAccessItemOTO.getValidSince());
					itemOTO.setValidUntil(newDealerAccessItemOTO.getValidUntil());
					return itemOTO;
				})
				.collect(Collectors.toList());

		final BCigdChangedProtocolDealerAccessDataITO changedProtocolDealerAccessDataITO = new BCcgdChangedProtocolDealerAccessDataITO();
		changedProtocolDealerAccessDataITO.setProtocolId(protocolDealerAccessDataOTO.getProtocolId());
		changedProtocolDealerAccessDataITO.setProtocolDealerAccessType(dealerList.isEmpty()
				? BCnProtocolDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS
				: BCnProtocolDealerAccessType.ACCESSIBLE_FOR_PARTICULAR_DEALERS);
		changedProtocolDealerAccessDataITO.setDealerList(dealerList);
		changedProtocolDealerAccessDataITO.setChangeTimestamp(protocolDealerAccessDataOTO.getChangeTimestamp());
		changedProtocolDealerAccessDataITO.setOpportunityId(null);

		BCiMethodCallResult<BCiModificationResultOTO> modifyProtocolDealerAccessDataResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.modifyProtocolDealerAccessData(changedProtocolDealerAccessDataITO, true),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataModificationException());
		if (modifyProtocolDealerAccessDataResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO protocolDealerAccessDataResultResult = modifyProtocolDealerAccessDataResult.getResult();
		Assert.assertNotNull(protocolDealerAccessDataResultResult);
		Assert.assertTrue(protocolDealerAccessDataResultResult.isSuccess());

		BCiProtocolDealerAccessDataOTO modifiedProtocolDealerAccessDataOTO = protocolFacade.getProtocolDealerAccessData(
				protocolTestParameter.getProtocolId());
		Assert.assertNotNull(modifiedProtocolDealerAccessDataOTO);
		Assert.assertEquals(
				modifiedProtocolDealerAccessDataOTO.getProtocolDealerAccessType(),
				changedProtocolDealerAccessDataITO.getProtocolDealerAccessType());

		List<BCcDataId> modifiedDealerList = modifiedProtocolDealerAccessDataOTO.getDealerList().stream()
				.map(BCiDealerInfoOTO::getDealer)
				.map(BCiKeyValueOTO::getId)
				.collect(Collectors.toList());
		List<BCcDataId> dealerIdList = changedProtocolDealerAccessDataITO.getDealerList().stream().map(BCiProtocolDealerAccessItemITO::getDealerId).collect(
				Collectors.toList());

		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedDealerList, dealerIdList));
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#getProtocolDealerAccessItemForNewDealerAccess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolDealerAccessItemForNewDealerAccess() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		List<BCcDataId> protocolDealerIdList = protocolTestParameter.getProtocolDealerIdList();
		if (protocolDealerIdList == null || protocolDealerIdList.isEmpty()) {
			return;
		}
		BCcDataId dealerAccessId = protocolDealerIdList.get(0);

		BCiMethodCallResult<BCiProtocolDealerAccessItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolDealerAccessItemForNewDealerAccess(
						protocolTestParameter.getProtocolId(),
						dealerAccessId),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = methodCallResult.getResult();

		Assert.assertEquals(protocolDealerAccessItemOTO.getDealerId(), dealerAccessId);
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#getProtocolDealerAccessItemForModifiedDealerAccess(BCcDataId, BCcDataId, Date, Date)}
	 */
	@Test
	public void testGetProtocolDealerAccessItemForModifiedDealerAccess() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolDealerAccessDataOTO> dealerAccessDataResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = protocolFacade.getProtocolDealerAccessData(
							protocolTestParameter.getProtocolId());
					return protocolDealerAccessDataOTO;
				},
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataViewingException());

		if (dealerAccessDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = dealerAccessDataResult.getResult();
		BCiProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = protocolDealerAccessDataOTO.getDealerList().stream().findFirst().orElse(
				null);

		if (protocolDealerAccessItemOTO == null) {
			return;
		}
		BCcDataId dealerId = protocolDealerAccessItemOTO.getDealerId();
		Date validSince = protocolDealerAccessItemOTO.getValidSince();
		BCiMethodCallResult<BCiProtocolDealerAccessItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolDealerAccessItemForModifiedDealerAccess(
						protocolTestParameter.getProtocolId(),
						dealerId,
						validSince,
						BCsDateTimeUtils.createCurrentDate()),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		protocolDealerAccessItemOTO = methodCallResult.getResult();

		Assert.assertEquals(protocolDealerAccessItemOTO.getDealerId(), dealerId);
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#getProtocolDealerAccessItemForDeactivatedDealerAccess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolDealerAccessItemForDeactivatedDealerAccess() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolDealerAccessDataOTO> dealerAccessDataResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = protocolFacade.getProtocolDealerAccessData(
							protocolTestParameter.getProtocolId());
					return protocolDealerAccessDataOTO;
				},
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataViewingException());

		if (dealerAccessDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolDealerAccessDataOTO protocolDealerAccessDataOTO = dealerAccessDataResult.getResult();
		BCiProtocolDealerAccessItemOTO protocolDealerAccessItemOTO = protocolDealerAccessDataOTO.getDealerList().stream().findFirst().orElse(
				null);

		if (protocolDealerAccessItemOTO == null) {
			return;
		}
		BCcDataId dealerId = protocolDealerAccessItemOTO.getDealerId();
		BCiMethodCallResult<BCiProtocolDealerAccessItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolDealerAccessItemForDeactivatedDealerAccess(
						protocolTestParameter.getProtocolId(),
						dealerId),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolDealerAccessDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		protocolDealerAccessItemOTO = methodCallResult.getResult();

		Assert.assertEquals(protocolDealerAccessItemOTO.getState(), BCnDataLifecycleState.DELETED);
		Assert.assertNull(protocolDealerAccessItemOTO.getValidSince());
		Assert.assertNull(protocolDealerAccessItemOTO.getValidUntil());
		Assert.assertEquals(protocolDealerAccessItemOTO.getDealerId(), dealerId);
	}

	/**
	 * Tests {@link BCiProtocolFacade#findDealers(BCcDataId, String, List)}
	 */
	@Test
	public void testFindDealers() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> findDealersResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.findDealers(protocolTestParameter.getProtocolId(), null, null),
				protocolFacadeTestParameter.getProtocolTestParameter().getExpectedExceptions().getExpectedProtocolDealerAccessDataModificationException());
		if (findDealersResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = findDealersResult.getResult();

		Assert.assertNotNull(dealerList);
		Assert.assertFalse(dealerList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolLeaserData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolLeaserData() {

		BCiMethodCallResult<BCiProtocolLeaserDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolLeaserDataOTO protocolLeaserDataOTO = protocolFacade.getProtocolLeaserData(
							protocolFacadeTestParameter.getProtocolTestParameter().getProtocolId());
					return protocolLeaserDataOTO;
				},
				protocolFacadeTestParameter.getProtocolTestParameter().getExpectedExceptions().getExpectedProtocolLeaserDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolLeaserDataOTO protocolLeaserDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolLeaserDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#modifyProtocolLeaserData(BCiChangedProtocolLeaserDataITO, boolean)}
	 */
	@Test
	public void testModifyProtocolLeaserData() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolLeaserDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolLeaserDataOTO protocolLeaserDataOTO = protocolFacade.getProtocolLeaserData(
							protocolTestParameter.getProtocolId());
					return protocolLeaserDataOTO;
				},
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolLeaserDataOTO protocolLeaserDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolLeaserDataOTO);

		List<BCcDataId> leaserIdList = protocolTestParameter.getProtocolLeaserIdList();
		if (leaserIdList == null) {
			leaserIdList = Collections.emptyList();
		}

		List<BCiProtocolLeaserItemITO> leaserList = leaserIdList.stream()
				.map(e -> {

					BCiProtocolLeaserItemOTO newLeaserItemOTO = protocolFacade.getProtocolLeaserItemForNewLeaser(
							protocolTestParameter.getProtocolId(),
							e);

					BCigdProtocolLeaserItemITO itemOTO = new BCcgdProtocolLeaserItemITO();
					itemOTO.setLeaserId(e);
					itemOTO.setValidSince(newLeaserItemOTO.getValidSince());
					itemOTO.setValidUntil(newLeaserItemOTO.getValidUntil());
					return itemOTO;
				})
				.collect(Collectors.toList());

		final BCigdChangedProtocolLeaserDataITO changedProtocolLeaserDataITO = new BCcgdChangedProtocolLeaserDataITO();
		changedProtocolLeaserDataITO.setProtocolId(protocolLeaserDataOTO.getProtocolId());
		changedProtocolLeaserDataITO.setLeaserMandatory(!leaserList.isEmpty());
		changedProtocolLeaserDataITO.setLeaserList(leaserList);
		changedProtocolLeaserDataITO.setChangeTimestamp(protocolLeaserDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiModificationResultOTO> modifyProtocolLeaserDataResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.modifyProtocolLeaserData(changedProtocolLeaserDataITO, true),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataModificationException());
		if (modifyProtocolLeaserDataResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO modificationResultOTO = modifyProtocolLeaserDataResult.getResult();
		Assert.assertTrue(modificationResultOTO.isSuccess());

		BCiProtocolLeaserDataOTO modifiedProtocolLeaserDataOTO = protocolFacade.getProtocolLeaserData(
				protocolTestParameter.getProtocolId());
		Assert.assertNotNull(modifiedProtocolLeaserDataOTO);
		Assert.assertEquals(
				modifiedProtocolLeaserDataOTO.isLeaserMandatory(),
				changedProtocolLeaserDataITO.isLeaserMandatory());

		List<BCcDataId> changedLeaserIdList = changedProtocolLeaserDataITO.getLeaserList().stream()
				.map(BCiProtocolLeaserItemITO::getLeaserId)
				.collect(Collectors.toList());
		List<BCcDataId> modifiedLeaserIdList = modifiedProtocolLeaserDataOTO.getLeaserList().stream()
				.map(BCiProtocolLeaserItemOTO::getLeaserId)
				.collect(Collectors.toList());
		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedLeaserIdList, changedLeaserIdList));
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#getProtocolLeaserItemForNewLeaser(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolLeaserItemForNewLeaser() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		List<BCcDataId> protocolLeaserIdList = protocolTestParameter.getProtocolLeaserIdList();
		if (protocolLeaserIdList == null || protocolLeaserIdList.isEmpty()) {
			return;
		}
		BCcDataId leaserId = protocolLeaserIdList.get(0);

		BCiMethodCallResult<BCiProtocolLeaserItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolLeaserItemForNewLeaser(
						protocolTestParameter.getProtocolId(),
						leaserId),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiProtocolLeaserItemOTO protocolLeaserItemOTO = methodCallResult.getResult();

		Assert.assertEquals(protocolLeaserItemOTO.getLeaserId(), leaserId);
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#getProtocolLeaserItemForModifiedLeaser(BCcDataId, BCcDataId, Date, Date)}
	 */
	@Test
	public void testGetProtocolLeaserItemForModifiedLeaser() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolLeaserDataOTO> leaserDataResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolLeaserDataOTO protocolLeaserDataOTO = protocolFacade.getProtocolLeaserData(
							protocolTestParameter.getProtocolId());
					return protocolLeaserDataOTO;
				},
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataViewingException());

		if (leaserDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolLeaserDataOTO protocolLeaserDataOTO = leaserDataResult.getResult();
		BCiProtocolLeaserItemOTO protocolLeaserItemOTO = protocolLeaserDataOTO.getLeaserList().stream().findFirst().orElse(null);

		if (protocolLeaserItemOTO == null) {
			return;
		}
		BCcDataId leaserId = protocolLeaserItemOTO.getLeaserId();
		Date validSince = protocolLeaserItemOTO.getValidSince();
		BCiMethodCallResult<BCiProtocolLeaserItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolLeaserItemForModifiedLeaser(
						protocolTestParameter.getProtocolId(),
						leaserId,
						validSince,
						BCsDateTimeUtils.createCurrentDate()),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		protocolLeaserItemOTO = methodCallResult.getResult();

		Assert.assertEquals(protocolLeaserItemOTO.getLeaserId(), leaserId);
	}

	/**
	 * Tests
	 * {@link BCiProtocolFacade#getProtocolLeaserItemForDeactivatedLeaser(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolLeaserItemForDeactivatedLeaser() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolLeaserDataOTO> leaserDataResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolLeaserDataOTO protocolLeaserDataOTO = protocolFacade.getProtocolLeaserData(
							protocolTestParameter.getProtocolId());
					return protocolLeaserDataOTO;
				},
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataViewingException());

		if (leaserDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolLeaserDataOTO protocolLeaserDataOTO = leaserDataResult.getResult();
		BCiProtocolLeaserItemOTO protocolLeaserItemOTO = protocolLeaserDataOTO.getLeaserList().stream().findFirst().orElse(null);

		if (protocolLeaserItemOTO == null) {
			return;
		}
		BCcDataId leaserId = protocolLeaserItemOTO.getLeaserId();
		BCiMethodCallResult<BCiProtocolLeaserItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolLeaserItemForDeactivatedLeaser(
						protocolTestParameter.getProtocolId(),
						leaserId),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolLeaserDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		protocolLeaserItemOTO = methodCallResult.getResult();

		Assert.assertEquals(protocolLeaserItemOTO.getState(), BCnDataLifecycleState.DELETED);
		Assert.assertNull(protocolLeaserItemOTO.getValidSince());
		Assert.assertNull(protocolLeaserItemOTO.getValidUntil());
		Assert.assertEquals(protocolLeaserItemOTO.getLeaserId(), leaserId);
	}

	/**
	 * Tests {@link BCiProtocolFacade#findLeasers(BCcDataId, String, List)}
	 */
	@Test
	public void testFindLeasers() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<List<BCiCustomerKeyValueOTO>> findLeaserResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.findLeasers(protocolTestParameter.getProtocolId(), null, null),
				protocolFacadeTestParameter.getProtocolTestParameter().getExpectedExceptions().getExpectedProtocolLeaserDataModificationException());
		if (findLeaserResult.isTestSkipped()) {
			return;
		}

		List<BCiCustomerKeyValueOTO> leaserList = findLeaserResult.getResult();

		Assert.assertNotNull(leaserList);
		Assert.assertFalse(leaserList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolHistoryBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolHistoryBrowseView() {

		BCiProtocolHistoryTestParameter protocolHistoryTestParameter = protocolFacadeTestParameter.getProtocolHistoryTestParameter();

		testBrowseViewMethod(
				(e) -> protocolFacade.getProtocolHistoryBrowseView(protocolHistoryTestParameter.getProtocolId(), e),
				protocolHistoryTestParameter.getProtocolHistoryFilterCondition(),
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.PROTOCOL_ID,
				protocolHistoryTestParameter.getExpectedProtocolHistoryCount(),
				protocolHistoryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolHistoryBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolHistoryBrowseExportAsyncProcess() {

		BCiProtocolHistoryTestParameter protocolHistoryTestParameter = protocolFacadeTestParameter.getProtocolHistoryTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolFacade.getProtocolHistoryBrowseExportAsyncProcess(protocolHistoryTestParameter.getProtocolId(), e),
				protocolHistoryTestParameter.getProtocolHistoryFilterCondition(),
				BCcgTOMetadata.PROTOCOL_PROTOCOL_HISTORY_ITEM_OTO.class,
				protocolHistoryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolOverlappingFixConfiguration()}
	 */
	@Test
	public void testGetProtocolOverlappingFixConfiguration() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCiMethodCallResult<BCiProtocolOverlappingFixConfigurationOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolFacade.getProtocolOverlappingFixConfiguration(),
				protocolTestParameter.getExpectedExceptions().getExpectedOverlappingFixConfigurationGettingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolOverlappingFixConfigurationOTO result = methodCallResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiProtocolFacade#getFixOverlappingProtocolsAsyncProcess(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testFixOverlappingProtocols() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> protocolFacade.getFixOverlappingProtocolsAsyncProcess(
						protocolTestParameter.getMarketId(), protocolTestParameter.getMandantId(), null),
				protocolTestParameter.getExpectedExceptions().getExpectedOverlappingProtocolsFixingException());
	}

	/**
	 * Tests {@link BCiProtocolFacade#fixInvalidProtocolCarModels()}
	 */
	@Test
	public void testFixInvalidProtocolCarModels() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		BCsAssert.assertMethodCall(
				() -> protocolFacade.fixInvalidProtocolCarModels(),
				protocolTestParameter.getExpectedExceptions().getExpectedOverlappingProtocolsFixingException());

	}

	/**
	 * Tests {@link BCiProtocolFacade#getBulkScheduleExternalSystemProtocolDataExportAsyncProcess(BCcDataId)}
	 *
	 * @throws IOException exception
	 */
	@Test
	public void testBulkScheduleExternalSystemProtocolDataExportAsyncProcess() throws IOException {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		String documentName = protocolTestParameter.getBulkScheduleExternalSystemProtocolDataExportFileName();

		BCcDataId documentId = uploadDocument(documentName);

		assertAsyncProcessMethodCall(
				() -> protocolFacade.getBulkScheduleExternalSystemProtocolDataExportAsyncProcess(documentId),
				Void.class,
				protocolTestParameter.getExpectedExceptions().getExpectedBulkScheduleExternalSystemProtocolDataExportingException());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getFixOverlappingProtocolsPreviewAsyncProcess(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetFixOverlappingProtocolsPreviewAsyncProcess() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> protocolFacade.getFixOverlappingProtocolsPreviewAsyncProcess(
						protocolTestParameter.getMarketId(),
						protocolTestParameter.getMandantId(),
						null),
				protocolTestParameter.getExpectedExceptions().getExpectedOverlappingProtocolsFixingException());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getProtocolCarModelOverlappingReportAsyncProcess(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolCarModelOverlappingReportAsyncProcess() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> protocolFacade.getProtocolCarModelOverlappingReportAsyncProcess(
						null,
						BCsFilterUtils.createFilter()),
				protocolTestParameter.getExpectedExceptions().getExpectedProtocolCarModelOverlappingReportGenerationException());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		List<BCiMandantKeyValueOTO> mandantList = protocolFacade.getAvailableMandantList(protocolTestParameter.getNewCustomerId());

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableProtocolOwnerAreaList(BCcDataId, BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetAvailableProtocolOwnerAreaList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		List<BCiAreaAssigmentOTO> protocolOwnerAreaList = protocolFacade.getAvailableProtocolOwnerAreaList(
				protocolTestParameter.getNewCustomerId(),
				protocolTestParameter.getMandantId(),
				null,
				null);

		Assert.assertNotNull(protocolOwnerAreaList);
		Assert.assertFalse(protocolOwnerAreaList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableProtocolTypeList(BCcDataId, BCcDataId, BCcDataId, Date)}
	 */
	@Test
	public void testGetAvailableProtocolTypeList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		List<BCiProtocolTypeKeyValueOTO> protocolTypeNameList = protocolFacade.getAvailableProtocolTypeList(
				protocolTestParameter.getNewCustomerId(),
				protocolTestParameter.getMandantId(),
				null,
				protocolTestParameter.getNewValidSince());

		Assert.assertNotNull(protocolTypeNameList);
		Assert.assertFalse(protocolTypeNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailablePromoCodeList(BCcDataId, BCcDataId, Date, List, boolean)}
	 */
	@Test
	public void testGetAvailablePromoCodeList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewProtocolTypeId() == null) {
			return;
		}

		List<BCiProtocolPromoCodeOTO> promoCodeList = protocolFacade.getAvailablePromoCodeList(
				null,
				protocolTestParameter.getNewProtocolTypeId(),
				protocolTestParameter.getNewValidSince(),
				null,
				false);

		Assert.assertNotNull(promoCodeList);
		Assert.assertFalse(promoCodeList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableProtocolStateList(BCcDataId, BCcDataId, BCcDataId, Date, Date, List)}
	 */
	@Test
	public void testGetAvailableProtocolStateList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		List<BCiProtocolStateOTO> protocolStateList = protocolFacade.getAvailableProtocolStateList(
				protocolTestParameter.getNewCustomerId(),
				protocolTestParameter.getMandantId(),
				null,
				protocolTestParameter.getNewValidSince(),
				protocolTestParameter.getNewValidUntil(),
				protocolTestParameter.getNewPromoCodeList());

		Assert.assertNotNull(protocolStateList);
		Assert.assertFalse(protocolStateList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableProtocolStateList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableProtocolStateList2() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getProtocolId() == null) {
			return;
		}

		List<BCiProtocolStateOTO> protocolStateList = protocolFacade.getAvailableProtocolStateList(protocolTestParameter.getProtocolId());

		Assert.assertNotNull(protocolStateList);
		Assert.assertFalse(protocolStateList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableProtocolBenefitList(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableProtocolBenefitList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewCustomerId() == null) {
			return;
		}

		List<BCiProtocolBenefitOTO> protocolBenefitList = protocolFacade.getAvailableProtocolBenefitList(
				protocolTestParameter.getNewCustomerId(),
				null);

		Assert.assertNotNull(protocolBenefitList);
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableTcoCodeList(BCcDataId, BCcDataId, Date)}
	 */
	@Test
	public void testGetAvailableTcoCodeList() {

		BCiProtocolTestParameter protocolTestParameter = protocolFacadeTestParameter.getProtocolTestParameter();
		if (protocolTestParameter.getNewProtocolTypeId() == null) {
			return;
		}

		List<BCiKeyValueOTO<String, String>> availableTcoCodeList = protocolFacade.getAvailableTcoCodeList(
				null,
				protocolTestParameter.getNewProtocolTypeId(),
				protocolTestParameter.getNewValidSince());

		Assert.assertNotNull(availableTcoCodeList);
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> marketNameList = protocolFacade.getAvailableFilterMarketNameList();

		Assert.assertNotNull(marketNameList);
		Assert.assertFalse(marketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		List<BCnMandant> mandantList = protocolFacade.getAvailableFilterMandantList();

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());

	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableFilterOwnerAreaTypeList()} ()}
	 */
	@Test
	public void testGetAvailableFilterOwnerAreaTypeList() {

		List<BCnOwnerAreaType> list = protocolFacade.getAvailableFilterOwnerAreaTypeList();

		Assert.assertNotNull(list);
		Assert.assertFalse(list.isEmpty());

	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableFilterProtocolTypeNameList(String)}
	 */
	@Test
	public void testGetAvailableFilterProtocolTypeNameList() {

		List<BCiKeyValueOTO<String, String>> protocolTypeNameList = protocolFacade.getAvailableFilterProtocolTypeNameList(null);

		Assert.assertNotNull(protocolTypeNameList);
		Assert.assertFalse(protocolTypeNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolFacade#getAvailableFilterPaymentTermLeadTimeTypeNameList()}
	 */
	@Test
	public void testGetAvailableFilterPaymentTermLeadTimeTypeNameList() {
		List<BCiKeyValueOTO<BCcDataId, String>> paymentTermLeadTimeTypeNameList = protocolFacade.getAvailableFilterPaymentTermLeadTimeTypeNameList();
		Assert.assertNotNull(paymentTermLeadTimeTypeNameList);
	}

}
