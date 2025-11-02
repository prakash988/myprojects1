package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarBonusApplicationPaymentTypeEnumUserType}</p>
 * <p>Description: User type for car bonus application payment type enum</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 14.3.2019 21:01:39
 */
public class BCcCarBonusApplicationPaymentTypeEnumUserType extends BCcCommonEnumUserType<BCnCarBonusApplicationPaymentType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationPaymentTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarBonusApplicationPaymentTypeEnumUserType}
	 */
	public BCcCarBonusApplicationPaymentTypeEnumUserType() {
		super(BCnCarBonusApplicationPaymentType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
