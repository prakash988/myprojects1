package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcCustomerContractDeletionCommand}
 * </p>
 * <p>
 * Description: Customer contract deletion workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 22. 1. 2014 12:32:16
 * @version $Rev$
 */
public class BCcCustomerContractDeletionCommand extends BCcWorkflowStepCommand<BCcDataId, Void> {

	/**
	 * Constructs {@link BCcCustomerContractDeletionCommand}
	 */
	public BCcCustomerContractDeletionCommand() {}

	@Override
	public Void execute(BCcDataId aParam) {

		BCsCustomerContractWorkflowHelper.getCustomerContractFacade().deleteCustomerContract(aParam);
		return null;
	}

}
