package com.bcpraha.prj.sdbp.bl.common.planning;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPlanningItemType}
 * </p>
 * <p>
 * Description: Planning Item Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 30.08.2021 13:13
 */
@PlEnum(generateConstants = true)
public enum BCnPlanningItemType {
	PLANNING_YEAR,
	PLANNING_INSTRUMENT,
	MONTHLY_PLANNING_INSTRUMENT,
	MONTHLY_PLANNING_INSTRUMENT_INPUT,
	FORECAST_PLANNING_INSTRUMENT,
	FORECAST_PLANNING_INSTRUMENT_INPUT,
	PLANNING_SHEET
}
