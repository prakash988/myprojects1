package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusPaymentTypeEnumUserType}
 * </p>
 * <p>
 * Description: Bonus payment type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 0:09
 */
public class BCcBonusPaymentTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusPaymentType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusPaymentTypeEnumUserType}
	 */
	public BCcBonusPaymentTypeEnumUserType() {
		super(BCnBonusPaymentType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
