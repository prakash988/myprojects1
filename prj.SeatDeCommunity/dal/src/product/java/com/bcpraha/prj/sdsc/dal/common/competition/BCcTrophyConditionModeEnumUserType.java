package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophyConditionMode;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcTrophyConditionModeEnumUserType}</p>
 * <p>Description: User type for trophy condition mode enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 20.2.2013 17:36:39
 * @version $Rev: 2025 $
 *
 */
public class BCcTrophyConditionModeEnumUserType extends BCcCommonEnumUserType<BCnTrophyConditionMode> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophyConditionModeEnumUserType";

	/**
	 * Constructs {@link BCcTrophyConditionModeEnumUserType}
	 */
	public BCcTrophyConditionModeEnumUserType() {
		super(BCnTrophyConditionMode.class);
	}

}
