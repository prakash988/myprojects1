package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;

/**
 * <p>
 * Title: {@link BCcPromoteActionPlanDataModificationCommand}
 * </p>
 * <p>
 * Description: Promote Action Plan Data Modification Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 11:40
 */
public class BCcPromoteActionPlanDataModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	private final BCiPromoteActionFacade promoteActionFacade = BCsPromoteActionPlanWorkflowTestHelper.getPromoteActionFacade();

	@Override
	public BCcDataId execute(BCcDataId aPromoteActionVersionId) {

		BCiPromoteActionPlanDataOTO promoteActionPlanDataOTO = promoteActionFacade.getPromoteActionPlanData(aPromoteActionVersionId);

		BCcgdPromoteActionPlanDataITO promoteActionPlanDataITO = new BCcgdPromoteActionPlanDataITO();
		modifyPlanData(promoteActionPlanDataITO, promoteActionPlanDataOTO);

		promoteActionFacade.modifyPromoteActionPlanData(promoteActionPlanDataITO);

		return aPromoteActionVersionId;
	}

	protected void modifyPlanData(
			BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO,
			BCiPromoteActionPlanDataOTO aPromoteActionPlanDataOTO) {
	}
}
