package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermWorkflowContext}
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
 * @date 09.06.2023 11:34
 */
public class BCcCustomerPaymentTermWorkflowContext {

	private final BCcDataId customerPaymentTermId;
	private final BCcDataId customerId;
	private final BCcDataId customerPaymentTermApprovalId;

	/**
	 * @param aCustomerId customer id
	 * @param aCustomerPaymentTermId customer payment term id
	 * @param aCustomerPaymentTermApprovalId customer payment approval id
	 */
	public BCcCustomerPaymentTermWorkflowContext(
			BCcDataId aCustomerId, BCcDataId aCustomerPaymentTermId,
			BCcDataId aCustomerPaymentTermApprovalId) {
		customerPaymentTermId = aCustomerPaymentTermId;
		customerId = aCustomerId;
		customerPaymentTermApprovalId = aCustomerPaymentTermApprovalId;
	}

	/**
	 * @return customer id
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return customer payment term id
	 */
	public BCcDataId getCustomerPaymentTermId() {
		return customerPaymentTermId;
	}

	/**
	 * @return customer payment term approval id
	 */
	public BCcDataId getCustomerPaymentTermApprovalId() {
		return customerPaymentTermApprovalId;
	}

}
