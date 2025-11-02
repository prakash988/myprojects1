package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;

/**
 * <p>
 * Title: {@link BCsSessionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: session facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 1:57 PM
 */
public class BCsSessionFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnPortletType> managementPortletTypes = List.of(
				// BCnPortletType.NEWS,
				BCnPortletType.CUSTOMERS,
				BCnPortletType.PROTOCOL_REQUESTS,
				BCnPortletType.FINANCIAL_APPROVALS,
				BCnPortletType.PROTOCOLS,
				BCnPortletType.PROTOCOL_REQUEST_RESPONSIBILITY
		);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"Marcus Brown (SUPERVISOR)",
				managementPortletTypes,
				false));

		// [1]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"Marcus Brown (SUPERVISOR)",
				managementPortletTypes,
				false));

		// KAM

		// [2]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.KING_PEUGEOT, "Ted King (TKING)", managementPortletTypes, false));

		// [3]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.KING_CITROEN, "Ted King (TKING)", managementPortletTypes, false));

		// BACK OFFICE

		// [4]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				"Daniela Assmann (ASSMANN)",
				managementPortletTypes,
				false));

		// [5]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				"Daniela Assmann (ASSMANN)",
				managementPortletTypes,
				false));

		// HEAD OF KAM

		// [6]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.MANNS_PEUGEOT, "Mario Manns (MANNS)", managementPortletTypes, false));

		// [7]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.MANNS_CITROEN, "Mario Manns (MANNS)", managementPortletTypes, false));

		//HEAD of B2B

		// [8]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				"Joachim Rieber (JRIEBER)",
				managementPortletTypes,
				false));

		// [9]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				"Joachim Rieber (JRIEBER)",
				managementPortletTypes,
				false));

		// B2B

		// [10]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				"Karl Zimmer (ZIMMER)",
				managementPortletTypes,
				false));

		// [11]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				"Karl Zimmer (ZIMMER)",
				managementPortletTypes,
				false));

		// [12]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				"Magdalene Taube (taube)",
				List.of(BCnPortletType.CUSTOMERS, BCnPortletType.PROTOCOLS),
				false));

		// [13]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				"Karoline Carl (carl)",
				managementPortletTypes,
				false));

		// DEALER

		// [14]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				"Gerd Wolf (17)",
				Collections.singletonList(BCnPortletType.CUSTOMERS),
				false));

		// [15]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				"Ute Kopal (12)",
				Collections.singletonList(BCnPortletType.CUSTOMERS),
				false));
		return parameterBag.getData();
	}
}
