package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPeriodStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for the spinning wheel period state type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 19.07.2024 17:01
 */
public class BCcSpinningWheelPeriodStateEnumUserType extends BCcCommonEnumUserType<BCnSpinningWheelPeriodState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcSpinningWheelPeriodStateEnumUserType";

	/**
	 * Constructs {@link BCcSpinningWheelPeriodStateEnumUserType}
	 */
	public BCcSpinningWheelPeriodStateEnumUserType() {
		super(BCnSpinningWheelPeriodState.class);
	}
}
