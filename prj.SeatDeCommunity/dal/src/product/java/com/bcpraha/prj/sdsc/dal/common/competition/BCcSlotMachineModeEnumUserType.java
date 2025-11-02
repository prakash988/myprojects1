package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSlotMachineModeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the slot machine mode type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1494 $
 * @date 16.12.2010 16:41:39
 */
public class BCcSlotMachineModeEnumUserType extends BCcCommonEnumUserType<BCnSlotMachineMode> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcSlotMachineModeEnumUserType";

	/**
	 * Constructs {@link BCcSlotMachineModeEnumUserType}
	 */
	public BCcSlotMachineModeEnumUserType() {
		super(BCnSlotMachineMode.class);
	}

}
