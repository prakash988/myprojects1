package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import java.util.LinkedList;
import java.util.Queue;

import com.bcpraha.common.test.workflow.BCcWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCiWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentWorkflowBuilder}
 * </p>
 * <p>
 * Description: Customer payment workflow builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.04.2023 15:31
 */
public class BCcCustomerPaymentWorkflowBuilder {

	private final Queue<BCiWorkflowStep> workflowQueue = new LinkedList<>();

	/**
	 * @param aLoginStepCommand ...
	 * @param aExpectedExceptions ...
	 * @return <code>this</code> for chaining
	 */
	public BCcCustomerPaymentWorkflowBuilder addLoginStep(
			BCcLoginWorkflowStepCommand aLoginStepCommand,
			Class<?>... aExpectedExceptions) {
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
	public <T, S> BCcCustomerPaymentWorkflowBuilder addStep(BCiWorkflowStepCommand<T, S> aStepCommand, Class<?>... aExpectedExceptions) {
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
