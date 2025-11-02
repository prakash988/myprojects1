package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import java.util.Calendar;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelTheme;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiChangedLotteryRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiNewLotteryRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdChangedSpinningWheelPeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdCopiedSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdNewSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCcgdSpinningWheelRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiCopiedSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdChangedSpinningWheelPeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdCopiedSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCtcSpinningWheelConfigurationFacadeTest}
 * </p>
 * <p>
 * Description: Spinning wheel configuration facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.07.2024 8:12
 */
public class BCtcSpinningWheelConfigurationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSpinningWheelConfigurationFacade spinningWheelConfigurationFacade;

	private final BCiSpinningWheelConfigurationTestParameter testParameter;

	/**
	 * Constructs {@link BCtcSpinningWheelConfigurationFacadeTest}
	 *
	 * @param aTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSpinningWheelConfigurationFacadeTestParameterProvider.class)
	public BCtcSpinningWheelConfigurationFacadeTest(BCiSpinningWheelConfigurationTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelConfigurationView(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelConfigurationView() {
		BCiMethodCallResult<BCiSpinningWheelConfigurationViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelConfigurationView(testParameter.getCompetitionId()),
				testParameter.getSpinningWheelPeriodTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelConfigurationViewOTO spinningWheelConfigurationViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelConfigurationViewOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPeriodBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSpinningWheelPeriodBrowseView() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> spinningWheelConfigurationFacade.getSpinningWheelPeriodBrowseView(
						testParameter.getCompetitionId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.PERIOD_NAME,
				spinningWheelPeriodTestParameter.getExpectedSpinningWheelPeriodCount(),
				spinningWheelPeriodTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPeriodBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSpinningWheelPeriodBrowseExportAsyncProcess() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> spinningWheelConfigurationFacade.getSpinningWheelPeriodBrowseExportAsyncProcess(
						testParameter.getCompetitionId(),
						dataFilter),
				null,
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PERIOD_ITEM_OTO.class,
				spinningWheelPeriodTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPeriodDetail(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelPeriodDetail() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		BCiMethodCallResult<BCiSpinningWheelPeriodDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelPeriodDetail(spinningWheelPeriodTestParameter.getSpinningWheelPeriodId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelPeriodDetailOTO spinningWheelPeriodDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelPeriodDetailOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#deleteSpinningWheelPeriod(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSpinningWheelPeriod() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();
		BCcDataId spinningWheelPeriodId = spinningWheelPeriodTestParameter.getSpinningWheelPeriodId();
		Long changeTimestamp = resolveSpinningWheelPeriodChangeTimeStamp(spinningWheelPeriodId);

		BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.deleteSpinningWheelPeriod(spinningWheelPeriodId, changeTimestamp),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getExpectedDeletionException());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#publishSpinningWheelPeriod(BCcDataId, Long)}
	 */
	@Test
	public void testPublishSpinningWheelPeriod() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#withdrawSpinningWheelPeriod(BCcDataId, Long)}
	 */
	@Test
	public void testWithdrawSpinningWheelPeriod() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#validateSpinningWheelPeriod(BCcDataId)}
	 */
	@Test(enabled = false)
	public void testValidateSpinningWheelPeriod() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#createSpinningWheelPeriod(BCiNewSpinningWheelPeriodITO)}
	 */
	@Test
	public void testCreateSpinningWheelPeriod() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		BCiMethodCallResult<BCiSpinningWheelPeriodBaseDataOTO> baseMethodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelPeriodBaseDataForNewPeriod(testParameter.getCompetitionId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (baseMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiSpinningWheelPeriodDetailOTO> detailForNewMethodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelPeriodDetailForNewPeriod(testParameter.getCompetitionId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (detailForNewMethodCallResult.isTestSkipped()) {
			return;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.setTime(spinningWheelPeriodTestParameter.getSpinningWheelPeriodValidSince());
		calendar.add(Calendar.MONTH, 1);

		BCcgdNewSpinningWheelPeriodITO spinningWheelPeriodITO = new BCcgdNewSpinningWheelPeriodITO();
		spinningWheelPeriodITO.setCompetitionId(testParameter.getCompetitionId());
		spinningWheelPeriodITO.setPeriodName("Period name");
		spinningWheelPeriodITO.setValidSince(spinningWheelPeriodTestParameter.getSpinningWheelPeriodValidSince());
		spinningWheelPeriodITO.setValidUntil(calendar.getTime());
		spinningWheelPeriodITO.setTopLine("Topline");
		spinningWheelPeriodITO.setTitle("Title");
		spinningWheelPeriodITO.setSubtitle("Subtitle");
		spinningWheelPeriodITO.setDescription("Description");
		spinningWheelPeriodITO.setSpinningWheelTheme(BCnSpinningWheelTheme.CUPRA);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.createSpinningWheelPeriod(spinningWheelPeriodITO),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId spinningWheelPeriodId = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelPeriodId);

		BCiSpinningWheelPeriodDetailOTO spinningWheelPeriodDetailOTO = spinningWheelConfigurationFacade.getSpinningWheelPeriodDetail(
				spinningWheelPeriodId);
		Assert.assertNotNull(spinningWheelPeriodDetailOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#copySpinningWheelPeriod(BCiCopiedSpinningWheelPeriodITO)}
	 */
	@Test
	public void testCopySpinningWheelPeriod() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();
		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.setTime(spinningWheelPeriodTestParameter.getSpinningWheelPeriodValidSince());
		calendar.add(Calendar.MONTH, 1);

		BCigdCopiedSpinningWheelPeriodITO copiedSpinningWheelPeriodITO = new BCcgdCopiedSpinningWheelPeriodITO();

		copiedSpinningWheelPeriodITO.setCompetitionId(testParameter.getCompetitionId());
		copiedSpinningWheelPeriodITO.setSpinningWheelPeriodId(spinningWheelPeriodTestParameter.getSpinningWheelPeriodId());
		copiedSpinningWheelPeriodITO.setPeriodName("Copied spinning wheel period");
		copiedSpinningWheelPeriodITO.setValidSince(spinningWheelPeriodTestParameter.getSpinningWheelPeriodValidSince());
		copiedSpinningWheelPeriodITO.setValidUntil(calendar.getTime());

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.copySpinningWheelPeriod(copiedSpinningWheelPeriodITO),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getExpectedSpinningWheelPeriodCopyingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId spinningWheelPeriodId = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelPeriodId);

		BCiSpinningWheelPeriodDetailOTO spinningWheelPeriodDetailOTO = spinningWheelConfigurationFacade.getSpinningWheelPeriodDetail(
				spinningWheelPeriodId);
		Assert.assertNotNull(spinningWheelPeriodDetailOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPeriodBaseData(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelPeriodBaseData() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		BCiMethodCallResult<BCiSpinningWheelPeriodBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelPeriodBaseData(spinningWheelPeriodTestParameter.getSpinningWheelPeriodId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getSpinningWheelPeriodBaseDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelPeriodBaseDataOTO spinningWheelPeriodBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelPeriodBaseDataOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifySpinningWheelPeriodBaseData(BCiChangedSpinningWheelPeriodBaseDataITO)}
	 */
	@Test
	public void testModifySpinningWheelPeriodBaseData() {

		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		BCiMethodCallResult<BCiSpinningWheelPeriodBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelPeriodBaseData(spinningWheelPeriodTestParameter.getSpinningWheelPeriodId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getSpinningWheelPeriodBaseDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelPeriodBaseDataOTO spinningWheelPeriodBaseDataOTO = methodCallResult.getResult();

		BCigdChangedSpinningWheelPeriodBaseDataITO changedSpinningWheelPeriodBaseDataITO = new BCcgdChangedSpinningWheelPeriodBaseDataITO();
		changedSpinningWheelPeriodBaseDataITO.setSpinningWheelPeriodId(spinningWheelPeriodBaseDataOTO.getSpinningWheelPeriodId());
		changedSpinningWheelPeriodBaseDataITO.setPeriodName("Period name");
		changedSpinningWheelPeriodBaseDataITO.setValidSince(spinningWheelPeriodBaseDataOTO.getValidSince());
		changedSpinningWheelPeriodBaseDataITO.setValidUntil(spinningWheelPeriodBaseDataOTO.getValidUntil());
		changedSpinningWheelPeriodBaseDataITO.setTopLine("Top line");
		changedSpinningWheelPeriodBaseDataITO.setTitle("Title");
		changedSpinningWheelPeriodBaseDataITO.setSubtitle("Subtitle");
		changedSpinningWheelPeriodBaseDataITO.setDescription("Description");
		changedSpinningWheelPeriodBaseDataITO.setSpinningWheelTheme(spinningWheelPeriodBaseDataOTO.getSpinningWheelTheme());
		changedSpinningWheelPeriodBaseDataITO.setChangeTimestamp(spinningWheelPeriodBaseDataOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.modifySpinningWheelPeriodBaseData(changedSpinningWheelPeriodBaseDataITO),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getSpinningWheelPeriodBaseDataExpectedExceptions().getExpectedDataModificationException());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelRulesDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelRulesDefinitionData() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		BCiMethodCallResult<BCiSpinningWheelRulesDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelRulesDefinitionData(
						spinningWheelPeriodTestParameter.getSpinningWheelPeriodId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getSpinningWheelRulesDefinitionExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelRulesDefinitionDataOTO spinningWheelRulesDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelRulesDefinitionDataOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifySpinningWheelRulesDefinitionData(BCiSpinningWheelRulesDefinitionDataITO)}
	 */
	@Test
	public void testModifySpinningWheelRulesDefinitionData() {

		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();

		BCiMethodCallResult<BCiSpinningWheelRulesDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelRulesDefinitionData(
						spinningWheelPeriodTestParameter.getSpinningWheelPeriodId()),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getSpinningWheelRulesDefinitionExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelRulesDefinitionDataOTO spinningWheelRulesDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelRulesDefinitionDataOTO);

		BCigdSpinningWheelRulesDefinitionDataITO spinningWheelRulesDefinitionDataITO = new BCcgdSpinningWheelRulesDefinitionDataITO();
		spinningWheelRulesDefinitionDataITO.setSpinningWheelPeriodId(spinningWheelRulesDefinitionDataOTO.getSpinningWheelPeriodId());
		spinningWheelRulesDefinitionDataITO.setChangeTimestamp(spinningWheelRulesDefinitionDataOTO.getChangeTimestamp());
		spinningWheelRulesDefinitionDataITO.setNoPrizeCount(spinningWheelPeriodTestParameter.getNoPrizeCount());
		spinningWheelRulesDefinitionDataITO.setMaximalDrawsPerDay(10);
		spinningWheelRulesDefinitionDataITO.setMaximalWonPrizes(10);
		spinningWheelRulesDefinitionDataITO.setCoinsPerAttempt(1);
		spinningWheelRulesDefinitionDataITO.setMinimalCoinsForWin(5);
		spinningWheelRulesDefinitionDataITO.setMinimalNoWinningDraws(1);

		BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.modifySpinningWheelRulesDefinitionData(spinningWheelRulesDefinitionDataITO),
				spinningWheelPeriodTestParameter.getExpectedExceptions().getSpinningWheelRulesDefinitionExpectedExceptions().getExpectedDataModificationException());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeCategoryBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSpinningWheelPrizeCategoryBrowseView() {

		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();
		BCiSpinningWheelPrizeCategoryTestParameter spinningWheelPrizeCategoryTestParameter = testParameter.getSpinningWheelPrizeCategoryTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> spinningWheelConfigurationFacade.getSpinningWheelPrizeCategoryBrowseView(
						spinningWheelPeriodTestParameter.getSpinningWheelPeriodId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.PRIZE_CATEGORY_NAME,
				spinningWheelPrizeCategoryTestParameter.getExpectedSpinningWheelPrizeCategoryCount(),
				spinningWheelPrizeCategoryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeCategoryBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSpinningWheelPrizeCategoryBrowseExportAsyncProcess() {
		BCiSpinningWheelPeriodTestParameter spinningWheelPeriodTestParameter = testParameter.getSpinningWheelPeriodTestParameter();
		BCiSpinningWheelPrizeCategoryTestParameter spinningWheelPrizeCategoryTestParameter = testParameter.getSpinningWheelPrizeCategoryTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> spinningWheelConfigurationFacade.getSpinningWheelPrizeCategoryBrowseExportAsyncProcess(
						spinningWheelPeriodTestParameter.getSpinningWheelPeriodId(),
						dataFilter),
				null,
				BCcgTOMetadata.LOTTERY_SPINNINGWHEEL_CONFIG_SPINNING_WHEEL_PRIZE_CATEGORY_ITEM_OTO.class,
				spinningWheelPrizeCategoryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeCategoryDetail(BCcDataId)}}
	 */
	@Test
	public void testGetSpinningWheelPrizeCategoryDetail() {
		BCiSpinningWheelPrizeCategoryTestParameter spinningWheelPrizeCategoryTestParameter = testParameter.getSpinningWheelPrizeCategoryTestParameter();
		BCcDataId spinningWheelPrizeCategoryId = spinningWheelPrizeCategoryTestParameter.getSpinningWheelPrizeCategoryId();
		if (spinningWheelPrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSpinningWheelPrizeCategoryDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> spinningWheelConfigurationFacade.getSpinningWheelPrizeCategoryDetail(spinningWheelPrizeCategoryId),
				spinningWheelPrizeCategoryTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSpinningWheelPrizeCategoryDetailOTO spinningWheelPrizeCategoryDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(spinningWheelPrizeCategoryDetailOTO);
	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeCategoryBaseData(BCcDataId)}}
	 */
	@Test
	public void testGetSpinningWheelPrizeCategoryBaseData() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#createSpinningWheelPrizeCategory(BCiNewSpinningWheelPrizeCategoryITO)}
	 */
	@Test
	public void testCreateSpinningWheelPrizeCategory() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifySpinningWheelPrizeCategoryBaseData(BCiChangedSpinningWheelPrizeCategoryBaseDataITO)}
	 */
	@Test
	public void testModifySpinningWheelPrizeCategoryBaseData() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#deleteSpinningWheelPrizeCategory(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSpinningWheelPrizeCategory() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeCategoryMonetaryData(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelPrizeCategoryMonetaryData() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifySpinningWheelPrizeCategoryMonetaryData(BCiSpinningWheelPrizeCategoryMonetaryDataITO)}
	 */
	@Test
	public void testModifySpinningWheelPrizeCategoryMonetaryData() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeCategorySettingsData(BCcDataId)}}
	 */
	@Test
	public void testGetSpinningWheelPrizeCategorySettingsData() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifySpinningWheelPrizeCategorySettingsData(BCiSpinningWheelPrizeCategorySettingsDataITO)}
	 */
	@Test
	public void testModifySpinningWheelPrizeCategorySettingsData() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeParameterBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSpinningWheelPrizeParameterBrowseView() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeParameterDetail(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelPrizeParameterDetail() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifySpinningWheelPrizeParameter(BCiChangedSpinningWheelPrizeParameterITO)}
	 */
	@Test
	public void testModifySpinningWheelPrizeParameter() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#createSpinningWheelPrizeParameter(BCiNewSpinningWheelPrizeParameterITO)}
	 */
	@Test
	public void testCreateSpinningWheelPrizeParameter() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#deleteSpinningWheelPrizeParameter(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSpinningWheelPrizeParameter() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelDrawReport(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelDrawReport() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelPrizeOverviewReport(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelPrizeOverviewReport() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelDailyOverviewReport(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelDailyOverviewReport() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getSpinningWheelSalesmanReport(BCcDataId)}
	 */
	@Test
	public void testGetSpinningWheelSalesmanOverviewReport() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getLotteryRestrictionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetLotteryRestrictionBrowseView() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getLotteryRestrictionDetail(BCcDataId)}
	 */
	@Test
	public void testGetLotteryRestrictionDetail() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#createLotteryRestriction(BCiNewLotteryRestrictionITO)}
	 */
	@Test
	public void testCreateLotteryRestriction() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#modifyLotteryRestriction(BCiChangedLotteryRestrictionITO)}
	 */
	@Test
	public void testModifyLotteryRestriction() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#deleteLotteryRestriction(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteLotteryRestriction() {

	}

	/**
	 * Tests {@link BCiSpinningWheelConfigurationFacade#getAvailableSpinningWheelImageList(BCcDataId, BCcDataId)}}
	 */
	@Test
	public void testGetAvailableSpinningWheelImageList() {

	}

	private Long resolveSpinningWheelPeriodChangeTimeStamp(BCcDataId aSpinningWheelPeriodId) {
		if (aSpinningWheelPeriodId == null) {
			return null;
		}

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = getDaoManager().getSpinningWheelDAO().getSpinningWheelPeriod(
				aSpinningWheelPeriodId,
				LockMode.NONE);

		return spinningWheelPeriodEO.getChangeTimestamp();
	}

}
