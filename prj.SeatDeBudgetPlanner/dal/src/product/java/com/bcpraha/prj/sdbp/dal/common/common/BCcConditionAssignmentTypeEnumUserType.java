package com.bcpraha.prj.sdbp.dal.common.common;

import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcConditionAssignmentTypeEnumUserType}
 * </p>
 * <p>
 * Description: Condition assignment type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 13:58
 */
public class BCcConditionAssignmentTypeEnumUserType extends BCcCommonEnumUserType<BCnConditionAssignmentType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.common.BCcConditionAssignmentTypeEnumUserType";

	/**
	 * Constructs {@link BCcValueChangeTypeEnumUserType}
	 */
	public BCcConditionAssignmentTypeEnumUserType() {
		super(BCnConditionAssignmentType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}