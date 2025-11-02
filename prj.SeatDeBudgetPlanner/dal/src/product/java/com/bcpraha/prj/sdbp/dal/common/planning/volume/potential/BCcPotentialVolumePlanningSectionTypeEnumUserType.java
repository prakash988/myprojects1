package com.bcpraha.prj.sdbp.dal.common.planning.volume.potential;

import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSectionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningSectionTypeEnumUserType}
 * </p>
 * <p>
 * Description: Potential volume planning section type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2021 12:19
 */
public class BCcPotentialVolumePlanningSectionTypeEnumUserType extends BCcCommonEnumUserType<BCnPotentialVolumePlanningSectionType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.volume.potential.BCcPotentialVolumePlanningSectionTypeEnumUserType";

	/**
	 * Constructs {@link BCcPotentialVolumePlanningSectionTypeEnumUserType}
	 */
	public BCcPotentialVolumePlanningSectionTypeEnumUserType() {
		super(BCnPotentialVolumePlanningSectionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}