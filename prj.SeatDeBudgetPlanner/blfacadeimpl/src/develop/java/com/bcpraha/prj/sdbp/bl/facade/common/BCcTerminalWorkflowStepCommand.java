package com.bcpraha.prj.sdbp.bl.facade.common;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcTerminalWorkflowStepCommand}
 * </p>
 * <p>
 * Description: Terminal Workflow Step Command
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
public class BCcTerminalWorkflowStepCommand extends BCcWorkflowStepCommand<Object, Void> {
	@Override
	public Void execute(Object aO) {
		return null;
	}
}
