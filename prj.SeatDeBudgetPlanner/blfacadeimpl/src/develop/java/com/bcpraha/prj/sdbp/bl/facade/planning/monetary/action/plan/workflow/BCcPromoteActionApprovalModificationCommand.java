package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.workflow;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCigdPromoteActionApprovalStateModificationDataITO;

/**
 * <p>
 * Title: {@link BCcPromoteActionApprovalModificationCommand}
 * </p>
 * <p>
 * Description: Promote Action Approval Modification Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:41
 */
public class BCcPromoteActionApprovalModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	private final BCiPromoteActionFacade promoteActionFacade = BCsPromoteActionPlanWorkflowTestHelper.getPromoteActionFacade();

	@Override
	public BCcDataId execute(BCcDataId aPromoteActionVersionId) {

		BCiPromoteActionPlanDataOTO promoteActionPlanDataOTO = promoteActionFacade.getPromoteActionPlanData(aPromoteActionVersionId);

		BCigdPromoteActionApprovalStateModificationDataITO approvalStateModificationDataITO = new BCcgdPromoteActionApprovalStateModificationDataITO();
		modifyApprovalStateModificationDataITO(approvalStateModificationDataITO, promoteActionPlanDataOTO);

		promoteActionFacade.modifyPromoteActionApprovalState(approvalStateModificationDataITO);

		return aPromoteActionVersionId;
	}

	protected void modifyApprovalStateModificationDataITO(
			BCigdPromoteActionApprovalStateModificationDataITO aApprovalStateModificationDataITO,
			BCiPromoteActionPlanDataOTO aPromoteActionPlanData) {

		List<BCiPromoteActionApprovalItemOTO> budgetSectionApprovalList = aPromoteActionPlanData.getBudgetSectionApprovalList();
		budgetSectionApprovalList.stream()
				.filter(aApprovalItem -> aApprovalItem.getPromoteActionApprovalStateModificationPermissionLevel().equals(BCnPermissionLevel.ENABLED))
				.findAny()
				.or(() -> aPromoteActionPlanData.getTocSectionApprovalList().stream()
						.filter(aApprovalItem -> aApprovalItem.getPromoteActionApprovalStateModificationPermissionLevel().equals(BCnPermissionLevel.ENABLED))
						.findAny())
				.ifPresentOrElse(
						aApprovalItem -> {
							aApprovalStateModificationDataITO.setPromoteActionSectionApprovalId(aApprovalItem.getPromoteActionSectionApprovalId());
							aApprovalStateModificationDataITO.setPromoteActionApprovalState(BCnPromoteActionApprovalState.APPROVED);
							aApprovalStateModificationDataITO.setChangeTimestamp(aApprovalItem.getChangeTimestamp());
						},
						() -> {
							throw new IllegalStateException("This user cannot approve anything");
						}
				);
	}
}
