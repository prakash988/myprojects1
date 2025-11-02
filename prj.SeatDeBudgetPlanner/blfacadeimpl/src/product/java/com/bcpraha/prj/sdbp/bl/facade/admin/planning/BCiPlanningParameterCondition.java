package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiPlanningParameterCondition}
 * </p>
 * <p>
 * Description: Planning parameter condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2021 15:12
 */
public interface BCiPlanningParameterCondition {

	/**
	 * @return transport planning parameter id
	 */
	BCcDataId getTransportPlanningParameterId();

	/**
	 * @return stock planning parameter id
	 */
	BCcDataId getStockPlanningParameterId();

	/**
	 * @return correction planning parameter id
	 */
	BCcDataId getCorrectionPlanningParameterId();

}
