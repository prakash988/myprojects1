package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.List;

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
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCcScoringKpiExpectedExceptions;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCiScoringKpiFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCiScoringKpiTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCsScoringKpiFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdChangedScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdNewScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiChangedScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiNewScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCigdChangedScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCigdNewScoringKpiValueITO;

/**
 * <p>
 * Title: {@link BCtcScoringKpiFacadeTest}
 * </p>
 * <p>
 * Description: ScoringKpiFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18-08-2023 12:18
 */
public class BCtcScoringKpiFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiScoringKpiFacade scoringKpiFacade;

	private final BCiScoringKpiFacadeTestParameter scoringKpiFacadeTestParameter;

	/**
	 * Constructs {@link BCtcScoringKpiFacadeTest}
	 *
	 * @param aScoringKpiFacadeTestParameter Test provider
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsScoringKpiFacadeTestParameterProvider.class)
	public BCtcScoringKpiFacadeTest(BCiScoringKpiFacadeTestParameter aScoringKpiFacadeTestParameter) {
		super();
		scoringKpiFacadeTestParameter = aScoringKpiFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiScoringGroupFacade#getScoringGroupBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetScoringKpiValueBrowseView() {
		BCiScoringKpiTestParameter scoringKpiTestParameter = scoringKpiFacadeTestParameter.getScoringKpiTestParameter();
		testBrowseViewMethod(
				scoringKpiFacade::getScoringKpiValueBrowseView,
				null,
				null,
				scoringKpiTestParameter.getExpectedScoringKpiCount(),
				scoringKpiTestParameter.getExpectedExceptions());
	}

	/**
	 * Test {@link BCiScoringKpiFacade#getScoringKpiValueBrowseExportAsyncProcess(BCiExportDataFilterITO)}.
	 */
	@Test
	public void testGetScoringKpiValueBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				scoringKpiFacade::getScoringKpiValueBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.class,
				new BCcScoringKpiExpectedExceptions(null));
	}

	/**
	 * Test {@link BCiScoringKpiFacade#createScoringKpiValue(BCiNewScoringKpiValueITO)}.
	 */
	@Test
	public void testCreateScoringKpiValue() {
		BCiScoringKpiTestParameter kpiTestParameter = scoringKpiFacadeTestParameter.getScoringKpiTestParameter();

		BCiScoringKpiValueValidationResultOTO scoringKpiValueValidationResultOTO = scoringKpiFacade.validateScoringKpiValueAttributes(
				kpiTestParameter.getMarketId(),
				BCnScoringKpiType.POTENTIAL_VOLUME,
				null,
				kpiTestParameter.getVolumeFrom());
		Assert.assertNotNull(scoringKpiValueValidationResultOTO);

		final BCigdNewScoringKpiValueITO newScoringKpiValueITO = new BCcgdNewScoringKpiValueITO();
		newScoringKpiValueITO.setMarketId(kpiTestParameter.getMarketId());
		newScoringKpiValueITO.setScoringKpiType(BCnScoringKpiType.POTENTIAL_VOLUME);
		newScoringKpiValueITO.setVolumeFrom(kpiTestParameter.getVolumeFrom());
		newScoringKpiValueITO.setPoints(kpiTestParameter.getPoints());
		BCiMethodCallResult<BCcDataId> createScoringKpiResult = BCsAssert.assertMethodCall(
				() -> scoringKpiFacade.createScoringKpiValue(newScoringKpiValueITO),
				kpiTestParameter.getExpectedExceptions().getExpectedCreationException());
		if (createScoringKpiResult.isTestSkipped()) {
			return;
		}

		BCcDataId scoringKpiValueId = createScoringKpiResult.getResult();
		BCiScoringKpiValueDetailOTO kpiValueDetailOTO = scoringKpiFacade.getScoringKpiValueDetail(scoringKpiValueId);
		Assert.assertEquals(kpiValueDetailOTO.getVolumeFrom(), newScoringKpiValueITO.getVolumeFrom());
		Assert.assertEquals(kpiValueDetailOTO.getPoints(), newScoringKpiValueITO.getPoints());
		Assert.assertEquals(scoringKpiValueValidationResultOTO.getVolumeTo(), kpiValueDetailOTO.getVolumeTo());
	}

	/**
	 * Test {@link BCiScoringKpiFacade#modifyScoringKpiValue(BCiChangedScoringKpiValueITO)}.
	 */
	@Test
	public void testModifyScoringKpiValue() {
		BCiScoringKpiTestParameter kpiTestParameter = scoringKpiFacadeTestParameter.getScoringKpiTestParameter();

		final BCcDataId modifyScoringKpiValueId = kpiTestParameter.getScoringKpiValueId();

		if (modifyScoringKpiValueId == null) {
			return;
		}

		BCiMethodCallResult<BCiScoringKpiValueDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> scoringKpiFacade.getScoringKpiValueDetail(modifyScoringKpiValueId),
				kpiTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiScoringKpiValueDetailOTO scoringKpiValueDetailOTO = detailMethodCallResult.getResult();

		BCiScoringKpiValueValidationResultOTO scoringKpiValueValidationResultOTO = scoringKpiFacade.validateScoringKpiValueAttributes(
				scoringKpiValueDetailOTO.getMarket().getId(),
				scoringKpiValueDetailOTO.getScoringKpiType(),
				scoringKpiValueDetailOTO.getScoringKpiValueId(),
				kpiTestParameter.getVolumeFrom());
		Assert.assertNotNull(scoringKpiValueValidationResultOTO);

		final BCigdChangedScoringKpiValueITO changeScoringKpiValueITO = new BCcgdChangedScoringKpiValueITO();
		changeScoringKpiValueITO.setScoringKpiValueId(kpiTestParameter.getScoringKpiValueId());
		changeScoringKpiValueITO.setVolumeFrom(kpiTestParameter.getVolumeFrom());
		changeScoringKpiValueITO.setPoints(kpiTestParameter.getPoints());
		changeScoringKpiValueITO.setChangeTimestamp(scoringKpiValueDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<BCcDataId> modifyScoringKpiResult = BCsAssert.assertMethodCall(
				() -> scoringKpiFacade.modifyScoringKpiValue(changeScoringKpiValueITO),
				kpiTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyScoringKpiResult.isTestSkipped()) {
			return;
		}

		BCcDataId scoringKpiValueId = modifyScoringKpiResult.getResult();
		BCiScoringKpiValueDetailOTO kpiValueDetailOTO = scoringKpiFacade.getScoringKpiValueDetail(scoringKpiValueId);
		Assert.assertEquals(kpiValueDetailOTO.getVolumeFrom(), changeScoringKpiValueITO.getVolumeFrom());
		Assert.assertEquals(kpiValueDetailOTO.getPoints(), changeScoringKpiValueITO.getPoints());
		Assert.assertEquals(scoringKpiValueValidationResultOTO.getVolumeTo(), kpiValueDetailOTO.getVolumeTo());
	}

	/**
	 * Test {@link BCiScoringKpiFacade#deleteScoringKpiValue(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteScoringKpiValue() {
		BCiScoringKpiTestParameter kpiTestParameter = scoringKpiFacadeTestParameter.getScoringKpiTestParameter();

		testDeleteMethod(
				kpiTestParameter.getScoringKpiValueId(),
				scoringKpiFacade::deleteScoringKpiValue,
				scoringKpiFacade::getScoringKpiValueDetail,
				kpiTestParameter.getExpectedExceptions());

	}

	/**
	 * Test {@link BCiScoringKpiFacade#getScoringKpiValueDetail(BCcDataId)}
	 */
	@Test
	public void testGetScoringKpiValueDetail() {

		BCiScoringKpiTestParameter scoringKpiValueTestParameter = scoringKpiFacadeTestParameter.getScoringKpiTestParameter();

		testViewDetailMethod(
				scoringKpiValueTestParameter.getScoringKpiValueId(),
				scoringKpiFacade::getScoringKpiValueDetail,
				scoringKpiValueTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiScoringKpiFacade#getScoringKpiValueDetailForNew()}
	 */
	@Test
	public void testgetScoringKpiValueDetailForNew() {

		BCiScoringKpiTestParameter scoringKpiTestParameter = scoringKpiFacadeTestParameter.getScoringKpiTestParameter();

		BCiMethodCallResult<BCiScoringKpiValueDetailOTO> result = BCsAssert.assertMethodCall(
				() -> scoringKpiFacade.getScoringKpiValueDetailForNew(),
				scoringKpiTestParameter.getExpectedExceptions().getExpectedScoringKpiValueDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiScoringKpiValueDetailOTO scoringKpiValueDetailOTO = result.getResult();
		Assert.assertNotNull(scoringKpiValueDetailOTO);
	}

	/**
	 * Tests {@link BCiScoringKpiFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = scoringKpiFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiScoringKpiFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = scoringKpiFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return scoringKpiFacadeTestParameter;
	}
}
