package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcApplicationModuleEnumUserType}
 * </p>
 * <p>
 * Description: User type for application module enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.10.2016 19:36:39
 * @version $Rev: 17 $
 */
public class BCcApplicationModuleEnumUserType extends BCcCommonEnumUserType<BCnApplicationModule> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcApplicationModuleEnumUserType";

	/**
	 * Constructs {@link BCcApplicationModuleEnumUserType}
	 */
	public BCcApplicationModuleEnumUserType() {
		super(BCnApplicationModule.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
