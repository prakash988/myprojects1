package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.parser;

import java.io.InputStream;

import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionBudgetPlanDataITO;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanParser}
 * </p>
 * <p>
 * Description: Promote Action Plan Parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.02.2020 12:06
 */
public interface BCiPromoteActionBudgetPlanParser {

	/**
	 * @param aInputStream the input stream
	 * @return Promote Action Plan Data
	 */
	BCiPromoteActionBudgetPlanDataITO parse(InputStream aInputStream);
}
