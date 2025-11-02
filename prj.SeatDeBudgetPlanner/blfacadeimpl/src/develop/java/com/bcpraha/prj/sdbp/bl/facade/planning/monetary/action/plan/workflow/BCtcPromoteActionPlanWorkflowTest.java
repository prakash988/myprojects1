package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.workflow;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionPlanDataITO;

/**
 * <p>
 * Title: {@link BCtcPromoteActionPlanWorkflowTest}
 * </p>
 * <p>
 * Description: Promote Action Plan Workflow Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:38
 */
public class BCtcPromoteActionPlanWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	@Autowired
	private BCiDocumentFacade documentFacade;

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider")
	public Iterator<Object[]> provideData() {

		List<Object[]> data = new LinkedList<>();

		BCcPromoteActionPlanWorkflowBuilder builder = new BCcPromoteActionPlanWorkflowBuilder();

		/*
		[0]
		 */
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));

		/* fail try to set toc data + section state in the same time */
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						false);
			}
		}, IllegalArgumentException.class);

		/* try it again in separate steps */
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.PROCESSING,
						false);
			}
		});
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						false);
			}
		});

		// Approve toc section by all the users whose approval is needed
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_NOVAK));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PREMIUM_MANAGER_BRAUER));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PREMIUM_HEINS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_HINRICHS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SALES_MANAGER_PREIS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_LAUBE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		// Change toc section state back to processing. Resets approvals
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.PROCESSING,
						true);
			}
		});
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						false);
			}
		});
		// Try to release. Fail because the approvals were reset
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.RELEASED,
						false);
			}
		}, IllegalArgumentException.class);
		// Again approve toc section by all the users whose approval is needed
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_NOVAK));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PREMIUM_MANAGER_BRAUER));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PREMIUM_HEINS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_HINRICHS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SALES_MANAGER_PREIS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_LAUBE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));
		// Release. This time succeed
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.RELEASED,
						false);
			}
		});
		builder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				builder.toWorkflowQueue(),
				BCsFacadeTestUtils.createPromoteActionVersionId(61L),
				null
		});
		builder.clear();

		/*
		[1]
		 */
		// Login as Schwartz
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));
		// Try to publish the promote action as Schwartz. Fail because the sections are not released
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						BCnPromoteActionVersionState.PUBLISHED,
						null,
						null,
						null,
						null,
						null,
						true);
			}
		}, IllegalArgumentException.class);
		//Try to approve budget section as Schwartz. Should fail because the section state is not ready for release
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		}, IllegalStateException.class);
		// Try to change budget section state to ready for release. Fail because there is no budget plan
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						null,
						null,
						null,
						null,
						true);
			}
		}, IllegalArgumentException.class);
		// Upload the budget plan
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						"promoteActionBudgetPlanTemplateReportForVersion61.xlsm",
						null,
						null,
						null,
						true);
			}
		});
		// Change budget section state to ready for release
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						null,
						null,
						null,
						null,
						true);
			}
		});
		// Approve budget section as Schwartz
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		// Approve budget section by other users whose approval is needed
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_NOVAK));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_HINRICHS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SALES_MANAGER_PREIS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_LAUBE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.BUDGET);
			}
		});
		// release the budget section
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						BCnPromoteActionSectionState.RELEASED,
						null,
						null,
						null,
						null,
						false);
			}
		});
		// Try to release the toc section. Fail
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.RELEASED,
						true);
			}
		}, IllegalArgumentException.class);
		// Change the toc section state to ready for release
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						true);
			}
		});
		// Approve toc section by Schwartz
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		// Approve toc section by other users whose approval is needed
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_NOVAK));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PREMIUM_MANAGER_BRAUER));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PREMIUM_HEINS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_MANAGER_BUCHTEL));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.FINANCE_HINRICHS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SALES_MANAGER_PREIS));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.RETAIL_SALES_SCHWEINSTEIGER));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_MANAGER_DRACHE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WHOLESALE_LAUBE));
		builder.addStep(new BCcPromoteActionApprovalModificationCommand() {
			@Override
			protected void modifyApprovalStateModificationDataITO(
					BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
					BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

				approvePromoteActionVersionSection(
						aApprovalStateModificationDataITO,
						aPromoteActionPlanData,
						BCnPromoteActionApprovalState.APPROVED,
						BCnPromoteActionSectionType.TOC);
			}
		});
		// release toc section
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						null,
						null,
						null,
						null,
						null,
						BCnPromoteActionSectionState.RELEASED,
						true);
			}
		});
		// publish promote action version
		builder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ));
		builder.addStep(new BCcPromoteActionPlanDataModificationCommand() {
			@Override
			protected void modifyPlanData(
					BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO, BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {

				modifyPromoteActionPlanData(
						aPromoteActionPlanDataITO,
						aPromoteActionPlanDataOTO,
						BCnPromoteActionVersionState.PUBLISHED,
						null,
						null,
						null,
						null,
						null,
						true);
			}
		});
		builder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				builder.toWorkflowQueue(),
				BCsFacadeTestUtils.createPromoteActionVersionId(61L),
				null
		});
		builder.clear();

		return data.iterator();
	}

	private void modifyPromoteActionPlanData(
			BCigdPromoteActionPlanDataITO aPromoteActionPlanDataITO,
			BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO,
			BCnPromoteActionVersionState aVersionState,
			BCnPromoteActionSectionState aBudgetSectionState,
			String aBudgetPlanDocumentPath,
			BigDecimal aSimplePlanBudget,
			Integer aSimplePlanVolumeValue,
			BCnPromoteActionSectionState aTocSectionState,
			boolean aResetApprovals) {

		aPromoteActionPlanDataITO.setPromoteActionVersionId(aPromoteActionPlanDataOTO.getPromoteActionVersionId());
		aPromoteActionPlanDataITO.setPromoteActionVersionState(
				aVersionState == null ? aPromoteActionPlanDataOTO.getPromoteActionVersionState() : aVersionState);

		aPromoteActionPlanDataITO.setBudgetSectionState(
				aBudgetSectionState == null ? aPromoteActionPlanDataOTO.getBudgetSectionState() : aBudgetSectionState);
		if (aBudgetPlanDocumentPath != null) {

			InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(aBudgetPlanDocumentPath);
			Assert.assertNotNull(inputStream);
			byte[] bytes;
			try {
				bytes = inputStream.readAllBytes();
			}
			catch (IOException e) {
				throw new IllegalStateException(e);
			}

			BCigdDocumentITO newDocumentITO = new BCcgdDocumentITO();
			newDocumentITO.setDocumentName("Test document");
			newDocumentITO.setDocumentExtension("xlsm");
			newDocumentITO.setDocumentData(bytes);
			newDocumentITO.setCreateDate(BCsDateTimeUtils.createCurrentDate());
			newDocumentITO.setTemporary(false);

			BCcDataId budgetSectionDocumentId = documentFacade.uploadDocument(newDocumentITO);

			aPromoteActionPlanDataITO.setBudgetPlanDocumentId(budgetSectionDocumentId);
		}
		else if (aPromoteActionPlanDataOTO.getBudgetPlanDocument() != null) {
			aPromoteActionPlanDataITO.setBudgetPlanDocumentId(aPromoteActionPlanDataOTO.getBudgetPlanDocument().getId());
		}
		else {
			aPromoteActionPlanDataITO.setBudgetPlanDocumentId(null);
		}
		aPromoteActionPlanDataITO.setSimplePlanBudget(
				aSimplePlanBudget == null ? aPromoteActionPlanDataOTO.getSimplePlanBudget() : aSimplePlanBudget);
		aPromoteActionPlanDataITO.setSimplePlanVolumeValue(
				aSimplePlanVolumeValue == null ? aPromoteActionPlanDataOTO.getSimplePlanVolumeValue() : aSimplePlanVolumeValue);

		aPromoteActionPlanDataITO.setTocSectionState(
				aTocSectionState == null ? aPromoteActionPlanDataOTO.getTocSectionState() : aTocSectionState);
		aPromoteActionPlanDataITO.setTocInternalDocumentId(BCsFacadeTestUtils.createDocumentId(4L));
		aPromoteActionPlanDataITO.setTocDealerDocumentId(BCsFacadeTestUtils.createDocumentId(3L));
		aPromoteActionPlanDataITO.setTocCustomerDocumentId(BCsFacadeTestUtils.createDocumentId(3L));

		aPromoteActionPlanDataITO.setResetOfAllPromoteActionApprovalsEnabled(aResetApprovals);

		aPromoteActionPlanDataITO.setChangeTimestamp(aPromoteActionPlanDataOTO.getChangeTimestamp());
	}

	private void approvePromoteActionVersionSection(
			BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
			BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO,
			BCnPromoteActionApprovalState aNewApprovalState,
			BCnPromoteActionSectionType aSectionType) {

		List<BCiPromoteActionApprovalItemOTO> approvalList;
		switch (aSectionType) {
		case BUDGET:
			approvalList = aPromoteActionPlanDataOTO.getBudgetSectionApprovalList();
			break;
		case TOC:
			approvalList = aPromoteActionPlanDataOTO.getTocSectionApprovalList();
			break;
		default:
			throw new IllegalStateException("Unknown promote action section type");
		}
		BCiPromoteActionApprovalItemOTO approvalItem = approvalList.stream()
				.filter(item -> item.getPromoteActionApprovalStateModificationPermissionLevel().equals(BCnPermissionLevel.ENABLED))
				.findAny()
				.orElseThrow(() -> {
					throw new IllegalStateException("this user does not have permission to change any approval state");
				});

		aApprovalStateModificationDataITO.setPromoteActionSectionApprovalId(approvalItem.getPromoteActionSectionApprovalId());
		aApprovalStateModificationDataITO.setPromoteActionApprovalState(aNewApprovalState);
		aApprovalStateModificationDataITO.setChangeTimestamp(approvalItem.getChangeTimestamp());
	}

	/**
	 * @param aWorkflowQueue workflow queue
	 * @param aInitParam init param
	 * @param aExpectedResult expected result
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider")
	public void test(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(result, aExpectedResult);
	}

}
