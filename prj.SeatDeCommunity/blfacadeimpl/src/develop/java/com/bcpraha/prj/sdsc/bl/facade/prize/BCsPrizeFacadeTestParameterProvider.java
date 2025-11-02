package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsPrizeFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Prize Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2021 11:52
 */
public class BCsPrizeFacadeTestParameterProvider {

	/**
	 * Data provider method.*
	 *
	 * @return list of data to test
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedSalesmanPrizeOverviewWidgetListForRegularUsers = Stream.of(
				BCnWidgetType.NEW_PRIZE_LIST,
				BCnWidgetType.ACCEPTED_PRIZE_LIST,
				BCnWidgetType.REFUSED_PRIZE_LIST).collect(Collectors.toList());

		List<BCnWidgetType> expectedSalesmanPrizeOverviewWidgetListForAdmins = Stream.of(
				BCnWidgetType.NEW_PRIZE_LIST,
				BCnWidgetType.ACCEPTED_PRIZE_LIST,
				BCnWidgetType.REFUSED_PRIZE_LIST,
				BCnWidgetType.SALESMAN_CONTEXT_SELECTION).collect(Collectors.toList());

		List<BCnWidgetType> expectedPrizeListViewWidgetList = Stream.of(
				BCnWidgetType.PRIZE_LIST).collect(Collectors.toList());

		BCiPrizeExpectedExceptions accessDeniedException = new BCcPrizeExpectedExceptions(AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2020,
				expectedSalesmanPrizeOverviewWidgetListForAdmins,
				0,
				0,
				0,
				3,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class)
		));

		// [1]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2020,
				expectedSalesmanPrizeOverviewWidgetListForAdmins,
				0,
				0,
				0,
				3,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [2]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2020,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				1,
				1,
				1,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(
						null,
						null,
						null,
						null,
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
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [3]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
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
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [4]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				), new BCcPrizeExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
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
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class)
		));

		// [5]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				), new BCcPrizeExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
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
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class)
		));

		// [6]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				), new BCcPrizeExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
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
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class)
		));

		// [7]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.UNREGISTERED_SALESMAN_TOMEK,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [8]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_SALESMAN,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [9]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [10]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [11]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [12]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [13]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [14]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [15]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2019,
				expectedSalesmanPrizeOverviewWidgetListForRegularUsers,
				0,
				0,
				0,
				0,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		// [16]
		parameterBag.add(new BCcPrizeTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createPrizeId(1011L),
				2020,
				expectedSalesmanPrizeOverviewWidgetListForAdmins,
				0,
				0,
				0,
				3,
				expectedPrizeListViewWidgetList,
				"SEAT_Prize_import_template.xlsx",
				new BCcPrizeModificationTestParameter(
						true,
						"description new bla bla",
						null,
						BCsDateTimeUtils.createCurrentDate(),
						BCsDateTimeUtils.createCurrentDate(),
						1,
						BCsFacadeTestUtils.createPrizeId(1011L),
						false,
						BCsFacadeTestUtils.createSalesmanId(10603L)
				),
				new BCcPrizeExpectedExceptions(AccessDeniedException.class)
		));

		return parameterBag.getData();
	}
}
