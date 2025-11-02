package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermTestParameter}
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
 * @date 23.03.2023 12:04
 */
public class BCcCustomerPaymentTermTestParameter implements BCiCustomerPaymentTermTestParameter {

	private final BCcDataId customerPaymentTermId;
	private final BCcDataId customerId;
	private final BCcDataId paymentTermLeadTimeId;
	private final BCcDataId paymentTermLeadTypeTimeId;
	private final BCiAbstractFilterNode customerPaymentTermFilterCondition;
	private final Integer expectedCustomerPaymentTermCount;
	private final BCiCustomerPaymentTermExpectedExceptions expectedExceptions;

	/**
	 * @param aCustomerPaymentTermId customer payment term id
	 * @param aCustomerId customer id
	 * @param aPaymentTermLeadTimeId payment term lead time id
	 * @param aPaymentTermLeadTypeTimeId payment term lead time type id
	 * @param aCustomerPaymentTermFilterCondition filter condition
	 * @param aExpectedCustomerPaymentTermCount count
	 * @param aExpectedExceptions exceptions
	 */
	public BCcCustomerPaymentTermTestParameter(
			BCcDataId aCustomerPaymentTermId,
			BCcDataId aCustomerId,
			BCcDataId aPaymentTermLeadTimeId,
			BCcDataId aPaymentTermLeadTypeTimeId,
			BCiAbstractFilterNode aCustomerPaymentTermFilterCondition,
			Integer aExpectedCustomerPaymentTermCount,
			BCiCustomerPaymentTermExpectedExceptions aExpectedExceptions) {
		customerPaymentTermId = aCustomerPaymentTermId;
		customerId = aCustomerId;
		paymentTermLeadTimeId = aPaymentTermLeadTimeId;
		paymentTermLeadTypeTimeId = aPaymentTermLeadTypeTimeId;
		customerPaymentTermFilterCondition = aCustomerPaymentTermFilterCondition;
		expectedCustomerPaymentTermCount = aExpectedCustomerPaymentTermCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getCustomerPaymentTermId() {
		return customerPaymentTermId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getPaymentTermLeadTimeId() {
		return paymentTermLeadTimeId;
	}

	@Override
	public BCcDataId getPaymentTermLeadTypeTimeId() {
		return paymentTermLeadTypeTimeId;
	}

	@Override
	public BCiAbstractFilterNode getCustomerPaymentTermFilterCondition() {
		return customerPaymentTermFilterCondition;
	}

	@Override
	public Integer getExpectedCustomerPaymentTermCount() {
		return expectedCustomerPaymentTermCount;
	}

	@Override
	public BCiCustomerPaymentTermExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
