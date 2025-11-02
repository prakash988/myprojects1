package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.util.LinkedList;
import java.util.Queue;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcProtocolWorkflowBuilder}
 * </p>
 * <p>
 * Description: Protocol workflow builder implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2020 11:54 AM
 */
public class BCcProtocolWorkflowBuilder {

	private final Queue<BCiWorkflowStep> workflowQueue = new LinkedList<>();

	/**
	 * @param aLoginStepCommand ...
	 * @param aExpectedExceptions ...
	 * @return <code>this</code> for chaining
	 */
	public BCcProtocolWorkflowBuilder addLoginStep(BCcLoginWorkflowStepCommand aLoginStepCommand, Class<?>... aExpectedExceptions) {
		BCiWorkflowStep loginStep = new BCcWorkflowStep<>(aLoginStepCommand, aExpectedExceptions);
		loginStep.isStepDataSkipped(true);
		this.workflowQueue.add(loginStep);
		return this;
	}

	/**
	 * @param aStepCommand ...
	 * @param aExpectedExceptions ...
	 * @param <T> ...
	 * @param <S> ...
	 * @return <code>this</code> for chaining
	 */
	public <T, S> BCcProtocolWorkflowBuilder addStep(BCiWorkflowStepCommand<T, S> aStepCommand, Class<?>... aExpectedExceptions) {
		this.workflowQueue.add(new BCcWorkflowStep<>(aStepCommand, aExpectedExceptions));
		return this;
	}

	/**
	 * @return wf queue
	 */
	public Queue<BCiWorkflowStep> toWorkflowQueue() {
		return new LinkedList<>(workflowQueue);
	}

	/**
	 *
	 */
	public void clear() {
		workflowQueue.clear();
	}
}
