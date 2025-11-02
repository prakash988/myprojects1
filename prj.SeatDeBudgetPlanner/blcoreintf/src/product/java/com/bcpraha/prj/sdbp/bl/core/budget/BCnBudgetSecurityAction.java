package com.bcpraha.prj.sdbp.bl.core.budget;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnBudgetSecurityAction}
 * </p>
 * <p>
 * Description: Budget security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.1.2020 18:29
 */
public enum BCnBudgetSecurityAction implements BCiSecurityAction {

	/* BASELINE BUDGET */

	VIEW_BASELINE_BUDGET_OVERVIEW,
	VIEW_BASELINE_BUDGET_LIST,
	EXPORT_BASELINE_BUDGET_LIST,

	VIEW_BASELINE_BUDGET,
	CREATE_BASELINE_BUDGET,
	CREATE_BASELINE_BUDGET_VERSION,
	COPY_BASELINE_BUDGET,
	MODIFY_BASELINE_BUDGET,
	DELETE_BASELINE_BUDGET,
	GENERATE_BASELINE_BUDGET_PLAN_TEMPLATE,
	DOWNLOAD_BASELINE_BUDGET_DOCUMENT,

	/* BUDGET ANALYSIS */

	VIEW_BUDGET_ANALYSIS_OVERVIEW,
	VIEW_BUDGET_ANALYSIS_LIST,
	EXPORT_BUDGET_ANALYSIS_LIST,

	VIEW_BUDGET_ANALYSIS,
	CREATE_BUDGET_ANALYSIS,
	MODIFY_BUDGET_ANALYSIS,
	DELETE_BUDGET_ANALYSIS,

	MODIFY_BUDGET_ANALYSIS_PROMOTE_ACTIONS,
	CALCULATE_BUDGET_ANALYSIS

}