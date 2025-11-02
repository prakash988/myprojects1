package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCiProtocolRequestAssignmentTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCiProtocolRequestCarModelOptionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCiProtocolRequestCarModelTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCiProtocolRequestCarModelVersionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCiProtocolRequestFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCiProtocolRequestTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCsProtocolRequestFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestAssignmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestAssignmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelStateSwitchingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestResponsibilityOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestScoringAdoptionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestValidSinceDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestAssignmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestProtocolITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdOwnerAssignmentFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnOwnerAssignmentFilterType;

/**
 * <p>
 * Title: {@link BCtcProtocolRequestFacadeTest}
 * </p>
 * <p>
 * Description: protocol request facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 10:06 AM
 */
public class BCtcProtocolRequestFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolRequestFacade protocolRequestFacade;

	private final BCiProtocolRequestFacadeTestParameter protocolRequestFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolRequestFacadeTest}
	 *
	 * @param aProtocolRequestFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolRequestFacadeTestParameterProvider.class)
	public BCtcProtocolRequestFacadeTest(BCiProtocolRequestFacadeTestParameter aProtocolRequestFacadeTestParameter) {
		super();
		protocolRequestFacadeTestParameter = aProtocolRequestFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolRequestFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestBrowseView(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolRequestBrowseView() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		testBrowseViewMethod(
				(e) -> protocolRequestFacade.getProtocolRequestBrowseView(
						protocolRequestTestParameter.getCustomerId(),
						protocolRequestTestParameter.getProtocolId(),
						null,
						e),
				protocolRequestTestParameter.getProtocolRequestFilterCondition(),
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.PROMO_CODES,
				protocolRequestTestParameter.getExpectedProtocolRequestCount(),
				protocolRequestTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolRequestBrowseExportAsyncProcess() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolRequestFacade.getProtocolRequestBrowseExportAsyncProcess(
						protocolRequestTestParameter.getCustomerId(),
						protocolRequestTestParameter.getProtocolId(),
						null,
						e),
				protocolRequestTestParameter.getProtocolRequestFilterCondition(),
				BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_ITEM_OTO.class,
				protocolRequestTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestOverview(com.bcpraha.prj.psafs.bl.facade.to.system.BCiOwnerAssignmentFilterITO, boolean)} (BCcDataId, boolean, boolean)}
	 */
	@Test
	public void testGetUserProtocolRequestOverview() {

		BCsAssert.assertMethodCall(
				() -> {

					BCigdOwnerAssignmentFilterITO defaultOwnerAssignmentFilterITO = new BCcgdOwnerAssignmentFilterITO();
					defaultOwnerAssignmentFilterITO.setFilterType(null);
					defaultOwnerAssignmentFilterITO.setOwnerUserId(null);
					defaultOwnerAssignmentFilterITO.setOwnerAreaId(null);

					BCiProtocolRequestOverviewOTO defaultProtocolRequestOverviewOTO = protocolRequestFacade.getProtocolRequestOverview(
							defaultOwnerAssignmentFilterITO,
							true);
					Assert.assertNotNull(defaultProtocolRequestOverviewOTO);

					List<BCiOwnerAssignmentFilterOTO> availableProtocolRequestOverviewFilterList = protocolRequestFacade.getAvailableProtocolRequestOverviewFilterList();

					for (BCiOwnerAssignmentFilterOTO ownerAssignmentFilterOTO : availableProtocolRequestOverviewFilterList) {
						BCnOwnerAssignmentFilterType filterType = ownerAssignmentFilterOTO.getFilterType();

						BCigdOwnerAssignmentFilterITO ownerAssignmentFilterITO = new BCcgdOwnerAssignmentFilterITO();
						ownerAssignmentFilterITO.setFilterType(filterType);

						if (BCnPermissionLevel.ENABLED.equals(ownerAssignmentFilterOTO.getOwnerUserFiledPermissionLevel())) {
							List<BCiKeyValueOTO<BCcDataId, String>> protocolRequestOverviewUserList = protocolRequestFacade.findProtocolRequestOverviewUsers(
									filterType,
									null);

							if (protocolRequestOverviewUserList.isEmpty()) {
								continue;
							}

							BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleUserOTO = protocolRequestOverviewUserList.get(0);
							ownerAssignmentFilterITO.setOwnerUserId(salesAreaResponsibleUserOTO.getId());
							ownerAssignmentFilterITO.setOwnerAreaId(null);
						}
						else if (BCnPermissionLevel.ENABLED.equals(ownerAssignmentFilterOTO.getOwnerAreaFieldPermissionLevel())) {
							List<BCiKeyValueOTO<BCcDataId, String>> protocolRequestOverviewOwnerAreaList = protocolRequestFacade.findProtocolRequestOverviewOwnerAreas(
									filterType,
									null);

							if (protocolRequestOverviewOwnerAreaList.isEmpty()) {
								continue;
							}

							BCiKeyValueOTO<BCcDataId, String> ownerAreaOTO = protocolRequestOverviewOwnerAreaList.get(
									protocolRequestOverviewOwnerAreaList.size() - 1);
							ownerAssignmentFilterITO.setOwnerUserId(null);
							ownerAssignmentFilterITO.setOwnerAreaId(ownerAreaOTO.getId());
						}

						BCiProtocolRequestOverviewOTO protocolRequestOverviewOTO = protocolRequestFacade.getProtocolRequestOverview(
								ownerAssignmentFilterITO,
								false);

						Assert.assertNotNull(protocolRequestOverviewOTO);
						Assert.assertNotNull(protocolRequestOverviewOTO.getOwnerAssignmentFilter());
						Assert.assertEquals(filterType, protocolRequestOverviewOTO.getOwnerAssignmentFilter().getFilterType());
					}

				},
				protocolRequestFacadeTestParameter.getProtocolRequestTestParameter().getExpectedExceptions().getExpectedProtocolRequestPortletViewingException());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestResponsibilityOverview(BCcDataId)}
	 */
	@Test
	public void testGetUserProtocolRequestResponsibilityOverview() {

		BCiMethodCallResult<BCiProtocolRequestResponsibilityOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestResponsibilityOverview(null),
				protocolRequestFacadeTestParameter.getProtocolRequestTestParameter().getExpectedExceptions().getExpectedProtocolRequestResponsibilityPortletViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestResponsibilityOverviewOTO protocolRequestResponsibilityOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolRequestResponsibilityOverviewOTO);
		Assert.assertNotNull(protocolRequestResponsibilityOverviewOTO.getResponsibleUser());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#findProtocolRequestResponsibilityOverviewUsers(String)}
	 */
	@Test
	public void testFindProtocolRequestResponsibilityOverviewUsers() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.findProtocolRequestResponsibilityOverviewUsers(null),
				protocolRequestFacadeTestParameter.getProtocolRequestTestParameter().getExpectedExceptions().getExpectedProtocolRequestResponsibilityPortletViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = methodCallResult.getResult();
		Assert.assertNotNull(userList);
		Assert.assertFalse(userList.isEmpty());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#createProtocolRequest(BCcDataId, Date)}
	 */
	@Test
	public void testCreateProtocolRequest() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCcDataId protocolId = protocolRequestTestParameter.getProtocolId();
		if (protocolId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolRequestCreationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.createProtocolRequest(protocolId, null),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCreationResultOTO protocolRequestViewDescriptorOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolRequestViewDescriptorOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#createProtocolCancellationRequest(BCcDataId)}
	 */
	@Test
	public void testCreateProtocolCancellationRequest() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCcDataId protocolId = protocolRequestTestParameter.getProtocolId();
		if (protocolId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolRequestCreationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.createProtocolCancellationRequest(protocolId),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCreationResultOTO protocolRequestViewDescriptorOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolRequestViewDescriptorOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#deleteProtocolRequest(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteProtocolRequest() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		testDeleteMethod(
				protocolRequestTestParameter.getProtocolRequestId(),
				(protocolRequestId, changeTimestamp) -> protocolRequestFacade.deleteProtocolRequest(protocolRequestId, changeTimestamp),
				protocolRequestFacade::getProtocolRequestData,
				protocolRequestTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolRequestData() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO protocolRequestDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolRequestDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#initializeProtocolRequest(BCcDataId)} (BCcDataId)}
	 */
	@Test
	public void testInitializeProtocolRequest() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.initializeProtocolRequest(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolRequestDetail() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestDetail(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedGetProtocolRequestDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDetailOTO protocolRequestDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolRequestDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestValidSince(BCcDataId, BCcDataId, Date, Long, boolean)}
	 */
	@Test
	public void testModifyProtocolRequestValidSince() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestCarModelBrowseViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelBrowseView(
						protocolRequestTestParameter.getProtocolRequestId(),
						BCsFilterUtils.createFilter()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = methodCallResult.getResult();
		BCiProtocolRequestValidSinceDataOTO validSinceDataOTO = protocolRequestCarModelBrowseViewOTO.getValidSinceData();

		Calendar calendar = Calendar.getInstance(BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale());
		calendar.setTime(validSinceDataOTO.getValidSince());
		calendar.add(Calendar.DATE, 2);
		Date validSince = calendar.getTime();

		BCiMethodCallResult<BCiModificationResultOTO> modifyCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestValidSince(
						protocolRequestTestParameter.getProtocolRequestId(),
						null, validSince,
						validSinceDataOTO.getChangeTimestamp(),
						true),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestValidSinceModificationException());

		if (modifyCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO modificationResultOTO = modifyCallResult.getResult();
		Assert.assertTrue(modificationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#bulkApproveProtocolRequestCarModel(BCcDataId)}
	 */
	@Test
	public void testApproveAllProtocolRequestCarModels() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();
		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.bulkApproveProtocolRequestCarModel(protocolRequestCarModelTestParameter.getProtocolRequestId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProtocolRequestCarModelBulkApprovalException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiModificationResultOTO modificationResultOTO = methodCallResult.getResult();
		Assert.assertTrue(modificationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#bulkRejectProtocolRequestCarModel(BCcDataId)}
	 */
	@Test
	public void testBulkRejectProtocolRequestCarModel() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();
		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.bulkRejectProtocolRequestCarModel(protocolRequestCarModelTestParameter.getProtocolRequestId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProtocolRequestCarModelBulkRejectionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiModificationResultOTO modificationResultOTO = methodCallResult.getResult();
		Assert.assertTrue(modificationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestState(BCcDataId, BCnProtocolRequestState, BCnProtocolRequestResponsibleUserGroup, String, BCcDataId, Long, List)}
	 */
	@Test
	public void testModifyProtocolRequestState() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestDataOTO> getProtocolRequestDataResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

		if (getProtocolRequestDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO protocolRequestDataOTO = getProtocolRequestDataResult.getResult();

		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestState(
						protocolRequestTestParameter.getProtocolRequestId(),
						protocolRequestTestParameter.getProtocolRequestState(),
						protocolRequestDataOTO.getResponsibleUserGroup(),
						"new commet",
						null,
						protocolRequestDataOTO.getChangeTimestamp(),
						null),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestStateModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiModificationResultOTO modificationResultOTO = methodCallResult.getResult();
		Assert.assertTrue(modificationResultOTO.isSuccess());

		BCiProtocolRequestDataOTO modifiedProtocolRequestDataOTO = protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId());
		Assert.assertEquals(modifiedProtocolRequestDataOTO.getProtocolRequestState(), protocolRequestTestParameter.getProtocolRequestState());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestResponsibleUserGroup(BCcDataId, com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup, Long)}
	 */
	@Test
	public void testModifyProtocolRequestResponsibleUser() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestDataOTO> getProtocolRequestDataResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

		if (getProtocolRequestDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO protocolRequestDataOTO = getProtocolRequestDataResult.getResult();

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestResponsibleUserGroup(
						protocolRequestTestParameter.getProtocolRequestId(),
						BCnProtocolRequestResponsibleUserGroup.MANAGER,
						protocolRequestDataOTO.getChangeTimestamp()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestResponsibleUserGroupModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO modifiedProtocolRequestDataOTO = protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId());
		Assert.assertNotNull(modifiedProtocolRequestDataOTO.getResponsibleUserGroup());
		Assert.assertEquals(modifiedProtocolRequestDataOTO.getResponsibleUserGroup(), BCnProtocolRequestResponsibleUserGroup.MANAGER);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#adoptProtocolRequestSolicitationScoring(BCcDataId)}
	 */
	@Test
	public void testAdoptProtocolRequestSolicitationScoring() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestScoringAdoptionResultOTO> methodCall = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.adoptProtocolRequestSolicitationScoring(
						protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestSolicitationScoringAdoptionException());

		if (methodCall.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestScoringAdoptionResultOTO protocolRequestScoringAdoptionResultOTO = methodCall.getResult();

		Assert.assertNotNull(protocolRequestScoringAdoptionResultOTO);
		Assert.assertTrue(protocolRequestScoringAdoptionResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestSolicitationCarPoolTotalCount(BCcDataId, Integer, Long)}
	 */
	@Test
	public void testModifyProtocolRequestSolicitationCarPoolTotalCount() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestDataOTO> getProtocolRequestDataResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

		if (getProtocolRequestDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO protocolRequestDataOTO = getProtocolRequestDataResult.getResult();
		BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestSolicitationCarPoolTotalCount(
						protocolRequestTestParameter.getProtocolRequestId(), 20, protocolRequestDataOTO.getChangeTimestamp()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestSolicitationScoringAdoptionException());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestFinancingType(BCcDataId, BCnProtocolFinancingType, Long)} (BCcDataId, BCcDataId, Long)}
	 */
	@Test
	public void testModifyProtocolRequestFinancingType() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<BCiProtocolRequestDataOTO> getProtocolRequestDataResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestDataViewingException());

		if (getProtocolRequestDataResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO protocolRequestDataOTO = getProtocolRequestDataResult.getResult();

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestFinancingType(
						protocolRequestTestParameter.getProtocolRequestId(),
						BCnProtocolFinancingType.F2M_PROTOCOL,
						protocolRequestDataOTO.getChangeTimestamp()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestFinancingTypeModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestDataOTO modifiedProtocolRequestDataOTO = protocolRequestFacade.getProtocolRequestData(protocolRequestTestParameter.getProtocolRequestId());
		Assert.assertNotNull(modifiedProtocolRequestDataOTO.getProtocolRequestFinancingData());
		Assert.assertEquals(
				modifiedProtocolRequestDataOTO.getProtocolRequestFinancingData().getProtocolFinancingType(),
				BCnProtocolFinancingType.F2M_PROTOCOL);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableProtocolTypeList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableProtocolTypeList() {

		BCiProtocolRequestAssignmentTestParameter protocolRequestAssignmentTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestAssignmentTestParameter();
		if (protocolRequestAssignmentTestParameter == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailableProtocolTypeList(protocolRequestAssignmentTestParameter.getProtocolRequestId()),
				protocolRequestAssignmentTestParameter.getExpectedExceptions().getExpectedProtocolRequestAssignmentViewingException());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailablePromoCodeList(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailablePromoCodeList() {

		BCiProtocolRequestAssignmentTestParameter protocolRequestAssignmentTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestAssignmentTestParameter();
		if (protocolRequestAssignmentTestParameter == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailablePromoCodeList(
						protocolRequestAssignmentTestParameter.getProtocolRequestId(),
						protocolRequestAssignmentTestParameter.getProtocolTypeId()),
				protocolRequestAssignmentTestParameter.getExpectedExceptions().getExpectedProtocolRequestAssignmentViewingException());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestAssignment(BCiProtocolRequestAssignmentITO)}
	 */
	@Test
	public void testModifyProtocolRequestAssignment() {

		BCiProtocolRequestAssignmentTestParameter protocolRequestAssignmentTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestAssignmentTestParameter();
		if (protocolRequestAssignmentTestParameter == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolRequestAssignmentOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestAssignment(protocolRequestAssignmentTestParameter.getProtocolRequestId()),
				protocolRequestAssignmentTestParameter.getExpectedExceptions().getExpectedProtocolRequestAssignmentViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestAssignmentOTO protocolRequestAssignmentOTO = methodCallResult.getResult();

		Assert.assertNotNull(protocolRequestAssignmentOTO);

		BCigdProtocolRequestAssignmentITO protocolRequestAssignmentITO = new BCcgdProtocolRequestAssignmentITO();
		protocolRequestAssignmentITO.setProtocolRequestId(protocolRequestAssignmentOTO.getProtocolRequestId());
		protocolRequestAssignmentITO.setChangeTimestamp(protocolRequestAssignmentOTO.getChangeTimestamp());
		protocolRequestAssignmentITO.setProtocolTypeId(protocolRequestAssignmentTestParameter.getProtocolTypeId());
		protocolRequestAssignmentITO.setPromoCodeList(protocolRequestAssignmentTestParameter.getPromoCodeIdList());

		BCiMethodCallResult<BCiProtocolRequestAssignmentModificationResultOTO> modificationResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestAssignment(protocolRequestAssignmentITO),
				protocolRequestAssignmentTestParameter.getExpectedExceptions().getExpectedProtocolRequestAssignmentViewingException());

		if (modificationResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestAssignmentModificationResultOTO protocolRequestAssignmentModificationResultOTO = modificationResult.getResult();

		Assert.assertNotNull(protocolRequestAssignmentModificationResultOTO);
		Assert.assertEquals(
				protocolRequestAssignmentModificationResultOTO.isSuccess(),
				protocolRequestAssignmentTestParameter.isModificationSuccessExpected());
		Assert.assertNotNull(protocolRequestAssignmentModificationResultOTO.getProtocolId());
		Assert.assertNotNull(protocolRequestAssignmentITO.getProtocolRequestId());

		if (!protocolRequestAssignmentTestParameter.isModificationSuccessExpected()) {
			Assert.assertNotNull(protocolRequestAssignmentModificationResultOTO.getMessage());
		}
		else {

			Assert.assertNull(protocolRequestAssignmentModificationResultOTO.getMessage());
		}

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade##getProtocolRequestProtocolData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolRequestProtocolData() {
		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();
		BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestProtocolData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestProtocolDataViewingException());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade##testModifyProtocolRequestProtocolData(BCiProtocolRequestProtocolITO)}
	 */
	@Test
	public void testModifyProtocolRequestProtocolData() {
		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();
		BCiMethodCallResult<BCiProtocolRequestProtocolDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestProtocolData(protocolRequestTestParameter.getProtocolRequestId()),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestProtocolDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestProtocolDataOTO protocolRequestProtocolDataOTO = methodCallResult.getResult();

		BCigdProtocolRequestProtocolITO protocolRequestProtocolITO = new BCcgdProtocolRequestProtocolITO();
		protocolRequestProtocolITO.setProtocolRequestId(protocolRequestProtocolDataOTO.getProtocolRequestId());
		protocolRequestProtocolITO.setChangeTimestamp(protocolRequestProtocolDataOTO.getChangeTimestamp());
		protocolRequestProtocolITO.setValidSince(protocolRequestProtocolDataOTO.getValidSince());
		protocolRequestProtocolITO.setValidUntil(protocolRequestProtocolDataOTO.getValidUntil());
		protocolRequestProtocolITO.setPromoCodeIdList(protocolRequestProtocolDataOTO.getPromoCodeList().stream()
				.map(BCiKeyValueOTO::getId).collect(Collectors.toList()));
		protocolRequestProtocolITO.setComment(protocolRequestProtocolDataOTO.getComment());
		protocolRequestProtocolITO.setProtocolBenefitList(Collections.emptyList());

		BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestProtocolData(protocolRequestProtocolITO),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedProtocolRequestProtocolDataModificationException());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestCarModelBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolRequestCarModelBrowseView() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		testBrowseViewMethod(
				(e) -> protocolRequestFacade.getProtocolRequestCarModelBrowseView(protocolRequestCarModelTestParameter.getProtocolRequestId(), e),
				protocolRequestCarModelTestParameter.getProtocolRequestCarModelFilterCondition(),
				null,
				protocolRequestCarModelTestParameter.getExpectedProtocolRequestCarModelCount(),
				protocolRequestCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestCarModelBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolRequestCarModelBrowseExportAsyncProcess() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolRequestFacade.getProtocolRequestCarModelBrowseExportAsyncProcess(protocolRequestCarModelTestParameter.getProtocolRequestId(), e),
				protocolRequestCarModelTestParameter.getProtocolRequestCarModelFilterCondition(),
				Arrays.asList(
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.PROTOCOL_REQUEST_CAR_MODEL_ID,
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CURRENT_CAR_COUNT,
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.CURRENT_DISCOUNT,
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.VALID_SINCE,
						BCcgTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_ITEM_OTO.VALID_UNTIL),
				protocolRequestCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#bulkApproveProtocolRequestCarModel(BCcDataId)}
	 */
	@Test
	public void testBulkApproveProtocolRequestCarModel() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();
		protocolRequestCarModelTestParameter.getProtocolRequestId();

		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.bulkApproveProtocolRequestCarModel(protocolRequestCarModelTestParameter.getProtocolRequestId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProtocolRequestCarModelBulkApprovalException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO modificationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(modificationResultOTO);
		Assert.assertTrue(modificationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getProtocolRequestCarModelDetail(BCcDataId, BCiProtocolRequestCarModelITO)}
	 */
	@Test
	public void testGetProtocolRequestCarModelDetail() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiProtocolRequestCarModelDetailOTO> protocolRequestCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelDetail(
						protocolRequestCarModelTestParameter.getProtocolRequestCarModelId(),
						null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewProtocolRequestCarModelDetailException());

		if (protocolRequestCarModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestCarModelDetailResult.getResult();

		Assert.assertNotNull(protocolRequestCarModelDetailOTO);
		Assert.assertFalse(protocolRequestCarModelDetailOTO.isRequestedCarCountWarning());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyProtocolRequestCarModelData(BCiProtocolRequestCarModelITO)}
	 */
	@Test
	public void testModifyProtocolRequestCarModelData() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiProtocolRequestCarModelDetailOTO> protocolRequestCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelDetail(
						protocolRequestCarModelTestParameter.getProtocolRequestCarModelId(),
						null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewProtocolRequestCarModelDetailException());

		if (protocolRequestCarModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestCarModelDetailResult.getResult();
		Assert.assertNotNull(protocolRequestCarModelDetailOTO);

		List<BCnProtocolRequestCarModelState> availableStateList = protocolRequestCarModelDetailOTO.getAvailableStateList();
		BCnProtocolRequestCarModelState state = protocolRequestCarModelDetailOTO.getState();
		if (availableStateList.contains(BCnProtocolRequestCarModelState.ACCEPTED)) {
			state = BCnProtocolRequestCarModelState.ACCEPTED;
		}

		BCigdProtocolRequestCarModelITO protocolRequestCarModelITO = new BCcgdProtocolRequestCarModelITO();
		protocolRequestCarModelITO.setProtocolRequestCarModelId(protocolRequestCarModelDetailOTO.getProtocolRequestCarModelId());
		protocolRequestCarModelITO.setRequestedCarCount(protocolRequestCarModelDetailOTO.getRequestedCarCount());
		protocolRequestCarModelITO.setRequestedDiscount(protocolRequestCarModelDetailOTO.getRequestedDiscount());
		protocolRequestCarModelITO.setRequestedDiscountType(protocolRequestCarModelDetailOTO.getRequestedDiscountType());
		protocolRequestCarModelITO.setRequestedDealerRestMargin(protocolRequestCarModelDetailOTO.getRequestedDealerRestMargin());
		protocolRequestCarModelITO.setRequestedDealerRestMarginAmount(protocolRequestCarModelDetailOTO.getRequestedDealerRestMarginAmount());
		protocolRequestCarModelITO.setComment(protocolRequestCarModelDetailOTO.getComment());
		protocolRequestCarModelITO.setValidSince(protocolRequestCarModelDetailOTO.getValidSince());
		protocolRequestCarModelITO.setValidSinceManual(protocolRequestCarModelDetailOTO.isValidSinceManual());
		protocolRequestCarModelITO.setValidUntil(protocolRequestCarModelDetailOTO.getValidUntil());
		protocolRequestCarModelITO.setConflictSolutionType(null);
		protocolRequestCarModelITO.setState(state);
		protocolRequestCarModelITO.setChangeTimestamp(protocolRequestCarModelDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> protocolRequestCarModelModificationResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyProtocolRequestCarModelData(protocolRequestCarModelITO),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProtocolRequestCarModelModificationException());

		if (protocolRequestCarModelModificationResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelModificationResultOTO requestCarModelModificationResultOTO = protocolRequestCarModelModificationResult.getResult();
		BCiProtocolRequestCarModelItemOTO currentProtocolRequestCarModelItemOTO = requestCarModelModificationResultOTO.getCurrentProtocolRequestCarModelItem();

		if (BCnProtocolRequestCarModelState.NONE.equals(state)) {
			Assert.assertNull(currentProtocolRequestCarModelItemOTO.getRequestedCarCount());
			Assert.assertNull(currentProtocolRequestCarModelItemOTO.getRequestedDiscount());
			Assert.assertNull(currentProtocolRequestCarModelItemOTO.getComment());
			Assert.assertNull(currentProtocolRequestCarModelItemOTO.getValidSince());
			Assert.assertNull(currentProtocolRequestCarModelItemOTO.getValidUntil());
		}
		else {
			Assert.assertEquals(currentProtocolRequestCarModelItemOTO.getRequestedCarCount(), protocolRequestCarModelITO.getRequestedCarCount());
			Assert.assertEquals(currentProtocolRequestCarModelItemOTO.getRequestedDiscount(), protocolRequestCarModelITO.getRequestedDiscount());
			Assert.assertEquals(currentProtocolRequestCarModelItemOTO.getComment(), protocolRequestCarModelITO.getComment());
			Assert.assertEquals(currentProtocolRequestCarModelItemOTO.getValidUntil(), protocolRequestCarModelITO.getValidUntil());
		}

		Assert.assertEquals(currentProtocolRequestCarModelItemOTO.getState(), protocolRequestCarModelITO.getState());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#resetProtocolRequestCarModel(BCcDataId, Long)}
	 */
	@Test
	public void testResetProtocolRequestCarModel() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelTestParameter.getProtocolRequestCarModelId();

		BCiMethodCallResult<BCiProtocolRequestCarModelDetailOTO> protocolRequestCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelDetail(protocolRequestCarModelId, null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewProtocolRequestCarModelDetailException());

		if (protocolRequestCarModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestCarModelDetailResult.getResult();

		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.resetProtocolRequestCarModel(
						protocolRequestCarModelId,
						protocolRequestCarModelDetailOTO.getChangeTimestamp()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProtocolRequestCarModelResettingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelModificationResultOTO resetCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(resetCarModelResult);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#switchProtocolRequestCarModelState(BCcDataId, Long)}
	 */
	@Test
	public void testSwitchProtocolRequestCarModelState() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelTestParameter.getProtocolRequestCarModelId();

		BCiMethodCallResult<BCiProtocolRequestCarModelDetailOTO> protocolRequestCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelDetail(protocolRequestCarModelId, null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewProtocolRequestCarModelDetailException());

		if (protocolRequestCarModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestCarModelDetailResult.getResult();

		BCiMethodCallResult<BCiProtocolRequestCarModelStateSwitchingResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.switchProtocolRequestCarModelState(
						protocolRequestCarModelId,
						protocolRequestCarModelDetailOTO.getChangeTimestamp()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProtocolRequestCarModelStateSwitchingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelStateSwitchingResultOTO resultOTO = methodCallResult.getResult();
		Assert.assertNotNull(resultOTO);

		Assert.assertTrue(resultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getCarModelDetail(BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetail() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getCarModelDetail(protocolRequestCarModelTestParameter.getProtocolRequestCarModelId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getCarModelDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetailForNew() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getCarModelDetailForNew(protocolRequestCarModelTestParameter.getProtocolRequestId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#createCarModel(BCcDataId, BCiCarModelITO)}
	 */
	@Test
	public void testCreateCarModel() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiCarModelDetailOTO> carModelDetailForNewResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getCarModelDetailForNew(protocolRequestCarModelTestParameter.getProtocolRequestId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailForNewException());

		if (carModelDetailForNewResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailForNew = carModelDetailForNewResult.getResult();

		BCiCarModelITO carModelITO = getCarModelITO(
				carModelDetailForNew,
				BCsFacadeTestUtils.createExternalCarLineId(2L),
				"test car model name",
				"VP");

		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.createCarModel(protocolRequestCarModelTestParameter.getProtocolRequestId(), carModelITO),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedCarModelCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelModificationResultOTO carModelModificationResult = methodCallResult.getResult();
		Assert.assertNotNull(carModelModificationResult);
	}

	private BCcgdCarModelAttributeITO getCarModelAttributeITO(BCiCarModelAttributeOTO aCarModelAttributeOTO) {
		List<String> carModelAttributeValueList = aCarModelAttributeOTO.getValueList().stream()
				.map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		BCcgdCarModelAttributeITO carModelAttributeITO = new BCcgdCarModelAttributeITO();
		carModelAttributeITO.setCarModelAttributeAssignmentType(aCarModelAttributeOTO.getCarModelAttributeAssignmentType());
		carModelAttributeITO.setValueList(carModelAttributeValueList);

		return carModelAttributeITO;
	}

	private BCiCarModelITO getCarModelITO(
			BCiCarModelDetailOTO aCarModelDetailForNew,
			BCcDataId aDefaultCarLineId,
			String aDefaultCarName,
			String aDefaultCarUtilization) {

		BCiCarModelAttributeITO carBodyITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarBody());
		BCiCarModelAttributeITO carCountryITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarCountry());
		BCiCarModelAttributeITO carCustomerSegmentITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarCustomerSegment());
		BCiCarModelAttributeITO carDesignITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarDesign());
		BCiCarModelAttributeITO carEngineITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarEngine());
		BCiCarModelAttributeITO carFuelITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarFuel());
		BCiCarModelAttributeITO carGearBoxITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarGearBox());

		BCiCarModelYearAttributeOTO carModelYearOTO = aCarModelDetailForNew.getCarModelYear();
		BCcgdCarModelAttributeITO carModelYearITO = new BCcgdCarModelAttributeITO();
		carModelYearITO.setCarModelAttributeAssignmentType(carModelYearOTO.getCarModelAttributeAssignmentType());
		carModelYearITO.setValueList(carModelYearOTO.getValueList());

		BCcgdCarModelITO carModelITO = new BCcgdCarModelITO();
		carModelITO.setActive(aCarModelDetailForNew.isActive());
		carModelITO.setCarBody(carBodyITO);
		carModelITO.setCarCountry(carCountryITO);
		carModelITO.setCarCustomerSegment(carCustomerSegmentITO);
		carModelITO.setCarDesign(carDesignITO);
		carModelITO.setCarEngine(carEngineITO);
		carModelITO.setCarFuel(carFuelITO);
		carModelITO.setCarGearBox(carGearBoxITO);
		carModelITO.setCarLineId(aCarModelDetailForNew.getCarLine() != null
				? aCarModelDetailForNew.getCarLine().getId() : aDefaultCarLineId);
		carModelITO.setCarModelName(
				aCarModelDetailForNew.getCarModelName() != null ? aCarModelDetailForNew.getCarModelName() : aDefaultCarName);
		carModelITO.setCarModelYear(carModelYearITO);
		carModelITO.setCarUtilization(
				aCarModelDetailForNew.getCarUtilization() != null ? aCarModelDetailForNew.getCarUtilization().getId() : aDefaultCarUtilization);
		carModelITO.setDescription(aCarModelDetailForNew.getDescription());
		carModelITO.setYear(aCarModelDetailForNew.getYear());

		return carModelITO;
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#resetProtocolRequestCarModel(BCcDataId, Long)}
	 */
	@Test
	public void testReplaceCarModelDetail() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelTestParameter.getProtocolRequestCarModelId();

		BCiMethodCallResult<BCiProtocolRequestCarModelDetailOTO> protocolRequestCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelDetail(protocolRequestCarModelId, null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewProtocolRequestCarModelDetailException());

		if (protocolRequestCarModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestCarModelDetailResult.getResult();

		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.replaceCarModel(
						protocolRequestCarModelTestParameter.getProtocolRequestCarModelId(),
						protocolRequestCarModelDetailOTO.getChangeTimestamp()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelModificationResultOTO carModelModificationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelModificationResultOTO);
		Assert.assertNotEquals(
				carModelModificationResultOTO.getCurrentProtocolRequestCarModelItem().getCarModelCode(),
				protocolRequestCarModelDetailOTO.getCarModelCode());
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#modifyCarModel(BCcDataId, Long, BCiCarModelITO, Long, BCiDataFilterITO, boolean)}
	 */
	@Test
	public void testModifyCarModel() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelTestParameter.getProtocolRequestCarModelId();

		BCiMethodCallResult<BCiCarModelDetailOTO> carModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getCarModelDetail(protocolRequestCarModelId),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailException());

		if (carModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = carModelDetailResult.getResult();

		BCiCarModelITO carModelITO = getCarModelITO(
				carModelDetailOTO,
				BCsFacadeTestUtils.createExternalCarLineId(2L),
				"test car model name",
				"VP");

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> modifyCarModelResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.modifyCarModel(
						protocolRequestCarModelId,
						carModelDetailOTO.getChangeTimestamp(),
						carModelITO,
						carModelDetailOTO.getChangeTimestamp(),
						emptyFilter,
						false),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedCarModelModificationException());

		if (modifyCarModelResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelModificationResultOTO carModelModificationResult = modifyCarModelResult.getResult();
		Assert.assertNotNull(carModelModificationResult);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#addCarModel(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testAddCarModel() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		// add the record
		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.addCarModel(
						protocolRequestCarModelTestParameter.getProtocolRequestId(),
						protocolRequestCarModelTestParameter.getProtocolBaseConditionCarModelId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolRequestCarModelModificationResultOTO addCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(addCarModelResult);

		// test that the browse view has one more record than before
		testBrowseViewMethod(
				e -> protocolRequestFacade.getProtocolRequestCarModelBrowseView(
						protocolRequestCarModelTestParameter.getProtocolRequestId(),
						e),
				protocolRequestCarModelTestParameter.getProtocolRequestCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolRequestCarModelTestParameter.getExpectedProtocolRequestCarModelCount() + 1,
				protocolRequestCarModelTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableCarModelList(BCcDataId, Boolean, Boolean, String)}
	 */
	@Test
	public void testGetAvailableCarModelList() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<List<BCiProtocolBaseConditionCarModelOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailableCarModelList(
						protocolRequestCarModelTestParameter.getProtocolRequestId(),
						protocolRequestCarModelTestParameter.isOnlyOpenCarModels(),
						protocolRequestCarModelTestParameter.isOnlySignificantCarModels(),
						null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedAvailableCarModelListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = methodCallResult.getResult();
		Assert.assertNotNull(availableCarModelList);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#addCarModelList(BCcDataId, List)}
	 */
	@Test
	public void testAddCarModelList() {
		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		// add the record
		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.addCarModelList(
						protocolRequestCarModelTestParameter.getProtocolRequestId(),
						List.of(protocolRequestCarModelTestParameter.getProtocolBaseConditionCarModelId())),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedCarModelListAddingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO addCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(addCarModelResult);

		// test that the browse view has one more record than before
		testBrowseViewMethod(
				e -> protocolRequestFacade.getProtocolRequestCarModelBrowseView(
						protocolRequestCarModelTestParameter.getProtocolRequestId(),
						e),
				protocolRequestCarModelTestParameter.getProtocolRequestCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolRequestCarModelTestParameter.getExpectedProtocolRequestCarModelCount() + 1,
				protocolRequestCarModelTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableCarModelDetail(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCarModelDetail() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiAvailableProtocolBaseConditionCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailableCarModelDetail(protocolRequestCarModelTestParameter.getProtocolRequestId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedAvailableCarModelDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiAvailableProtocolBaseConditionCarModelDetailOTO availableCarModelDetail = methodCallResult.getResult();
		Assert.assertNotNull(availableCarModelDetail);

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = availableCarModelDetail.getAvailableProtocolBaseConditionCarModelList();
		Assert.assertNotNull(availableCarModelList);
	}

	/**
	 * Tests protocol request car model option assignment detail
	 */
	@Test
	public void testGetProtocolRequestCarModelOptionAssignmentDetail() {
		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelOptionTestParameter.getProtocolRequestCarModelId();

		if (protocolRequestCarModelId == null) {
			return;
		}

		BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = getProtocolRequestCarModelOptionAssignmentDetail(
				protocolRequestCarModelId);

		if (carModelOptionAssignmentDetailOTO == null) {
			return;
		}

		protocolRequestFacade.rollbackProtocolRequestCarModelOptionAssignmentTransaction(
				protocolRequestCarModelId,
				carModelOptionAssignmentDetailOTO.getCarModelOptionAssignmentTransactionId());
	}

	/**
	 * Tests protocol request car model option browse view
	 */
	@Test
	public void testGetProtocolRequestCarModelOptionBrowseView() {

		testCarModelOptionWithRollback(
				(aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId) -> {
					getProtocolRequestCarModelOptionBrowseView(aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId);
					return null;
				});
	}

	private BCiCarModelOptionAssignmentBrowseViewOTO getProtocolRequestCarModelOptionBrowseView(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelOptionAssignmentTransactionId) {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		BCiMethodCallResult<BCiCarModelOptionAssignmentBrowseViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelOptionBrowseView(
						aProtocolRequestCarModelId,
						aCarModelOptionAssignmentTransactionId,
						BCsFilterUtils.createFilter()),
				protocolRequestCarModelOptionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = methodCallResult.getResult();

		Assert.assertNotNull(carModelOptionAssignmentBrowseViewOTO);
		Assert.assertEquals(
				carModelOptionAssignmentBrowseViewOTO.getTotalCount().intValue(),
				protocolRequestCarModelOptionTestParameter.getExpectedProtocolRequestCarModelOptionCount().intValue());

		return carModelOptionAssignmentBrowseViewOTO;
	}

	/**
	 * Tests protocol request car model option browse export
	 */
	@Test
	public void testGetProtocolRequestCarModelOptionBrowseExportAsyncProcess() {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		testCarModelOptionWithRollback(
				(aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId) -> {
					testBrowseExportAsyncMethod(
							(e) -> protocolRequestFacade.getProtocolRequestCarModelOptionBrowseExportAsyncProcess(
									aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId, e),
							null,
							Arrays.asList(
									BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT,
									BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CODE),
							protocolRequestCarModelOptionTestParameter.getExpectedExceptions());
					return null;
				});
	}

	/**
	 * Tests protocol request car model option selection modification
	 */
	@Test
	public void testModifyProtocolRequestCarModelOptionSelection() {

		testModifyCarModelOption(
				true,
				null,
				null,
				(aProtocolRequestCarModelId, aCarModelOptionId, aCarModelOptionAssignmentTransactionId, aIsSelected, aDiscount, aDiscountAmount, aChangeTimestamp) ->
						protocolRequestFacade.modifyProtocolRequestCarModelOptionSelection(
								aProtocolRequestCarModelId,
								aCarModelOptionId,
								aCarModelOptionAssignmentTransactionId,
								aIsSelected,
								aChangeTimestamp));
	}

	/**
	 * Tests protocol request car model option discount modification
	 */
	@Test
	public void testModifyProtocolRequestCarModelOptionDiscount() {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		testModifyCarModelOption(
				null, protocolRequestCarModelOptionTestParameter.getDiscount(),
				null,
				(aProtocolRequestCarModelId, aCarModelOptionId, aCarModelOptionAssignmentTransactionId, aIsSelected, aDiscount, aDiscountAmount, aChangeTimestamp) ->
						protocolRequestFacade.modifyProtocolRequestCarModelOptionDiscount(
								aProtocolRequestCarModelId,
								aCarModelOptionId,
								aCarModelOptionAssignmentTransactionId,
								aDiscount,
								aChangeTimestamp));
	}

	/**
	 * Tests protocol request car model option discount amount modification
	 */
	@Test
	public void testModifyProtocolRequestCarModelOptionDiscountAmount() {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		testModifyCarModelOption(
				null, null,
				protocolRequestCarModelOptionTestParameter.getDiscountAmount(),
				(aProtocolRequestCarModelId, aCarModelOptionId, aCarModelOptionAssignmentTransactionId, aIsSelected, aDiscount, aDiscountAmount, aChangeTimestamp) ->
						protocolRequestFacade.modifyProtocolRequestCarModelOptionDiscountAmount(
								aProtocolRequestCarModelId,
								aCarModelOptionId,
								aCarModelOptionAssignmentTransactionId,
								aDiscountAmount,
								aChangeTimestamp));
	}

	private void testModifyCarModelOption(
			Boolean aIsSelected, BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			BCiProtocolRequestCarModelOptionModificationFunction aOptionModificationFunction) {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();
		BCcDataId protocolRequestId = protocolRequestCarModelOptionTestParameter.getProtocolRequestId();
		BCcDataId carModeOptionId = protocolRequestCarModelOptionTestParameter.getCarModelOptionId();

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		BCcDataId protocolRequestCarModelId = testCarModelOptionWithCommit(
				protocolRequestId,
				(aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId) -> {

					BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = getProtocolRequestCarModelOptionBrowseView(
							aProtocolRequestCarModelId,
							aCarModelOptionAssignmentTransactionId,
							filter);
					if (carModelOptionAssignmentBrowseViewOTO == null || carModelOptionAssignmentBrowseViewOTO.getData().isEmpty()) {
						return null;
					}

					BCiCarModelOptionAssignmentItemOTO carModelOptionAssignmentItemOTO = carModelOptionAssignmentBrowseViewOTO.getData().stream()
							.filter(aCarModelOptionAssignmentItemOTO -> aCarModelOptionAssignmentItemOTO.getCarModelOptionId().equals(carModeOptionId))
							.findFirst()
							.orElse(null);

					if (carModelOptionAssignmentItemOTO == null) {
						return null;
					}

					BCcDataId carModelOptionId = carModelOptionAssignmentItemOTO.getCarModelOptionId();
					Long changeTimestamp = carModelOptionAssignmentItemOTO.getChangeTimestamp();

					BCiMethodCallResult<BCiCarModelOptionAssignmentModificationResultOTO> modifyCarModelOptionCallResult = BCsAssert.assertMethodCall(
							() -> aOptionModificationFunction.apply(
									aProtocolRequestCarModelId,
									carModelOptionId,
									aCarModelOptionAssignmentTransactionId,
									aIsSelected,
									aDiscount,
									aDiscountAmount, changeTimestamp),
							protocolRequestCarModelOptionTestParameter.getExpectedExceptions().getExpectedModificationException());

					if (modifyCarModelOptionCallResult.isTestSkipped()) {
						return null;
					}

					BCiCarModelOptionAssignmentModificationResultOTO carModelOptionAssignmentModificationResultOTO = modifyCarModelOptionCallResult.getResult();
					BCiCarModelOptionAssignmentItemOTO currentCarModelOptionAssignmentItem = carModelOptionAssignmentModificationResultOTO.getCurrentCarModelOptionAssignmentItem();
					if (aIsSelected == null) {
						Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(currentCarModelOptionAssignmentItem.getDiscount().getValue(), aDiscount));
						Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
								currentCarModelOptionAssignmentItem.getDiscountAmount().getValue(),
								aDiscountAmount));
					}
					else {
						Assert.assertEquals(currentCarModelOptionAssignmentItem.getIsSelected().getValue(), aIsSelected);
					}

					return carModelOptionAssignmentBrowseViewOTO;
				});

		if (protocolRequestCarModelId == null) {
			return;
		}

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = getProtocolRequestCarModelOptionBrowseView(
				protocolRequestCarModelId,
				null,
				filter);
		if (carModelOptionAssignmentBrowseViewOTO == null || carModelOptionAssignmentBrowseViewOTO.getData().isEmpty()) {
			return;
		}

		BCiCarModelOptionAssignmentItemOTO resultCarModelOptionAssignmentItemOTO = carModelOptionAssignmentBrowseViewOTO.getData().stream()
				.filter(aCarModelOptionAssignmentItemOTO -> aCarModelOptionAssignmentItemOTO.getCarModelOptionId().equals(carModeOptionId))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(resultCarModelOptionAssignmentItemOTO);

		if (aIsSelected == null) {
			Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(resultCarModelOptionAssignmentItemOTO.getDiscount().getValue(), aDiscount));
			Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
					resultCarModelOptionAssignmentItemOTO.getDiscountAmount().getValue(),
					aDiscountAmount));
		}
		else {
			Assert.assertEquals(resultCarModelOptionAssignmentItemOTO.getIsSelected().getValue(), aIsSelected);
		}

	}

	interface BCiProtocolRequestCarModelOptionModificationFunction {
		BCiCarModelOptionAssignmentModificationResultOTO apply(
				BCcDataId aProtocolRequestCarModelId,
				BCcDataId aCarModelOptionId,
				BCcDataId aCarModelOptionAssignmentTransactionId,
				Boolean aIsSelected, BigDecimal aDiscount,
				BigDecimal aDiscountAmount,
				Long aChangeTimestamp);
	}

	private <T> BCcDataId testCarModelOptionWithCommit(
			BCcDataId aProtocolRequestId,
			BiFunction<BCcDataId, BCcDataId, T> aTestFunction) {

		return testCarModelOption(
				aTestFunction,
				(aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId) -> {

					BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelBrowseView(
							aProtocolRequestId,
							BCsFilterUtils.createFilter());

					BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = protocolRequestCarModelBrowseViewOTO.getData().stream()
							.filter(aProtocolRequestCarModelItemOTO -> aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId().equals(
									aProtocolRequestCarModelId))
							.findFirst()
							.orElse(null);

					if (protocolRequestCarModelItemOTO == null) {
						return null;
					}

					protocolRequestFacade.commitProtocolRequestCarModelOptionAssignmentTransaction(
							aProtocolRequestCarModelId,
							aCarModelOptionAssignmentTransactionId,
							protocolRequestCarModelItemOTO.getChangeTimestamp());

					return null;
				});
	}

	private <T> BCcDataId testCarModelOptionWithRollback(BiFunction<BCcDataId, BCcDataId, T> aTestFunction) {

		return testCarModelOption(
				aTestFunction,
				(aProtocolRequestCarModelId, aCarModelOptionAssignmentTransactionId) -> {
					protocolRequestFacade.rollbackProtocolRequestCarModelOptionAssignmentTransaction(
							aProtocolRequestCarModelId,
							aCarModelOptionAssignmentTransactionId);
					return null;
				});
	}

	private <T> BCcDataId testCarModelOption(
			BiFunction<BCcDataId, BCcDataId, T> aTestFunction,
			BiFunction<BCcDataId, BCcDataId, T> aCommitRollbackFunction) {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelOptionTestParameter.getProtocolRequestCarModelId();

		if (protocolRequestCarModelId != null) {
			return null;
		}

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = addCarModel();

		if (protocolRequestCarModelModificationResultOTO == null) {
			return null;
		}

		protocolRequestCarModelId = protocolRequestCarModelModificationResultOTO.getCurrentProtocolRequestCarModelItem().getProtocolRequestCarModelId();

		// start version transaction
		BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = getProtocolRequestCarModelOptionAssignmentDetail(
				protocolRequestCarModelId);

		if (carModelOptionAssignmentDetailOTO == null) {
			return null;
		}

		BCcDataId carModelVersionAssignmentTransactionId = carModelOptionAssignmentDetailOTO.getCarModelOptionAssignmentTransactionId();

		// test
		T result = aTestFunction.apply(protocolRequestCarModelId, carModelVersionAssignmentTransactionId);
		if (result == null) {
			return null;
		}

		// commit rollback
		aCommitRollbackFunction.apply(protocolRequestCarModelId, carModelVersionAssignmentTransactionId);

		return protocolRequestCarModelId;
	}

	/**
	 * Tests protocol request car model version assignment detail
	 */
	@Test
	public void testGetProtocolRequestCarModelVersionAssignmentDetail() {
		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelVersionTestParameter.getProtocolRequestCarModelId();

		if (protocolRequestCarModelId == null) {
			return;
		}

		BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = getProtocolRequestCarModelVersionAssignmentDetail(
				protocolRequestCarModelId);

		if (carModelVersionAssignmentDetailOTO == null) {
			return;
		}

		protocolRequestFacade.rollbackProtocolRequestCarModelVersionAssignmentTransaction(
				protocolRequestCarModelId,
				carModelVersionAssignmentDetailOTO.getCarModelVersionAssignmentTransactionId());
	}

	/**
	 * Tests protocol request car model version browse view
	 */
	@Test
	public void testGetProtocolRequestCarModelVersionBrowseView() {

		testCarModelVersionWithRollback(
				null,
				(aProtocolRequestCarModelId, aCarModelVersionAssignmentTransactionId) -> {
					getProtocolRequestCarModelVersionBrowseView(aProtocolRequestCarModelId, aCarModelVersionAssignmentTransactionId);
					return null;
				});
	}

	private BCiCarModelVersionAssignmentBrowseViewOTO getProtocolRequestCarModelVersionBrowseView(
			BCcDataId aProtocolRequestCarModelId, BCcDataId aCarModelVersionAssignmentTransactionId) {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		BCiMethodCallResult<BCiCarModelVersionAssignmentBrowseViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelVersionBrowseView(
						aProtocolRequestCarModelId,
						aCarModelVersionAssignmentTransactionId,
						BCsFilterUtils.createFilter()),
				protocolRequestCarModelVersionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = methodCallResult.getResult();

		Assert.assertNotNull(carModelVersionAssignmentBrowseViewOTO);
		Assert.assertEquals(
				carModelVersionAssignmentBrowseViewOTO.getTotalCount().intValue(),
				protocolRequestCarModelVersionTestParameter.getExpectedProtocolRequestCarModelVersionCount().intValue());

		return carModelVersionAssignmentBrowseViewOTO;
	}

	/**
	 * Tests protocol request car model version browse export
	 */
	@Test
	public void testGetProtocolRequestCarModelVersionBrowseExportAsyncProcess() {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		testCarModelVersionWithRollback(
				null,
				(aProtocolRequestCarModelId, aCarModelVersionAssignmentTransactionId) -> {
					testBrowseExportAsyncMethod(
							(e) -> protocolRequestFacade.getProtocolRequestCarModelVersionBrowseExportAsyncProcess(
									aProtocolRequestCarModelId, aCarModelVersionAssignmentTransactionId, e),
							null,
							Arrays.asList(
									BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED,
									BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_COUNT),
							protocolRequestCarModelOptionTestParameter.getExpectedExceptions());
					return null;
				});
	}

	/**
	 * Tests protocol request car model version selection modification
	 */
	@Test
	public void testModifyProtocolRequestCarModelVersionSelection() {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		testModifyCarModelVersion(
				null,
				protocolRequestCarModelVersionTestParameter.getIsSelected(),
				protocolRequestCarModelVersionTestParameter.getIsSelected() ? 0 : null,
				(aProtocolRequestCarModelId, aCarModelVersionId, aCarModelVersionAssignmentTransactionId, aIsSelected, aCarCount, aChangeTimestamp) ->
						protocolRequestFacade.modifyProtocolRequestCarModelVersionSelection(
								aProtocolRequestCarModelId,
								aCarModelVersionId,
								aCarModelVersionAssignmentTransactionId,
								aIsSelected,
								aChangeTimestamp));
	}

	/**
	 * Tests protocol request car model version car count modification
	 */
	@Test
	public void testModifyProtocolRequestCarModelVersionCarCount() {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		BCcDataId protocolRequestCarModelIdResult = testModifyCarModelVersion(
				null,
				true,
				0,
				(aProtocolRequestCarModelId, aCarModelVersionId, aCarModelVersionAssignmentTransactionId, aIsSelected, aCarCount, aChangeTimestamp) ->
						protocolRequestFacade.modifyProtocolRequestCarModelVersionSelection(
								aProtocolRequestCarModelId,
								aCarModelVersionId,
								aCarModelVersionAssignmentTransactionId,
								aIsSelected,
								aChangeTimestamp));

		if (protocolRequestCarModelIdResult == null) {
			return;
		}

		testModifyCarModelVersion(
				protocolRequestCarModelIdResult,
				true,
				protocolRequestCarModelVersionTestParameter.getCarCount(),
				(aProtocolRequestCarModelId, aCarModelVersionId, aCarModelVersionAssignmentTransactionId, aIsSelected, aCarCount, aChangeTimestamp) ->
						protocolRequestFacade.modifyProtocolRequestCarModelVersionCarCount(
								aProtocolRequestCarModelId,
								aCarModelVersionId,
								aCarModelVersionAssignmentTransactionId,
								aCarCount,
								aChangeTimestamp));
	}

	private BCcDataId testModifyCarModelVersion(
			BCcDataId aProtocolRequestCarModelId,
			Boolean aIsSelected,
			Integer aCarCount,
			BCiProtocolRequestCarModelVersionModificationFunction aVersionModificationFunction) {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();
		BCcDataId protocolRequestId = protocolRequestCarModelVersionTestParameter.getProtocolRequestId();
		BCcDataId carModeVersionId = protocolRequestCarModelVersionTestParameter.getCarModelVersionId();

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		BCcDataId protocolRequestCarModelIdResult = testCarModelVersionWithCommit(
				protocolRequestId,
				aProtocolRequestCarModelId,
				(protocolRequestCarModelId, aCarModelVersionAssignmentTransactionId) -> {

					BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = getProtocolRequestCarModelVersionBrowseView(
							protocolRequestCarModelId,
							aCarModelVersionAssignmentTransactionId,
							filter);

					if (carModelVersionAssignmentBrowseViewOTO == null || carModelVersionAssignmentBrowseViewOTO.getData().isEmpty()) {
						return null;
					}

					BCiCarModelVersionAssignmentItemOTO carModelVersionAssignmentItemOTO = carModelVersionAssignmentBrowseViewOTO.getData().stream()
							.filter(aCarModelVersionAssignmentItemOTO -> aCarModelVersionAssignmentItemOTO.getCarModelVersionId().equals(carModeVersionId))
							.findFirst()
							.orElse(null);

					if (carModelVersionAssignmentItemOTO == null) {
						return null;
					}

					BCcDataId carModelVersionId = carModelVersionAssignmentItemOTO.getCarModelVersionId();
					Long changeTimestamp = carModelVersionAssignmentItemOTO.getChangeTimestamp();

					BCiMethodCallResult<BCiCarModelVersionAssignmentModificationResultOTO> modifyCarModelVersionCallResult = BCsAssert.assertMethodCall(
							() -> aVersionModificationFunction.apply(
									protocolRequestCarModelId,
									carModelVersionId,
									aCarModelVersionAssignmentTransactionId,
									aIsSelected,
									aCarCount,
									changeTimestamp),
							protocolRequestCarModelVersionTestParameter.getExpectedExceptions().getExpectedModificationException());

					if (modifyCarModelVersionCallResult.isTestSkipped()) {
						return null;
					}

					BCiCarModelVersionAssignmentModificationResultOTO carModelVersionAssignmentModificationResultOTO = modifyCarModelVersionCallResult.getResult();
					BCiCarModelVersionAssignmentItemOTO currentCarModelVersionAssignmentItem = carModelVersionAssignmentModificationResultOTO.getCurrentCarModelVersionAssignmentItem();
					Assert.assertEquals(currentCarModelVersionAssignmentItem.getIsSelected().getValue(), aIsSelected);
					Assert.assertEquals(currentCarModelVersionAssignmentItem.getCarCount().getValue(), aCarCount);
					return carModelVersionAssignmentBrowseViewOTO;
				});

		if (protocolRequestCarModelIdResult == null) {
			return null;
		}

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = getProtocolRequestCarModelVersionBrowseView(
				protocolRequestCarModelIdResult,
				null,
				filter);
		if (carModelVersionAssignmentBrowseViewOTO == null || carModelVersionAssignmentBrowseViewOTO.getData().isEmpty()) {
			return null;
		}

		BCiCarModelVersionAssignmentItemOTO resultCarModelVersionAssignmentItemOTO = carModelVersionAssignmentBrowseViewOTO.getData().stream()
				.filter(aCarModelVersionAssignmentItemOTO -> aCarModelVersionAssignmentItemOTO.getCarModelVersionId().equals(carModeVersionId))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(resultCarModelVersionAssignmentItemOTO);
		Assert.assertEquals(resultCarModelVersionAssignmentItemOTO.getIsSelected().getValue(), aIsSelected);
//		Assert.assertEquals(resultCarModelVersionAssignmentItemOTO.getCarCount().getValue(), aCarCount);

		return protocolRequestCarModelIdResult;
	}

	interface BCiProtocolRequestCarModelVersionModificationFunction {
		BCiCarModelVersionAssignmentModificationResultOTO apply(
				BCcDataId aProtocolRequestCarModelId,
				BCcDataId aCarModelVersionId,
				BCcDataId aCarModelVersionAssignmentTransactionId,
				Boolean aIsSelected,
				Integer aCarCount,
				Long aChangeTimestamp);
	}

	private <T> BCcDataId testCarModelVersionWithCommit(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			BiFunction<BCcDataId, BCcDataId, T> aTestFunction) {

		return testCarModelVersion(
				aProtocolRequestCarModelId,
				aTestFunction,
				(protocolRequestCarModelId, aCarModelVersionAssignmentTransactionId) -> {

					BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelBrowseView(
							aProtocolRequestId,
							BCsFilterUtils.createFilter());

					BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = protocolRequestCarModelBrowseViewOTO.getData().stream()
							.filter(aProtocolRequestCarModelItemOTO -> aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId().equals(
									protocolRequestCarModelId))
							.findFirst()
							.orElse(null);

					if (protocolRequestCarModelItemOTO == null) {
						return null;
					}

					protocolRequestFacade.commitProtocolRequestCarModelVersionAssignmentTransaction(
							protocolRequestCarModelId,
							aCarModelVersionAssignmentTransactionId,
							protocolRequestCarModelItemOTO.getChangeTimestamp(),
							true);

					return null;
				});
	}

	private <T> BCcDataId testCarModelVersionWithRollback(
			BCcDataId aProtocolRequestCarModelId, BiFunction<BCcDataId, BCcDataId, T> aTestFunction) {

		return testCarModelVersion(
				aProtocolRequestCarModelId,
				aTestFunction,
				(protocolRequestCarModelId, aCarModelVersionAssignmentTransactionId) -> {
					protocolRequestFacade.rollbackProtocolRequestCarModelVersionAssignmentTransaction(
							protocolRequestCarModelId,
							aCarModelVersionAssignmentTransactionId);
					return null;
				});
	}

	private <T> BCcDataId testCarModelVersion(
			BCcDataId aProtocolRequestCarModelId,
			BiFunction<BCcDataId, BCcDataId, T> aTestFunction,
			BiFunction<BCcDataId, BCcDataId, T> aCommitRollbackFunction) {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelId;

		if (protocolRequestCarModelId == null) {
			protocolRequestCarModelId = protocolRequestCarModelVersionTestParameter.getProtocolRequestCarModelId();
		}

		if (protocolRequestCarModelId == null) {
			BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = addCarModel();

			if (protocolRequestCarModelModificationResultOTO == null) {
				return null;
			}

			protocolRequestCarModelId = protocolRequestCarModelModificationResultOTO.getCurrentProtocolRequestCarModelItem().getProtocolRequestCarModelId();
		}

		// start version transaction
		BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = getProtocolRequestCarModelVersionAssignmentDetail(
				protocolRequestCarModelId);

		if (carModelVersionAssignmentDetailOTO == null) {
			return null;
		}

		BCcDataId carModelVersionAssignmentTransactionId = carModelVersionAssignmentDetailOTO.getCarModelVersionAssignmentTransactionId();

		// test
		T result = aTestFunction.apply(protocolRequestCarModelId, carModelVersionAssignmentTransactionId);
		if (result == null) {
			return null;
		}

		// commit rollback
		aCommitRollbackFunction.apply(protocolRequestCarModelId, carModelVersionAssignmentTransactionId);

		return protocolRequestCarModelId;
	}

	private BCiCarModelOptionAssignmentDetailOTO getProtocolRequestCarModelOptionAssignmentDetail(BCcDataId aProtocolRequestCarModelId) {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		BCiMethodCallResult<BCiCarModelOptionAssignmentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelOptionAssignmentDetail(aProtocolRequestCarModelId),
				protocolRequestCarModelOptionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelOptionAssignmentDetailOTO);
		return carModelOptionAssignmentDetailOTO;
	}

	private BCiCarModelOptionAssignmentBrowseViewOTO getProtocolRequestCarModelOptionBrowseView(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelOptionTestParameter();

		BCiMethodCallResult<BCiCarModelOptionAssignmentBrowseViewOTO> carModelOptionBrowseViewCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelOptionBrowseView(
						aProtocolRequestCarModelId,
						aCarModelOptionAssignmentTransactionId,
						aDataFilter),
				protocolRequestCarModelOptionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (carModelOptionBrowseViewCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = carModelOptionBrowseViewCallResult.getResult();

		return carModelOptionAssignmentBrowseViewOTO;
	}

	private BCiCarModelVersionAssignmentDetailOTO getProtocolRequestCarModelVersionAssignmentDetail(BCcDataId aProtocolRequestCarModelId) {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		BCiMethodCallResult<BCiCarModelVersionAssignmentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelVersionAssignmentDetail(aProtocolRequestCarModelId),
				protocolRequestCarModelVersionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelVersionAssignmentDetailOTO);
		return carModelVersionAssignmentDetailOTO;
	}

	private BCiCarModelVersionAssignmentBrowseViewOTO getProtocolRequestCarModelVersionBrowseView(
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelVersionTestParameter();

		BCiMethodCallResult<BCiCarModelVersionAssignmentBrowseViewOTO> carModelVersionBrowseViewCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProtocolRequestCarModelVersionBrowseView(
						aProtocolRequestCarModelId,
						aCarModelVersionAssignmentTransactionId,
						aDataFilter),
				protocolRequestCarModelVersionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (carModelVersionBrowseViewCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = carModelVersionBrowseViewCallResult.getResult();

		return carModelVersionAssignmentBrowseViewOTO;
	}

	private BCiProtocolRequestCarModelModificationResultOTO addCarModel() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<BCiProtocolRequestCarModelModificationResultOTO> addCarModelCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.addCarModel(
						protocolRequestCarModelTestParameter.getProtocolRequestId(),
						protocolRequestCarModelTestParameter.getProtocolBaseConditionCarModelId()),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (addCarModelCallResult.isTestSkipped()) {
			return null;
		}
		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = addCarModelCallResult.getResult();

		Assert.assertNotNull(protocolRequestCarModelModificationResultOTO);
		return protocolRequestCarModelModificationResultOTO;
	}

	/**
	 * Tests profitability study car model detail
	 */
	@Test
	public void testGetProfitabilityStudyCarModelDetail() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCcDataId protocolRequestCarModelId = protocolRequestCarModelTestParameter.getProtocolRequestCarModelId();
		if (protocolRequestCarModelId == null) {
			return;
		}

		BCiMethodCallResult<BCiProfitabilityStudyCarModelDetailOTO> profitabilityStudyCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getProfitabilityStudyCarModelDetail(protocolRequestCarModelId),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedProfitabilityStudyCarModelDetailException());

		if (profitabilityStudyCarModelDetailResult.isTestSkipped()) {
			return;
		}
		BCiProfitabilityStudyCarModelDetailOTO profitabilityStudyCarModelDetailOTO = profitabilityStudyCarModelDetailResult.getResult();

		Assert.assertNotNull(profitabilityStudyCarModelDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#findResponsibleUsers(String)}
	 */
	@Test
	public void testFindResponsibleUsers() {

		BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestCarModelTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.findResponsibleUsers(
						null),
				protocolRequestCarModelTestParameter.getExpectedExceptions().getExpectedFindResponsibleUsersException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> responsibleUsers = methodCallResult.getResult();
		Assert.assertNotNull(responsibleUsers);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<String, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailableFilterMarketNameList(),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedGetAvailableFilterMarketNameListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = methodCallResult.getResult();
		Assert.assertNotNull(availableFilterMarketNameList);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<List<BCnMandant>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailableFilterMandantList(),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedGetAvailableFilterMandantListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCnMandant> availableFilterMandantList = methodCallResult.getResult();
		Assert.assertNotNull(availableFilterMandantList);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableFilterOwnerAreaTypeList()} ()}
	 */
	@Test
	public void testGetAvailableFilterOwnerAreaTypeList() {

		List<BCnOwnerAreaType> list = protocolRequestFacade.getAvailableFilterOwnerAreaTypeList();

		Assert.assertNotNull(list);
		Assert.assertFalse(list.isEmpty());

	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableFilterProtocolTypeNameList(String)}
	 */
	@Test
	public void testGetAvailableFilterProtocolTypeNameList() {

		BCiProtocolRequestTestParameter protocolRequestTestParameter = protocolRequestFacadeTestParameter.getProtocolRequestTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<String, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolRequestFacade.getAvailableFilterProtocolTypeNameList(null),
				protocolRequestTestParameter.getExpectedExceptions().getExpectedGetAvailableFilterProtocolTypeNameListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<String, String>> availableFilterProtocolTypeNameList = methodCallResult.getResult();
		Assert.assertNotNull(availableFilterProtocolTypeNameList);
	}

	/**
	 * Tests {@link BCiProtocolRequestFacade#getAvailableFilterPaymentTermLeadTimeTypeNameList()}
	 */
	@Test
	public void testGetAvailableFilterPaymentTermLeadTimeTypeNameList() {
		List<BCiKeyValueOTO<BCcDataId, String>> paymentTermLeadTimeTypeNameList = protocolRequestFacade.getAvailableFilterPaymentTermLeadTimeTypeNameList();
		Assert.assertNotNull(paymentTermLeadTimeTypeNameList);
	}
}
