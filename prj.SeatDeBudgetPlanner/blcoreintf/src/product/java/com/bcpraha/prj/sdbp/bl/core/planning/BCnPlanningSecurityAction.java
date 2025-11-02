package com.bcpraha.prj.sdbp.bl.core.planning;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnPlanningSecurityAction}
 * </p>
 * <p>
 * Description: Planning security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.08.2021 15:39
 */
public enum BCnPlanningSecurityAction implements BCiSecurityAction {

	VIEW_PLANNING_DATA,
	CREATE_PLANNING_YEAR,

	CREATE_MONTHLY_PLANNING_INSTRUMENT_INPUT,
	MODIFY_MONTHLY_PLANNING_INSTRUMENT_INPUT,

	CREATE_FORECAST_PLANNING_INSTRUMENT_INPUT,
	MODIFY_FORECAST_PLANNING_INSTRUMENT_INPUT,

	TOGGLE_PLANNING_SHEET_FAVOURITE_FLAG,
	VISIT_PLANNING_SHEET

}
