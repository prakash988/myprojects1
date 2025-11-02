package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsProtocolSolicitationQueryFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol solicitation query facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 1:43 PM
 */
public class BCsProtocolSolicitationQueryFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcProtocolSolicitationQueryTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"IT00110",
				"Solicitation_customer_1",
				"it",
				BCnPsaBrand.OPEL_VAUXHALL,
				BCnSolicitationState.IN_PROGRESS,
				false,
				0,
				null));

//		parameterBag.add(new BCcProtocolSolicitationQueryTestParameter(
//				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
//				"IT00110",
//				null,
//				"it",
//				BCnPsaBrand.OPEL_VAUXHALL,
//				BCnSolicitationState.PENDING,
//				true,
//				2,
//				null));

		return parameterBag.getData();
	}
}
