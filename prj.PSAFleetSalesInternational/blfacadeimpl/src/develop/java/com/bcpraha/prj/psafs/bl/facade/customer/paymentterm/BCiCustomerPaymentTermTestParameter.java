package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermTestParameter}
 * </p>
 * <p>
 * Description: Customer payment term test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 12:00
 */
public interface BCiCustomerPaymentTermTestParameter extends BCiExpectedExceptionsProvider<BCiCustomerPaymentTermExpectedExceptions> {

	/**
	 * @return customer payment term id
	 */
	BCcDataId getCustomerPaymentTermId();

	/**
	 * Gets the identifier of the customer
	 *
	 * @return the identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * @return payment term lead time id
	 */
	BCcDataId getPaymentTermLeadTimeId();

	/**
	 * @return payment term lead type time id
	 */
	BCcDataId getPaymentTermLeadTypeTimeId();

	/**
	 * Gets the filtering condition
	 *
	 * @return the filtering condition
	 */
	BCiAbstractFilterNode getCustomerPaymentTermFilterCondition();

	/**
	 * Gets expected number of customer payment term
	 *
	 * @return expected number of customer payment term
	 */
	Integer getExpectedCustomerPaymentTermCount();

}
