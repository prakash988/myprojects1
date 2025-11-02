package com.bcpraha.prj.sdbp.dal.common.planning.volume.potential;

import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSheetStateEnumUserType}
 * </p>
 * <p>
 * Description: Potential volume planning sheet state
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:19
 */
public class BCcPotentialVolumePlanningSheetStateEnumUserType extends BCcCommonEnumUserType<BCnPotentialVolumePlanningSheetState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.volume.potential.BCcPotentialVolumePlanningSheetStateEnumUserType";

	/**
	 * Constructs {@link BCcPotentialVolumePlanningSheetStateEnumUserType}
	 */
	public BCcPotentialVolumePlanningSheetStateEnumUserType() {
		super(BCnPotentialVolumePlanningSheetState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}