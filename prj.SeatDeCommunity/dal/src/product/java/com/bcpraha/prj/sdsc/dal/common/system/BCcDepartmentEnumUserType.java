package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcDepartmentEnumUserType}
 * </p>
 * <p>
 * Description: User type for department enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 17 $
 * @date 3.2.2013 16:09:39
 */
public class BCcDepartmentEnumUserType extends BCcCommonEnumUserType<BCnDepartment> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcDepartmentEnumUserType";

	/**
	 * Constructs {@link BCcDepartmentEnumUserType}
	 */
	public BCcDepartmentEnumUserType() {
		super(BCnDepartment.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
