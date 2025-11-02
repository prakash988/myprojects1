package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusTypeEnumUserType}
 * </p>
 * <p>
 * Description: bonus type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:24 PM
 */
public class BCcBonusTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusTypeEnumUserType}
	 */
	public BCcBonusTypeEnumUserType() {
		super(BCnBonusType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}