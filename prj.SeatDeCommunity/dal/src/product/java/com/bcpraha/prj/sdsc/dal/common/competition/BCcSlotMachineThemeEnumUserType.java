package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineTheme;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSlotMachineThemeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the slot machine theme type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/24/2020 1:57 PM
 */
public class BCcSlotMachineThemeEnumUserType extends BCcCommonEnumUserType<BCnSlotMachineTheme> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcSlotMachineThemeEnumUserType";

	/**
	 * Constructs {@link BCcCommonEnumUserType}
	 */
	public BCcSlotMachineThemeEnumUserType() {
		super(BCnSlotMachineTheme.class);
	}
}
