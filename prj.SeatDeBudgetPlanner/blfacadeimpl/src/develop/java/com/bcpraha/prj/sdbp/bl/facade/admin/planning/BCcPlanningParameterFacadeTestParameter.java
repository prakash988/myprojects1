package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcPlanningParameterFacadeTestParameter}
 * </p>
 * <p>
 * Description: Planning parameter facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 14:34
 */
public class BCcPlanningParameterFacadeTestParameter extends BCcCommonTestParameter implements BCiPlanningParameterFacadeTestParameter {

	private final BCiTransportPlanningParameterTestParameter transportPlanningParameterTestParameter;
	private final BCiStockPlanningParameterTestParameter stockPlanningParameterTestParameter;
	private final BCiCorrectionPlanningParameterTestParameter correctionPlanningParameterTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aTransportPlanningParameterTestParameter parameter
	 * @param aStockPlanningParameterTestParameter parameter
	 * @param aCorrectionPlanningParameterTestParameter parameter
	 */
	public BCcPlanningParameterFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiTransportPlanningParameterTestParameter aTransportPlanningParameterTestParameter,
			BCiStockPlanningParameterTestParameter aStockPlanningParameterTestParameter,
			BCiCorrectionPlanningParameterTestParameter aCorrectionPlanningParameterTestParameter) {
		super(aUserTestParameter);
		transportPlanningParameterTestParameter = aTransportPlanningParameterTestParameter;
		stockPlanningParameterTestParameter = aStockPlanningParameterTestParameter;
		correctionPlanningParameterTestParameter = aCorrectionPlanningParameterTestParameter;
	}

	@Override
	public BCiTransportPlanningParameterTestParameter getTransportPlanningParameterTestParameter() {
		return transportPlanningParameterTestParameter;
	}

	@Override
	public BCiStockPlanningParameterTestParameter getStockPlanningParameterTestParameter() {
		return stockPlanningParameterTestParameter;
	}

	@Override
	public BCiCorrectionPlanningParameterTestParameter getCorrectionPlanningParameterTestParameter() {
		return correctionPlanningParameterTestParameter;
	}

}
