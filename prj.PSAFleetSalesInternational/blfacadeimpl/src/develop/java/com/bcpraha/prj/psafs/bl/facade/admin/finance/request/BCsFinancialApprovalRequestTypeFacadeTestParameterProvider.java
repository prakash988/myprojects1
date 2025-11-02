package com.bcpraha.prj.psafs.bl.facade.admin.finance.request;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalRequestTypeFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.08.2022 2:03
 */
public class BCsFinancialApprovalRequestTypeFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiFinancialApprovalRequestTypeExpectedExceptions readOnlyExpectedExceptions = new BCcFinancialApprovalRequestTypeExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcFinancialApprovalRequestTypeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalRequestTypeId(3L),
				"New test request type name",
				3,
				new BCcFinancialApprovalRequestTypeExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// [1]
		parameterBag.add(new BCcFinancialApprovalRequestTypeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				BCsFacadeTestUtils.createFinancialApprovalRequestTypeId(1L),
				"Test request type #1",
				3,
				new BCcFinancialApprovalRequestTypeExpectedExceptions(
						null,
						null,
						null,
						BCxValidationException.class,
						null,
						null,
						null)
		));

		// [2]
		parameterBag.add(new BCcFinancialApprovalRequestTypeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalRequestTypeId(2L),
				"Test name",
				3,
				readOnlyExpectedExceptions
		));

		// [3]
		parameterBag.add(new BCcFinancialApprovalRequestTypeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				BCsFacadeTestUtils.createFinancialApprovalRequestTypeId(1L),
				"Test name",
				3,
				new BCcFinancialApprovalRequestTypeExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [4]
		parameterBag.add(new BCcFinancialApprovalRequestTypeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				null,
				"Test name",
				3,
				new BCcFinancialApprovalRequestTypeExpectedExceptions(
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
