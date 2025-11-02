package com.bcpraha.prj.sdbp.bl.common.car;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnCarFilterType}
 * </p>
 * <p>
 * Description: Car filter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.10.2021 10:34
 */
@PlEnum(generateConstants = true)
public enum BCnCarFilterType {

	POTENTIAL_VOLUME_PLAN_POTENTIAL_CARS(true, false),
	POTENTIAL_VOLUME_PLAN_ACTUAL_PORTION_CARS(true, false),
	POTENTIAL_VOLUME_PLAN_ACTUAL_CARS(true, false),
	POTENTIAL_VOLUME_PLAN_OVERLAPPING_CARS(true, false),
	POTENTIAL_VOLUME_PLAN_NOT_FITTING_CARS(true, false),

	PLANNING_PARAMETER_AFFECTED_CARS(false, false);

	private final boolean isPotentialVolumePlanRelated;
	private final boolean isPlanningParameterRelated;

	BCnCarFilterType(boolean aIsPotentialVolumePlanRelated, boolean aIsPlanningParameterRelated) {
		isPotentialVolumePlanRelated = aIsPotentialVolumePlanRelated;
		isPlanningParameterRelated = aIsPlanningParameterRelated;
	}

	/**
	 * @return is potential volume plan related
	 */
	public boolean isPotentialVolumePlanRelated() {
		return isPotentialVolumePlanRelated;
	}

	/**
	 * @return is planning parameter related
	 */
	public boolean isPlanningParameterRelated() {
		return isPlanningParameterRelated;
	}
}
