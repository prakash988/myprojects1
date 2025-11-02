package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.competition.trophy.BCcTrophyExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.competition.trophy.BCcTrophyTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.competition.trophy.BCiTrophyTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.trophy.BCiTrophyOverviewOTO;

/**
 * <p>
 * Title: {@link BCtcTrophyFacadeTest}
 * </p>
 * <p>
 * Description: Test case for the Trophy Facade Interface.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:48 AM
 */
public class BCtcTrophyFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiTrophyFacade trophyFacade;

	private final BCiTrophyTestParameter trophyTestParameter;

	/**
	 * @return competition test parameter.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedTrophyWidgetListForAdministrators = Stream
				.of(
						BCnWidgetType.SALESMAN_CONTEXT_SELECTION,
						BCnWidgetType.TROPHY_OVERVIEW,
						BCnWidgetType.ACTIVE_TROPHY_LIST,
						BCnWidgetType.INACTIVE_TROPHY_LIST)
				.collect(Collectors.toList());

		List<BCnWidgetType> expectedTrophyWidgetListForSalesman = Stream
				.of(
						BCnWidgetType.TROPHY_OVERVIEW,
						BCnWidgetType.ACTIVE_TROPHY_LIST,
						BCnWidgetType.INACTIVE_TROPHY_LIST)
				.collect(Collectors.toList());

		// [0]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				expectedTrophyWidgetListForAdministrators,
				3,
				true,
				5,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(null))
		);

		// [1]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				expectedTrophyWidgetListForSalesman,
				2,
				false,
				6,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(null))
		);

		// [2]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(null))
		);

		// [3]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(null))
		);

		// [4]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(null))
		);

		// [5]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		// [6]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		// [7]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		// [8]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		// [9]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		// [10]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		// [11]
		parameterBag.add(new BCcTrophyTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				expectedTrophyWidgetListForSalesman,
				4,
				true,
				12,
				0,
				null,
				0,
				new BCcTrophyExpectedExceptions(AccessDeniedException.class))
		);

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcTrophyFacadeTest}
	 *
	 * @param aTrophyTestParameter test parameters.
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcTrophyFacadeTest(BCiTrophyTestParameter aTrophyTestParameter) {
		super();
		trophyTestParameter = aTrophyTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return trophyTestParameter;
	}

	/**
	 * Test {@link BCiTrophyFacade#modifyTrophiesViewConfiguration(com.bcpraha.common.common.datamng.BCcDataId, BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyTrophiesViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = trophyFacade.modifyTrophiesViewConfiguration(
						null, BCsTestViewConfigurationHelper.createTrophiesViewConfiguration());
				return viewConfigurationOTO;
			}, trophyTestParameter.getExpectedTrophyWidgetList());

			return null;

		}, trophyTestParameter.getTrophyExpectedExceptions().getExpectedSalesmanTrophiesViewConfigurationModificationException());
	}

	/**
	 * Tests {@link BCiTrophyFacade#getTrophyOverview(Integer)}
	 */
	@Test
	public void testGetTrophyOverview() {
		BCiMethodCallResult<BCiTrophyOverviewOTO> result = BCsAssert.assertMethodCall(
				() -> trophyFacade.getTrophyOverview(trophyTestParameter.getShelfSize()),
				trophyTestParameter.getTrophyExpectedExceptions().getExpectedTrophyOverviewException());

		if (result.isTestSkipped()) {
			return;
		}
		BCiTrophyOverviewOTO trophyOverviewOTO = result.getResult();

		Assert.assertNotNull(trophyOverviewOTO);
		List<List<BCiTrophyOverviewItemOTO>> trophyShelfList = trophyOverviewOTO.getTrophyShelfList();
		Assert.assertNotNull(trophyShelfList);

		for (int i = 0; i < trophyShelfList.size() - 1; i++) {
			Assert.assertNotNull(trophyShelfList.get(i));
			Assert.assertEquals((long) trophyTestParameter.getShelfSize(), trophyShelfList.get(i).size());
		}
		Assert.assertNotNull(trophyShelfList.get(trophyShelfList.size() - 1));
		Assert.assertTrue(trophyShelfList.get(trophyShelfList.size() - 1).size() <= trophyTestParameter.getShelfSize());

	}

	/**
	 * Tests {@link BCiTrophyFacade#getTrophyBrowseView(BCcDataId, boolean, Integer, Integer)}
	 */
	@Test
	public void testGetTrophyBrowseView() {
		BCiMethodCallResult<BCiTrophyBrowseViewOTO> result = BCsAssert.assertMethodCall(
				() -> trophyFacade.getTrophyBrowseView(
						trophyTestParameter.getTrophyId(),
						trophyTestParameter.getActive(),
						trophyTestParameter.getStartIndex(),
						trophyTestParameter.getRecordCount()),
				trophyTestParameter.getTrophyExpectedExceptions().getExpectedTrophyBrowseViewException());

		if (result.isTestSkipped()) {
			return;
		}
		BCiTrophyBrowseViewOTO trophyBrowseViewOTO = result.getResult();

		Assert.assertNotNull(trophyBrowseViewOTO);
		Assert.assertNotNull(trophyBrowseViewOTO.getData());
		if (trophyTestParameter.getRecordCount() != null) {
			Assert.assertTrue(trophyTestParameter.getRecordCount() >= trophyBrowseViewOTO.getData().size());
		}

		Assert.assertEquals(trophyTestParameter.getExpectedTotalCount(), (long) trophyBrowseViewOTO.getTotalCount());
	}

}
