package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermNotificationService}
 * </p>
 * <p>
 * Description: Customer payment term notification service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.06.2023 15:02
 */
public interface BCiCustomerPaymentTermNotificationService {

	/**
	 * CUSTOMER_PAYMENT_TERM_CANCELLATION
	 *
	 * @param aCustomerPaymentTermId identification customer payment term
	 */
	void notifyCustomerPaymentTermExpired(BCcDataId aCustomerPaymentTermId);

	/**
	 * CUSTOMER_PAYMENT_TERM_INVALID_VAT / CUSTOMER_PAYMENT_TERM_APPROVAL_INVALID_VAT
	 *
	 * @param aCustomerPaymentTermId identification customer payment term
	 */
	void notifyCustomerPaymentTermInvalidVat(BCcDataId aCustomerPaymentTermId);

	/**
	 * CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED
	 *
	 * @param aCustomerPaymentTermApprovalItemId identification customer payment term approval item
	 */
	void notifyCustomerPaymentTermApprovalCreated(BCcDataId aCustomerPaymentTermApprovalItemId);

	/**
	 * CUSTOMER_PAYMENT_TERM_APPROVAL_VALIDATION
	 *
	 * @param aCustomerPaymentTermApprovalAuthorizationRankingGroupId identification customer payment term approval authorization ranking group
	 */
	void notifyCustomerPaymentTermApprovalValidation(BCcDataId aCustomerPaymentTermApprovalAuthorizationRankingGroupId);

	/**
	 * CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED
	 *
	 * @param aCustomerPaymentTermApprovalItemId identification customer payment term approval item
	 */
	void notifyCustomerPaymentTermApprovalCancelled(BCcDataId aCustomerPaymentTermApprovalItemId);

	/**
	 * CUSTOMER_PAYMENT_TERM_APPROVAL_APPROVED
	 *
	 * @param aCustomerPaymentTermApprovalItemId identification customer payment term approval item
	 */
	void notifyCustomerPaymentTermApprovalApproved(BCcDataId aCustomerPaymentTermApprovalItemId);

	/**
	 * CUSTOMER_PAYMENT_TERM_APPROVAL_REJECTED
	 *
	 * @param aCustomerPaymentTermApprovalItemId identification customer payment term approval item
	 */
	void notifyCustomerPaymentTermApprovalRejected(BCcDataId aCustomerPaymentTermApprovalItemId);

}
