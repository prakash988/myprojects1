package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePreviewITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePreviewITO;

/**
 * <p>
 * Title: {@link BCtcSlotMachinePreviewFacadeTest}
 * </p>
 * <p>
 * Description: Slot machine preview facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.10.2017 14:11
 */
public class BCtcSlotMachinePreviewFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiSlotMachinePreviewTestParameter testParameter;

	@Autowired
	private BCiSlotMachinePreviewFacade slotMachinePreviewFacade;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(null)
		));

		// [1]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createLotteryPeriodId(302L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [2]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(null)
		));

		// [3]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createLotteryPeriodId(302L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [4]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createLotteryPeriodId(302L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [5]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [6]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createLotteryPeriodId(302L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [7]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createLotteryPeriodId(302L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [8]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [9]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [10]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		// [11]
		parameterBag.add(new BCcSlotMachinePreviewTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createLotteryPeriodId(301L),
				BCsFacadeTestUtils.createSlotMachineImageId(30101L),
				new BCcSlotMachinePreviewExpectedExceptions(AccessDeniedException.class)
		));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSlotMachineConfigurationFacadeTest}
	 *
	 * @param aTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSlotMachinePreviewFacadeTest(BCiSlotMachinePreviewTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}

	/**
	 * Tests {@link BCiSlotMachinePreviewFacade#getSlotMachineView(BCcDataId)}
	 */
	@Test()
	public void testGetSlotMachineView() {

		BCiMethodCallResult<BCiSlotMachineViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachinePreviewFacade.getSlotMachineView(testParameter.getSlotMachinePeriodId()),
				testParameter.getExpectedExceptions().getExpectedSlotMachinePreviewViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiSlotMachinePreviewFacade#playSlotMachine(BCcDataId, boolean)}
	 */
	@Test()
	public void testPlaySlotMachine() {

		BCigdSlotMachinePreviewITO slotMachinePreviewITO = new BCcgdSlotMachinePreviewITO();
		slotMachinePreviewITO.setSlotMachinePeriodId(testParameter.getSlotMachinePeriodId());
		slotMachinePreviewITO.setSlotMachineImageId(testParameter.getSlotMachineImageId());
		slotMachinePreviewITO.setPreviewDate(BCsDateTimeUtils.createCurrentDate());

		BCiMethodCallResult<Void> modifySlotMachinePreviewCallResult = BCsAssert.assertMethodCall(
				() -> {
					slotMachinePreviewFacade.modifySlotMachinePreview(slotMachinePreviewITO);
					return null;
				},
				testParameter.getExpectedExceptions().getExpectedSlotMachinePreviewPlayingException());

		if (modifySlotMachinePreviewCallResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiSlotMachineGameResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachinePreviewFacade.playSlotMachine(testParameter.getSlotMachinePeriodId(), false),
				testParameter.getExpectedExceptions().getExpectedSlotMachinePreviewPlayingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}
}
