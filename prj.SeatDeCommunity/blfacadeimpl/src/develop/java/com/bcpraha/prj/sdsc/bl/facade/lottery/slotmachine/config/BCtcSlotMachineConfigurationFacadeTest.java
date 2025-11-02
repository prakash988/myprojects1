package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineTheme;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachinePeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachinePrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdCopiedSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineImageITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineInfoLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePanelLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeParameterOptionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiCopiedSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterOptionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdChangedSlotMachinePeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdChangedSlotMachinePrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdChangedSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdChangedSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdCopiedSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdNewSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdNewSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdNewSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineImageITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineInfoLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCnSlotMachineImageFieldType;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;

/**
 * <p>
 * Title: {@link BCtcSlotMachineConfigurationFacadeTest}
 * </p>
 * <p>
 * Description: Slot machine configuration facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2017 15:58
 */
public class BCtcSlotMachineConfigurationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSlotMachineConfigurationFacade slotMachineConfigurationFacade;

	private final BCiSlotMachineConfigurationTestParameter testParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcDataId competitionId = BCsFacadeTestUtils.createCompetitionId(49L);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.set(2017, Calendar.MAY, 1);
		Date date = calendar.getTime();

		BCcSlotMachineConfigurationModifiableDataExpectedExceptions noExpectedException = new BCcSlotMachineConfigurationModifiableDataExpectedExceptions(
				null);
		BCcSlotMachineConfigurationModifiableDataExpectedExceptions accessDeniedExpectedException = new BCcSlotMachineConfigurationModifiableDataExpectedExceptions(
				AccessDeniedException.class);

		BCcSlotMachineConfigurationModifiableDataExpectedExceptions modificationExpectedException = new BCcSlotMachineConfigurationModifiableDataExpectedExceptions(
				null, BCxLocalizableException.class);

		BCcSlotMachineConfigurationModifiableDataExpectedExceptions modificationAccessDeniedExpectedException = new BCcSlotMachineConfigurationModifiableDataExpectedExceptions(
				null, AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcSlotMachineConfigurationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				competitionId,
				new BCcSlotMachinePeriodTestParameter(
						BCsFacadeTestUtils.createLotteryPeriodId(301L),
						date,
						2,
						BCsFacadeTestUtils.createImageId(30122L),
						BCsFacadeTestUtils.createImageId(30106L),
						BCsFacadeTestUtils.createImageId(30151L),
						BCsFacadeTestUtils.createImageId(30102L),
						BCsFacadeTestUtils.createImageId(30103L),
						BCsFacadeTestUtils.createImageId(30145L),
						BCsFacadeTestUtils.createImageId(30104L),
						new BCcSlotMachinePeriodExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								noExpectedException,
								modificationExpectedException,
								modificationExpectedException,
								noExpectedException,
								noExpectedException,
								accessDeniedExpectedException)),
				new BCcSlotMachinePrizeCategoryTestParameter(
						BCsFacadeTestUtils.createLotteryPrizeCategoryId(30101L),
						1,
						null,
						new BCcSlotMachinePrizeCategoryExpectedExceptions(
								new BCcExpectedExceptions(
										null,
										null,
										null,
										AccessDeniedException.class,
										BCxLocalizableException.class,
										BCxLocalizableException.class),
								null,
								null)),
				new BCcSlotMachinePrizeParameterTestParameter(
						null,
						0,
						new BCcExpectedExceptions(null)),
				new BCcSlotMachineRestrictionTestParameter(
						null,
						BCsFacadeTestUtils.createSalesmanId(1000103L),
						0,
						new BCcExpectedExceptions(null))));

		// [1]
		parameterBag.add(new BCcSlotMachineConfigurationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				competitionId,
				new BCcSlotMachinePeriodTestParameter(
						BCsFacadeTestUtils.createLotteryPeriodId(302L),
						date,
						2,
						BCsFacadeTestUtils.createImageId(30122L),
						BCsFacadeTestUtils.createImageId(30106L),
						BCsFacadeTestUtils.createImageId(30151L),
						BCsFacadeTestUtils.createImageId(30102L),
						BCsFacadeTestUtils.createImageId(30103L),
						BCsFacadeTestUtils.createImageId(30145L),
						BCsFacadeTestUtils.createImageId(30104L),
						new BCcSlotMachinePeriodExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								noExpectedException,
								noExpectedException,
								noExpectedException,
								noExpectedException,
								noExpectedException,
								accessDeniedExpectedException)),
				new BCcSlotMachinePrizeCategoryTestParameter(
						null,
						0,
						null,
						new BCcSlotMachinePrizeCategoryExpectedExceptions(null)),
				new BCcSlotMachinePrizeParameterTestParameter(
						null,
						0,
						new BCcExpectedExceptions(null)),
				new BCcSlotMachineRestrictionTestParameter(
						null,
						BCsFacadeTestUtils.createSalesmanId(1000103L),
						0,
						new BCcExpectedExceptions(null))));

		// [2]
		parameterBag.add(new BCcSlotMachineConfigurationTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				competitionId,
				new BCcSlotMachinePeriodTestParameter(
						BCsFacadeTestUtils.createLotteryPeriodId(301L),
						date,
						2,
						BCsFacadeTestUtils.createImageId(30122L),
						BCsFacadeTestUtils.createImageId(30106L),
						BCsFacadeTestUtils.createImageId(30151L),
						BCsFacadeTestUtils.createImageId(30102L),
						BCsFacadeTestUtils.createImageId(30103L),
						BCsFacadeTestUtils.createImageId(30145L),
						BCsFacadeTestUtils.createImageId(30104L),
						new BCcSlotMachinePeriodExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								modificationAccessDeniedExpectedException,
								modificationAccessDeniedExpectedException,
								modificationAccessDeniedExpectedException,
								modificationAccessDeniedExpectedException,
								modificationAccessDeniedExpectedException,
								accessDeniedExpectedException)),
				new BCcSlotMachinePrizeCategoryTestParameter(
						BCsFacadeTestUtils.createLotteryPrizeCategoryId(30101L),
						1,
						null,
						new BCcSlotMachinePrizeCategoryExpectedExceptions(
								new BCcExpectedExceptions(
										null,
										null,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class),
								null,
								AccessDeniedException.class)),
				new BCcSlotMachinePrizeParameterTestParameter(
						null,
						0,
						new BCcExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcSlotMachineRestrictionTestParameter(
						null,
						BCsFacadeTestUtils.createSalesmanId(1000103L),
						0,
						new BCcExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSlotMachineConfigurationFacadeTest}
	 *
	 * @param aTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSlotMachineConfigurationFacadeTest(BCiSlotMachineConfigurationTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineConfigurationView(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineConfigurationView() {

		BCiMethodCallResult<BCiSlotMachineConfigurationViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineConfigurationView(testParameter.getCompetitionId()),
				testParameter.getSlotMachinePeriodTestParameter().getSlotMachinePeriodExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineConfigurationViewOTO slotMachineConfigurationViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineConfigurationViewOTO);

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePeriodBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachinePeriodBrowseView() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiSlotMachinePeriodBrowseViewOTO slotMachinePeriodBrowseView = slotMachineConfigurationFacade.getSlotMachinePeriodBrowseView(
								testParameter.getCompetitionId(),
								filter);
						return slotMachinePeriodBrowseView;
					}, slotMachinePeriodTestParameter.getExpectedSlotMachinePeriodCount());

					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePeriodBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachinePeriodBrowseExportAsyncProcess(){
		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> slotMachineConfigurationFacade.getSlotMachinePeriodBrowseExportAsyncProcess(testParameter.getCompetitionId(), dataFilter),
				null,
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PERIOD_ITEM_OTO.class,
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePeriodDetail(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePeriodDetail() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePeriodDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePeriodDetail(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePeriodDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#deleteSlotMachinePeriod(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSlotMachinePeriod() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCcDataId slotMachinePeriodId = slotMachinePeriodTestParameter.getSlotMachinePeriodId();
		Long changeTimestamp = resolveSlotMachinePeriodChangeTimeStamp(slotMachinePeriodId);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.deleteSlotMachinePeriod(slotMachinePeriodId, changeTimestamp);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedDeletionException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#publishSlotMachinePeriod(BCcDataId, Long)}
	 */
	@Test
	public void testPublishSlotMachinePeriod() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCcDataId slotMachinePeriodId = slotMachinePeriodTestParameter.getSlotMachinePeriodId();
		Long changeTimestamp = resolveSlotMachinePeriodChangeTimeStamp(slotMachinePeriodId);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.publishSlotMachinePeriod(slotMachinePeriodId, changeTimestamp);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachinePeriodPublicationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#withdrawSlotMachinePeriod(BCcDataId, Long)}
	 */
	@Test
	public void testWithdrawSlotMachinePeriod() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCcDataId slotMachinePeriodId = slotMachinePeriodTestParameter.getSlotMachinePeriodId();
		Long changeTimestamp = resolveSlotMachinePeriodChangeTimeStamp(slotMachinePeriodId);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.withdrawSlotMachinePeriod(slotMachinePeriodId, changeTimestamp);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachinePeriodWithdrawalException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#validateSlotMachinePeriod(BCcDataId)}
	 */
	@Test(enabled = false)
	public void testValidateSlotMachinePeriod() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiMessageOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.validateSlotMachinePeriod(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachinePeriodValidationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMessageOTO result = methodCallResult.getResult();

		Assert.assertNotNull(result);
		Assert.assertNotNull(result.getText());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#createSlotMachinePeriod(BCiNewSlotMachinePeriodITO)}
	 */
	@Test
	public void testCreateSlotMachinePeriod() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePeriodBaseDataOTO> baseMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePeriodBaseDataForNewPeriod(testParameter.getCompetitionId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedCreationException());

		if (baseMethodCallResult.isTestSkipped()) {
			return;
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.setTime(slotMachinePeriodTestParameter.getSlotMachinePeriodValidSince());
		calendar.add(Calendar.MONTH, 1);

		BCcgdNewSlotMachinePeriodITO slotMachinePeriodITO = new BCcgdNewSlotMachinePeriodITO();
		slotMachinePeriodITO.setCompetitionId(testParameter.getCompetitionId());
		slotMachinePeriodITO.setPeriodName("Period name");
		slotMachinePeriodITO.setTitle("Title");
		slotMachinePeriodITO.setTopLine("Top line");
		slotMachinePeriodITO.setDescription("Description");
		slotMachinePeriodITO.setValidSince(slotMachinePeriodTestParameter.getSlotMachinePeriodValidSince());
		slotMachinePeriodITO.setValidUntil(calendar.getTime());
		slotMachinePeriodITO.setSlotMachineMode(BCnSlotMachineMode.SIMPLE);
		slotMachinePeriodITO.setSlotMachineTheme(BCnSlotMachineTheme.SEAT);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.createSlotMachinePeriod(slotMachinePeriodITO),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId slotMachinePeriodId = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePeriodId);

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTO = slotMachineConfigurationFacade.getSlotMachinePeriodDetail(slotMachinePeriodId);
		Assert.assertNotNull(slotMachinePeriodDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#copySlotMachinePeriod(BCiCopiedSlotMachinePeriodITO)}
	 */
	@Test
	public void testCopySlotMachinePeriod() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.setTime(slotMachinePeriodTestParameter.getSlotMachinePeriodValidSince());
		calendar.add(Calendar.MONTH, 1);

		BCigdCopiedSlotMachinePeriodITO copiedSlotMachinePeriodITO = new BCcgdCopiedSlotMachinePeriodITO();

		copiedSlotMachinePeriodITO.setCompetitionId(testParameter.getCompetitionId());
		copiedSlotMachinePeriodITO.setSlotMachinePeriodId(slotMachinePeriodTestParameter.getSlotMachinePeriodId());
		copiedSlotMachinePeriodITO.setPeriodName("Copied slot machine period");
		copiedSlotMachinePeriodITO.setValidSince(slotMachinePeriodTestParameter.getSlotMachinePeriodValidSince());
		copiedSlotMachinePeriodITO.setValidUntil(calendar.getTime());

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.copySlotMachinePeriod(copiedSlotMachinePeriodITO),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachinePeriodCopyingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId slotMachinePeriodId = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePeriodId);

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTO = slotMachineConfigurationFacade.getSlotMachinePeriodDetail(slotMachinePeriodId);
		Assert.assertNotNull(slotMachinePeriodDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePeriodBaseData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePeriodBaseData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePeriodBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePeriodBaseData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePeriodBaseDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePeriodBaseDataOTO slotMachinePeriodBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePeriodBaseDataOTO);

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePeriodBaseData(BCiChangedSlotMachinePeriodBaseDataITO)}
	 */
	@Test
	public void testModifySlotMachinePeriodBaseData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePeriodBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePeriodBaseData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePeriodBaseDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePeriodBaseDataOTO slotMachinePeriodBaseDataOTO = methodCallResult.getResult();

		BCigdChangedSlotMachinePeriodBaseDataITO changedSlotMachinePeriodBaseDataITO = new BCcgdChangedSlotMachinePeriodBaseDataITO();
		changedSlotMachinePeriodBaseDataITO.setSlotMachinePeriodId(slotMachinePeriodBaseDataOTO.getSlotMachinePeriodId());
		changedSlotMachinePeriodBaseDataITO.setChangeTimestamp(slotMachinePeriodBaseDataOTO.getChangeTimestamp());
		changedSlotMachinePeriodBaseDataITO.setPeriodName("Period name");
		changedSlotMachinePeriodBaseDataITO.setTitle("Title");
		changedSlotMachinePeriodBaseDataITO.setTopLine("Top line");
		changedSlotMachinePeriodBaseDataITO.setDescription("Description");
		changedSlotMachinePeriodBaseDataITO.setSlotMachineMode(slotMachinePeriodBaseDataOTO.getSlotMachineMode());
		changedSlotMachinePeriodBaseDataITO.setSlotMachineTheme(slotMachinePeriodBaseDataOTO.getSlotMachineTheme());
		changedSlotMachinePeriodBaseDataITO.setValidSince(slotMachinePeriodBaseDataOTO.getValidSince());
		changedSlotMachinePeriodBaseDataITO.setValidUntil(slotMachinePeriodBaseDataOTO.getValidUntil());

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachinePeriodBaseData(changedSlotMachinePeriodBaseDataITO);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePeriodBaseDataExpectedExceptions().getExpectedDataModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineInfoLayoutDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineInfoLayoutDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachineInfoLayoutDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineInfoLayoutDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineInfoLayoutDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineInfoLayoutDefinitionDataOTO slotMachineInfoLayoutDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineInfoLayoutDefinitionDataOTO);

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachineInfoLayoutDefinitionData(BCiSlotMachineInfoLayoutDefinitionDataITO)}
	 */
	@Test
	public void testModifySlotMachineInfoLayoutDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachineInfoLayoutDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineInfoLayoutDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineInfoLayoutDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineInfoLayoutDefinitionDataOTO slotMachineInfoLayoutDefinitionDataOTO = methodCallResult.getResult();

		BCigdSlotMachineInfoLayoutDefinitionDataITO slotMachineInfoLayoutDefinitionDataITO = new BCcgdSlotMachineInfoLayoutDefinitionDataITO();

		slotMachineInfoLayoutDefinitionDataITO.setSlotMachinePeriodId(slotMachineInfoLayoutDefinitionDataOTO.getSlotMachinePeriodId());
		slotMachineInfoLayoutDefinitionDataITO.setChangeTimestamp(slotMachineInfoLayoutDefinitionDataOTO.getChangeTimestamp());

		slotMachineInfoLayoutDefinitionDataITO.setCurrentPrizeLabel("Current prize");
		slotMachineInfoLayoutDefinitionDataITO.setCurrentPrizeText("Prize text");
		slotMachineInfoLayoutDefinitionDataITO.setWinningSlotMachineImageLabel("Image");
		slotMachineInfoLayoutDefinitionDataITO.setCoinsPerAttemptLabel("Per attempt");
		slotMachineInfoLayoutDefinitionDataITO.setAvailableCoinsLabel("Available coins label");
		slotMachineInfoLayoutDefinitionDataITO.setAvailableExtraCoinsLabel("Available extra coins label");
		slotMachineInfoLayoutDefinitionDataITO.setStartButtonEnabledImageId(slotMachinePeriodTestParameter.getSlotMachineButtonImageId());
		slotMachineInfoLayoutDefinitionDataITO.setStartButtonDisabledImageId(slotMachinePeriodTestParameter.getSlotMachineButtonImageId());
		slotMachineInfoLayoutDefinitionDataITO.setStartButtonPressedImageId(slotMachinePeriodTestParameter.getSlotMachineButtonImageId());
		slotMachineInfoLayoutDefinitionDataITO.setExtraStartButtonEnabledImageId(null);
		slotMachineInfoLayoutDefinitionDataITO.setExtraStartButtonDisabledImageId(null);
		slotMachineInfoLayoutDefinitionDataITO.setExtraStartButtonPressedImageId(null);
		slotMachineInfoLayoutDefinitionDataITO.setStopButtonEnabledImageId(slotMachinePeriodTestParameter.getSlotMachineButtonImageId());
		slotMachineInfoLayoutDefinitionDataITO.setStopButtonDisabledImageId(slotMachinePeriodTestParameter.getSlotMachineButtonImageId());
		slotMachineInfoLayoutDefinitionDataITO.setStopButtonPressedImageId(slotMachinePeriodTestParameter.getSlotMachineButtonImageId());
		slotMachineInfoLayoutDefinitionDataITO.setWinningSlotMachineImageId(null);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachineInfoLayoutDefinitionData(slotMachineInfoLayoutDefinitionDataITO);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineInfoLayoutDefinitionDataExpectedExceptions().getExpectedDataModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePanelLayoutDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePanelLayoutDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePanelLayoutDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePanelLayoutDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePanelLayoutDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePanelLayoutDefinitionDataOTO slotMachinePanelLayoutDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePanelLayoutDefinitionDataOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePanelLayoutDefinitionData(BCiSlotMachinePanelLayoutDefinitionDataITO)}
	 */
	@Test
	public void testModifySlotMachinePanelLayoutDefinitionData() {
		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePanelLayoutDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePanelLayoutDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePanelLayoutDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId slotMachinePanelBackgroundId = uploadSlotMachineImage(
				slotMachinePeriodTestParameter.getSlotMachinePanelBackgroundImageId(),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_PANEL);
		BCcDataId slotMachineBoxBackgroundId = uploadSlotMachineImage(
				slotMachinePeriodTestParameter.getSlotMachineBoxBackgroundImageId(),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_BOX);

		BCiSlotMachinePanelLayoutDefinitionDataOTO slotMachinePanelLayoutDefinitionDataOTO = methodCallResult.getResult();

		BCcgdSlotMachinePanelLayoutDefinitionDataITO slotMachinePanelLayoutDefinitionDataITO = new BCcgdSlotMachinePanelLayoutDefinitionDataITO();
		slotMachinePanelLayoutDefinitionDataITO.setSlotMachinePeriodId(slotMachinePanelLayoutDefinitionDataOTO.getSlotMachinePeriodId());
		slotMachinePanelLayoutDefinitionDataITO.setChangeTimestamp(slotMachinePanelLayoutDefinitionDataOTO.getChangeTimestamp());
		slotMachinePanelLayoutDefinitionDataITO.setSlotMachinePanelBackgroundImageId(slotMachinePanelBackgroundId);
		slotMachinePanelLayoutDefinitionDataITO.setSlotMachineBoxBackgroundImageId(slotMachineBoxBackgroundId);
		slotMachinePanelLayoutDefinitionDataITO.setSlotMachineX(10);
		slotMachinePanelLayoutDefinitionDataITO.setSlotMachineY(50);
		slotMachinePanelLayoutDefinitionDataITO.setLeverX(100);
		slotMachinePanelLayoutDefinitionDataITO.setLeverY(500);
		slotMachinePanelLayoutDefinitionDataITO.setLeverStartDelay(500);
		slotMachinePanelLayoutDefinitionDataITO.setLeverImageId(null);
		slotMachinePanelLayoutDefinitionDataITO.setLeverAnimationId(null);

		List<BCiSlotMachineImageITO> slotMachineImageList = slotMachinePanelLayoutDefinitionDataOTO.getSlotMachineImageList().stream().limit(3).map(
				e -> {

					BCigdSlotMachineImageITO slotMachineImageITO = new BCcgdSlotMachineImageITO();

					slotMachineImageITO.setImageId(e.getId());
					slotMachineImageITO.setSlotMachineImageId(e.getSlotMachineImageId());
					slotMachineImageITO.setTitle(e.getTitle() + "Title");

					return slotMachineImageITO;
				}).collect(Collectors.toList());

		BCcDataId slotMachineImageId = uploadSlotMachineImage(
				slotMachinePeriodTestParameter.getSlotMachineImageId(),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_IMAGE);

		BCigdSlotMachineImageITO slotMachineImageITO = new BCcgdSlotMachineImageITO();
		slotMachineImageITO.setImageId(slotMachineImageId);
		slotMachineImageITO.setSlotMachineImageId(null);
		slotMachineImageITO.setTitle("New added slot machine image");

		slotMachineImageList.add(0, slotMachineImageITO);

		slotMachinePanelLayoutDefinitionDataITO.setSlotMachineImageList(slotMachineImageList);
		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachinePanelLayoutDefinitionData(slotMachinePanelLayoutDefinitionDataITO);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePanelLayoutDefinitionDataExpectedExceptions().getExpectedDataModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineRulesDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineRulesDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachineRulesDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineRulesDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineRulesDefinitionExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineRulesDefinitionDataOTO slotMachineRulesDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineRulesDefinitionDataOTO);

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineRulesDefinitionData(BCcDataId)}
	 */
	@Test
	public void testModifySlotMachineRulesDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachineRulesDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineRulesDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineRulesDefinitionExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineRulesDefinitionDataOTO slotMachineRulesDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineRulesDefinitionDataOTO);

		BCigdSlotMachineRulesDefinitionDataITO slotMachineRulesDefinitionDataITO = new BCcgdSlotMachineRulesDefinitionDataITO();
		slotMachineRulesDefinitionDataITO.setSlotMachinePeriodId(slotMachineRulesDefinitionDataOTO.getSlotMachinePeriodId());
		slotMachineRulesDefinitionDataITO.setChangeTimestamp(slotMachineRulesDefinitionDataOTO.getChangeTimestamp());
		slotMachineRulesDefinitionDataITO.setNoPrizeCount(60);
		slotMachineRulesDefinitionDataITO.setMaximalDrawsPerDay(10);
		slotMachineRulesDefinitionDataITO.setMaximalWonPrizes(10);
		slotMachineRulesDefinitionDataITO.setCoinsPerAttempt(1);
		slotMachineRulesDefinitionDataITO.setMinimalCoinsForWin(5);
		slotMachineRulesDefinitionDataITO.setMinimalNoWinningDraws(1);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachineRulesDefinitionData(slotMachineRulesDefinitionDataITO);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineRulesDefinitionExpectedExceptions().getExpectedDataModificationException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineOverviewDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineOverviewDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachineOverviewDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineOverviewDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineOverviewDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineOverviewDefinitionDataOTO slotMachineOverviewDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineOverviewDefinitionDataOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineOverviewDefinitionData(BCcDataId)}
	 */
	@Test
	public void testModifySlotMachineOverviewDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachineOverviewDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineOverviewDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineOverviewDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineOverviewDefinitionDataOTO slotMachineOverviewDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineOverviewDefinitionDataOTO);

		BCigdSlotMachineOverviewDefinitionDataITO slotMachineOverviewDefinitionDataITO = new BCcgdSlotMachineOverviewDefinitionDataITO();
		slotMachineOverviewDefinitionDataITO.setChangeTimestamp(slotMachineOverviewDefinitionDataOTO.getChangeTimestamp());
		slotMachineOverviewDefinitionDataITO.setSlotMachinePeriodId(slotMachineOverviewDefinitionDataOTO.getSlotMachinePeriodId());
		slotMachineOverviewDefinitionDataITO.setBackgroundImageId(slotMachinePeriodTestParameter.getSlotMachineOverviewBackgroundImageId());
		slotMachineOverviewDefinitionDataITO.setPuzzleActive(false);

		slotMachineOverviewDefinitionDataITO.setPuzzleDefinition1(null);
		slotMachineOverviewDefinitionDataITO.setPuzzleDefinition2(null);
		slotMachineOverviewDefinitionDataITO.setPuzzleDefinition3(null);
		slotMachineOverviewDefinitionDataITO.setPuzzleDefinition4(null);
		slotMachineOverviewDefinitionDataITO.setPuzzleDefinition5(null);
		slotMachineOverviewDefinitionDataITO.setPuzzleDefinition6(null);
		slotMachineOverviewDefinitionDataITO.setTitle("title");

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachineOverviewDefinitionData(slotMachineOverviewDefinitionDataITO);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachineOverviewDefinitionDataExpectedExceptions().getExpectedDataModificationException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeOverviewDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePrizeOverviewDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePrizeOverviewDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeOverviewDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePrizeOverviewDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeOverviewDefinitionDataOTO slotMachinePrizeOverviewDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeOverviewDefinitionDataOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePrizeOverviewDefinitionData(BCiSlotMachinePrizeOverviewDefinitionDataITO)}
	 */
	@Test
	public void testModifySlotMachinePrizeOverviewDefinitionData() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCiMethodCallResult<BCiSlotMachinePrizeOverviewDefinitionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeOverviewDefinitionData(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePrizeOverviewDefinitionDataExpectedExceptions().getExpectedDataViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeOverviewDefinitionDataOTO slotMachinePrizeOverviewDefinitionDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeOverviewDefinitionDataOTO);

		BCcDataId currentPrizeOverviewBackgroundId = uploadSlotMachineImage(
				slotMachinePeriodTestParameter.getSlotMachinePrizeOverviewBackgroundImageId(),
				BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND);
		BCcDataId wonPrizeOverviewBackgroundId = uploadSlotMachineImage(
				slotMachinePeriodTestParameter.getSlotMachinePrizeOverviewBackgroundImageId(),
				BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND);

		BCigdSlotMachinePrizeOverviewDefinitionDataITO slotMachinePrizeOverviewDefinitionDataITO = new BCcgdSlotMachinePrizeOverviewDefinitionDataITO();
		slotMachinePrizeOverviewDefinitionDataITO.setSlotMachinePeriodId(slotMachinePrizeOverviewDefinitionDataOTO.getSlotMachinePeriodId());
		slotMachinePrizeOverviewDefinitionDataITO.setChangeTimestamp(slotMachinePrizeOverviewDefinitionDataOTO.getChangeTimestamp());
		slotMachinePrizeOverviewDefinitionDataITO.setCurrentPrizeOverviewBackgroundImageId(currentPrizeOverviewBackgroundId);
		slotMachinePrizeOverviewDefinitionDataITO.setWonPrizeOverviewActive(true);
		slotMachinePrizeOverviewDefinitionDataITO.setWonPrizeOverviewBackgroundImageId(wonPrizeOverviewBackgroundId);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachinePrizeOverviewDefinitionData(slotMachinePrizeOverviewDefinitionDataITO);
					return null;
				},
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getSlotMachinePrizeOverviewDefinitionDataExpectedExceptions().getExpectedDataModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeCategoryBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachinePrizeCategoryBrowseView() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();
		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiSlotMachinePrizeCategoryBrowseViewOTO slotMachinePeriodBrowseView = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBrowseView(
								slotMachinePeriodTestParameter.getSlotMachinePeriodId(),
								filter);
						return slotMachinePeriodBrowseView;
					}, slotMachinePrizeCategoryTestParameter.getExpectedSlotMachinePrizeCategoryCount());

					return null;
				},
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeCategoryBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachinePrizeCategoryBrowseExportAsyncProcess(){
		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBrowseExportAsyncProcess(
						slotMachinePeriodTestParameter.getSlotMachinePeriodId(),
						dataFilter),
				null,
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_CATEGORY_ITEM_OTO.class,
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeCategoryDetail(BCcDataId)}}
	 */
	@Test
	public void testGetSlotMachinePrizeCategoryDetail() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryDetail(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategoryDetailOTO slotMachinePrizeCategoryDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategoryDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeCategoryBaseData(BCcDataId)}}
	 */
	@Test
	public void testGetSlotMachinePrizeCategoryBaseData() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBaseData(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategoryDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#createSlotMachinePrizeCategory(BCiNewSlotMachinePrizeCategoryITO)}
	 */
	@Test
	public void testCreateSlotMachinePrizeCategory() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();
		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBaseDataForNewCategory(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategoryDetailOTO);

		BCigdNewSlotMachinePrizeCategoryITO newSlotMachinePrizeCategoryITO = new BCcgdNewSlotMachinePrizeCategoryITO();
		newSlotMachinePrizeCategoryITO.setSlotMachinePeriodId(slotMachinePeriodTestParameter.getSlotMachinePeriodId());
		newSlotMachinePrizeCategoryITO.setPrizeCategoryName("Name");
		newSlotMachinePrizeCategoryITO.setPrizeCategoryDescription("Description");
		newSlotMachinePrizeCategoryITO.setExtraDraw(false);
		newSlotMachinePrizeCategoryITO.setFirstWin(false);
		newSlotMachinePrizeCategoryITO.setSlotMachineImageId(null);
		newSlotMachinePrizeCategoryITO.setPrizeTotalCount(10);
		newSlotMachinePrizeCategoryITO.setBusinessSalesmanPrizeTotalCount(10);
		newSlotMachinePrizeCategoryITO.setMinimalCoinsForWin(2);
		newSlotMachinePrizeCategoryITO.setMinimalNoWinningDraws(10);

		BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.createSlotMachinePrizeCategory(newSlotMachinePrizeCategoryITO),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedCreationException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePrizeCategoryBaseData(BCiChangedSlotMachinePrizeCategoryBaseDataITO)}
	 */
	@Test
	public void testModifySlotMachinePrizeCategoryBaseData() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBaseData(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategoryDetailOTO);

		BCigdChangedSlotMachinePrizeCategoryBaseDataITO changedSlotMachinePrizeCategoryBaseDataITO = new BCcgdChangedSlotMachinePrizeCategoryBaseDataITO();
		changedSlotMachinePrizeCategoryBaseDataITO.setSlotMachinePrizeCategoryId(slotMachinePrizeCategoryId);
		changedSlotMachinePrizeCategoryBaseDataITO.setChangeTimestamp(slotMachinePrizeCategoryDetailOTO.getChangeTimestamp());
		changedSlotMachinePrizeCategoryBaseDataITO.setPrizeCategoryName("Name");
		changedSlotMachinePrizeCategoryBaseDataITO.setPrizeCategoryDescription("Description");
		changedSlotMachinePrizeCategoryBaseDataITO.setExtraDraw(false);
		changedSlotMachinePrizeCategoryBaseDataITO.setFirstWin(false);
		changedSlotMachinePrizeCategoryBaseDataITO.setSlotMachineImageId(null);
		changedSlotMachinePrizeCategoryBaseDataITO.setPrizeTotalCount(10);
		changedSlotMachinePrizeCategoryBaseDataITO.setBusinessSalesmanPrizeTotalCount(10);
		changedSlotMachinePrizeCategoryBaseDataITO.setMinimalCoinsForWin(2);
		changedSlotMachinePrizeCategoryBaseDataITO.setMinimalNoWinningDraws(10);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachinePrizeCategoryBaseData(changedSlotMachinePrizeCategoryBaseDataITO);
					return null;
				},
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#deleteSlotMachinePrizeCategory(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSlotMachinePrizeCategory() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryDetail(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiSlotMachinePrizeCategoryDetailOTO slotMachinePrizeCategoryDetailOTO = methodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.deleteSlotMachinePrizeCategory(
							slotMachinePrizeCategoryId,
							slotMachinePrizeCategoryDetailOTO.getChangeTimestamp());
					return null;
				},
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedDeletionException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeCategoryMonetaryData(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePrizeCategoryMonetaryData() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryMonetaryDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryMonetaryData(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedViewingSlotMachinePrizeCategoryMonetaryDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategoryMonetaryDataOTO slotMachinePrizeCategoryMonetaryDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategoryMonetaryDataOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePrizeCategoryMonetaryData(BCiSlotMachinePrizeCategoryMonetaryDataITO)}
	 */
	@Test
	public void testModifySlotMachinePrizeCategoryMonetaryData() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategoryMonetaryDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategoryMonetaryData(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedViewingSlotMachinePrizeCategoryMonetaryDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategoryMonetaryDataOTO slotMachinePrizeCategoryMonetaryDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategoryMonetaryDataOTO);

		BCigdSlotMachinePrizeCategoryMonetaryDataITO slotMachinePrizeCategoryMonetaryDataITO = new BCcgdSlotMachinePrizeCategoryMonetaryDataITO();
		slotMachinePrizeCategoryMonetaryDataITO.setSlotMachinePrizeCategoryId(slotMachinePrizeCategoryMonetaryDataOTO.getSlotMachinePrizeCategoryId());

		slotMachinePrizeCategoryMonetaryDataITO.setPrice(new BigDecimal(1));
		slotMachinePrizeCategoryMonetaryDataITO.setPrizeRefusalDeadlineType(BCnPrizeRefusalDeadlineType.ABSOLUTE);
		slotMachinePrizeCategoryMonetaryDataITO.setRefusalDecisionPeriod(null);
		slotMachinePrizeCategoryMonetaryDataITO.setPrizeRefusalDeadline(BCsDateTimeUtils.createCurrentDate());
		slotMachinePrizeCategoryMonetaryDataITO.setPrizeAvailableAt(BCsDateTimeUtils.createCurrentDate());
		slotMachinePrizeCategoryMonetaryDataITO.setPrizeCount(1);
		slotMachinePrizeCategoryMonetaryDataITO.setPrizeSplitPossible(false);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachinePrizeCategoryMonetaryData(slotMachinePrizeCategoryMonetaryDataITO);
					return null;
				},
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedModificationSlotMachinePrizeCategoryMonetaryDataException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeCategorySettingsData(BCcDataId)}}
	 */
	@Test
	public void testGetSlotMachinePrizeCategorySettingsData() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategorySettingsDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategorySettingsData(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategorySettingsDataOTO slotMachinePrizeCategorySettingsDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategorySettingsDataOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePrizeCategorySettingsData(BCiSlotMachinePrizeCategorySettingsDataITO)}}
	 */
	@Test
	public void testModifySlotMachinePrizeCategorySettingsData() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeCategorySettingsDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeCategorySettingsData(slotMachinePrizeCategoryId),
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeCategorySettingsDataOTO slotMachinePrizeCategorySettingsDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeCategorySettingsDataOTO);

		BCigdSlotMachinePrizeCategorySettingsDataITO slotMachinePrizeCategorySettingsDataITO = new BCcgdSlotMachinePrizeCategorySettingsDataITO();
		slotMachinePrizeCategorySettingsDataITO.setSlotMachinePrizeCategoryId(slotMachinePrizeCategorySettingsDataOTO.getSlotMachinePrizeCategoryId());
		slotMachinePrizeCategorySettingsDataITO.setChangeTimestamp(slotMachinePrizeCategorySettingsDataOTO.getChangeTimestamp());
		slotMachinePrizeCategorySettingsDataITO.setPrizeWinnerTitle("Title");
		slotMachinePrizeCategorySettingsDataITO.setPrizeWinnerDescription(slotMachinePrizeCategorySettingsDataOTO.getPrizeWinnerDescription());
		slotMachinePrizeCategorySettingsDataITO.setPrizeImageId(null);
		slotMachinePrizeCategorySettingsDataITO.setX(slotMachinePrizeCategorySettingsDataOTO.getX());
		slotMachinePrizeCategorySettingsDataITO.setY(slotMachinePrizeCategorySettingsDataOTO.getY());
		slotMachinePrizeCategorySettingsDataITO.setPrizeCategoryImageId(null);
		slotMachinePrizeCategorySettingsDataITO.setWonPrizeCategoryImageId(null);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachinePrizeCategorySettingsData(slotMachinePrizeCategorySettingsDataITO);
					return null;
				},
				slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryExpectedExceptions().getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeParameterBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachinePrizeParameterBrowseView() {

		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter = testParameter.getSlotMachinePrizeParameterTestParameter();

		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();
		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiSlotMachinePrizeParameterBrowseViewOTO slotMachinePrizeParameterBrowseViewOTO = slotMachineConfigurationFacade.getSlotMachinePrizeParameterBrowseView(
								slotMachinePrizeCategoryId,
								filter);

						return slotMachinePrizeParameterBrowseViewOTO;
					}, slotMachinePrizeParameterTestParameter.getExpectedSlotMachinePrizeParameterCount());

					return null;
				},
				slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeParameterBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachinePrizeParameterBrowseExportAsyncProcess(){
		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();
		BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter = testParameter.getSlotMachinePrizeParameterTestParameter();

		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();

		if(slotMachinePrizeCategoryId == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				dataFilter -> slotMachineConfigurationFacade.getSlotMachinePrizeParameterBrowseExportAsyncProcess(
						slotMachinePrizeCategoryId,
						dataFilter),
				null,
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_PRIZE_PARAMETER_ITEM_OTO.class,
				slotMachinePrizeParameterTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeParameterDetail(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePrizeParameterDetail() {

		BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter = testParameter.getSlotMachinePrizeParameterTestParameter();
		BCcDataId slotMachinePrizeParameterId = slotMachinePrizeParameterTestParameter.getSlotMachinePrizeParameterId();

		if (slotMachinePrizeParameterId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeParameterDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeParameterDetail(slotMachinePrizeParameterId),
				slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeParameterDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachinePrizeParameter(BCiChangedSlotMachinePrizeParameterITO)}
	 */
	@Test
	public void testModifySlotMachinePrizeParameter() {

		BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter = testParameter.getSlotMachinePrizeParameterTestParameter();
		BCcDataId slotMachinePrizeParameterId = slotMachinePrizeParameterTestParameter.getSlotMachinePrizeParameterId();

		if (slotMachinePrizeParameterId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeParameterDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeParameterDetail(slotMachinePrizeParameterId),
				slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = detailMethodCallResult.getResult();

		BCigdChangedSlotMachinePrizeParameterITO changedSlotMachinePrizeParameterITO = new BCcgdChangedSlotMachinePrizeParameterITO();
		changedSlotMachinePrizeParameterITO.setSlotMachinePrizeParameterId(slotMachinePrizeParameterDetailOTO.getSlotMachinePrizeParameterId());
		changedSlotMachinePrizeParameterITO.setChangeTimestamp(slotMachinePrizeParameterDetailOTO.getChangeTimestamp());
		changedSlotMachinePrizeParameterITO.setIsMandatory(true);
		changedSlotMachinePrizeParameterITO.setParameterName("Parameter");
		changedSlotMachinePrizeParameterITO.setParameterType(BCnLotteryPrizeParameterType.EDIT);

		BCsAssert.assertMethodCall(() -> {
			slotMachineConfigurationFacade.modifySlotMachinePrizeParameter(changedSlotMachinePrizeParameterITO);
			return null;
		}, slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#createSlotMachinePrizeParameter(BCiNewSlotMachinePrizeParameterITO)}
	 */
	@Test
	public void testCreateSlotMachinePrizeParameter() {

		BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter = testParameter.getSlotMachinePrizeParameterTestParameter();
		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();

		BCcDataId slotMachinePrizeCategoryId = slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId();

		if (slotMachinePrizeCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeParameterDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeParameterDetailForNewParameter(slotMachinePrizeCategoryId),
				slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = detailMethodCallResult.getResult();
		Assert.assertNotNull(slotMachinePrizeParameterDetailOTO);

		BCigdNewSlotMachinePrizeParameterITO newSlotMachinePrizeParameterITO = new BCcgdNewSlotMachinePrizeParameterITO();
		newSlotMachinePrizeParameterITO.setSlotMachinePrizeCategoryId(slotMachinePrizeCategoryId);
		newSlotMachinePrizeParameterITO.setIsMandatory(true);
		newSlotMachinePrizeParameterITO.setParameterName("Parameter");
		newSlotMachinePrizeParameterITO.setParameterType(BCnLotteryPrizeParameterType.OPTION);

		List<BCiSlotMachinePrizeParameterOptionITO> optionList = Stream.of("a", "b", "c").map(e -> {
			BCcgdSlotMachinePrizeParameterOptionITO slotMachinePrizeParameterOptionITO = new BCcgdSlotMachinePrizeParameterOptionITO();
			slotMachinePrizeParameterOptionITO.setPrizeParameterDefinitionOptionId(null);
			slotMachinePrizeParameterOptionITO.setValue(e);
			return slotMachinePrizeParameterOptionITO;
		}).collect(Collectors.toList());

		newSlotMachinePrizeParameterITO.setParameterOptionList(optionList);

		BCsAssert.assertMethodCall(
				() ->
						slotMachineConfigurationFacade.createSlotMachinePrizeParameter(newSlotMachinePrizeParameterITO),
				slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#deleteSlotMachinePrizeCategory(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSlotMachinePrizeParameter() {

		BCiSlotMachinePrizeParameterTestParameter slotMachinePrizeParameterTestParameter = testParameter.getSlotMachinePrizeParameterTestParameter();
		BCcDataId slotMachinePrizeParameterId = slotMachinePrizeParameterTestParameter.getSlotMachinePrizeParameterId();

		if (slotMachinePrizeParameterId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachinePrizeParameterDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachinePrizeParameterDetail(slotMachinePrizeParameterId),
				slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = detailMethodCallResult.getResult();

		BCsAssert.assertMethodCall(() -> {
			slotMachineConfigurationFacade.deleteSlotMachinePrizeParameter(
					slotMachinePrizeParameterDetailOTO.getSlotMachinePrizeParameterId(),
					slotMachinePrizeParameterDetailOTO.getChangeTimestamp());
			return null;
		}, slotMachinePrizeParameterTestParameter.getExpectedExceptions().getExpectedDeletionException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineDrawReportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineDrawReportAsyncProcess() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		assertDataGenerationAsyncMethodCall(() ->
						slotMachineConfigurationFacade.getSlotMachineDrawReportAsyncProcess(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachineDrawReportGenerationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachinePrizeOverviewReportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachinePrizeOverviewReportAsyncProcess() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		assertDataGenerationAsyncMethodCall(() ->
						slotMachineConfigurationFacade.getSlotMachinePrizeOverviewReportAsyncProcess(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachinePrizeOverviewReportGenerationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineDailyOverviewReportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineDailyOverviewReportAsyncProcess() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		assertDataGenerationAsyncMethodCall(() ->
						slotMachineConfigurationFacade.getSlotMachineDailyOverviewReportAsyncProcess(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachineDailyOverviewReportGenerationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineSalesmanReportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineSalesmanReportAsyncProcess() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		assertDataGenerationAsyncMethodCall(() ->
						slotMachineConfigurationFacade.getSlotMachineSalesmanReportAsyncProcess(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedSlotMachineSalesmanReportGenerationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getDistributeNewSlotMachinePrizesAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetDistributeNewSlotMachinePrizesAsyncProcess(){
		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCsAssert.assertMethodCall(() ->
						slotMachineConfigurationFacade.getDistributeNewSlotMachinePrizesAsyncProcess(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedNewSlotMachinePrizesDistributionException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getRedistributeAllSlotMachinePrizesAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetRedistributeAllSlotMachinePrizesAsyncProcess(){
		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();

		BCsAssert.assertMethodCall(() ->
						slotMachineConfigurationFacade.getRedistributeAllSlotMachinePrizesAsyncProcess(slotMachinePeriodTestParameter.getSlotMachinePeriodId()),
				slotMachinePeriodTestParameter.getSlotMachinePeriodExpectedExceptions().getExpectedAllSlotMachinePrizesRedistributionException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineRestrictionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachineRestrictionsBrowseView() {

		BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter = testParameter.getSlotMachineRestrictionTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(() -> {
						BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
						BCiSlotMachineRestrictionBrowseViewOTO slotMachineRestrictionBrowseViewOTO = slotMachineConfigurationFacade.getSlotMachineRestrictionBrowseView(
								testParameter.getCompetitionId(),
								filter);
						return slotMachineRestrictionBrowseViewOTO;
					}, slotMachineRestrictionTestParameter.getSlotMachineRestrictionExpectedCount());

					return null;
				},
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineRestrictionBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSlotMachineRestrictionBrowseExportAsyncProcess(){
		BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter = testParameter.getSlotMachineRestrictionTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> slotMachineConfigurationFacade.getSlotMachineRestrictionBrowseExportAsyncProcess(testParameter.getCompetitionId(), dataFilter),
				null,
				BCcgTOMetadata.LOTTERY_SLOTMACHINE_CONFIG_SLOT_MACHINE_RESTRICTION_ITEM_OTO.class,
				slotMachineRestrictionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getSlotMachineRestrictionDetail(BCcDataId)}
	 */
	@Test
	public void testGetSlotMachineRestrictionDetail() {

		BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter = testParameter.getSlotMachineRestrictionTestParameter();
		BCcDataId slotMachineRestrictionId = slotMachineRestrictionTestParameter.getSlotMachineRestrictionId();

		if (slotMachineRestrictionId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachineRestrictionDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineRestrictionDetail(slotMachineRestrictionId),
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineRestrictionDetailOTO slotMachineRestrictionDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(slotMachineRestrictionDetailOTO);
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#createSlotMachineRestriction(BCiNewSlotMachineRestrictionITO)}
	 */
	@Test
	public void testCreateSlotMachineRestriction() {
		BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter = testParameter.getSlotMachineRestrictionTestParameter();

		BCiMethodCallResult<BCiSlotMachineRestrictionDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineRestrictionDetailForNewRestriction(testParameter.getCompetitionId()),
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCigdNewSlotMachineRestrictionITO slotMachineRestrictionITO = new BCcgdNewSlotMachineRestrictionITO();
		slotMachineRestrictionITO.setCompetitionId(testParameter.getCompetitionId());
		slotMachineRestrictionITO.setRestrictionType(BCnLotteryRestrictionType.LOTTERY);
		slotMachineRestrictionITO.setRestrictionMode(BCnLotteryRestrictionMode.NO_WIN);
		slotMachineRestrictionITO.setSalesmanId(slotMachineRestrictionTestParameter.getSalesmanId());
		slotMachineRestrictionITO.setSlotMachinePeriodId(null);
		slotMachineRestrictionITO.setPrizeCategoryId(null);

		BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.createSlotMachineRestriction(slotMachineRestrictionITO),
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#modifySlotMachineRestriction(BCiChangedSlotMachineRestrictionITO)}
	 */
	@Test
	public void testModifySlotMachineRestriction() {
		BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter = testParameter.getSlotMachineRestrictionTestParameter();
		BCcDataId slotMachineRestrictionId = slotMachineRestrictionTestParameter.getSlotMachineRestrictionId();

		if (slotMachineRestrictionId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachineRestrictionDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineRestrictionDetail(slotMachineRestrictionId),
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineRestrictionDetailOTO slotMachineRestrictionDetailOTO = detailMethodCallResult.getResult();

		BCigdChangedSlotMachineRestrictionITO slotMachineRestrictionITO = new BCcgdChangedSlotMachineRestrictionITO();
		slotMachineRestrictionITO.setSlotMachineRestrictionId(slotMachineRestrictionId);
		slotMachineRestrictionITO.setChangeTimestamp(slotMachineRestrictionDetailOTO.getChangeTimestamp());
		slotMachineRestrictionITO.setRestrictionType(BCnLotteryRestrictionType.LOTTERY);
		slotMachineRestrictionITO.setRestrictionMode(BCnLotteryRestrictionMode.NO_PLAYING);
		slotMachineRestrictionITO.setSalesmanId(slotMachineRestrictionTestParameter.getSalesmanId());
		slotMachineRestrictionITO.setSlotMachinePeriodId(null);
		slotMachineRestrictionITO.setPrizeCategoryId(null);

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.modifySlotMachineRestriction(slotMachineRestrictionITO);
					return null;
				},
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#deleteSlotMachineRestriction(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSlotMachineRestriction() {
		BCiSlotMachineRestrictionTestParameter slotMachineRestrictionTestParameter = testParameter.getSlotMachineRestrictionTestParameter();
		BCcDataId slotMachineRestrictionId = slotMachineRestrictionTestParameter.getSlotMachineRestrictionId();

		if (slotMachineRestrictionId == null) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachineRestrictionDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getSlotMachineRestrictionDetail(slotMachineRestrictionId),
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiSlotMachineRestrictionDetailOTO slotMachineRestrictionDetailOTO = detailMethodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					slotMachineConfigurationFacade.deleteSlotMachineRestriction(
							slotMachineRestrictionId,
							slotMachineRestrictionDetailOTO.getChangeTimestamp());
					return null;
				},
				slotMachineRestrictionTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiSlotMachineConfigurationFacade#getAvailableSlotMachineImageList(BCcDataId, BCcDataId)}}
	 */
	@Test
	public void testGetAvailableSlotMachineImageList() {

		BCiSlotMachinePeriodTestParameter slotMachinePeriodTestParameter = testParameter.getSlotMachinePeriodTestParameter();
		BCiSlotMachinePrizeCategoryTestParameter slotMachinePrizeCategoryTestParameter = testParameter.getSlotMachinePrizeCategoryTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineConfigurationFacade.getAvailableSlotMachineImageList(
						slotMachinePeriodTestParameter.getSlotMachinePeriodId(),
						slotMachinePrizeCategoryTestParameter.getSlotMachinePrizeCategoryId()),
				(Class<?>) null);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineImageList = methodCallResult.getResult();
		Assert.assertNotNull(availableSlotMachineImageList);

	}

	private BCcDataId uploadSlotMachineImage(BCcDataId aImageId, BCnSlotMachineImageFieldType aImageFieldType) {

		Optional<BCigdDocumentITO> documentOptional = resolveImageForUpload(aImageId, BCnImageType.ORIGINAL);
		if (documentOptional.isEmpty()) {
			return null;
		}

		BCiSlotMachineImageFieldKeyValueOTO slotMachineImageFieldKeyValueOTO = slotMachineConfigurationFacade.uploadSlotMachineImage(
				documentOptional.get(),
				aImageFieldType);

		return slotMachineImageFieldKeyValueOTO.getId();

	}

	private Optional<BCigdDocumentITO> resolveImageForUpload(BCcDataId aImageId, BCnImageType aImageType) {
		BCiResourceDAO resourceDAO = getDaoManager().getResourceDAO();

		BCcImageEO imageEO = resourceDAO.getImage(aImageId);
		Optional<BCcResponsiveImageEO> responsiveImageOptional = imageEO.getResponsiveImageCollection().stream().filter(e -> aImageType == null
				|| BCsObjectUtils.objectsEqual(
				e.getImageType(),
				aImageType)).findFirst();

		Optional<BCigdDocumentITO> documentITOOptional = responsiveImageOptional.map(BCcResponsiveImageEO::getResourceData).map(e -> {
			BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
			newDocumentITO.setDocumentName("test");
			newDocumentITO.setDocumentExtension("dat");
			newDocumentITO.setDocumentData(e.getBinaryData());
			newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
			newDocumentITO.setTemporary(false);

			return newDocumentITO;
		});

		return documentITOOptional;
	}

	private Long resolveSlotMachinePeriodChangeTimeStamp(BCcDataId aSlotMachinePeriodId) {
		if (aSlotMachinePeriodId == null) {
			return null;
		}

		BCcSlotMachinePeriodEO slotMachinePeriodEO = getDaoManager().getSlotMachineDAO().getSlotMachinePeriod(
				aSlotMachinePeriodId,
				LockMode.NONE);

		return slotMachinePeriodEO.getChangeTimestamp();
	}
}

