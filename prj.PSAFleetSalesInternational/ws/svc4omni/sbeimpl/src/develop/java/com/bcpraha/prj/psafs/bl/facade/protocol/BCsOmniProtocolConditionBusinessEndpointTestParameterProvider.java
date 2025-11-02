package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Iterator;
import java.util.Set;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.ws.svc4omni.BCnOmniErrorType;

/**
 * <p>
 * Title: {@link BCsOmniProtocolConditionBusinessEndpointTestParameterProvider}
 * </p>
 * <p>
 * Description: Omni Protocol Condition Business Endpoint Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.02.2022 17:55
 */
public class BCsOmniProtocolConditionBusinessEndpointTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.CITROEN,
				"abc",
				null,
				null,
				false,
				Set.of(BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE.value()),
				null));

		// [1]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.CITROEN,
				"abc",
				null,
				"abc",
				false,
				Set.of(BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE.value(), BCnOmniErrorType.UNKNOWN_DEALER_CODE.value()),
				null));

		// [2]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.CITROEN,
				null,
				"abc",
				null,
				false,
				Set.of(BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE.value()),
				null));

		// [3]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.CITROEN,
				null,
				"111111",
				"abc",
				false,
				Set.of(BCnOmniErrorType.UNKNOWN_DEALER_CODE.value()),
				null));

		// [4]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.CITROEN,
				null,
				"111111",
				null,
				true,
				Set.of(),
				null));

		// [5]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.CITROEN,
				null,
				"111111",
				null,
				false,
				Set.of(),
				null));

		// [6]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.PEUGEOT,
				"abc",
				null,
				"000500X",
				false,
				Set.of(BCnOmniErrorType.UNKNOWN_CUSTOMER_CODE.value()),
				null));

		// [7]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.PEUGEOT,
				null,
				"111111",
				"000500X",
				false,
				Set.of(),
				null));

		// [8]
		parameterBag.add(new BCcOmniProtocolConditionBusinessEndpointTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"DE",
				BCnStellantisBrand.PEUGEOT,
				null,
				"111111",
				"000600X",
				false,
				Set.of(BCnOmniErrorType.UNKNOWN_DEALER_CODE.value()),
				null));

		return parameterBag.getData();
	}
}
