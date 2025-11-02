package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow.BCsCustomerContractWorkflowHelper;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcLoginWorkflowStepCommand}
 * </p>
 * <p>
 * Description: Login workflow step command implementation. Return type is <code>Void</code>.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 21. 1. 2014 13:56:49
 * @version $Rev$
 */
public class BCcLoginWorkflowStepCommand extends BCcWorkflowStepCommand<Object, Void> {

	private final BCiSessionFacade sessionFacade = BCsCustomerContractWorkflowHelper.getSessionFacade();

	private final BCiUserTestParameter userTestParam;

	/**
	 * Constructs {@link BCcLoginWorkflowStepCommand}
	 * 
	 * @param aUserTestParameter ...
	 */
	public BCcLoginWorkflowStepCommand(BCiUserTestParameter aUserTestParameter) {
		this.userTestParam = aUserTestParameter;
	}

	@Override
	public Void execute(Object aParam) {

		BCcDataId userId = sessionFacade.authenticateUser(this.userTestParam.getLoginName(), this.userTestParam.getPassword());
		sessionFacade.login(
				userId,
				this.userTestParam.getUserRole(),
				this.userTestParam.getMandant(),
				this.userTestParam.getLocale(),
				this.userTestParam.getTimeZone(),
				true);

		return null;
	}

}
