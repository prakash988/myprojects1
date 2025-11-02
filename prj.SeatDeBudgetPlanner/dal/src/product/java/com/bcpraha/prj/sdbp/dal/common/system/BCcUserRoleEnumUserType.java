package com.bcpraha.prj.sdbp.dal.common.system;

import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcUserRoleEnumUserType}
 * </p>
 * <p>
 * Description: User type for user role enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.07.2019 10:00
 */
public class BCcUserRoleEnumUserType extends BCcCommonEnumUserType<BCnUserRole> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.system.BCcUserRoleEnumUserType";

	/**
	 * Constructs {@link BCcUserRoleEnumUserType}
	 */
	public BCcUserRoleEnumUserType() {
		super(BCnUserRole.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
