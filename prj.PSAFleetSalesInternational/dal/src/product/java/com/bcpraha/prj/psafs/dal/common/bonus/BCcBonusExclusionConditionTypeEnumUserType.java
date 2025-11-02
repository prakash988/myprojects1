package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusExclusionConditionTypeEnumUserType}
 * </p>
 * <p>
 * Description: Bonus exclusion condition type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:08
 */
public class BCcBonusExclusionConditionTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusExclusionConditionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusExclusionConditionTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusExclusionConditionTypeEnumUserType}
	 */
	public BCcBonusExclusionConditionTypeEnumUserType() {
		super(BCnBonusExclusionConditionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
