package com.bcpraha.prj.psafs.bl.facade.contact;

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
 * Title: {@link BCsContactFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: The contact facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Apr 3, 2015 11:01:38 AM
 */
public class BCsContactFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiContactExpectedExceptions noExpectedExceptions = new BCcContactExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null);
		BCiContactExpectedExceptions accessDeniedExpectedExceptions = new BCcContactExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(2L),
				BCsFacadeTestUtils.createDealerId(1003L),
				null,
				new BCcContactExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null)), new BCcContactPersonTestParameter(null, noExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcContactTestParameter(
				0,
				4,
				null,
				null,
				null,
				noExpectedExceptions), new BCcContactPersonTestParameter(null, noExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(1L),
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				noExpectedExceptions), new BCcContactPersonTestParameter(null, noExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.SUPERVISOR_GERMANY, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(1L),
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				noExpectedExceptions),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null))));

		// KAM

		// [4]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1L),
						null,
						BCsFacadeTestUtils.createCustomerId(1L),
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, accessDeniedExpectedExceptions)));

		// [5]
		parameterBag.add(
				new BCcContactFacadeTestParameter(BCsTestUserHelper.KING_CITROEN, new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1L),
						null,
						BCsFacadeTestUtils.createCustomerId(1L),
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
						new BCcContactPersonTestParameter(null, accessDeniedExpectedExceptions)));

		// BACK OFFICE

		// [6]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1L),
						null,
						BCsFacadeTestUtils.createCustomerId(1L),
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(null))));

		// [7]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1001L),
						BCsFacadeTestUtils.createDealerId(1L),
						null,
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, noExpectedExceptions)));

		// HEAD OF KAM

		// [8]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.MANNS_PEUGEOT, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(2L),
				BCsFacadeTestUtils.createDealerId(1003L),
				null,
				new BCcContactExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(null))));

		// [9]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.MANNS_CITROEN, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(1002L),
				BCsFacadeTestUtils.createDealerId(1L),
				null,
				new BCcContactExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, noExpectedExceptions)));

		// HEAD OF B2B

		// [10]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1L),
						null,
						BCsFacadeTestUtils.createCustomerId(1L),
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(null))));

		// [11]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.RIEBER_CITROEN, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(1002L),
				null,
				BCsFacadeTestUtils.createCustomerId(1001L),
				new BCcContactExpectedExceptions(null, null, null, null, null, AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(null))));

		// B2B

		// [12]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1L),
						null,
						BCsFacadeTestUtils.createCustomerId(1L),
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(null))));

		// [13]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1002L),
						null,
						BCsFacadeTestUtils.createCustomerId(1001L),
						new BCcContactExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(null))));

		// [14]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcContactTestParameter(
						0,
						0,
						BCsFacadeTestUtils.createContactId(1002L),
						null,
						BCsFacadeTestUtils.createCustomerId(1001L),
						new BCcContactExpectedExceptions(AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(AccessDeniedException.class))));

		// [15]
		parameterBag.add(new BCcContactFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcContactTestParameter(
						0,
						1,
						BCsFacadeTestUtils.createContactId(1002L),
						null,
						BCsFacadeTestUtils.createCustomerId(1001L),
						new BCcContactExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(AccessDeniedException.class))));

		// DEALER

		// [16]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.SCHWARZ_PEUGEOT, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(1L),
				null,
				BCsFacadeTestUtils.createCustomerId(1L),
				new BCcContactExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, new BCcExpectedExceptions(AccessDeniedException.class))));

		// [17]
		parameterBag.add(new BCcContactFacadeTestParameter(BCsTestUserHelper.KOPAL_CITROEN, new BCcContactTestParameter(
				0,
				1,
				BCsFacadeTestUtils.createContactId(1002L),
				null,
				null,
				new BCcContactExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class)),
				new BCcContactPersonTestParameter(null, noExpectedExceptions)));

		return parameterBag.getData();
	}
}
