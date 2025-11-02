package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarBonusApplicationFinancingTypeEnumUserType}</p>
 * <p>Description: User type for car bonus application financing type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 15.12.2018 21:24:39
 * @version $Rev: 170 $
 *
 */
public class BCcCarBonusApplicationFinancingTypeEnumUserType extends BCcCommonEnumUserType<BCnCarBonusApplicationFinancingType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationFinancingTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarBonusApplicationFinancingTypeEnumUserType}
	 */
	public BCcCarBonusApplicationFinancingTypeEnumUserType() {
		super(BCnCarBonusApplicationFinancingType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
