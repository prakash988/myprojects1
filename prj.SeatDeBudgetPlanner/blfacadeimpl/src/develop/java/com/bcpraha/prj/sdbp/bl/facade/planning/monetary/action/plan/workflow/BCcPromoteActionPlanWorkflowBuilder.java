package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.workflow;

import java.util.LinkedList;
import java.util.Queue;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStepCommand;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcLoginWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcPromoteActionPlanWorkflowBuilder}
 * </p>
 * <p>
 * Description: Promote Action Plan Workflow Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:39
 */
public class BCcPromoteActionPlanWorkflowBuilder {

	private final Queue<BCiWorkflowStep> workflowQueue = new LinkedList<>();

	/**
	 * @param aLoginStepCommand login step command
	 * @param aExpectedExceptions expected exceptions
	 * @return <code>this</code> for chaining
	 */
	public BCcPromoteActionPlanWorkflowBuilder addLoginStep(BCcLoginWorkflowStepCommand aLoginStepCommand, Class<?>... aExpectedExceptions) {
		BCiWorkflowStep loginStep = new BCcWorkflowStep<>(aLoginStepCommand, aExpectedExceptions);
		loginStep.isStepDataSkipped(true);
		this.workflowQueue.add(loginStep);
		return this;
	}

	/**
	 * @param aStepCommand step command
	 * @param aExpectedExceptions expected exceptions
	 * @param <T> in
	 * @param <S> out
	 * @return <code>this</code> for chaining
	 */
	public <T, S> BCcPromoteActionPlanWorkflowBuilder addStep(BCiWorkflowStepCommand<T, S> aStepCommand, Class<?>... aExpectedExceptions) {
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
	 * clears the step commands
	 */
	public void clear() {
		workflowQueue.clear();
	}
}
