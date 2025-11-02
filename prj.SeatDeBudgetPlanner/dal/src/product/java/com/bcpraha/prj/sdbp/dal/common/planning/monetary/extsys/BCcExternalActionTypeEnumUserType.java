package com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcExternalActionTypeEnumUserType}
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
public class BCcExternalActionTypeEnumUserType extends BCcCommonEnumUserType<BCnExternalActionType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalActionTypeEnumUserType";

	/**
	 * Constructs {@link BCcExternalActionTypeEnumUserType}
	 */
	public BCcExternalActionTypeEnumUserType() {
		super(BCnExternalActionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
