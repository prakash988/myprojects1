package com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcExternalApplicationStateEnumUserType}
 * </p>
 * <p>
 * Description: External action type user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.4.2020 22:00
 */
public class BCcExternalApplicationStateEnumUserType extends BCcCommonEnumUserType<BCnExternalApplicationState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalApplicationStateEnumUserType";

	/**
	 * Constructs {@link BCcExternalApplicationStateEnumUserType}
	 */
	public BCcExternalApplicationStateEnumUserType() {
		super(BCnExternalApplicationState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
