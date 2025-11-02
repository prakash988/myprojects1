package com.bcpraha.prj.sdbp.dal.common.planning;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPlanningSheetStateEnumUserType}
 * </p>
 * <p>
 * Description: Planning sheet state user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/1/2019 9:18 AM
 */
public class BCcPlanningSheetStateEnumUserType extends BCcCommonEnumUserType<BCnPlanningSheetState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningSheetStateEnumUserType";

	/**
	 * Constructs {@link BCcPlanningSheetStateEnumUserType}
	 */
	public BCcPlanningSheetStateEnumUserType() {
		super(BCnPlanningSheetState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
