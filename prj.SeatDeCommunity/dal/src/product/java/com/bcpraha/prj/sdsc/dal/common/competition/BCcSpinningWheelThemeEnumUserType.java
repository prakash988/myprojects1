package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelTheme;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSpinningWheelThemeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the spinning wheel theme type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 19.07.2024 17:05
 */
public class BCcSpinningWheelThemeEnumUserType extends BCcCommonEnumUserType<BCnSpinningWheelTheme> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcSpinningWheelThemeEnumUserType";

	public BCcSpinningWheelThemeEnumUserType() {
		super(BCnSpinningWheelTheme.class);
	}

}
