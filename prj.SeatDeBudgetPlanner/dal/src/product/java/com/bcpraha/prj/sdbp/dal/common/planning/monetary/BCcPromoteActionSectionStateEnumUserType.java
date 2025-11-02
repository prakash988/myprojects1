package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionSectionStateEnumUserType}
 * </p>
 * <p>
 * Description: Promote action section state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:47
 */
public class BCcPromoteActionSectionStateEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionSectionState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionStateEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionSectionStateEnumUserType}
	 */
	public BCcPromoteActionSectionStateEnumUserType() {
		super(BCnPromoteActionSectionState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
