package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsProfitabilityStudyFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: profitability study facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:36 AM
 */
public class BCsProfitabilityStudyFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProfitabilityStudyFacadeTestParameterProvider}}
	 */
	public BCsProfitabilityStudyFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(
				new BCcProfitabilityStudyFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcProfitabilityStudyTestParameter(
								BCsFacadeTestUtils.createProtocolId(401L),
								BCsFacadeTestUtils.createProtocolRequestId(4011L),
								null,
								new BCcProfitabilityStudyExpectedExceptions(
										null,
										null,
										null,
										null,
										null,
										null,
										BCxLocalizableException.class,
										AccessDeniedException.class,
										null,
										AccessDeniedException.class))));

		// [1]
		parameterBag.add(
				new BCcProfitabilityStudyFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcProfitabilityStudyTestParameter(
								BCsFacadeTestUtils.createProtocolId(101L),
								null,
								null,
								new BCcProfitabilityStudyExpectedExceptions(
										null,
										null,
										null,
										null,
										null,
										null,
										BCxLocalizableException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null))));

		// [2]
		parameterBag.add(
				new BCcProfitabilityStudyFacadeTestParameter(
						BCsTestUserHelper.TAUBE_PEUGEOT,
						new BCcProfitabilityStudyTestParameter(
								BCsFacadeTestUtils.createProtocolId(101L),
								null,
								null,
								new BCcProfitabilityStudyExpectedExceptions(
										null,
										null,
										null,
										AccessDeniedException.class,
										null,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										null))));

		// [3]
		parameterBag.add(
				new BCcProfitabilityStudyFacadeTestParameter(
						BCsTestUserHelper.CARL_PEUGEOT,
						new BCcProfitabilityStudyTestParameter(
								BCsFacadeTestUtils.createProtocolId(101L),
								null,
								null,
								new BCcProfitabilityStudyExpectedExceptions(
										null,
										null,
										null,
										AccessDeniedException.class,
										null,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										null))));

		return parameterBag.getData();
	}
}
