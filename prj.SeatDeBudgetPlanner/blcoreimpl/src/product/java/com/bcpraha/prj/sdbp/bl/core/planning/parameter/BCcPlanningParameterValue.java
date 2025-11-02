package com.bcpraha.prj.sdbp.bl.core.planning.parameter;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;

/**
 * <p>
 * Title: {@link BCcPlanningParameterValue}
 * </p>
 * <p>
 * Description: Planning Parameter Value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.09.2021 14:20
 */
public class BCcPlanningParameterValue implements BCiPlanningParameter.BCiPlanningParameterValue {

	private final int value;
	private final BCnPlanningParameterDefinitionType planningParameterDefinitionType;
	private final BCcDataId planningParameterId;
	private final List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> corrections;

	/**
	 * Instantiates a new planning parameter value.
	 *
	 * @param aValue the value
	 * @param aPlanningParameterDefinitionType the type
	 * @param aPlanningParameterId the parameter id
	 * @param aCorrections the corrections
	 */
	public BCcPlanningParameterValue(
			int aValue,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId,
			List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> aCorrections) {
		value = aValue;
		planningParameterDefinitionType = aPlanningParameterDefinitionType;
		planningParameterId = aPlanningParameterId;
		corrections = aCorrections;
	}

	@Override
	public int getValue() {
		return value;
	}

	@Override
	public BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType() {
		return planningParameterDefinitionType;
	}

	@Override
	public BCcDataId getPlanningParameterId() {
		return planningParameterId;
	}

	@Override
	public List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> getCorrectionList() {
		return corrections;
	}
}
