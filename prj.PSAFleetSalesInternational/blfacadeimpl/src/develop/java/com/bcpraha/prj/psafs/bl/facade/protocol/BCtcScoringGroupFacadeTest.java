package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupPromoCodeSelectionType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCiScoringGroupCarModelTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCiScoringGroupFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCiScoringGroupTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCsScoringGroupFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdChangedScoringGroupBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdNewScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupValidationAttributesITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiChangedScoringGroupBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiNewScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationAttributesITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdChangedScoringGroupBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCigdNewScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcScoringGroupFacadeTest}
 * </p>
 * <p>
 * Description: BCtcScoringGroupFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 14:40
 */
public class BCtcScoringGroupFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiScoringGroupFacade scoringGroupFacade;

	private final BCiScoringGroupFacadeTestParameter scoringGroupFacadeTestParameter;

	/**
	 * Constructs {@link BCtcScoringGroupFacadeTest}
	 *
	 * @param aScoringGroupFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsScoringGroupFacadeTestParameterProvider.class)
	public BCtcScoringGroupFacadeTest(BCiScoringGroupFacadeTestParameter aScoringGroupFacadeTestParameter) {
		super();
		scoringGroupFacadeTestParameter = aScoringGroupFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetScoringGroupBrowseView() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		testBrowseViewMethod(
				scoringGroupFacade::getScoringGroupBrowseView,
				null,
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.SCORING_GROUP_NAME,
				scoringGroupTestParameter.getExpectedScoringGroupCount(),
				scoringGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetScoringGroupBrowseExportAsyncProcess() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		testBrowseExportAsyncMethod(
				scoringGroupFacade::getScoringGroupBrowseExportAsyncProcess,
				scoringGroupTestParameter.getScoringGroupFilterCondition(),
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_ITEM_OTO.class,
				scoringGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupDetail(BCcDataId)}
	 */
	@Test
	public void testGetScoringGroupDetail() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		testViewDetailMethod(
				scoringGroupTestParameter.getScoringGroupId(),
				scoringGroupFacade::getScoringGroupDetail,
				scoringGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupDetailForNew()}
	 */
	@Test
	public void testGetScoringGroupDetailForNew() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		BCiMethodCallResult<BCiScoringGroupDetailOTO> result = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.getScoringGroupDetailForNew(),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiScoringGroupDetailOTO scoringGroupDetailOTO = result.getResult();
		Assert.assertNotNull(scoringGroupDetailOTO);
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#createScoringGroup(BCiNewScoringGroupITO, List)}.
	 */
	@Test
	public void testCreateScoringGroup() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();
