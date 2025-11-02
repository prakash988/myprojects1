package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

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
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;

/**
 * <p>
 * Title: {@link BCtcSlotMachineFacadeTest}
 * </p>
 * <p>
 * Description: The slot machine facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 15:31
 */
public class BCtcSlotMachineFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSlotMachineFacade slotMachineFacade;

	private final BCiSlotMachineTestParameter testParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_SALESMAN,
				BCsFacadeTestUtils.createCompetitionId(48L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [1]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_SALESMAN,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(null)));

		// [2]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK_SALESMAN,
				BCsFacadeTestUtils.createCompetitionId(48L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [3]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK_SALESMAN,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(null)));

		// [4]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [5]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [6]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [7]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [8]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [9]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [10]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		// [11]
		parameterBag.add(new BCcSlotMachineTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createCompetitionId(49L),
				false,
				new BCcSlotMachineExpectedExceptions(AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSlotMachineFacadeTest}
	 *
	 * @param aTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSlotMachineFacadeTest(BCiSlotMachineTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}

	/**
	 * Tests {@link BCiSlotMachineFacade#getSlotMachineView(BCcDataId, BCcDataId)}
	 */
	@Test()
	public void testGetSlotMachineView() {

		BCiMethodCallResult<BCiSlotMachineViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineFacade.getSlotMachineView(testParameter.getCompetitionId(), null),
				testParameter.getExpectedExceptions().getExpectedSlotMachineViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiSlotMachineFacade#playSlotMachine(BCcDataId, BCcDataId, boolean)}
	 */
	@Test(enabled = false)
	public void testPlaySlotMachine() {
		BCiMethodCallResult<BCiSlotMachineGameResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> slotMachineFacade.playSlotMachine(null, null, testParameter.getUseExtraCoins()),
				testParameter.getExpectedExceptions().getExpectedSlotMachineViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}
}
