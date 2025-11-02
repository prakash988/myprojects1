package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSlotMachinePeriodStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for the slot machine period state type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1494 $
 * @date 5.10.2017 20:51:39
 */
public class BCcSlotMachinePeriodStateEnumUserType extends BCcCommonEnumUserType<BCnSlotMachinePeriodState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcSlotMachinePeriodStateEnumUserType";

	/**
	 * Constructs {@link BCcSlotMachinePeriodStateEnumUserType}
	 */
	public BCcSlotMachinePeriodStateEnumUserType() {
		super(BCnSlotMachinePeriodState.class);
	}

}
