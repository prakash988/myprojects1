package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiPlanningParameterFacadeTestParameter}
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
 * @date 13.05.2021 14:30
 */
public interface BCiPlanningParameterFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets transport planning parameter test parameter.
	 *
	 * @return the transport planning parameter test parameter
	 */
	BCiTransportPlanningParameterTestParameter getTransportPlanningParameterTestParameter();

	/**
	 * Gets stock planning parameter test parameter.
	 *
	 * @return the stock planning parameter test parameter
	 */
	BCiStockPlanningParameterTestParameter getStockPlanningParameterTestParameter();

	/**
	 * Gets correction planning parameter test parameter.
	 *
	 * @return the correction planning parameter test parameter
	 */
	BCiCorrectionPlanningParameterTestParameter getCorrectionPlanningParameterTestParameter();

}
