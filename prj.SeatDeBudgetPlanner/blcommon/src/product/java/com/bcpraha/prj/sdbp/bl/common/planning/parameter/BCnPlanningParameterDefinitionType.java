package com.bcpraha.prj.sdbp.bl.common.planning.parameter;

import com.bcpraha.common.common.enums.annotation.PlEnum;

/**
 * <p>
 * Title: {@link BCnPlanningParameterDefinitionType}
 * </p>
 * <p>
 * Description: Planning parameter definition type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2021 20:49
 */
@PlEnum(generateConstants = true)
public enum BCnPlanningParameterDefinitionType {

	TRANSPORT, STOCK, CORRECTION

}
