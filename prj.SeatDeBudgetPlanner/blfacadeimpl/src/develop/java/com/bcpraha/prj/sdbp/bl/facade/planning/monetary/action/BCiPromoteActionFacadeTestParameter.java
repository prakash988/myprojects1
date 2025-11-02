package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan.BCiPromoteActionPlanTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc.BCiPromoteActionTocTextBlockTestParameter;

/**
 * <p>
 * Title: {@link BCiPromoteActionFacadeTestParameter}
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
 * @date 19.07.2019 16:51
 */
public interface BCiPromoteActionFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return promote action test parameter
	 */
	BCiPromoteActionTestParameter getPromoteActionTestParameter();

	/**
	 * @return promote action plan test parameter
	 */
	BCiPromoteActionPlanTestParameter getPromoteActionPlanTestParameter();

	/**
	 * @return toc text block test parameter
	 */
	BCiPromoteActionTocTextBlockTestParameter getPromoteActionTocTextBlockTestParameter();

}
