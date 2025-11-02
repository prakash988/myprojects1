package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.workflow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionFacade;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCsPromoteActionPlanWorkflowTestHelper}
 * </p>
 * <p>
 * Description: Promote Action Plan Workflow Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.03.2020 13:08
 */
@Component
public final class BCsPromoteActionPlanWorkflowTestHelper {

	private static BCiDaoManager daoManager;
	private static BCiPromoteActionFacade promoteActionFacade;

	private BCsPromoteActionPlanWorkflowTestHelper() {
	}

	/**
	 * @param aDaoManager dao manager
	 */
	@Autowired
	public void setDaoManager(BCiDaoManager aDaoManager) {
		daoManager = aDaoManager;
	}

	/**
	 * @param aPromoteActionFacade session facade
	 */
	@Autowired
	public void setPromoteActionFacade(BCiPromoteActionFacade aPromoteActionFacade) {
		promoteActionFacade = aPromoteActionFacade;
	}

	/**
	 * @return dao manager
	 */
	public static BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * @return session facade
	 */
	public static BCiPromoteActionFacade getPromoteActionFacade() {
		return promoteActionFacade;
	}
}
