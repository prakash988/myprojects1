package com.bcpraha.prj.sdbp.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;

/**
 * <p>
 * Title: {@link BCiCalculationFormulaStepOTO}
 * </p>
 * <p>
 * Description: Calculation step OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2021 20:42
 */
@PlTO
public interface BCiCalculationFormulaStepOTO extends BCiOutputDataObject {

	/**
	 * @return planning parameter id
	 */
	BCcDataId getPlanningParameterId();

	/**
	 * @return planning parameter code
	 */
	String getPlanningParameterCode();

	/**
	 * @return planning parameter definition type
	 */
	BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType();

	/**
	 * @return formula step
	 */
	String getFormulaStep();

	/**
	 * @return planning parameter viewing permission level
	 */
	BCnPermissionLevel getPlanningParameterViewingPermissionLevel();

}
