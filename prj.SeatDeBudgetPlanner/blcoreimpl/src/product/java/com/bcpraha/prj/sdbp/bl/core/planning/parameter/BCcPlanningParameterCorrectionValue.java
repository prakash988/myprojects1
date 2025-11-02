package com.bcpraha.prj.sdbp.bl.core.planning.parameter;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcPlanningParameterCorrectionValue}
 * </p>
 * <p>
 * Description: Planning Parameter Correction Value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.09.2021 14:22
 */
public class BCcPlanningParameterCorrectionValue implements BCiPlanningParameter.BCiPlanningParameterCorrectionValue {

	private final int value;
	private final BCcDataId planningParameterId;

	/**
	 * Instantiates a new planning parameter correction value.
	 *
	 * @param aValue the value
	 * @param aPlanningParameterId the parameter id
	 */
	public BCcPlanningParameterCorrectionValue(int aValue, BCcDataId aPlanningParameterId) {
		value = aValue;
		planningParameterId = aPlanningParameterId;
	}

	@Override
	public int getValue() {
		return value;
	}

	@Override
	public BCcDataId getCorrectionPlanningParameterId() {
		return planningParameterId;
	}
}
