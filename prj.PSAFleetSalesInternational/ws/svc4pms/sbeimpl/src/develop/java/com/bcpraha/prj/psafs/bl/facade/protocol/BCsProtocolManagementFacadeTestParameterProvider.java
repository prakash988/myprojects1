package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsProtocolManagementFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol Management Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 21.02.2022 18:39
 */
public class BCsProtocolManagementFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		/* HPTASK Hynek Noll 23.02.2022 16:12 More appropriate/additional parameter values */

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcProtocolManagementFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcQueryProtocolChangesOfCustomerForDealerTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY.getUsername(),
						"137703",
						"111122",
						"111122",
						"de",
						BCnStellantisBrand.PEUGEOT,
						0,
						null)));

		// [1]
		parameterBag.add(new BCcProtocolManagementFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcQueryProtocolChangesOfCustomerForDealerTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY.getUsername(),
						"111510",
						"111122",
						"111122",
						"de",
						BCnStellantisBrand.PEUGEOT,
						0,
						null)));

		// [2]
		parameterBag.add(new BCcProtocolManagementFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcQueryProtocolChangesOfCustomerForDealerTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY.getUsername(),
						"113507",
						"111111",
						"111111",
						"de",
						BCnStellantisBrand.PEUGEOT,
						0,
						null)));

		return parameterBag.getData();
	}
}
