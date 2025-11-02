package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusTripartiteSalesInclusionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusTripartiteSalesInclusionTypeEnumUserType}
 * </p>
 * <p>
 * Description: The bonus tripartite sales inclusion type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.03.2022 18:00:00
 */
public class BCcBonusTripartiteSalesInclusionTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusTripartiteSalesInclusionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusTripartiteSalesInclusionTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusTripartiteSalesInclusionTypeEnumUserType}
	 */
	public BCcBonusTripartiteSalesInclusionTypeEnumUserType() {
		super(BCnBonusTripartiteSalesInclusionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
