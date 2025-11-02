package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionVersionStateEnumUserType}
 * </p>
 * <p>
 * Description: Promote action version state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.02.2020 23:47
 */
public class BCcPromoteActionVersionStateEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionVersionState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionVersionStateEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionVersionStateEnumUserType}
	 */
	public BCcPromoteActionVersionStateEnumUserType() {
		super(BCnPromoteActionVersionState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
