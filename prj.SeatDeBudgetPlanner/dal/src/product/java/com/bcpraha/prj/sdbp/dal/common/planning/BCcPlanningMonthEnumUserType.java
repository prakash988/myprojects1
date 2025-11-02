package com.bcpraha.prj.sdbp.dal.common.planning;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPlanningMonthEnumUserType}
 * </p>
 * <p>
 * Description: Planning month user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 21.02.2020 15:04
 */
public class BCcPlanningMonthEnumUserType extends BCcCommonEnumUserType<BCnPlanningMonth> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningMonthEnumUserType";

	/**
	 * Constructs {@link BCcPlanningMonthEnumUserType}
	 */
	public BCcPlanningMonthEnumUserType() {
		super(BCnPlanningMonth.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
