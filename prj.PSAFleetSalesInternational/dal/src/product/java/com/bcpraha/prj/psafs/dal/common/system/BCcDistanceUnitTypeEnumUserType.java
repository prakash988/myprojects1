package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnDistanceUnitType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcDistanceUnitTypeEnumUserType}</p>
 * <p>Description: User type for the distance unit type enum</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 7.6.2021 23:03:39
 */
public class BCcDistanceUnitTypeEnumUserType extends BCcCommonEnumUserType<BCnDistanceUnitType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcDistanceUnitTypeEnumUserType";

	/**
	 * Constructs {@link BCcDistanceUnitTypeEnumUserType}
	 */
	public BCcDistanceUnitTypeEnumUserType() {
		super(BCnDistanceUnitType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
