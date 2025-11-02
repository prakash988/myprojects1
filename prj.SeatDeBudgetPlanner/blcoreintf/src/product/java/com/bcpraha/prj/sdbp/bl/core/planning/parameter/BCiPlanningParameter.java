package com.bcpraha.prj.sdbp.bl.core.planning.parameter;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;

/**
 * <p>
 * Title: {@link BCiPlanningParameter}
 * </p>
 * <p>
 * Description: The planning parameter data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 2:40 PM
 */
public interface BCiPlanningParameter {

	/* Stock Planning Parameter */

	/**
	 * @return stock in days
	 */
	BCiPlanningParameter.BCiPlanningParameterValue getStockInDays();

	/* Transport Planning Parameter */

	/**
	 * @return transit in days
	 */
	BCiPlanningParameter.BCiPlanningParameterValue getTransitInDays();

	/**
	 * @return transship in days
	 */
	BCiPlanningParameter.BCiPlanningParameterValue getTransshipInDays();

	/**
	 * @return transit to dealer in days
	 */
	BCiPlanningParameter.BCiPlanningParameterValue getTransitToDealerInDays();

	interface BCiPlanningParameterValue {

		/**
		 * @return planning parameter id
		 */
		BCcDataId getPlanningParameterId();

		/**
		 * @return planning parameter definition type
		 */
		BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType();

		/**
		 * @return value
		 */
		int getValue();

		/**
		 * @return correction list
		 */
		List<BCiPlanningParameter.BCiPlanningParameterCorrectionValue> getCorrectionList();

	}

	interface BCiPlanningParameterCorrectionValue {

		/**
		 * @return correction planning parameter id
		 */
		BCcDataId getCorrectionPlanningParameterId();

		/**
		 * @return value
		 */
		int getValue();
	}
}