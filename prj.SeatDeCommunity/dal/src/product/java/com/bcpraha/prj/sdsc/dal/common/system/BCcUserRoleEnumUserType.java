package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcUserRoleEnumUserType}
 * </p>
 * <p>
 * Description: User type for user role enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 17 $
 */
public class BCcUserRoleEnumUserType extends BCcCommonEnumUserType<BCnUserRole> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcUserRoleEnumUserType";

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