//
//		BCiMethodCallResult<BCiScoringGroupBaseDataOTO> dataForNewResult = BCsAssert.assertMethodCall(
//				() -> scoringGroupFacade.getScoringGroupBaseDataForNew(),
//				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupBaseDataForNewException());
//
//		if (dataForNewResult.isTestSkipped()) {
//			return;
//		}
//		BCiScoringGroupBaseDataOTO scoringGroupBaseDataForNewOTO = dataForNewResult.getResult();
//		Date validSince = scoringGroupTestParameter.getValidSince();

		BCcgdScoringGroupValidationAttributesITO scoringGroupValidationAttributesITO = new BCcgdScoringGroupValidationAttributesITO();
		scoringGroupValidationAttributesITO.setScoringGroupId(null);
		scoringGroupValidationAttributesITO.setMarketId(scoringGroupTestParameter.getMarketId());
		scoringGroupValidationAttributesITO.setMandantId(scoringGroupTestParameter.getMandantId());
		scoringGroupValidationAttributesITO.setValidSince(scoringGroupTestParameter.getValidSince());
		scoringGroupValidationAttributesITO.setValidUntil(null);
		scoringGroupValidationAttributesITO.setCarModelSetId(scoringGroupTestParameter.getCarModelSetId());
		scoringGroupValidationAttributesITO.setScoringGroupProtocolTypeList(Collections.emptyList());
		scoringGroupValidationAttributesITO.setAutomaticScoringAllowed(scoringGroupTestParameter.isAutomaticScoringAllowed());
		scoringGroupValidationAttributesITO.setPromoCodeSelectionType(scoringGroupTestParameter.getScoringGroupPromoCodeSelectionType());

		BCiMethodCallResult<List<BCiAvailableProtocolTypeItemOTO>> availableResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.getAvailableProtocolTypeList(
						scoringGroupValidationAttributesITO),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupProtocolTypesAdditionException());

		if (availableResult.isTestSkipped()) {
			return;
		}
		List<BCiAvailableProtocolTypeItemOTO> availableProtocolTypeList = availableResult.getResult();

		List<BCcDataId> baseConditionIdList = availableProtocolTypeList.stream().map(BCiAvailableProtocolTypeItemOTO::getProtocolBaseConditionId).collect(
				Collectors.toList());

		BCiMethodCallResult<BCiScoringGroupProtocolTypeModificationResultOTO> addResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.addScoringGroupProtocolTypes(
						scoringGroupValidationAttributesITO,
						baseConditionIdList),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupProtocolTypesAdditionException());

		BCiScoringGroupProtocolTypeModificationResultOTO scoringGroupProtocolTypeModificationResultOTO = addResult.getResult();

		if (!scoringGroupProtocolTypeModificationResultOTO.isSuccess()) {
			return;
		}

		List<BCiScoringGroupProtocolTypeITO> protocolTypeList = scoringGroupProtocolTypeModificationResultOTO.getProtocolTypeList().stream().map(
				a -> {
					BCcgdScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO = new BCcgdScoringGroupProtocolTypeITO();
					scoringGroupProtocolTypeITO.setProtocolTypeId(a.getProtocolTypeId());
					scoringGroupProtocolTypeITO.setPointsFrom(a.getPointsFrom());
					return scoringGroupProtocolTypeITO;
				}).collect(Collectors.toList());

		String scoringGroupName = "scoring group name";
		final BCigdNewScoringGroupITO newScoringGroupITO = new BCcgdNewScoringGroupITO();
		newScoringGroupITO.setMarketId(scoringGroupTestParameter.getMarketId());
		newScoringGroupITO.setMandantId(scoringGroupTestParameter.getMandantId());
		newScoringGroupITO.setScoringGroupName(scoringGroupName);
		newScoringGroupITO.setCarModelSetId(scoringGroupProtocolTypeModificationResultOTO.getCarModelSet().getId());
		newScoringGroupITO.setValidSince(scoringGroupProtocolTypeModificationResultOTO.getValidSince());
		newScoringGroupITO.setValidUntil(scoringGroupProtocolTypeModificationResultOTO.getValidUntil());
		newScoringGroupITO.setSolicitationOrder(1);
		newScoringGroupITO.setAutomaticScoringAllowed(scoringGroupTestParameter.isAutomaticScoringAllowed());
		newScoringGroupITO.setAutomaticProtocolApprovalForDefaultLevelAllowed(scoringGroupTestParameter.isAutomaticScoringAllowed());
		newScoringGroupITO.setMinForcedManualSolicitationScoringPointThreshold(scoringGroupTestParameter.getMinForcedManualSolicitationScoringPointThreshold());
		newScoringGroupITO.setPromoCodeSelectionType(scoringGroupTestParameter.isAutomaticScoringAllowed()
				? BCnScoringGroupPromoCodeSelectionType.AUTOMATIC
				: BCnScoringGroupPromoCodeSelectionType.MANUAL);
		newScoringGroupITO.setDefaultProtocolValidityType(BCnProtocolValidityType.END_OF_30_DAYS);
		newScoringGroupITO.setProtocolTypeList(protocolTypeList);

		BCiMethodCallResult<BCiScoringGroupModificationResultOTO> createResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.createScoringGroup(newScoringGroupITO, null),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createResult.isTestSkipped()) {
			return;
		}

		BCiScoringGroupModificationResultOTO resultOTO = createResult.getResult();
		Assert.assertNotNull(resultOTO);

		BCcDataId scoringGroupId = resultOTO.getScoringGroupId();
		Assert.assertNotNull(scoringGroupId);
		BCiScoringGroupDetailOTO scoringGroupDetailOTO = scoringGroupFacade.getScoringGroupDetail(scoringGroupId);

		Assert.assertNotNull(scoringGroupDetailOTO);
		Assert.assertEquals(scoringGroupDetailOTO.getScoringGroupName(), scoringGroupName);
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#deleteScoringGroup(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteScoringGroup() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		testDeleteMethod(
				scoringGroupTestParameter.getScoringGroupId(),
				scoringGroupFacade::deleteScoringGroup,
				scoringGroupFacade::getScoringGroupDetail,
				scoringGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupBaseData(BCcDataId)}
	 */
	@Test
	public void testGetScoringGroupBaseData() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		testViewDetailMethod(
				scoringGroupTestParameter.getScoringGroupId(),
				scoringGroupFacade::getScoringGroupBaseData,
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupBaseDataException());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupBaseDataForNew()}
	 */
	@Test
	public void testGetScoringGroupBaseDataForNew() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		BCiMethodCallResult<BCiScoringGroupBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.getScoringGroupBaseDataForNew(),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupBaseDataForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiScoringGroupBaseDataOTO scoringGroupBaseDataOTO = result.getResult();
		Assert.assertNotNull(scoringGroupBaseDataOTO);
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#modifyScoringGroupBaseData(BCiChangedScoringGroupBaseDataITO, List)}.
	 */
	@Test
	public void testModifyScoringGroupBaseData() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		BCcDataId scoringGroupId = scoringGroupTestParameter.getScoringGroupId();

		if (scoringGroupId == null) {
			return;
		}

		BCiMethodCallResult<BCiScoringGroupBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.getScoringGroupBaseData(scoringGroupId),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiScoringGroupBaseDataOTO scoringGroupBaseDataDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(scoringGroupBaseDataDetailOTO);

		List<BCiScoringGroupProtocolTypeITO> scoringGroupProtocolTypeList = scoringGroupBaseDataDetailOTO.getProtocolTypeList().stream()
				.map(aProtocolType -> {
					BCcgdScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO = new BCcgdScoringGroupProtocolTypeITO();
					scoringGroupProtocolTypeITO.setProtocolTypeId(aProtocolType.getProtocolTypeId());
					scoringGroupProtocolTypeITO.setPointsFrom(aProtocolType.getPointsFrom());
					return scoringGroupProtocolTypeITO;
				})
				.collect(Collectors.toList());

		String scoringGroupName = "scoring group name";
		final BCigdChangedScoringGroupBaseDataITO changedScoringGroupITO = new BCcgdChangedScoringGroupBaseDataITO();
		changedScoringGroupITO.setScoringGroupId(scoringGroupId);
		changedScoringGroupITO.setScoringGroupName(scoringGroupName);
		changedScoringGroupITO.setCarModelSetId(scoringGroupBaseDataDetailOTO.getCarModelSet().getId());
		changedScoringGroupITO.setValidSince(scoringGroupBaseDataDetailOTO.getValidSince());
		changedScoringGroupITO.setValidUntil(scoringGroupBaseDataDetailOTO.getValidUntil());
		changedScoringGroupITO.setSolicitationOrder(scoringGroupBaseDataDetailOTO.getSolicitationOrder());
		changedScoringGroupITO.setAutomaticScoringAllowed(scoringGroupBaseDataDetailOTO.isAutomaticScoringAllowed());
		changedScoringGroupITO.setAutomaticProtocolApprovalForDefaultLevelAllowed(scoringGroupBaseDataDetailOTO.isAutomaticProtocolApprovalForDefaultLevelAllowed());
		changedScoringGroupITO.setMinForcedManualSolicitationScoringPointThreshold(scoringGroupBaseDataDetailOTO.getMinForcedManualSolicitationScoringPointThreshold());
		changedScoringGroupITO.setPromoCodeSelectionType(scoringGroupTestParameter.isAutomaticScoringAllowed()
				? BCnScoringGroupPromoCodeSelectionType.AUTOMATIC
				: BCnScoringGroupPromoCodeSelectionType.MANUAL);
		changedScoringGroupITO.setDefaultProtocolValidityType(scoringGroupBaseDataDetailOTO.getDefaultProtocolValidityType());
		changedScoringGroupITO.setProtocolTypeList(scoringGroupProtocolTypeList);
		changedScoringGroupITO.setChangeTimestamp(scoringGroupBaseDataDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiScoringGroupModificationResultOTO> modifyScoringGroupResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.modifyScoringGroupBaseData(changedScoringGroupITO, null),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyScoringGroupResult.isTestSkipped()) {
			return;
		}

		BCiScoringGroupDetailOTO newScoringGroupDetailOTO = scoringGroupFacade.getScoringGroupDetail(scoringGroupId);

		Assert.assertNotNull(newScoringGroupDetailOTO);
		Assert.assertEquals(newScoringGroupDetailOTO.getScoringGroupName(), scoringGroupName);
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#validateScoringGroupAttributes(BCiScoringGroupValidationAttributesITO)}
	 */
	@Test
	public void testValidateScoringGroupAttributes() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		List<BCiScoringGroupProtocolTypeITO> scoringGroupProtocolTypeCollection = scoringGroupTestParameter.getProtocolTypeIdList().stream()
				.map(aProtocolTypeId -> {
					BCcgdScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO = new BCcgdScoringGroupProtocolTypeITO();
					scoringGroupProtocolTypeITO.setProtocolTypeId(aProtocolTypeId);
					scoringGroupProtocolTypeITO.setPointsFrom(new BigDecimal(0));
					return scoringGroupProtocolTypeITO;
				})
				.collect(Collectors.toList());

		BCcgdScoringGroupValidationAttributesITO scoringGroupValidationAttributesITO = new BCcgdScoringGroupValidationAttributesITO();
		scoringGroupValidationAttributesITO.setScoringGroupId(scoringGroupTestParameter.getScoringGroupId());
		scoringGroupValidationAttributesITO.setMarketId(scoringGroupTestParameter.getMarketId());
		scoringGroupValidationAttributesITO.setMandantId(scoringGroupTestParameter.getMandantId());
		scoringGroupValidationAttributesITO.setValidSince(scoringGroupTestParameter.getValidSince());
		scoringGroupValidationAttributesITO.setValidUntil(scoringGroupTestParameter.getValidUntil());
		scoringGroupValidationAttributesITO.setCarModelSetId(scoringGroupTestParameter.getCarModelSetId());
		scoringGroupValidationAttributesITO.setAutomaticScoringAllowed(scoringGroupTestParameter.isAutomaticScoringAllowed());
		scoringGroupValidationAttributesITO.setPromoCodeSelectionType(scoringGroupTestParameter.getScoringGroupPromoCodeSelectionType());
		scoringGroupValidationAttributesITO.setScoringGroupProtocolTypeList(scoringGroupProtocolTypeCollection);

		BCiMethodCallResult<BCiScoringGroupValidationResultOTO> result = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.validateScoringGroupAttributes(scoringGroupValidationAttributesITO),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupAttributesValidationException());

		BCiScoringGroupValidationResultOTO scoringGroupValidationResultOTO = result.getResult();

		Assert.assertNotNull(scoringGroupValidationResultOTO);
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getAvailableProtocolTypeList(BCiScoringGroupValidationAttributesITO)}
	 */
	@Test
	public void testAvailableProtocolTypeList() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		List<BCiScoringGroupProtocolTypeITO> scoringGroupProtocolTypeCollection = scoringGroupTestParameter.getProtocolTypeIdList().stream()
				.map(aProtocolTypeId -> {
					BCcgdScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO = new BCcgdScoringGroupProtocolTypeITO();
					scoringGroupProtocolTypeITO.setProtocolTypeId(aProtocolTypeId);
					scoringGroupProtocolTypeITO.setPointsFrom(new BigDecimal(0));
					return scoringGroupProtocolTypeITO;
				})
				.collect(Collectors.toList());

		BCcgdScoringGroupValidationAttributesITO scoringGroupValidationAttributesITO = new BCcgdScoringGroupValidationAttributesITO();
		scoringGroupValidationAttributesITO.setScoringGroupId(scoringGroupTestParameter.getScoringGroupId());
		scoringGroupValidationAttributesITO.setMarketId(scoringGroupTestParameter.getMarketId());
		scoringGroupValidationAttributesITO.setMandantId(scoringGroupTestParameter.getMandantId());
		scoringGroupValidationAttributesITO.setValidSince(scoringGroupTestParameter.getValidSince());
		scoringGroupValidationAttributesITO.setValidUntil(scoringGroupTestParameter.getValidUntil());
		scoringGroupValidationAttributesITO.setCarModelSetId(scoringGroupTestParameter.getCarModelSetId());
		scoringGroupValidationAttributesITO.setScoringGroupProtocolTypeList(scoringGroupProtocolTypeCollection);
		scoringGroupValidationAttributesITO.setAutomaticScoringAllowed(scoringGroupTestParameter.isAutomaticScoringAllowed());
		scoringGroupValidationAttributesITO.setPromoCodeSelectionType(scoringGroupTestParameter.getScoringGroupPromoCodeSelectionType());

		BCiMethodCallResult<List<BCiAvailableProtocolTypeItemOTO>> result = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.getAvailableProtocolTypeList(scoringGroupValidationAttributesITO),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedAvailableProtocolTypeListException());

		List<BCiAvailableProtocolTypeItemOTO> availableProtocolTypeList = result.getResult();

		Assert.assertNotNull(availableProtocolTypeList);
		Assert.assertEquals(availableProtocolTypeList.size(), scoringGroupTestParameter.getExpectedProtocolTypeCount());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#addScoringGroupProtocolTypes(BCiScoringGroupValidationAttributesITO, List)}
	 */
	@Test
	public void testAddScoringGroupProtocolTypes() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		List<BCiScoringGroupProtocolTypeITO> scoringGroupProtocolTypeCollection = scoringGroupTestParameter.getProtocolTypeIdList().stream()
				.map(aProtocolTypeId -> {
					BCcgdScoringGroupProtocolTypeITO scoringGroupProtocolTypeITO = new BCcgdScoringGroupProtocolTypeITO();
					scoringGroupProtocolTypeITO.setProtocolTypeId(aProtocolTypeId);
					scoringGroupProtocolTypeITO.setPointsFrom(new BigDecimal(0));
					return scoringGroupProtocolTypeITO;
				})
				.collect(Collectors.toList());

		BCcgdScoringGroupValidationAttributesITO scoringGroupValidationAttributesITO = new BCcgdScoringGroupValidationAttributesITO();
		scoringGroupValidationAttributesITO.setScoringGroupId(scoringGroupTestParameter.getScoringGroupId());
		scoringGroupValidationAttributesITO.setMarketId(scoringGroupTestParameter.getMarketId());
		scoringGroupValidationAttributesITO.setMandantId(scoringGroupTestParameter.getMandantId());
		scoringGroupValidationAttributesITO.setValidSince(scoringGroupTestParameter.getValidSince());
		scoringGroupValidationAttributesITO.setValidUntil(scoringGroupTestParameter.getValidUntil());
		scoringGroupValidationAttributesITO.setCarModelSetId(scoringGroupTestParameter.getCarModelSetId());
		scoringGroupValidationAttributesITO.setScoringGroupProtocolTypeList(scoringGroupProtocolTypeCollection);
		scoringGroupValidationAttributesITO.setAutomaticScoringAllowed(scoringGroupTestParameter.isAutomaticScoringAllowed());
		scoringGroupValidationAttributesITO.setPromoCodeSelectionType(scoringGroupTestParameter.getScoringGroupPromoCodeSelectionType());
		BCiMethodCallResult<BCiScoringGroupProtocolTypeModificationResultOTO> result = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.addScoringGroupProtocolTypes(
						scoringGroupValidationAttributesITO,
						scoringGroupTestParameter.getProtocolBaseConditionIdList()),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupProtocolTypesAdditionException());

		BCiScoringGroupProtocolTypeModificationResultOTO scoringGroupProtocolTypeModificationResultOTO = result.getResult();

		Assert.assertNotNull(scoringGroupProtocolTypeModificationResultOTO);
		Assert.assertEquals(scoringGroupProtocolTypeModificationResultOTO.isSuccess(), scoringGroupTestParameter.getExpectedSuccess());
		Assert.assertEquals(scoringGroupProtocolTypeModificationResultOTO.getValidSince(), scoringGroupTestParameter.getExpectedValidSince());
		Assert.assertEquals(scoringGroupProtocolTypeModificationResultOTO.getValidUntil(), scoringGroupTestParameter.getExpectedValidUntil());

		Assert.assertEquals(
				scoringGroupProtocolTypeModificationResultOTO.getCarModelSet() == null
						? null
						: scoringGroupProtocolTypeModificationResultOTO.getCarModelSet().getId(),
				scoringGroupTestParameter.getExpectedCarModelSetId());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#modifyScoringGroupState(BCcDataId, BCnScoringGroupState, Long)}
	 */
	@Test
	public void testModifyScoringGroupState() {
		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		BCcDataId scoringGroupId = scoringGroupTestParameter.getScoringGroupId();

		if (scoringGroupId == null) {
			return;
		}

		BCiMethodCallResult<BCiScoringGroupDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.getScoringGroupDetail(scoringGroupTestParameter.getScoringGroupId()),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiScoringGroupDetailOTO scoringGroupDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(scoringGroupDetailOTO);

		BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.modifyScoringGroupState(
						scoringGroupId,
						BCnScoringGroupState.ACTIVE,
						scoringGroupDetailOTO.getChangeTimestamp()),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupStateModificationException());

		BCiScoringGroupDetailOTO newScoringGroupDetailOTO = scoringGroupFacade.getScoringGroupDetail(scoringGroupId);

		Assert.assertNotNull(newScoringGroupDetailOTO);
		Assert.assertEquals(newScoringGroupDetailOTO.getState(), BCnScoringGroupState.ACTIVE);
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupHistoryData(BCcDataId)}
	 */
	@Test
	public void testGetScoringGroupHistoryData() {

		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();

		testViewDetailMethod(
				scoringGroupTestParameter.getScoringGroupId(),
				scoringGroupFacade::getScoringGroupHistoryData,
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupHistoryDataException());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupCarModelBrowseView(BCcDataId, Date, BCiDataFilterITO)}
	 */
	@Test
	public void testGetScoringGroupCarModelBrowseView() {
		BCiScoringGroupCarModelTestParameter scoringGroupCarModelTestParameter = scoringGroupFacadeTestParameter.getScoringGroupCarModelTestParameter();

		testBrowseViewMethod(
				e -> scoringGroupFacade.getScoringGroupCarModelBrowseView(
						scoringGroupCarModelTestParameter.getScoringGroupId(),
						scoringGroupCarModelTestParameter.getReferenceDate(),
						e),
				null,
				scoringGroupCarModelTestParameter.getScoringGroupFilterCondition(),
				null,
				scoringGroupCarModelTestParameter.getExpectedScoringGroupCarModelCount(),
				scoringGroupCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupCarModelBrowseExportAsyncProcess(BCcDataId, Date, BCiExportDataFilterITO)}
	 */
	@Test
	public void testScoringGroupCarModelBrowseExportAsyncProcess() {
		BCiScoringGroupCarModelTestParameter scoringGroupCarTestParameter = scoringGroupFacadeTestParameter.getScoringGroupCarModelTestParameter();
		List<String> fieldNameList = Arrays.asList(
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID,
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME,
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_GROUP_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE
		);

		List<BCiGridConfigFieldOTO> gridConfigFieldList = fieldNameList.stream().map(e -> {
			BCigdGridConfigFieldOTO gridConfigFieldOTO = new BCcgdGridConfigFieldOTO();
			gridConfigFieldOTO.setName(e);
			gridConfigFieldOTO.setIsSelected(true);
			gridConfigFieldOTO.setWidth(100);

			return gridConfigFieldOTO;
		}).collect(Collectors.toList());

		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(null);
		gridConfigurationOTO.setName(null);
		gridConfigurationOTO.setRecordCount(null);
		gridConfigurationOTO.setAdvancedCriteria(null);
		gridConfigurationOTO.setFields(gridConfigFieldList);
		gridConfigurationOTO.setSort(null);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());

		BCiMethodCallResult<BCiScoringGroupCarModelGridConfigurationOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.modifyScoringGroupCarModelGridConfiguration(scoringGroupCarTestParameter.getScoringGroupId(),
						BCnScoringGroupCarModelGridViewType.DEFAULT, gridConfigurationOTO),
				scoringGroupCarTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiScoringGroupCarModelGridConfigurationOTO scoringGroupCarModelGridConfigurationOTO = methodCallResult.getResult();
		List<BCiGridConfigFieldOTO> exportFieldList = scoringGroupCarModelGridConfigurationOTO.getFields();
		List<String> exportFieldNames = exportFieldList.stream().map(BCiGridConfigFieldOTO::getName).collect(Collectors.toList());

		testBrowseExportAsyncMethod(
				(e) -> scoringGroupFacade.getScoringGroupCarModelBrowseExportAsyncProcess(
						scoringGroupCarTestParameter.getScoringGroupId(),
						scoringGroupCarTestParameter.getReferenceDate(),
						e),
				scoringGroupCarTestParameter.getScoringGroupFilterCondition(),
				exportFieldNames,
				scoringGroupCarTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getAvailableMarketList()}
	 */
	@Test
	public void testAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = scoringGroupFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testAvailableMandantList() {
		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();
		List<BCiMandantKeyValueOTO> availableMandantList = scoringGroupFacade.getAvailableMandantList(scoringGroupTestParameter.getMarketId());
		Assert.assertNotNull(availableMandantList);
		Assert.assertFalse(availableMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getAvailableCarModelSetList(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableCarModelSetList() {
		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();
		List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelSetList = scoringGroupFacade.getAvailableCarModelSetList(
				scoringGroupTestParameter.getScoringGroupId(),
				scoringGroupTestParameter.getMarketId(),
				scoringGroupTestParameter.getMandantId());
		Assert.assertNotNull(availableCarModelSetList);
		Assert.assertFalse(availableCarModelSetList.isEmpty());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> marketNameList = scoringGroupFacade.getAvailableFilterMarketNameList();

		Assert.assertNotNull(marketNameList);
		Assert.assertFalse(marketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		List<BCnMandant> mandantList = scoringGroupFacade.getAvailableFilterMandantList();

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());

	}

	/**
	 * Tests updateScoringGroup method {@link BCiScoringGroupFacade#updateScoringGroups()}
	 */
	@Test
	public void testUpdateScoringGroups() {
		BCiScoringGroupTestParameter scoringGroupTestParameter = scoringGroupFacadeTestParameter.getScoringGroupTestParameter();
		scoringGroupFacade.updateScoringGroups();
		BCsAssert.assertMethodCall(
				() -> scoringGroupFacade.updateScoringGroups(),
				scoringGroupTestParameter.getExpectedExceptions().getExpectedScoringGroupsUpdatingException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return scoringGroupFacadeTestParameter;
	}
}
