package com.bcpraha.prj.psafs.bl.facade.admin.email;

import java.util.Iterator;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsEmailTemplateConfigurationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Email Template Configuration Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 10:24
 */
public class BCsEmailTemplateConfigurationFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcEmailTemplateTemplateConfigurationTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createEmailTemplateConfigurationId(1L),
				BCnEmailTemplateType.FINANCIAL_APPROVAL_REQUEST_CREATION,
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createLanguageId(22L),
				"{CUSTOMER_NAME} - {MARKET_NAME} - {MANDANT_NAME}",
				"BODY {CUSTOMER_NAME} - {MARKET_NAME}",
				13,
				new BCcEmailTemplateTemplateConfigurationExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null)
		));

		return parameterBag.getData();
	}
}
