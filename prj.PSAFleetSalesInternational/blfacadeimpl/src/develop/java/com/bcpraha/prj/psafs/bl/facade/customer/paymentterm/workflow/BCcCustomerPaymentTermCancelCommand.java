package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermCancelCommand}
 * </p>
 * <p>
 * Description: Customer payment term cancel command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.04.2023 15:39
 */
public class BCcCustomerPaymentTermCancelCommand
		extends BCcWorkflowStepCommand<BCcCustomerPaymentTermWorkflowContext, BCcCustomerPaymentTermWorkflowContext> {

	/**
	 * Constructs {@link BCcCustomerPaymentTermCancelCommand}
	 */
	public BCcCustomerPaymentTermCancelCommand() {
	}

	@Override
	public BCcCustomerPaymentTermWorkflowContext execute(BCcCustomerPaymentTermWorkflowContext aCustomerPaymentTermWorkflowContext) {

		BCiCustomerPaymentTermFacade customerPaymentTermFacade = BCsCustomerPaymentWorkflowHelper.getCustomerPaymentTermFacade();
		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermFacade.getCustomerPaymentTermDetail(
				aCustomerPaymentTermWorkflowContext.getCustomerPaymentTermId());

		customerPaymentTermFacade.cancelCustomerPaymentTerm(
				customerPaymentTermDetailOTO.getCustomerPaymentTermId(),
				customerPaymentTermDetailOTO.getChangeTimestamp());

		return aCustomerPaymentTermWorkflowContext;
	}
}
