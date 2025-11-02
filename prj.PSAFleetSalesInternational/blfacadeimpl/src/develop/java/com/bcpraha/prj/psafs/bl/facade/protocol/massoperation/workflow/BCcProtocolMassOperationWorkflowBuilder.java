package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.util.LinkedList;
import java.util.Queue;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationWorkflowBuilder}
 * </p>
 * <p>
 * Description: Protocol Mass Operation Workflow Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 11.06.2024 14:01
 */
public class BCcProtocolMassOperationWorkflowBuilder {

	private final Queue<BCiWorkflowStep> workflowQueue = new LinkedList<>();

	/**
	 * @param aLoginStepCommand ...
	 * @param aExpectedExceptions ...
	 * @return <code>this</code> for chaining
	 */
	public BCcProtocolMassOperationWorkflowBuilder addLoginStep(BCcLoginWorkflowStepCommand aLoginStepCommand, Class<?>... aExpectedExceptions) {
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
	public <T, S> BCcProtocolMassOperationWorkflowBuilder addStep(BCiWorkflowStepCommand<T, S> aStepCommand, Class<?>... aExpectedExceptions) {
		this.workflowQueue.add(new BCcWorkflowStep<>(aStepCommand, aExpectedExceptions));
		return this;
	}

	/**
	 * @return wf queue
	 */
	public Queue<BCiWorkflowStep> build() {
		return new LinkedList<>(workflowQueue);
	}

	/**
	 *
	 */
	public void clear() {
		workflowQueue.clear();
	}

}
