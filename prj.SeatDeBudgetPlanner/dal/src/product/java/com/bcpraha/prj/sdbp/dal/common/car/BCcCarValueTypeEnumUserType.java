package com.bcpraha.prj.sdbp.dal.common.car;

import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarValueTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the car value type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 17 $
 * @date 15.10.2014 16:09:39
 */
public class BCcCarValueTypeEnumUserType extends BCcCommonEnumUserType<BCnCarValueType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.car.BCcCarValueTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarValueTypeEnumUserType}
	 */
	public BCcCarValueTypeEnumUserType() {
		super(BCnCarValueType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
