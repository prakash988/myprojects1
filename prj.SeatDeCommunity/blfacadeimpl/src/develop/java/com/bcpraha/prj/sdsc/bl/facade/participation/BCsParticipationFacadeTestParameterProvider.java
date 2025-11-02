package com.bcpraha.prj.sdsc.bl.facade.participation;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsParticipationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Participation Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2021 10:37
 */
public class BCsParticipationFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> acceptedTocWidgetList = Stream.of(BCnWidgetType.TOC, BCnWidgetType.TOC_USER_SUMMARY).collect(Collectors.toList());

		// [0]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				8,
				acceptedTocWidgetList,
				null,
				Stream.of(BCnWidgetType.USER_LIST).collect(Collectors.toList()),
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// [1]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [2]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [3]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [4]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [5]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [6]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [7]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.UNREGISTERED_SALESMAN_TOMEK,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				BCnSalesmanType.PRIVATE,
				0,
				Stream.of(BCnWidgetType.TOC, BCnWidgetType.TOC_USER_AGREEMENT).collect(Collectors.toList()),
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [8]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [9]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [10]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [11]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				7,
				acceptedTocWidgetList,
				null,
				Stream.of(BCnWidgetType.USER_LIST).collect(Collectors.toList()),
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// [12]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				7,
				acceptedTocWidgetList,
				null,
				Stream.of(BCnWidgetType.USER_LIST).collect(Collectors.toList()),
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

//		getExpectedTocUserAgreementViewException

		// [13]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [14]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				null,
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [15]
		parameterBag.add(new BCcParticipationTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createAgreementId(1001L),
				"test123@test.com",
				null,
				0,
				acceptedTocWidgetList,
				Stream.of(BCnWidgetType.TOC, BCnWidgetType.TOC_DEALER_AGREEMENT).collect(Collectors.toList()),
				null,
				new BCcParticipationExpectedException(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));
		return parameterBag.getData();
	}
}
