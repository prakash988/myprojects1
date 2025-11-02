package com.bcpraha.prj.sdsc.dal.common.sale;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarBrandEnumUserType}
 * </p>
 * <p>
 * Description: Car brand enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2023 11:11
 */
public class BCcCarBrandEnumUserType extends BCcCommonEnumUserType<BCnCarBrand> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.sale.BCcCarBrandEnumUserType";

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
