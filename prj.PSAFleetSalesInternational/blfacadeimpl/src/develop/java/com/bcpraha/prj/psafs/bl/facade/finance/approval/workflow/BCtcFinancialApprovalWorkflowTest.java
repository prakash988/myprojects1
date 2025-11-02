package com.bcpraha.prj.psafs.bl.facade.finance.approval.workflow;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.BCiFinancialApprovalDetailOTO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalWorkflowTest}
 * </p>
 * <p>
 * Description: Financial Approval Workflow Testing
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 22.07.2022 16:07
 */
public class BCtcFinancialApprovalWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider1")
	public Iterator<Object[]> provideData1() {

		List<Object[]> data = new LinkedList<>();

		BCcFinancialApprovalWorkflowBuilder workflowBuilder = new BCcFinancialApprovalWorkflowBuilder();

		/* Admin creates new Financial Workflow and sets its state to running */
		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_BELGIUM));

		workflowBuilder.addStep(new BCcFinancialApprovalCreationCommand() {

			@Override
			public BCcDataId getMandantId() {
				return BCsFacadeTestUtils.createMandantId(1L);
			}

			@Override
			public BCcDataId getFinancialApprovalCustomerCategoryId() {
				return BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L);
			}
		});

		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.RUNNING, true));

		/* Users log in and approve the Financial Workflow */
		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.BURNS_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(2L),
				true));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FRASER_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(22L),
				true));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ELLIS_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(27L),
				true));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.BRADLEY_PEUGEOT));
//		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
//				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(26L),
//				true));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationRequestModificationCommand(true));

		workflowBuilder.addStep(new BCcFinancialApprovalDetailGettingCommand() {
			@Override
			public void assertFinancialApprovalDetail(BCiFinancialApprovalDetailOTO aFinancialApprovalDetailOTO) {
				Assert.assertEquals(aFinancialApprovalDetailOTO.getState(), BCnFinancialApprovalState.APPROVED);
			}
		});

		/* Admin changes the state of the approved Financial Workflow to won */
		/* LPTASK Hynek Noll 04.08.2022 11:11 Won/Lost Has to be added to the DB first (see BCnFinancialApprovalState comment...)
		    (Throws: DataIntegrityViolationException: could not execute statement; SQL [n/a]; constraint [financial_approval_state_check];...) */
//		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_BELGIUM));
//		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.WON, null));
//		workflowBuilder.addStep(new BCcFinancialApprovalDetailGettingCommand(BCnFinancialApprovalState.WON));

		workflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				workflowBuilder.toWorkflowQueue(), null, null
		});

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider1")
	public void test1(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider2")
	public Iterator<Object[]> provideData2() {

		List<Object[]> data = new LinkedList<>();

		BCcFinancialApprovalWorkflowBuilder workflowBuilder = new BCcFinancialApprovalWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_BELGIUM));
		workflowBuilder.addStep(new BCcFinancialApprovalCreationCommand() {

			@Override
			public BCcDataId getMandantId() {
				return BCsFacadeTestUtils.createMandantId(1L);
			}

			@Override
			public BCcDataId getFinancialApprovalCustomerCategoryId() {
				return BCsFacadeTestUtils.createFinancialApprovalCustomerCategoryId(1L);
			}
		});

		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.RUNNING, false));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.BURNS_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(2L),
				false));

		workflowBuilder.addStep(new BCcFinancialApprovalDetailGettingCommand() {
			@Override
			public void assertFinancialApprovalDetail(BCiFinancialApprovalDetailOTO aFinancialApprovalDetailOTO) {
				Assert.assertEquals(aFinancialApprovalDetailOTO.getState(), BCnFinancialApprovalState.REJECTED);
			}
		});

		workflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				workflowBuilder.toWorkflowQueue(), null, null
		});

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider2")
	public void test2(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider3")
	public Iterator<Object[]> provideData3() {

		List<Object[]> data = new LinkedList<>();

		BCcFinancialApprovalWorkflowBuilder workflowBuilder = new BCcFinancialApprovalWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcWorkflowStepCommand<Void, BCcDataId>() { // supply an existing financial approval
			@Override
			public BCcDataId execute(Void aParam) {
				return BCsFacadeTestUtils.createFinancialApprovalId(1L);
			}
		});
		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.RUNNING, null));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.MEYER_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
				true));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ELLIS_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(27L),
				true));

		workflowBuilder.addStep(new BCcFinancialApprovalDetailGettingCommand() {
			@Override
			public void assertFinancialApprovalDetail(BCiFinancialApprovalDetailOTO aFinancialApprovalDetailOTO) {
				Assert.assertEquals(aFinancialApprovalDetailOTO.getState(), BCnFinancialApprovalState.APPROVED);
			}
		});

		workflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				workflowBuilder.toWorkflowQueue(), null, null
		});

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider3")
	public void test3(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider4")
	public Iterator<Object[]> provideData4() {

		List<Object[]> data = new LinkedList<>();

		BCcFinancialApprovalWorkflowBuilder workflowBuilder = new BCcFinancialApprovalWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcWorkflowStepCommand<Void, BCcDataId>() { // supply an existing financial approval
			@Override
			public BCcDataId execute(Void aParam) {
				return BCsFacadeTestUtils.createFinancialApprovalId(1L);
			}
		});
		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.RUNNING, null));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.MEYER_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
				true));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ELLIS_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(27L),
				false));

		workflowBuilder.addStep(new BCcFinancialApprovalDetailGettingCommand() {
			@Override
			public void assertFinancialApprovalDetail(BCiFinancialApprovalDetailOTO aFinancialApprovalDetailOTO) {
				Assert.assertEquals(aFinancialApprovalDetailOTO.getState(), BCnFinancialApprovalState.REJECTED);
			}
		});

		workflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				workflowBuilder.toWorkflowQueue(), null, null
		});

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider4")
	public void test4(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider5")
	public Iterator<Object[]> providerData5() {

		List<Object[]> data = new LinkedList<>();

		BCcFinancialApprovalWorkflowBuilder workflowBuilder = new BCcFinancialApprovalWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcWorkflowStepCommand<Void, BCcDataId>() { // supply an existing financial approval
			@Override
			public BCcDataId execute(Void aParam) {
				return BCsFacadeTestUtils.createFinancialApprovalId(1L);
			}
		});
		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.RUNNING, null));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.MEYER_PEUGEOT));
		workflowBuilder.addStep(new BCcFinancialApprovalAuthorizationModificationCommand(
				BCsFacadeTestUtils.createFinancialApprovalAuthorizationGroupId(1L),
				true));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcFinancialApprovalStateModificationCommand(BCnFinancialApprovalState.CANCELED, null));

		workflowBuilder.addStep(new BCcFinancialApprovalDetailGettingCommand() {
			@Override
			public void assertFinancialApprovalDetail(BCiFinancialApprovalDetailOTO aFinancialApprovalDetailOTO) {
				Assert.assertEquals(aFinancialApprovalDetailOTO.getState(), BCnFinancialApprovalState.CANCELED);
			}
		});

		workflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				workflowBuilder.toWorkflowQueue(), null, null
		});

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider5")
	public void test5(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}
}
