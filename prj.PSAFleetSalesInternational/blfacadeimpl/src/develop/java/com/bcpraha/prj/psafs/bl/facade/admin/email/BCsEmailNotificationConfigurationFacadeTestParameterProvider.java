package com.bcpraha.prj.psafs.bl.facade.admin.email;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailNotificationEventType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsEmailNotificationConfigurationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Email notification configuration test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/12/2023 12:46 PM
 */
public class BCsEmailNotificationConfigurationFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		//TODO - expected result count = 0, because there are no data in the database for this view
		//[0]
		parameterBag.add(new BCcEmailNotificationConfigurationTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				null,
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createUserId(8L),
				null,
				Arrays.asList(
						BCnEmailNotificationEventType.CUSTOMER_PAYMENT_TERM_APPROVAL_CANCELLATION,
						BCnEmailNotificationEventType.CUSTOMER_PAYMENT_TERM_APPROVAL_CREATION),
				0,
				BCsCommonConsts.IS_EMAIL_NOTIFICATION_CONFIGURATION_ENABLED ? new BCcEmailNotificationConfigurationExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null)
						: new BCcEmailNotificationConfigurationExpectedExceptions(AccessDeniedException.class)
		));

		//[1]
		parameterBag.add(
				new BCcEmailNotificationConfigurationTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						null,
						BCsFacadeTestUtils.createMarketId(2L),
						null,
						"email@email.com",
						Collections.emptyList(),
						0,
						BCsCommonConsts.IS_EMAIL_NOTIFICATION_CONFIGURATION_ENABLED ? new BCcEmailNotificationConfigurationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null)
								: new BCcEmailNotificationConfigurationExpectedExceptions(AccessDeniedException.class)
				));

		return parameterBag.getData();
	}

}
