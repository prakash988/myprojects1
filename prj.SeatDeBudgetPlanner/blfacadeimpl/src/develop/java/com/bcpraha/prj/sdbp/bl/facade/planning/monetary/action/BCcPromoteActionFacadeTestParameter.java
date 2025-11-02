package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.BCiPromoteActionPlanTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc.BCiPromoteActionTocTextBlockTestParameter;

/**
 * <p>
 * Title: {@link BCcPromoteActionFacadeTestParameter}
 * </p>
 * <p>
 * Description: Promote Action Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.07.2019 9:01
 */
public class BCcPromoteActionFacadeTestParameter extends BCcCommonTestParameter implements BCiPromoteActionFacadeTestParameter {

	private final BCiPromoteActionTestParameter promoteActionTestParameter;
	private final BCiPromoteActionPlanTestParameter promoteActionPlanTestParameter;
	private final BCiPromoteActionTocTextBlockTestParameter promoteActionTocTextBlockTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aPromoteActionTestParameter promote action test parameter
	 * @param aPromoteActionPlanTestParameter promote action plan test parameter
	 * @param aPromoteActionTocTextBlockTestParameter promote action toc text block test parameter
	 */
	public BCcPromoteActionFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiPromoteActionTestParameter aPromoteActionTestParameter,
			BCiPromoteActionPlanTestParameter aPromoteActionPlanTestParameter,
			BCiPromoteActionTocTextBlockTestParameter aPromoteActionTocTextBlockTestParameter) {
		super(aUserTestParameter);
		promoteActionTestParameter = aPromoteActionTestParameter;
		promoteActionPlanTestParameter = aPromoteActionPlanTestParameter;
		promoteActionTocTextBlockTestParameter = aPromoteActionTocTextBlockTestParameter;
	}

	@Override
	public BCiPromoteActionTestParameter getPromoteActionTestParameter() {
		return promoteActionTestParameter;
	}

	@Override
	public BCiPromoteActionPlanTestParameter getPromoteActionPlanTestParameter() {
		return promoteActionPlanTestParameter;
	}

	@Override
	public BCiPromoteActionTocTextBlockTestParameter getPromoteActionTocTextBlockTestParameter() {
		return promoteActionTocTextBlockTestParameter;
	}
}
