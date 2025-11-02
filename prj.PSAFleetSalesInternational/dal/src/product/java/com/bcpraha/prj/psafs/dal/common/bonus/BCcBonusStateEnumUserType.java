package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusStateEnumUserType}
 * </p>
 * <p>
 * Description: bonus state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:35 PM
 */
public class BCcBonusStateEnumUserType extends BCcCommonEnumUserType<BCnBonusState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusStateEnumUserType";

	/**
	 * Constructs {@link BCcBonusStateEnumUserType}
	 */
	public BCcBonusStateEnumUserType() {
		super(BCnBonusState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}