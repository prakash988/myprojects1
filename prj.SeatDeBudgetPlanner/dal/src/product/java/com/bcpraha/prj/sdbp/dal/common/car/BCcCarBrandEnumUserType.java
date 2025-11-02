package com.bcpraha.prj.sdbp.dal.common.car;

import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarBrandEnumUserType}
 * </p>
 * <p>
 * Description: teh car brand enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.02.2020 16:00
 */
public class BCcCarBrandEnumUserType extends BCcCommonEnumUserType<BCnCarBrand> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.car.BCcCarBrandEnumUserType";

	/**
	 * Constructs {@link BCcCarBrandEnumUserType}
	 */
	public BCcCarBrandEnumUserType() {
		super(BCnCarBrand.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
