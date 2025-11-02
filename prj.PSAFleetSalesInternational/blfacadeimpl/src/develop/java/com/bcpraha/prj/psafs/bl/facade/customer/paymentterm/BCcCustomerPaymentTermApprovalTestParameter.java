package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalTestParameter}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.04.2023 16:51
 */
public class BCcCustomerPaymentTermApprovalTestParameter implements BCiCustomerPaymentTermApprovalTestParameter {

	private final BCcDataId customerPaymentTermApprovalId;
	private final BCcDataId customerPaymentTermApprovalItemId;
	private final BCcDataId customerPaymentTermApprovalAuthorizationId;
	private final BCnCustomerPaymentTermApprovalAuthorizationState authorizationState;
	private final BCiAbstractFilterNode customerPaymentTermApprovalFilterCondition;
	private final Integer expectedCustomerPaymentTermApprovalCount;
	private final BCiCustomerPaymentTermApprovalExpectedExceptions expectedExceptions;

	/**
	 * @param aCustomerPaymentTermApprovalId ...
	 * @param aCustomerPaymentTermApprovalItemId ...
	 * @param aCustomerPaymentTermApprovalAuthorizationId ...
	 * @param aAuthorizationState ...
	 * @param aCustomerPaymentTermApprovalFilterCondition ...
	 * @param aExpectedCustomerPaymentTermApprovalCount ...
	 * @param aExpectedExceptions ...
	 */
	public BCcCustomerPaymentTermApprovalTestParameter(
			BCcDataId aCustomerPaymentTermApprovalId,
			BCcDataId aCustomerPaymentTermApprovalItemId,
			BCcDataId aCustomerPaymentTermApprovalAuthorizationId,
			BCnCustomerPaymentTermApprovalAuthorizationState aAuthorizationState,
			BCiAbstractFilterNode aCustomerPaymentTermApprovalFilterCondition,
			Integer aExpectedCustomerPaymentTermApprovalCount,
			BCiCustomerPaymentTermApprovalExpectedExceptions aExpectedExceptions) {
		customerPaymentTermApprovalId = aCustomerPaymentTermApprovalId;
		customerPaymentTermApprovalItemId = aCustomerPaymentTermApprovalItemId;
		customerPaymentTermApprovalAuthorizationId = aCustomerPaymentTermApprovalAuthorizationId;
		authorizationState = aAuthorizationState;
		customerPaymentTermApprovalFilterCondition = aCustomerPaymentTermApprovalFilterCondition;
		expectedCustomerPaymentTermApprovalCount = aExpectedCustomerPaymentTermApprovalCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerPaymentTermApprovalId() {
		return customerPaymentTermApprovalId;
	}

	@Override
	public BCcDataId getCustomerPaymentTermApprovalItemId() {
		return customerPaymentTermApprovalItemId;
	}

	@Override
	public BCcDataId getCustomerPaymentTermApprovalAuthorizationId() {
		return customerPaymentTermApprovalAuthorizationId;
	}

	@Override
	public BCnCustomerPaymentTermApprovalAuthorizationState getAuthorizationState() {
		return authorizationState;
	}

	@Override
	public BCiAbstractFilterNode getCustomerPaymentTermApprovalFilterCondition() {
		return customerPaymentTermApprovalFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerPaymentTermApprovalCount() {
		return expectedCustomerPaymentTermApprovalCount;
	}

	@Override
	public BCiCustomerPaymentTermApprovalExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
