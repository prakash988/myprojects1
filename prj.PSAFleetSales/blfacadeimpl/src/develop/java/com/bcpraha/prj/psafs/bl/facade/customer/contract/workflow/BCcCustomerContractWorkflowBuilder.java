package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import java.util.LinkedList;
import java.util.Queue;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcCustomerContractWorkflowBuilder}
 * </p>
 * <p>
 * Description: Customer contract workflow builder implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 21. 1. 2014 15:11:53
 * @version $Rev$
 */
public class BCcCustomerContractWorkflowBuilder {

	private final Queue<BCiWorkflowStep> workflowQueue = new LinkedList<>();

	/**
	 * @param aLoginStepCommand ...
	 * @param aExpectedExceptions ...
	 * @return <code>this</code> for chaining
	 */
	public BCcCustomerContractWorkflowBuilder addLoginStep(BCcLoginWorkflowStepCommand aLoginStepCommand, Class<?>... aExpectedExceptions) {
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
	public <T, S> BCcCustomerContractWorkflowBuilder addStep(BCiWorkflowStepCommand<T, S> aStepCommand, Class<?>... aExpectedExceptions) {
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
