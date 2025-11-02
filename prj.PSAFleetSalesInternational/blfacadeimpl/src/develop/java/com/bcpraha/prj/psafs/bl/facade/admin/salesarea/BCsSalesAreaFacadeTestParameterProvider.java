package com.bcpraha.prj.psafs.bl.facade.admin.salesarea;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsSalesAreaFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Sales Area Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 20:07
 */
public class BCsSalesAreaFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiSalesAreaExpectedExceptions readOnlyExpectedExceptions = new BCcSalesAreaExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);
		BCcSalesAreaExpectedExceptions noAccessExpectedExceptions = new BCcSalesAreaExpectedExceptions(AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createSalesAreaId(303L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.ZONE_MANAGER,
				BCsFacadeTestUtils.createUserId(11L),
				true,
				31,
				1,
				1,
				null,
				false,
				new BCcSalesAreaExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null
				)
		));
		// [1]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(1506L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(2L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(15L),
				false,
				31,
				0,
				0,
				"Zimmer",
				false,
				readOnlyExpectedExceptions
		));
		// [2]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.BINNER_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(505L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(13L),
				false,
				31,
				0,
				0,
				null,
				true,
				readOnlyExpectedExceptions
		));
		// [3]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(500L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(3L),
				false,
				31,
				0,
				0,
				null,
				true,
				readOnlyExpectedExceptions
		));
		// [4]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(3L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(6L),
				false,
				31,
				0,
				0,
				null,
				true,
				readOnlyExpectedExceptions
		));
		// [5]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.TASSNER_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(2510L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(2L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(20L),
				false,
				31,
				0,
				0,
				"Karl",
				false,
				readOnlyExpectedExceptions
		));
		// [6]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.MEYER_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(1L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(19L),
				false,
				31,
				0,
				0,
				"13",
				true,
				readOnlyExpectedExceptions
		));
		// [7]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.PFEIFFER_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(2016L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(18L),
				false,
				31,
				0,
				0,
				null,
				true,
				readOnlyExpectedExceptions
		));
		// [8]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(2036L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(17L),
				false,
				31,
				0,
				0,
				"6",
				true,
				readOnlyExpectedExceptions
		));
		// [9]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(101L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(16L),
				false,
				22,
				0,
				0,
				"PFEIFFER",
				false,
				readOnlyExpectedExceptions
		));

		// [10]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(101L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(16L),
				false,
				22,
				0,
				0,
				"PFEIFFER",
				false,
				noAccessExpectedExceptions
		));

		// [11]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(101L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(16L),
				false,
				11,
				0,
				0,
				"PFEIFFER",
				false,
				readOnlyExpectedExceptions
		));

		// [12]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(1511L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(14L),
				false,
				31,
				0,
				0,
				"job",
				true,
				noAccessExpectedExceptions
		));
		// [13]
		parameterBag.add(new BCcSalesAreaTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				BCsFacadeTestUtils.createSalesAreaId(502L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCnSalesAreaType.DEALER,
				BCsFacadeTestUtils.createUserId(12L),
				false,
				31,
				0,
				0,
				"TKING",
				false,
				noAccessExpectedExceptions
		));

		return parameterBag.getData();
	}
}
