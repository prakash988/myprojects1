package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.workflow;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerPaymentTermState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCtcCustomerPaymentWorkflowTest}
 * </p>
 * <p>
 * Description: Customer payment workflow test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.04.2023 15:08
 */
public class BCtcCustomerPaymentWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider1")
	public Iterator<Object[]> provideData1() {

		List<Object[]> data = new LinkedList<>();

		BCcCustomerPaymentWorkflowBuilder workflowBuilder = new BCcCustomerPaymentWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		workflowBuilder.addStep(new BCcCustomerPaymentTermCreationCommand(
				BCsFacadeTestUtils.createCustomerId(3L),
				BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
				BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(12L)));

		workflowBuilder.addStep(new BCcCustomerPaymentTermReleaseCommand());

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.KING_CITROEN));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				4L), true, "NKAM comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.CARL_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				33L), true, "NF2ML comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ELLIS_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				48L), true, "I Brand Leader comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.BRADLEY_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				47L), true, "I LCV Director comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcCustomerPaymentTermItemGettingCommand(BCnCustomerPaymentTermState.RELEASED));
		workflowBuilder.addStep(new BCcCustomerPaymentTermCancelCommand());
		workflowBuilder.addStep(new BCcCustomerPaymentTermItemGettingCommand(BCnCustomerPaymentTermState.CANCELED));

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
		BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider2")
	public Iterator<Object[]> provideData2() {

		List<Object[]> data = new LinkedList<>();

		BCcCustomerPaymentWorkflowBuilder workflowBuilder = new BCcCustomerPaymentWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		workflowBuilder.addStep(new BCcCustomerPaymentTermCreationCommand(
				BCsFacadeTestUtils.createCustomerId(3L),
				BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
				BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(12L)));

		workflowBuilder.addStep(new BCcCustomerPaymentTermReleaseCommand());

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.KING_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				4L), true, "NKAM comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ELLIS_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				48L), true, "I Brand Leader comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.CARL_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				33L), true, "NF2ML comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.BRADLEY_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				47L), false, "I LCV Director comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcCustomerPaymentTermItemGettingCommand(BCnCustomerPaymentTermState.REFUSED));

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
		BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider3")
	public Iterator<Object[]> provideData3() {

		List<Object[]> data = new LinkedList<>();

		BCcCustomerPaymentWorkflowBuilder workflowBuilder = new BCcCustomerPaymentWorkflowBuilder();

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		workflowBuilder.addStep(new BCcCustomerPaymentTermCreationCommand(
				BCsFacadeTestUtils.createCustomerId(3L),
				BCsFacadeTestUtils.createPaymentTermLeadTimeId(1L),
				BCsFacadeTestUtils.createPaymentTermLeadTimeTypeId(12L)));

		workflowBuilder.addStep(new BCcCustomerPaymentTermReleaseCommand());

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.TASSNER_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				4L), true, "NKAM comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ELLIS_PEUGEOT));
		workflowBuilder.addStep(new BCcCustomerPaymentTermApprovalModificationCommand(BCsFacadeTestUtils.createPaymentTermApprovalAuthorizationGroupId(
				48L), true, "I Brand Leader comment"));

		workflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));
		workflowBuilder.addStep(new BCcCustomerPaymentTermCancelCommand());
		workflowBuilder.addStep(new BCcCustomerPaymentTermItemGettingCommand(BCnCustomerPaymentTermState.CANCELED));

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
		BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
	}

}
