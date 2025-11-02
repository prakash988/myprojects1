package com.bcpraha.prj.psafs.bl.facade.common;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcTerminalWorkflowStepCommand}
 * </p>
 * <p>
 * Description: Terminal workflow command. This command is used for terminating a workflow sequence
 * with a <code>null</code> result.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 22. 1. 2014 16:13:25
 * @version $Rev$
 */
public class BCcTerminalWorkflowStepCommand extends BCcWorkflowStepCommand<Object, Void> {

	@Override
	public Void execute(Object aParam) {
		return null;
	}

}
