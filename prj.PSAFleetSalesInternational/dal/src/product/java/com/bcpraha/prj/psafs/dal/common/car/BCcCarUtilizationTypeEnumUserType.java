package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarUtilizationTypeEnumUserType}
 * </p>
 * <p>
 * Description: Car utilization type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.08.2021 12:19
 */
public class BCcCarUtilizationTypeEnumUserType extends BCcCommonEnumUserType<BCnCarUtilizationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarUtilizationTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarUtilizationTypeEnumUserType}
	 */
	public BCcCarUtilizationTypeEnumUserType() {
		super(BCnCarUtilizationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
