package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsDealerFacadeTestParametersProvider}
 * </p>
 * <p>
 * Description: A factory to provide data for dealer facade testing
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 13:50:28
 * @version $Rev$
 */
public final class BCsDealerFacadeTestParametersProvider {

	/**
	 * Constructs {@link BCsDealerFacadeTestParametersProvider}
	 */
	private BCsDealerFacadeTestParametersProvider() {}

	/**
	 * Gets test data provider
	 * 
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiDealerExpectedExceptions noExpectedExceptions = new BCcDealerExpectedExceptions(null);
		BCiDealerExpectedExceptions accessDeniedExpectedExceptions = new BCcDealerExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "11", 3, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1002L),
				null,
				"1",
				5,
				1,
				noExpectedExceptions), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(10041L),
				false,
				noExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1003L), null, "137", 1, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10031L), true, noExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1004L),
				null,
				"",
				7,
				1,
				noExpectedExceptions), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(10041L),
				false,
				noExpectedExceptions)));

		// [4]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1L),
				null,
				"99",
				2,
				3,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(11L), false, noExpectedExceptions)));

		// [5]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(3L),
				null,
				"11",
				2,
				2,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(31L), false, noExpectedExceptions)));

		// [6]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(4L),
				null,
				"",
				7,
				2,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(41L), false, noExpectedExceptions)));

		// [7]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"1",
				4,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(41L), false, noExpectedExceptions)));

		// KAM

		// [8]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "xxx", 0, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));
		// [9]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.KING_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"xxx",
				0,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(41L), false, noExpectedExceptions)));

		// MANAGEMENT

		// [10]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "", 7, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));

		// [11]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.TEKEDERELI_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"1",
				4,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(41L), false, noExpectedExceptions)));

		// BACK OFFICE

		// [12]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "xxx", 0, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));

		// [13]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1001L),
				null,
				"xxx",
				0,
				2,
				noExpectedExceptions), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(12L),
				true,
				new BCcExpectedExceptions(null, null, AccessDeniedException.class, null, AccessDeniedException.class, AccessDeniedException.class))));

		// [14]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.ASSMANN_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"xxx",
				0,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(41L), false, noExpectedExceptions)));

		// HEAD OF KAM

		// [15]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "99", 0, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));

		// [16]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.MANNS_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"xxx",
				0,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(41L), false, noExpectedExceptions)));

		// HEAD OF B2B

		// [17]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "99", 0, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));

		// [18]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.RIEBER_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"99",
				2,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(12L), false, noExpectedExceptions)));


		// B2B

		// [19]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), null, "99", 0, 2, noExpectedExceptions),
				new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(10012L), true, noExpectedExceptions)));

		// [20]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.ZIMMER_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(6L),
				null,
				"99",
				2,
				0,
				noExpectedExceptions), new BCcDealerPersonTestParameter(BCsFacadeTestUtils.createDealerPersonId(12L), false, noExpectedExceptions)));

		// DEALER

		// [21]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SCHWARZ_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1001L),
				null,
				"xxx",
				0,
				2,
				accessDeniedExpectedExceptions), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(10012L),
				true,
				accessDeniedExpectedExceptions)));

		// [22]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.KOPAL_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1L),
				null,
				"99",
				2,
				3,
				accessDeniedExpectedExceptions), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(12L),
				false,
				accessDeniedExpectedExceptions)));

		// CUSTOMER

		// [23]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.BERGMANN_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1001L),
				null,
				"xxx",
				0,
				2,
				new BCcDealerExpectedExceptions(AccessDeniedException.class)), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(10012L),
				true,
				accessDeniedExpectedExceptions)));

		// [24]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.WERNER_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1L),
				null,
				"99",
				0,
				3,
				new BCcDealerExpectedExceptions(AccessDeniedException.class)), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(12L),
				false,
				accessDeniedExpectedExceptions)));

		return parameterBag.getData();
	}
}
