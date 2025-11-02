package com.bcpraha.prj.psafs.bl.facade.dealer;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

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
 * @version $Rev$
 * @date 28. 11. 2013 13:50:28
 */
public final class BCsDealerFacadeTestParametersProvider {

	/**
	 * Constructs {@link BCsDealerFacadeTestParametersProvider}
	 */
	private BCsDealerFacadeTestParametersProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiDealerExpectedExceptions noExpectedExceptions = new BCcDealerExpectedExceptions(null);
		BCiDealerExpectedExceptions noExpectedExceptionsWithoutJobs = new BCcDealerExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class);
		BCiDealerExpectedExceptions accessDeniedExpectedExceptions = new BCcDealerExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), "11", 5, noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10012L),
						BCsFacadeTestUtils.createDealerId(1001L),
						2,
						noExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(1002L),
						"1",
						9,
						noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10041L),
						BCsFacadeTestUtils.createDealerId(1002L),
						1,
						noExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1003L), "137", 1, noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10031L),
						BCsFacadeTestUtils.createDealerId(1003L),
						2,
						noExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(1004L),
						"",
						21,
						noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10041L),
						BCsFacadeTestUtils.createDealerId(1004L),
						1,
						noExpectedExceptions)));

		// [4]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(1L),
						"99",
						2,
						noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(11L),
						BCsFacadeTestUtils.createDealerId(1L),
						3,
						noExpectedExceptions)));

		// [5]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(3L),
						"11",
						5,
						noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(31L),
						BCsFacadeTestUtils.createDealerId(3L),
						2,
						noExpectedExceptions)));

		// [6]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(4L),
						"",
						21,
						noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(41L),
						BCsFacadeTestUtils.createDealerId(4L),
						2,
						noExpectedExceptions)));

		// [7]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"1",
						9,
						noExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(41L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						noExpectedExceptions)));

		// KAM

		// [8]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), "xxx", 0, noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10012L),
						BCsFacadeTestUtils.createDealerId(1001L),
						2,
						noExpectedExceptionsWithoutJobs)));
		// [9]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"xxx",
						0,
						noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(41L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						noExpectedExceptionsWithoutJobs)));

		// BACK OFFICE

		// [10]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), "xxx", 0, noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10012L),
						BCsFacadeTestUtils.createDealerId(1001L),
						2,
						noExpectedExceptionsWithoutJobs)));

		// [11]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.ASSMANN_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1001L),
				"xxx",
				0,
				noExpectedExceptionsWithoutJobs), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(12L),
				BCsFacadeTestUtils.createDealerId(1001L), 2,
				noExpectedExceptionsWithoutJobs)));

		// [12]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"xxx",
						0,
						noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(41L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						noExpectedExceptionsWithoutJobs)));

		// HEAD OF KAM

		// [13]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), "99", 2, noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10012L),
						BCsFacadeTestUtils.createDealerId(1001L),
						2,
						noExpectedExceptionsWithoutJobs)));

		// [14]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"xxx",
						0,
						noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(41L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						noExpectedExceptionsWithoutJobs)));

		// HEAD OF B2B

		// [15]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), "99", 2, noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10012L),
						BCsFacadeTestUtils.createDealerId(1001L),
						2,
						noExpectedExceptionsWithoutJobs)));

		// [16]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"99",
						2,
						noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(12L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						noExpectedExceptionsWithoutJobs)));

		// B2B

		// [17]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcDealerTestParameter(BCsFacadeTestUtils.createDealerId(1001L), "99", 2, noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(10012L),
						BCsFacadeTestUtils.createDealerId(1001L),
						2,
						noExpectedExceptionsWithoutJobs)));

		// [18]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"99",
						2,
						noExpectedExceptionsWithoutJobs),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(12L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						noExpectedExceptionsWithoutJobs)));

		// [19]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"99",
						0,
						new BCcDealerExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(12L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						new BCcDealerExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class))));

		// [20]
		parameterBag.add(new BCcDealerFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcDealerTestParameter(
						BCsFacadeTestUtils.createDealerId(6L),
						"99",
						0,
						new BCcDealerExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(12L),
						BCsFacadeTestUtils.createDealerId(6L),
						0,
						new BCcDealerExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class))));

		// DEALER

		// [21]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.SCHWARZ_PEUGEOT, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1001L),
				"xxx",
				0,
				accessDeniedExpectedExceptions), new BCcDealerPersonTestParameter(
				BCsFacadeTestUtils.createDealerPersonId(10012L),
				BCsFacadeTestUtils.createDealerId(1001L), 2,
				accessDeniedExpectedExceptions)));

		// [22]
		parameterBag.add(new BCcDealerFacadeTestParameter(BCsTestUserHelper.KOPAL_CITROEN, new BCcDealerTestParameter(
				BCsFacadeTestUtils.createDealerId(1L),
				"99",
				1,
				accessDeniedExpectedExceptions),
				new BCcDealerPersonTestParameter(
						BCsFacadeTestUtils.createDealerPersonId(12L),
						BCsFacadeTestUtils.createDealerId(1L), 3,
						accessDeniedExpectedExceptions)));

		return parameterBag.getData();
	}
}
