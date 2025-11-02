package com.bcpraha.prj.psafs.bl.facade.admin.finance.tooltip;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalTooltipFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 09.08.2022 13:21
 */
public class BCsFinancialApprovalTooltipFacadeTestParameterProvider {

	/**
	 * Creates test cases.
	 *
	 * @return test data collection
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcFinancialApprovalTooltipTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalFieldTooltipId(3L),
				BCnFinancialApprovalFieldType.CO2_ICE,
				"New test field tooltip",
				4,
				new BCcFinancialApprovalTooltipExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [1]
		parameterBag.add(new BCcFinancialApprovalTooltipTestParameter(
				BCsTestUserHelper.BECKER_INTERNATIONAL,
				BCsFacadeTestUtils.createFinancialApprovalFieldTooltipId(1L),
				BCnFinancialApprovalFieldType.PAYMENT_TERMS_IN_DAYS,
				"Test field tooltip #1",
				4,
				new BCcFinancialApprovalTooltipExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [2]
		parameterBag.add(new BCcFinancialApprovalTooltipTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				null,
				BCnFinancialApprovalFieldType.CO2_ICE,
				"Test tooltip",
				0,
				new BCcFinancialApprovalTooltipExpectedExceptions(AccessDeniedException.class)
		));

		// [3]
		parameterBag.add(new BCcFinancialApprovalTooltipTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				null,
				BCnFinancialApprovalFieldType.CO2_ICE,
				"Test tooltip",
				0,
				new BCcFinancialApprovalTooltipExpectedExceptions(AccessDeniedException.class)
		));

		// [4]
		parameterBag.add(new BCcFinancialApprovalTooltipTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				null,
				BCnFinancialApprovalFieldType.CO2_ICE,
				"Test tooltip",
				0,
				new BCcFinancialApprovalTooltipExpectedExceptions(AccessDeniedException.class)
		));

		// [5]
		parameterBag.add(new BCcFinancialApprovalTooltipTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				BCsFacadeTestUtils.createFinancialApprovalFieldTooltipId(3L),
				BCnFinancialApprovalFieldType.CO2_ICE,
				"New test field tooltip",
				4,
				new BCcFinancialApprovalTooltipExpectedExceptions(null)
		));

		return parameterBag.getData();
	}
}
