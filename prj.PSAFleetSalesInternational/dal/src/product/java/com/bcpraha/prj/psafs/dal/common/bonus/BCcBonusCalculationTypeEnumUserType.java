package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusCalculationTypeEnumUserType}
 * </p>
 * <p>
 * Description: bonus calculation type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 2:32 PM
 */
public class BCcBonusCalculationTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusCalculationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusCalculationTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusCalculationTypeEnumUserType}
	 */
	public BCcBonusCalculationTypeEnumUserType() {
		super(BCnBonusCalculationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}