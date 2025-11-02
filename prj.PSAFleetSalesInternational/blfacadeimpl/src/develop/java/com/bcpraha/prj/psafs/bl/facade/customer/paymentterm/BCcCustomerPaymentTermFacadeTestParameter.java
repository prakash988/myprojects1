package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer payment term facadew test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 12:08
 */
public class BCcCustomerPaymentTermFacadeTestParameter extends BCcCommonTestParameter implements BCiCustomerPaymentTermFacadeTestParameter {

	private final BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter;
	private final BCiCustomerPaymentTermApprovalTestParameter customerPaymentTermApprovalTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aCustomerPaymentTermTestParameter customer payment term test parameter
	 * @param aCustomerPaymentTermApprovalTestParameter customer payment term approval test parameter
	 */
	public BCcCustomerPaymentTermFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiCustomerPaymentTermTestParameter aCustomerPaymentTermTestParameter,
			BCiCustomerPaymentTermApprovalTestParameter aCustomerPaymentTermApprovalTestParameter) {
		super(aUserTestParameter);
		customerPaymentTermTestParameter = aCustomerPaymentTermTestParameter;
		customerPaymentTermApprovalTestParameter = aCustomerPaymentTermApprovalTestParameter;
	}

	@Override
	public BCiCustomerPaymentTermTestParameter getCustomerPaymentTermTestParameter() {
		return customerPaymentTermTestParameter;
	}

	@Override
	public BCiCustomerPaymentTermApprovalTestParameter getCustomerPaymentTermApprovalTestParameter() {
		return customerPaymentTermApprovalTestParameter;
	}
}
