package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;

/**
 * <p>
 * Title: {@link BCcCustomerContractReviewCommand}
 * </p>
 * <p>
 * Description: Customer contract review workflow step command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 22. 1. 2014 12:42:46
 * @version $Rev$
 */
public abstract class BCcCustomerContractReviewCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcCustomerContractReviewCommand}
	 */
	public BCcCustomerContractReviewCommand() {}

	/**
	 * Allows to review the OTO data
	 * 
	 * @param aCustomerContractDetailOTO an OTO to review
	 */
	public abstract void reviewCustomerContractDetailOTO(BCiCustomerContractDetailOTO aCustomerContractDetailOTO);

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.test.workflow.BCiWorkflowStepCommand#execute(java.lang.Object)
	 */
	@Override
	public BCcDataId execute(BCcDataId aParam) {

		BCiCustomerContractFacade customerContractFacade = BCsCustomerContractWorkflowHelper.getCustomerContractFacade();
		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(aParam);
		reviewCustomerContractDetailOTO(customerContractDetailOTO);
		return aParam;
	}

}
