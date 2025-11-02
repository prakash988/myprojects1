package com.bcpraha.prj.psafs.bl.facade.admin.finance.notification;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationBuybackType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationConfidentialType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalEmailNotificationF2mType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalEmailNotificationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 10.08.2022 12:46
 */
public class BCsFinancialApprovalEmailNotificationFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiFinancialApprovalEmailNotificationExpectedExceptions readOnlyExpectedExceptions = new BCcFinancialApprovalEmailNotificationExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		/* HPTASK Hynek Noll 13.08.2022 14:52 Update test data according to the security changes? */

		// [0]
		parameterBag.add(new BCcFinancialApprovalEmailNotificationTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalEmailNotificationId(1L),
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
				null,
				BCsFacadeTestUtils.createMandantId(1L),
				BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
				BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(10L),
				BCnFinancialApprovalEmailNotificationBuybackType.YES,
				BCnFinancialApprovalEmailNotificationF2mType.NO,
				BCnFinancialApprovalEmailNotificationConfidentialType.NO,
				"Test FA Email Notification email",
				null,
				4,
				new BCcFinancialApprovalEmailNotificationExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// [1]
		parameterBag.add(new BCcFinancialApprovalEmailNotificationTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalEmailNotificationId(2L),
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(7L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(4L),
				BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
				BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(15L),
				BCnFinancialApprovalEmailNotificationBuybackType.YES,
				BCnFinancialApprovalEmailNotificationF2mType.YES,
				BCnFinancialApprovalEmailNotificationConfidentialType.YES,
				"tester2@aol.com",
				"test",
				4,
				new BCcFinancialApprovalEmailNotificationExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// [2]
		parameterBag.add(new BCcFinancialApprovalEmailNotificationTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				BCsFacadeTestUtils.createFinancialApprovalEmailNotificationId(3L),
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(24L),
				BCsFacadeTestUtils.createMarketId(10L),
				BCsFacadeTestUtils.createMandantId(3L),
				BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(3L),
				BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(22L),
				BCnFinancialApprovalEmailNotificationBuybackType.ALL,
				BCnFinancialApprovalEmailNotificationF2mType.ALL,
				BCnFinancialApprovalEmailNotificationConfidentialType.ALL,
				"random.test.mail@mail.mail",
				null,
				5,
				new BCcFinancialApprovalEmailNotificationExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// [3]
		parameterBag.add(new BCcFinancialApprovalEmailNotificationTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalEmailNotificationId(4L),
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(2L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(2L),
				BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(2L),
				BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(11L),
				BCnFinancialApprovalEmailNotificationBuybackType.NO,
				BCnFinancialApprovalEmailNotificationF2mType.NO,
				BCnFinancialApprovalEmailNotificationConfidentialType.ALL,
				"Test FA Email Notification email",
				null,
				4,
				readOnlyExpectedExceptions
		));

		// [4]
		parameterBag.add(new BCcFinancialApprovalEmailNotificationTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalEmailNotificationId(5L),
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(2L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(2L),
				BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(2L),
				BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(11L),
				BCnFinancialApprovalEmailNotificationBuybackType.NO,
				BCnFinancialApprovalEmailNotificationF2mType.NO,
				BCnFinancialApprovalEmailNotificationConfidentialType.ALL,
				"Test FA Email Notification email",
				null,
				4,
				readOnlyExpectedExceptions
		));

		// [5]
		parameterBag.add(new BCcFinancialApprovalEmailNotificationTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createFinancialApprovalEmailNotificationId(3L),
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
				BCsFacadeTestUtils.createMarketId(2L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
				BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(12L),
				BCnFinancialApprovalEmailNotificationBuybackType.YES,
				BCnFinancialApprovalEmailNotificationF2mType.YES,
				BCnFinancialApprovalEmailNotificationConfidentialType.ALL,
				"test@myspace.org",
				null,
				5,
				new BCcFinancialApprovalEmailNotificationExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		return parameterBag.getData();
	}
}
