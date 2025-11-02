package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionCarBrandEnumUserType}
 * </p>
 * <p>
 * Description: Promote Action Car Brand Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.05.2020 13:26
 */
public class BCcPromoteActionCarBrandEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionCarBrand> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionCarBrandEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionCarBrandEnumUserType}
	 */
	public BCcPromoteActionCarBrandEnumUserType() {
		super(BCnPromoteActionCarBrand.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
