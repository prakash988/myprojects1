package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsCustomerPaymentTermFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Customer payment term facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 12:10
 */
public class BCsCustomerPaymentTermFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcFilterLogicalNode filterCondition = BCsFilterUtils.createAnd();

		parameterBag.add(new BCcCustomerPaymentTermFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCustomerPaymentTermTestParameter(
						BCsFacadeTestUtils.createCustomerPaymentTermId(42L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
						BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(12L),
						filterCondition,
						2,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcCustomerPaymentTermExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class) : new BCcCustomerPaymentTermExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPaymentTermApprovalTestParameter(null, null, null, null, filterCondition, 1,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED
								? new BCcCustomerPaymentTermApprovalExpectedExceptions(null)
								: new BCcCustomerPaymentTermApprovalExpectedExceptions(AccessDeniedException.class))));

		parameterBag.add(new BCcCustomerPaymentTermFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCustomerPaymentTermTestParameter(
						BCsFacadeTestUtils.createCustomerPaymentTermId(41L),
						BCsFacadeTestUtils.createCustomerId(4L),
						BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
						BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(12L),
						filterCondition,
						2,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED ? new BCcCustomerPaymentTermExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null) : new BCcCustomerPaymentTermExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPaymentTermApprovalTestParameter(
						BCsFacadeTestUtils.createCustomerPaymentTermApprovalId(1L),
						null,
						null,
						null,
						BCsFilterUtils.createAnd(List.of(BCsFilterUtils.createCondition(
								"authorization_0",
								BCnComparisonOperator.EQUALS,
								BCnCustomerPaymentTermApprovalAuthorizationState.ACCEPTED), BCsFilterUtils.createCondition(
								"authorization_2",
								BCnComparisonOperator.STARTS_WITH,
								"Marcus")), BCsFilterUtils.createAnd()),
						1,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED
								? new BCcCustomerPaymentTermApprovalExpectedExceptions(null)
								: new BCcCustomerPaymentTermApprovalExpectedExceptions(AccessDeniedException.class))));

		parameterBag.add(new BCcCustomerPaymentTermFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCustomerPaymentTermTestParameter(
						null,
						BCsFacadeTestUtils.createCustomerId(3L),
						BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
						BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(12L),
						filterCondition,
						2,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED
								? new BCcCustomerPaymentTermExpectedExceptions(null)
								: new BCcCustomerPaymentTermExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomerPaymentTermApprovalTestParameter(null, null, null, null, filterCondition, 1,
						BCsCommonConsts.IS_PAYMENT_TERM_ENABLED
								? new BCcCustomerPaymentTermApprovalExpectedExceptions(null)
								: new BCcCustomerPaymentTermApprovalExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}

}
