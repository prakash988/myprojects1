package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import org.testng.Assert;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermReleaseCommand}
 * </p>
 * <p>
 * Description: customer payment term release command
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
public class BCcCustomerPaymentTermReleaseCommand
		extends BCcWorkflowStepCommand<BCcCustomerPaymentTermWorkflowContext, BCcCustomerPaymentTermWorkflowContext> {

	/**
	 * Constructs {@link BCcCustomerPaymentTermReleaseCommand}
	 */
	public BCcCustomerPaymentTermReleaseCommand() {
	}

	@Override
	public BCcCustomerPaymentTermWorkflowContext execute(BCcCustomerPaymentTermWorkflowContext aCustomerPaymentTermWorkflowContext) {

		BCiCustomerPaymentTermFacade customerPaymentTermFacade = BCsCustomerPaymentWorkflowHelper.getCustomerPaymentTermFacade();

		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermFacade.getCustomerPaymentTermDetail(
				aCustomerPaymentTermWorkflowContext.getCustomerPaymentTermId());

		customerPaymentTermFacade.releaseCustomerPaymentTerm(
				aCustomerPaymentTermWorkflowContext.getCustomerPaymentTermId(),
				customerPaymentTermDetailOTO.getChangeTimestamp());

		BCiCustomerPaymentTermBrowseViewOTO customerPaymentTermBrowseViewOTO = customerPaymentTermFacade.getCustomerPaymentTermBrowseView(
				aCustomerPaymentTermWorkflowContext.getCustomerId(),
				BCsFilterUtils.createFilter());
		BCiCustomerPaymentTermItemOTO customerPaymentTermItemOTO = customerPaymentTermBrowseViewOTO.getData().stream().filter(e -> BCsObjectUtils.objectsEqual(
						e.getCustomerPaymentTermId(),
						aCustomerPaymentTermWorkflowContext.getCustomerPaymentTermId()))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(customerPaymentTermItemOTO);

		BCcCustomerPaymentTermWorkflowContext customerPaymentTermWorkflowContext = new BCcCustomerPaymentTermWorkflowContext(
				customerPaymentTermItemOTO.getCustomerId(),
				customerPaymentTermItemOTO.getCustomerPaymentTermId(),
				customerPaymentTermItemOTO.getCustomerPaymentTermApprovalId());

		return customerPaymentTermWorkflowContext;

	}

}
