package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPaymentTermFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdNewCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdNewCustomerPaymentTermITO;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermCreationCommand}
 * </p>
 * <p>
 * Description: Customer payment term creation command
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
public class BCcCustomerPaymentTermCreationCommand extends BCcWorkflowStepCommand<Object, BCcCustomerPaymentTermWorkflowContext> {

    private final BCcDataId customerId;
    private final BCcDataId paymentTermLeadTimeId;
    private final BCcDataId paymentTermLeadTimeTypeId;

    /**
     * Constructs {@link BCcCustomerPaymentTermCreationCommand}
     *
     * @param aCustomerId customer id
     * @param aPaymentTermLeadTimeId payment term lead time id
     * @param aPaymentTermLeadTimeTypeId payment term lead time type id
     */
    public BCcCustomerPaymentTermCreationCommand(
        BCcDataId aCustomerId,
        BCcDataId aPaymentTermLeadTimeId,
        BCcDataId aPaymentTermLeadTimeTypeId) {
        customerId = aCustomerId;
        paymentTermLeadTimeId = aPaymentTermLeadTimeId;
        paymentTermLeadTimeTypeId = aPaymentTermLeadTimeTypeId;
    }

    @Override
    public BCcCustomerPaymentTermWorkflowContext execute(Object aParam) {

        BCiCustomerPaymentTermFacade customerPaymentTermFacade = BCsCustomerPaymentWorkflowHelper.getCustomerPaymentTermFacade();

        BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailForNew = customerPaymentTermFacade.getCustomerPaymentTermDetailForNew(
            customerId);

        BCigdNewCustomerPaymentTermITO newCustomerPaymentTermITO = new BCcgdNewCustomerPaymentTermITO();
        newCustomerPaymentTermITO.setCustomerId(customerId);
        newCustomerPaymentTermITO.setPaymentTermLeadTimeId(paymentTermLeadTimeId);
        newCustomerPaymentTermITO.setPaymentTermLeadTimeTypeId(paymentTermLeadTimeTypeId);
        newCustomerPaymentTermITO.setValidSince(customerPaymentTermDetailForNew.getMinimalValidSince());
        newCustomerPaymentTermITO.setValidUntil(customerPaymentTermDetailForNew.getValidUntil());

        BCcDataId customerPaymentTermId = customerPaymentTermFacade.createCustomerPaymentTerm(newCustomerPaymentTermITO);
        Assert.assertNotNull(customerPaymentTermId);

        BCcCustomerPaymentTermWorkflowContext customerPaymentTermWorkflowContext = new BCcCustomerPaymentTermWorkflowContext(
            customerId,
            customerPaymentTermId,
            null);

        return customerPaymentTermWorkflowContext;
    }

}
