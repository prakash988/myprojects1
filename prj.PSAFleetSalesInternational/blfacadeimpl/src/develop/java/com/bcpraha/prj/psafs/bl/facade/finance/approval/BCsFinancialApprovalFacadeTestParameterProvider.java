package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.BCcFinancialApprovalAuthorizationExpectedExceptions;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.BCcFinancialApprovalAuthorizationTestParameter;

/**
 * <p>
 * Title: {@link BCsFinancialApprovalFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Financial Approval Facade Test Parameter Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:02
 */
public class BCsFinancialApprovalFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

//		BCcFilterBinaryCondition<String> financialApprovalCondition = BCsFilterUtils.createCondition(
//				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.field_name,
//				BCnComparisonOperator.CONTAINS,
//				"a");

		BCcFilterLogicalNode pendingFinancialApprovalAuthorizationGroupNameFilterCondition = BCsFilterUtils.createAnd();
		pendingFinancialApprovalAuthorizationGroupNameFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.PENDING_FINANCIAL_APPROVAL_AUTHORIZATION_GROUP_NAMES,
				BCnComparisonOperator.EQUALS,
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L)));

		/* HPTASK Hynek Noll 23.04.2022 18:52 Fill in IDs, filter condition, exceptions... */

		// SUPERVISOR
		// [0]
		parameterBag.add(new BCcFinancialApprovalFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcFinancialApprovalTestParameter(
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						null, null,
						BCsFacadeTestUtils.createUserId(1L),
						BCsFacadeTestUtils.createProfitabilityStudyId(3L),
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(10L),
						null,
						true,
						true,
						2,
						2,
						new BCcFinancialApprovalExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)),
				new BCcFinancialApprovalAuthorizationTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						0,
						new BCcFinancialApprovalAuthorizationExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null)),
				new BCcFinancialApprovalRequestTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						null,
						0,
						new BCcFinancialApprovalRequestExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null))));

		// [1]
		parameterBag.add(new BCcFinancialApprovalFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcFinancialApprovalTestParameter(
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
						null,
						null,
						null,
						BCsFacadeTestUtils.createUserId(1L),
						BCsFacadeTestUtils.createProfitabilityStudyId(3L),
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(10L),
						pendingFinancialApprovalAuthorizationGroupNameFilterCondition,
						false,
						true,
						0,
						0,
						new BCcFinancialApprovalExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)),
				new BCcFinancialApprovalAuthorizationTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						0,
						new BCcFinancialApprovalAuthorizationExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null)),
				new BCcFinancialApprovalRequestTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						null,
						0,
						new BCcFinancialApprovalRequestExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null))));
		// [2]
		parameterBag.add(new BCcFinancialApprovalFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcFinancialApprovalTestParameter(
						BCsFacadeTestUtils.createMandantId(6L),
						BCsFacadeTestUtils.createFinancialApprovalId(2L),
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
						BCsFacadeTestUtils.createCustomerId(1L),
						null,
						null,
						BCsFacadeTestUtils.createUserId(1L),
						null,
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(10L),
						pendingFinancialApprovalAuthorizationGroupNameFilterCondition,
						false,
						true,
						0,
						1,
						new BCcFinancialApprovalExpectedExceptions(
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)),
				new BCcFinancialApprovalAuthorizationTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						0,
						new BCcFinancialApprovalAuthorizationExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null)),
				new BCcFinancialApprovalRequestTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						null,
						0,
						new BCcFinancialApprovalRequestExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null))));
		// [3]
		parameterBag.add(new BCcFinancialApprovalFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcFinancialApprovalTestParameter(
						BCsFacadeTestUtils.createMandantId(6L),
						null,
						BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
						BCsFacadeTestUtils.createCustomerId(1L),
						null,
						null,
						BCsFacadeTestUtils.createUserId(1L),
						null,
						BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L),
						BCsFacadeTestUtils.createFinancialApprovalCarSegmentId(10L),
						pendingFinancialApprovalAuthorizationGroupNameFilterCondition,
						false,
						null,
						0,
						1,
						new BCcFinancialApprovalExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null)),
				new BCcFinancialApprovalAuthorizationTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						0,
						new BCcFinancialApprovalAuthorizationExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null)),
				new BCcFinancialApprovalRequestTestParameter(
						BCsFacadeTestUtils.createFinancialApprovalId(1L),
						null,
						null,
						null,
						0,
						new BCcFinancialApprovalRequestExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null))));
		return parameterBag.getData();
	}
}
