package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalAuthorizationRuleFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 30.06.2022 7:07
 */
public class BCsFinancialApprovalAuthorizationRuleFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcFinancialApprovalAuthorizationRuleFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				new BCcFinancialApprovalAuthorizationRuleTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationRuleId(1L),
						BCnFinancialApprovalAuthorizationRuleType.VOLUME,
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						List.of(BCsFacadeTestUtils.createMarketId(2L), BCsFacadeTestUtils.createMarketId(10L)),
						List.of(BCsFacadeTestUtils.createMandantId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(1L), BCsFacadeTestUtils.createMandantId(2L), BCsFacadeTestUtils.createMandantId(4L)),
						true,
						null,
						4,
						new BCcFinancialApprovalAuthorizationRuleExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));
		parameterBag.add(new BCcFinancialApprovalAuthorizationRuleFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				new BCcFinancialApprovalAuthorizationRuleTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationRuleId(2L),
						BCnFinancialApprovalAuthorizationRuleType.GCRV,
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						List.of(BCsFacadeTestUtils.createMarketId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(1L), BCsFacadeTestUtils.createMandantId(2L)),
						true,
						null,
						4,
						new BCcFinancialApprovalAuthorizationRuleExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));
		parameterBag.add(new BCcFinancialApprovalAuthorizationRuleFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				new BCcFinancialApprovalAuthorizationRuleTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationRuleId(3L),
						BCnFinancialApprovalAuthorizationRuleType.BUYBACK,
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						List.of(BCsFacadeTestUtils.createMarketId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(1L), BCsFacadeTestUtils.createMandantId(2L)),
						true,
						null,
						4,
						new BCcFinancialApprovalAuthorizationRuleExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));
		parameterBag.add(new BCcFinancialApprovalAuthorizationRuleFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				new BCcFinancialApprovalAuthorizationRuleTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationRuleId(4L),
						BCnFinancialApprovalAuthorizationRuleType.VOLUME,
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						List.of(BCsFacadeTestUtils.createMarketId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(2L)),
						List.of(BCsFacadeTestUtils.createMandantId(1L), BCsFacadeTestUtils.createMandantId(2L)),
						true,
						null,
						4,
						new BCcFinancialApprovalAuthorizationRuleExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null))));

		return parameterBag.getData();
	}
}
