package com.bcpraha.prj.psafs.bl.facade.admin.finance.user;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalUserFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval User Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 22:17
 */
public class BCsFinancialApprovalUserFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiExpectedExceptions noExpectedExceptions = new BCcExpectedExceptions(null);
		BCiExpectedExceptions accessDeniedExpectedExceptions = new BCcExpectedExceptions(AccessDeniedException.class);

		// [0]
		parameterBag.add(new BCcFinancialApprovalUserTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				3,
				noExpectedExceptions));

		// [1]
		parameterBag.add(new BCcFinancialApprovalUserTestParameter(
				BCsTestUserHelper.SUPERVISOR_INTERNATIONAL,
				12,
				noExpectedExceptions));

		// [2]
		parameterBag.add(new BCcFinancialApprovalUserTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				3,
				noExpectedExceptions));

		// [3]
		parameterBag.add(new BCcFinancialApprovalUserTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				0,
				accessDeniedExpectedExceptions));

		return parameterBag.getData();
	}
}
