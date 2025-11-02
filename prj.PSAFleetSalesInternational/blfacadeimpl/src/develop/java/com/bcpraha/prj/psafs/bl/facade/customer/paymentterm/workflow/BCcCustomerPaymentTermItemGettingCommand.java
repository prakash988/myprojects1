package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import org.testng.Assert;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermItemOTO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermItemGettingCommand}
 * </p>
 * <p>
 * Description: Customer payment term item getting command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.06.2023 12:12
 */
public class BCcCustomerPaymentTermItemGettingCommand
		extends BCcWorkflowStepCommand<BCcCustomerPaymentTermWorkflowContext, BCcCustomerPaymentTermWorkflowContext> {

	private final BCnCustomerPaymentTermState expectedCustomerPaymentTermState;

	/**
	 * @param aExpectedCustomerPaymentTermState customer payment term state
	 */
	public BCcCustomerPaymentTermItemGettingCommand(BCnCustomerPaymentTermState aExpectedCustomerPaymentTermState) {
		expectedCustomerPaymentTermState = aExpectedCustomerPaymentTermState;
	}

	@Override
	public BCcCustomerPaymentTermWorkflowContext execute(BCcCustomerPaymentTermWorkflowContext aCustomerPaymentTermWorkflowContext) {

		BCiCustomerPaymentTermFacade customerPaymentTermFacade = BCsCustomerPaymentWorkflowHelper.getCustomerPaymentTermFacade();

		BCiCustomerPaymentTermBrowseViewOTO customerPaymentTermBrowseViewOTO = customerPaymentTermFacade.getCustomerPaymentTermBrowseView(
				aCustomerPaymentTermWorkflowContext.getCustomerId(),
				BCsFilterUtils.createFilter());
		BCiCustomerPaymentTermItemOTO customerPaymentTermItemOTO = customerPaymentTermBrowseViewOTO.getData().stream().filter(e -> BCsObjectUtils.objectsEqual(
						e.getCustomerPaymentTermId(),
						aCustomerPaymentTermWorkflowContext.getCustomerPaymentTermId()))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(customerPaymentTermItemOTO);
		assertCustomerPaymentTermApprovalItem(customerPaymentTermItemOTO);

		return aCustomerPaymentTermWorkflowContext;
	}

	/**
	 * @param aCustomerPaymentTermItemOTO customer payment term item OTO
	 */
	public void assertCustomerPaymentTermApprovalItem(BCiCustomerPaymentTermItemOTO aCustomerPaymentTermItemOTO) {
		if (this.expectedCustomerPaymentTermState != null) {
			Assert.assertEquals(aCustomerPaymentTermItemOTO.getState(), this.expectedCustomerPaymentTermState);
		}
	}
}
