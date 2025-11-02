package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcUserStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for user state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 17 $
 * @date 15.10.2018 21:19:39
 */
public class BCcUserStateEnumUserType extends BCcCommonEnumUserType<BCnUserState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcUserStateEnumUserType";

	/**
	 * Constructs {@link BCcUserStateEnumUserType}
	 */
	public BCcUserStateEnumUserType() {
		super(BCnUserState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
