package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationAdvertisingSubsidyState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType}</p>
 * <p>Description: User type for car bonus application advertising subsidy state enum</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 27.3.2019 21:44:39
 */
public class BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType
		extends BCcCommonEnumUserType<BCnCarBonusApplicationAdvertisingSubsidyState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType";

	/**
	 * Constructs {@link BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType}
	 */
	public BCcCarBonusApplicationAdvertisingSubsidyStateEnumUserType() {
		super(BCnCarBonusApplicationAdvertisingSubsidyState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
