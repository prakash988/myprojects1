package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarModelOptionTypeEnumUserType}
 * </p>
 * <p>
 * Description: car model option type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2021 12:16 PM
 */
public class BCcCarModelOptionTypeEnumUserType extends BCcCommonEnumUserType<BCnCarModelOptionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarModelOptionTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarModelOptionTypeEnumUserType}
	 */
	public BCcCarModelOptionTypeEnumUserType() {
		super(BCnCarModelOptionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}