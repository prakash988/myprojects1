package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization.BCcFinancialApprovalTypeAuthorizationExpectedExceptions;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization.BCcFinancialApprovalTypeAuthorizationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationExpectedExceptions;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalTypeFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Type Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 15:01
 */
public class BCsFinancialApprovalTypeFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

//		BCcFilterBinaryCondition<String> financialApprovalTypeCondition = BCsFilterUtils.createCondition(
//				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.field_name,
//				BCnComparisonOperator.CONTAINS,
//				"a");

		/* HPTASK Hynek Noll 23.04.2022 18:52 Fill in IDs, filter condition, exceptions... */

		/* Exceptions */

		BCiFinancialApprovalTypeAuthorizationExpectedExceptions financialApprovalTypeAuthorizationExpectedExceptions =
				new BCcFinancialApprovalTypeAuthorizationExpectedExceptions(null);

		/* Filter conditions */

		BCcFilterBinaryCondition<Integer> rankingFilterCondition = BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.RANKING,
				BCnComparisonOperator.EQUALS,
				60);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcFinancialApprovalTypeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_GERMANY,
				new BCcFinancialApprovalTypeTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalTypeId(1L), /* LPTASK Hynek Noll 20.07.2022 19:21 Fails for 1 -> market 1 (!= germany market -- 2). No other *type seems to exist -> We need some financialApprovalTypeEO for Germany? (ID 1000180 is in develop DB, but throws DataNotFound here?) */
						/* LPTASK Hynek Noll 20.07.2022 20:09 + See the expected exceptions (AccessDenied) for *Authorization C/M/D + viewDetailForNew... Should be null for correct ID? */
						BCsFacadeTestUtils.createFinancialApprovalTypeId(1L),
						null,
						null,
						null,
						1,
						new BCcFinancialApprovalTypeExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null)),
				new BCcFinancialApprovalTypeAuthorizationTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalTypeAuthorizationId(1101L),
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(8L), // unused group
						"Finance Director",
						BCnFinancialApprovalAuthorizationType.OPINION,
						BCnFinancialApprovalAuthorizationLevel.NATIONAL,
						null,
						60, 3,
						5,
						new BCcFinancialApprovalTypeAuthorizationExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null))
		));

		// [1]
		parameterBag.add(new BCcFinancialApprovalTypeFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_FA_INTERNATIONAL,
				new BCcFinancialApprovalTypeTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalTypeId(1L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(2L),
						null,
						1,
						new BCcFinancialApprovalTypeExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null)),
				new BCcFinancialApprovalTypeAuthorizationTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalTypeAuthorizationId(1104L),
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(24L), // unused group
						"Central B2B Sales",
						BCnFinancialApprovalAuthorizationType.VALIDATION,
						BCnFinancialApprovalAuthorizationLevel.INTERNATIONAL,
						null,
						60, 3,
						1,
						financialApprovalTypeAuthorizationExpectedExceptions)
		));

		return parameterBag.getData();
	}
}
