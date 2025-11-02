package com.bcpraha.prj.sdbp.bl.facade.common;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionInternalFacade;

/**
 * <p>
 * Title: {@link BCcLoginWorkflowStepCommand}
 * </p>
 * <p>
 * Description: Login Workflow Step Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:51
 */
public class BCcLoginWorkflowStepCommand extends BCcWorkflowStepCommand<Object, Void> {

	private final BCiSessionInternalFacade sessionFacade = BCsCommonWorkflowTestHelper.getSessionFacade();

	private final BCiUserTestParameter userTestParam;

	/**
	 * Constructs {@link BCcLoginWorkflowStepCommand}
	 *
	 * @param aUserTestParameter user test parameter
	 */
	public BCcLoginWorkflowStepCommand(BCiUserTestParameter aUserTestParameter) {
		userTestParam = aUserTestParameter;
	}

	@Override
	public Void execute(Object aParam) {

		sessionFacade.login(
				userTestParam.getLoginName(),
				userTestParam.getUserRole(),
				userTestParam.getMandant(),
				userTestParam.getLocale(),
				userTestParam.getTimeZone());
//
		return null;
	}
}
