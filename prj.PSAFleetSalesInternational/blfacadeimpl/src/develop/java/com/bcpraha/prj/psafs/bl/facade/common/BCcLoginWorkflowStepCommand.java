package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionInternalFacade;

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

	private final BCiSessionInternalFacade sessionFacade = BCsWorkflowTestHelper.getSessionFacade();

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
		sessionFacade.login(
				userTestParam.getUsername(),
				this.userTestParam.getUserRole(),
				this.userTestParam.getMarketCode(),
				this.userTestParam.getMandant(),
				this.userTestParam.getTimeZone());

		return null;
	}

}
