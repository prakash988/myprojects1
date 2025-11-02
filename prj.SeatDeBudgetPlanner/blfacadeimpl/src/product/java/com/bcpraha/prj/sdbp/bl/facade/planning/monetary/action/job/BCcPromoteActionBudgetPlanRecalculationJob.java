package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdbp.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiExternalActionFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionFacade;

/**
 * <p>
 * Title: {@link BCcPromoteActionBudgetPlanRecalculationJob}
 * </p>
 * <p>
 * Description: Promote Action Budget Plan Recalculation Job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 31.08.2021 13:36
 */
@Service
public class BCcPromoteActionBudgetPlanRecalculationJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiPromoteActionFacade promoteActionFacade;

	@Autowired
	private BCiExternalActionFacade externalActionFacade;

	@Override
	protected void executeJob() {
		promoteActionFacade.updatePromoteActionBudgetPlans();
		externalActionFacade.updateAllExternalActionData();
	}

	@Override
	protected String getJobName() {
		return "Promote Action Budget Plan Recalculation";
	}
}
