package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customer.psa.ws.BCnPsaBrand;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudyProtocolDataQueryErrorCode;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudySubmissionErrorCode;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsProtocolProfitabilityFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: protocol profitability facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 1:22 PM
 */
public class BCsProtocolProfitabilityFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcProfitabilityStudyFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCnPsaBrand.PEUGEOT,
						"111122",
						"P-PGE-2020-00005",
						"de",
						List.of("2020-I-DE-P00001"),
						Collections.emptySet(),
						null),
				new BCcQueryProfitabilityStudyProtocolDataTestParameter(
						BCnPsaBrand.PEUGEOT,
						"111122",
						"P-PGE-2020-00005",
						Collections.emptySet()),
				new BCcProfitabilityStudyCarModelTestParameter(
						BCnPsaBrand.PEUGEOT,
						"DE",
						Arrays.asList(
								"1PI4SY*LEJB0A0",
								"2PB95BDKE504A040",
								"1PB1B5LRDJK0A050"),
						null)));

		// [1]
		parameterBag.add(new BCcProfitabilityStudyFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCnPsaBrand.PEUGEOT,
						"111111",
						"P-PGE-2020-00003",
						"de",
						List.of("2020-M-P00001", "2020-M-P00002", "2020-M-P00003", "2020-M-P00004"),
						Collections.emptySet(),
						null),
				new BCcQueryProfitabilityStudyProtocolDataTestParameter(
						BCnPsaBrand.CITROEN,
						"FSDE0001001",
						"P-PGE-2020-00004",
						Set.of(BCnProfitabilityStudyProtocolDataQueryErrorCode.UNKNOWN_COUNTRY_CODE)),
				new BCcProfitabilityStudyCarModelTestParameter(
						BCnPsaBrand.PEUGEOT,
						"DE",
						Collections.singletonList("1PI4SY*LEJB0A0"),
						null)));

		// [2]
		parameterBag.add(new BCcProfitabilityStudyFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCnPsaBrand.PEUGEOT,
						"111122",
						"P-PGE-2020-00005",
						"de",
						List.of("2020-I-DE-P00001"),
						Collections.emptySet(),
						null),
				new BCcQueryProfitabilityStudyProtocolDataTestParameter(
						BCnPsaBrand.DSA,
						"111122",
						"P-PGE-2020-00003",
						Set.of(BCnProfitabilityStudyProtocolDataQueryErrorCode.CUSTOMER_CODE_INCONSISTENT_WITH_PROTOCOL_CODE)),
				new BCcProfitabilityStudyCarModelTestParameter(
						BCnPsaBrand.PEUGEOT,
						"DE",
						Collections.singletonList("1PI4SY*LEJB0A0"),
						null)));

		// [3]
		parameterBag.add(new BCcProfitabilityStudyFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCnPsaBrand.PEUGEOT,
						"111122",
						"P-PGE-2020-00005",
						"de",
						List.of("2020-I-DE-P00001,2020-I-DE-P00002"),
						Set.of(BCnProfitabilityStudySubmissionErrorCode.INVALID_QUERY_DATA),
						null),
				new BCcQueryProfitabilityStudyProtocolDataTestParameter(
						BCnPsaBrand.DSA,
						"111122",
						"P-PGE-2020-00003",
						Set.of(BCnProfitabilityStudyProtocolDataQueryErrorCode.CUSTOMER_CODE_INCONSISTENT_WITH_PROTOCOL_CODE)),
				new BCcProfitabilityStudyCarModelTestParameter(
						BCnPsaBrand.PEUGEOT,
						"DE",
						Collections.singletonList("1PI4SY*LEJB0A0"),
						null)));

		return parameterBag.getData();
	}
}
