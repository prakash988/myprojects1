package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.community.activity.BCcActivityExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.community.activity.BCcActivityTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.community.activity.BCiActivityTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCtcActivityFacadeTest}
 * </p>
 * <p>
 * Description: Activity facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 7.12.2016 8:57:03
 */
public class BCtcActivityFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiActivityFacade activityFacade;

	private final BCiActivityTestParameter activityTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				null,
				6,
				new BCcActivityExpectedExceptions(null)));

		// [1]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(null)));

		// [2]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(null)));

		// [3]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(null)));

		// [4]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				null,
				6,
				new BCcActivityExpectedExceptions(null)));

		// [5]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(null)));

		// [6]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(null)));

		// [7]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(null)));

		// [8]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createMemberId(1000L),
				0,
				new BCcActivityExpectedExceptions(null)));

		// [9]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createMemberId(1002L),
				0,
				new BCcActivityExpectedExceptions(null)));

		// [10]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createMemberId(1001L),
				0,
				new BCcActivityExpectedExceptions(null)));

		// [11]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				null,
				4,
				new BCcActivityExpectedExceptions(null)));

		// [12]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createMemberId(1003L),
				0,
				new BCcActivityExpectedExceptions(null)));

		// [13]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createMemberId(1004L),
				0,
				new BCcActivityExpectedExceptions(null)));

		// [14]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createMemberId(1005L),
				0,
				new BCcActivityExpectedExceptions(null)));

		// [15]
		parameterBag.add(new BCcActivityTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createMemberId(10601L),
				3,
				new BCcActivityExpectedExceptions(AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcActivityFacadeTest}
	 *
	 * @param aActivityTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcActivityFacadeTest(BCiActivityTestParameter aActivityTestParameter) {
		super();
		activityTestParameter = aActivityTestParameter;
	}

	/**
	 * Tests {@link BCiActivityFacade#getActivityBrowseView(BCcDataId, Integer, Integer)}
	 */
	@Test
	public void testGetActivityBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(
							() -> {

								BCiCommunityActivityBrowseViewOTO activityBrowseViewOTO = activityFacade.getActivityBrowseView(
										activityTestParameter.getMemberId(),
										null,
										null);
								Assert.assertNotNull(activityBrowseViewOTO);

								return activityBrowseViewOTO;
							},
							activityTestParameter.getExpectedActivityCount());

					return null;

				},
				activityTestParameter.getExpectedExceptions().getExpectedActivityListViewException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return activityTestParameter;
	}

}
