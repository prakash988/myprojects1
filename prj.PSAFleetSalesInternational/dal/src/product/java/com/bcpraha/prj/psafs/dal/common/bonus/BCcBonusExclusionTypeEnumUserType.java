package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusExclusionTypeEnumUserType}
 * </p>
 * <p>
 * Description: Bonus exclusion type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:00
 */
public class BCcBonusExclusionTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusExclusionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusExclusionTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusExclusionTypeEnumUserType}
	 */
	public BCcBonusExclusionTypeEnumUserType() {
		super(BCnBonusExclusionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
