package com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsKamDistrictFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: KAM district facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 23/12/2020 19:41
 */
public final class BCsKamDistrictFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiKamDistrictExpectedExceptions readOnlyExpectedExceptions = new BCcKamDistrictExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createKamDistrictId(410L),
				"120",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(8L),
				11,
				5,
				null,
				new BCcKamDistrictExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class
				)
		));
		// [1]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(401L),
				"116",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(15L),
				11,
				5,
				null,
				readOnlyExpectedExceptions
		));
		// [2]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.BINNER_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(403L),
				"118",
				BCsFacadeTestUtils.createMarketId(4L),
				BCsFacadeTestUtils.createUserId(13L),
				11,
				0,
				null,
				readOnlyExpectedExceptions
		));
		// [3]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(406L),
				"119",
				BCsFacadeTestUtils.createMarketId(5L),
				BCsFacadeTestUtils.createUserId(3L),
				11,
				0,
				null,
				readOnlyExpectedExceptions
		));
		// [4]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(408L),
				"121",
				BCsFacadeTestUtils.createMarketId(3L),
				BCsFacadeTestUtils.createUserId(6L),
				11,
				0,
				null,
				readOnlyExpectedExceptions
		));
		// [5]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.TASSNER_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(415L),
				"122",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(20L),
				11,
				1,
				"King",
				readOnlyExpectedExceptions
		));
		// [6]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.MEYER_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(404L),
				"130",
				BCsFacadeTestUtils.createMarketId(4L),
				BCsFacadeTestUtils.createUserId(19L),
				11,
				0,
				"13",
				readOnlyExpectedExceptions
		));
		// [7]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.PFEIFFER_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(402L),
				"131",
				BCsFacadeTestUtils.createMarketId(1L),
				BCsFacadeTestUtils.createUserId(18L),
				11,
				0,
				null,
				readOnlyExpectedExceptions
		));
		// [8]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(410L),
				"132",
				BCsFacadeTestUtils.createMarketId(1L),
				BCsFacadeTestUtils.createUserId(17L),
				11,
				0,
				"6",
				readOnlyExpectedExceptions
		));
		// [9]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(409L),
				"133",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(16L),
				11,
				1,
				"PFEIFFER",
				readOnlyExpectedExceptions
		));
		// [10]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(409L),
				"133",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(16L),
				11,
				1,
				"PFEIFFER",
				new BCcKamDistrictExpectedExceptions(AccessDeniedException.class)
		));
		// [11]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(409L),
				"133",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(16L),
				11,
				1,
				"PFEIFFER",
				new BCcKamDistrictExpectedExceptions(AccessDeniedException.class)
		));
		// [12]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(4001L),
				"134",
				BCsFacadeTestUtils.createMarketId(4L),
				BCsFacadeTestUtils.createUserId(14L),
				11,
				0,
				"job",
				new BCcKamDistrictExpectedExceptions(AccessDeniedException.class)
		));
		// [13]
		parameterBag.add(new BCcKamDistrictTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				BCsFacadeTestUtils.createKamDistrictId(303L),
				"135",
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(12L),
				11,
				0,
				"TKING",
				new BCcKamDistrictExpectedExceptions(AccessDeniedException.class)
		));

		return parameterBag.getData();
	}
}
