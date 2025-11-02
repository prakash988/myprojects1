package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarBonusApplicationFaultTypeEnumUserType}</p>
 * <p>Description: User type for car bonus application fault type enum</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 14.3.2019 21:01:39
 */
public class BCcCarBonusApplicationFaultTypeEnumUserType extends BCcCommonEnumUserType<BCnCarBonusApplicationFaultType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationFaultTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarBonusApplicationFaultTypeEnumUserType}
	 */
	public BCcCarBonusApplicationFaultTypeEnumUserType() {
		super(BCnCarBonusApplicationFaultType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
