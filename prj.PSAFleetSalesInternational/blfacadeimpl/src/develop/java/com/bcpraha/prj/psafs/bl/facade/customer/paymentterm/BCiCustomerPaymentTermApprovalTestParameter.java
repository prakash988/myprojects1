package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermApprovalAuthorizationState;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalTestParameter}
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
 * @date 21.04.2023 15:59
 */
public interface BCiCustomerPaymentTermApprovalTestParameter {

	/**
	 * @return customer payment term approval id
	 */
	BCcDataId getCustomerPaymentTermApprovalId();

	/**
	 * @return customer payment term approval id
	 */
	BCcDataId getCustomerPaymentTermApprovalItemId();

	/**
	 * @return customer payment term approval id
	 */
	BCcDataId getCustomerPaymentTermApprovalAuthorizationId();

	/**
	 * @return authorization state
	 */
	BCnCustomerPaymentTermApprovalAuthorizationState getAuthorizationState();

	/**
	 * Gets the filtering condition
	 *
	 * @return the filtering condition
	 */
	BCiAbstractFilterNode getCustomerPaymentTermApprovalFilterCondition();

	/**
	 * Gets expected number of customer payment term
	 *
	 * @return expected number of customer payment term
	 */
	Integer getExpectedCustomerPaymentTermApprovalCount();

	/**
	 * @return expected exceptions
	 */
	BCiCustomerPaymentTermApprovalExpectedExceptions getExpectedExceptions();

}
