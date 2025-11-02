package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionErrorCode;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsProtocolSolicitationSubmissionFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol solicitation submission facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 1:45 PM
 */
public class BCsProtocolSolicitationSubmissionFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcProtocolSolicitationSubmissionTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"aa",
				"asa",
				"de",
				BCnPsaBrand.PEUGEOT,
				"abc",
				List.of(
						"2020-M-P00001",
						"2020-M-P00002",
						"2020-M-P00003"),
				Set.of(
						BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
						BCnSolicitationSubmissionErrorCode.DEALER_NOT_FOUND,
						BCnSolicitationSubmissionErrorCode.CAR_MODEL_NOT_SOLD_OR_FROM_ANOTHER_COUNTRY),
				null));
		parameterBag.add(new BCcProtocolSolicitationSubmissionTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"113507",
				"Solicitation_customer_2",
				"de",
				BCnPsaBrand.PEUGEOT,
				"LA",
				List.of("2021-M-DE-P00001"),
				Collections.emptySet(),
				null));
		parameterBag.add(new BCcProtocolSolicitationSubmissionTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"113507",
				"003913",
				"de",
				BCnPsaBrand.PEUGEOT,
				"LA",
				List.of("2021-M-DE-P00001"),
				Collections.emptySet(),
				null));

		return parameterBag.getData();
	}
}
