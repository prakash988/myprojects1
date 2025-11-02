package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer payment term facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 12:07
 */
public interface BCiCustomerPaymentTermFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return payment term test parameter
	 */
	BCiCustomerPaymentTermTestParameter getCustomerPaymentTermTestParameter();

	/**
	 * @return approval test parameter
	 */
	BCiCustomerPaymentTermApprovalTestParameter getCustomerPaymentTermApprovalTestParameter();

}
