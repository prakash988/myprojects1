package com.bcpraha.prj.sdbp.dal.common.planning.parameter;

import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPlanningParameterDiscriminatorEnumUserType}
 * </p>
 * <p>
 * Description: Planning parameter type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.05.2021 15:30
 */
public class BCcPlanningParameterTypeEnumUserType extends BCcCommonEnumUserType<BCnPlanningParameterType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterTypeEnumUserType";

	/**
	 * Constructs {@link BCcPlanningParameterTypeEnumUserType}
	 */
	public BCcPlanningParameterTypeEnumUserType() {
		super(BCnPlanningParameterType.class);
	}

}
