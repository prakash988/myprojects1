package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import java.util.LinkedList;
import java.util.Queue;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalWorkflowBuilder}
 * </p>
 * <p>
 * Description: Financial Approval Workflow Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.07.2022 16:41
 */
public class BCcFinancialApprovalWorkflowBuilder {

	private final Queue<BCiWorkflowStep> workflowQueue = new LinkedList<>();

	/**
	 * @param aLoginStepCommand ...
	 * @param aExpectedExceptions ...
	 * @return <code>this</code> for chaining
	 */
	public BCcFinancialApprovalWorkflowBuilder addLoginStep(BCcLoginWorkflowStepCommand aLoginStepCommand, Class<?>... aExpectedExceptions) {
		BCiWorkflowStep loginStep = new BCcWorkflowStep<>(aLoginStepCommand, aExpectedExceptions);
		loginStep.isStepDataSkipped(true);
		this.workflowQueue.add(loginStep);
		return this;
	}

	/**
	 * @param aStepCommand ...
	 * @param aExpectedExceptions ...
	 * @param <T> Input parameter class
	 * @param <S> Output parameter class
	 * @return <code>this</code> for chaining
	 */
	public <T, S> BCcFinancialApprovalWorkflowBuilder addStep(BCiWorkflowStepCommand<T, S> aStepCommand, Class<?>... aExpectedExceptions) {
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
	 * Clear the queue
	 */
	public void clear() {
		workflowQueue.clear();
	}
}
