package com.bcpraha.prj.psafs.dal.common.bonus;

import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBonusPaymentScheduleTypeEnumUserType}
 * </p>
 * <p>
 * Description: bonus payment schedule type enum user type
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
public class BCcBonusPaymentScheduleTypeEnumUserType extends BCcCommonEnumUserType<BCnBonusPaymentScheduleType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPaymentScheduleTypeEnumUserType";

	/**
	 * Constructs {@link BCcBonusPaymentScheduleTypeEnumUserType}
	 */
	public BCcBonusPaymentScheduleTypeEnumUserType() {
		super(BCnBonusPaymentScheduleType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}