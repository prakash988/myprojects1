package com.bcpraha.prj.sdbp.dal.common.car;

import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFuelType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarFuelTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the car fuel type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/31/2021 6:04 PM
 */
public class BCcCarFuelTypeEnumUserType extends BCcCommonEnumUserType<BCnCarFuelType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.car.BCcCarFuelTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarFuelTypeEnumUserType}
	 */
	public BCcCarFuelTypeEnumUserType() {
		super(BCnCarFuelType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
