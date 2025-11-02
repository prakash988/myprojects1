package com.bcpraha.prj.sdbp.dal.common.planning.parameter;

import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPlanningParameterDiscriminatorEnumUserType}
 * </p>
 * <p>
 * Description: Planning parameter discriminator enum type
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
public class BCcPlanningParameterDiscriminatorEnumUserType extends BCcCommonEnumUserType<BCnPlanningParameterDiscriminator> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.parameter.BCcPlanningParameterDiscriminatorEnumUserType";

	/**
	 * Constructs {@link BCcPlanningParameterDiscriminatorEnumUserType}
	 */
	public BCcPlanningParameterDiscriminatorEnumUserType() {
		super(BCnPlanningParameterDiscriminator.class);
	}

}
