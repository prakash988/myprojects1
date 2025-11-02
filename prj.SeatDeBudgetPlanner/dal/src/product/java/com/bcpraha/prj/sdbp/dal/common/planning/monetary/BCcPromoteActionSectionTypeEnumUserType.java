package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionSectionTypeEnumUserType}
 * </p>
 * <p>
 * Description: Promote action section type enum user type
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
public class BCcPromoteActionSectionTypeEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionSectionType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionTypeEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionSectionTypeEnumUserType}
	 */
	public BCcPromoteActionSectionTypeEnumUserType() {
		super(BCnPromoteActionSectionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
