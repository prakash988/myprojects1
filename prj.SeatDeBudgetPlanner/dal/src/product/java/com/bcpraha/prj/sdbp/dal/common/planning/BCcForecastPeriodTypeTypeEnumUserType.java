package com.bcpraha.prj.sdbp.dal.common.planning;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcForecastPeriodTypeTypeEnumUserType}
 * </p>
 * <p>
 * Description: Data source type user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2019 9:04
 */
public class BCcForecastPeriodTypeTypeEnumUserType extends BCcCommonEnumUserType<BCnForecastPeriodType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.BCcForecastPeriodTypeTypeEnumUserType";

	/**
	 * Constructs {@link BCcForecastPeriodTypeTypeEnumUserType}
	 */
	public BCcForecastPeriodTypeTypeEnumUserType() {
		super(BCnForecastPeriodType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
