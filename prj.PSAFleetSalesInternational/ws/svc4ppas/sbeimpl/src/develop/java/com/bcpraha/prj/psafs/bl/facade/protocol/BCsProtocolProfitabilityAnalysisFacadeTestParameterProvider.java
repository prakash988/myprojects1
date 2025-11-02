package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsProtocolProfitabilityAnalysisFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol Profitability Analysis Facade Test Parameter Provider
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
public class BCsProtocolProfitabilityAnalysisFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcProtocolProfitabilityAnalysisFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY.getUsername(),
						"DE",
						BCnStellantisBrand.PEUGEOT,
						"111122",
						"P-PGE-2020-00005",
						List.of(
								new BCcProfitabilityStudyCarModelTestParameter(
										"2020-I-DE-P00001",
										List.of("ZH4F", "VB04", "WAAA"),
										List.of(new BCcProfitabilityStudyCarModelVersionTestParameter(
												"1PB1B5LRDJK0A050",
												List.of("ZH4F", "WAAA"))))),
						Collections.emptySet(),
						List.of("1PB1B5LRDJK0A050"),
						List.of(),
						null)));

		// [1]
		parameterBag.add(new BCcProtocolProfitabilityAnalysisFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY.getUsername(),
						"DE",
						BCnStellantisBrand.PEUGEOT,
						"111122",
						"P-PGE-2020-00005",
						List.of(
								new BCcProfitabilityStudyCarModelTestParameter(
										"2020-I-DE-P00001",
										List.of("ZH4F", "VB04", "WAAA"),
										List.of(
												new BCcProfitabilityStudyCarModelVersionTestParameter(
														"1PB1B5LRDJK0A050",
														List.of("ZH4F", "WAAA")),
												new BCcProfitabilityStudyCarModelVersionTestParameter(
														"1PI4SYHMDKB0A0G1",
														List.of("ZH4F"))))),
						Set.of(BCnPpasStudySubmissionErrorType.ADDITIONAL_LCDV_VERSIONS),
						List.of("1PB1B5LRDJK0A050", "1PB1B5LRDJK0A051"),
						List.of("1PB1B5LRDJK0A051"),
						null)));

		// [2]
		parameterBag.add(new BCcProtocolProfitabilityAnalysisFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProfitabilityStudySubmissionTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY.getUsername(),
						"DE",
						BCnStellantisBrand.PEUGEOT,
						"111125",
						"P-PGE-2020-00003",
						List.of(
								new BCcProfitabilityStudyCarModelTestParameter(
										"2020-M-P00001",
										List.of("ZH4F", "VB04", "WAAA"),
										List.of(
												new BCcProfitabilityStudyCarModelVersionTestParameter(
														"1PI4SYLMDKB02PG1",
														List.of("ZH4F")),
												new BCcProfitabilityStudyCarModelVersionTestParameter(
														"1PI4SYLLGQB0A0H0",
														List.of("VB04")))),
								new BCcProfitabilityStudyCarModelTestParameter(
										"2020-M-P00002",
										Collections.emptyList(),
										Collections.emptyList()),
								new BCcProfitabilityStudyCarModelTestParameter(
										"2020-M-P00003",
										Collections.emptyList(),
										Collections.emptyList()),
								new BCcProfitabilityStudyCarModelTestParameter(
										"2020-M-P00004",
										List.of("ZH4F"),
										Collections.emptyList())),
						Collections.emptySet(),
						List.of("1SI4SYLMDKF32PC9"),
						List.of("1SI4SYLMDKF32PC9"),
						null)));

		return parameterBag.getData();
	}
}
