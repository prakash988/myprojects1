package com.bcpraha.prj.psafs.bl.facade.admin.system;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsSystemConfigurationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: system configuration facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:34
 */
public class BCsSystemConfigurationFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcSystemConfigurationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcMarketSystemConfigurationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						1,
						new BCcMarketSystemConfigurationExpectedExceptions(null)),
				new BCcMarketMandantSystemConfigurationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createSystemConfigurationId(201L),
						10,
						new BCcMarketMandantSystemConfigurationExpectedExceptions(null)),
				new BCcExternalSystemConfigurationTestParameter(
						BCsFacadeTestUtils.createMarketId(2L),
						BCsFacadeTestUtils.createExternalSystemConfigurationId(30201L),
						148,
						new BCcExpectedExceptions(null))));

		return parameterBag.getData();
	}
}
