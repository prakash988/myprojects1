package com.bcpraha.prj.sdbp.bl.core.car;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCarCoreService}
 * </p>
 * <p>
 * Description: The car core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 4:15 PM
 */
public interface BCiCarCoreService {

	/**
	 * Updates the car state and recalculated the buy back data
	 *
	 * @param aSessionUser The session user
	 * @param aCarId The identifier of the car
	 * @param aPlanningParameterResolver The resolver for planning parameters (optional)
	 */
	void updateCarData(BCiSessionUser aSessionUser, BCcDataId aCarId, BCiPlanningParameterResolver aPlanningParameterResolver);

	/**
	 * Gets calculated car date formulas
	 *
	 * @param aSessionUser The session user
	 * @param aCarId The identifier of the car
	 * @param aPlanningParameterResolver The resolver for planning parameters (optional)
	 * @return calculated car date formulas
	 */
	BCiCalculatedCarDateFormulas getCalculatedCarDateFormulas(
			BCiSessionUser aSessionUser,
			BCcDataId aCarId,
			BCiPlanningParameterResolver aPlanningParameterResolver);

	interface BCiCalculatedCarDateFormulas {

		/**
		 * @return formula
		 */
		BCiCalculatedCarDateFormula getCalculatedTransshipPointArrivalDateFormula();

		/**
		 * @return formula
		 */
		BCiCalculatedCarDateFormula getCalculatedTransshipPointDepartureDateFormula();

		/**
		 * @return formula
		 */
		BCiCalculatedCarDateFormula getCalculatedStockArrivalDateFormula();

		/**
		 * @return formula
		 */
		BCiCalculatedCarDateFormula getCalculatedCustomerDeliveryDateFormula();

	}

	interface BCiCalculatedCarDateFormula {

		/**
		 * @return init value
		 */
		String getInitialValue();

		/**
		 * @return formula step
		 */
		List<BCiCalculatedCarDateFormulaStep> getFormulaStepList();

		/**
		 * @return result value
		 */
		String getResultValue();

	}

	interface BCiCalculatedCarDateFormulaStep {

		/**
		 * @return planning parameter id
		 */
		BCcDataId getPlanningParameterId();

		/**
		 * @return planning parameter definition type
		 */
		BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType();

		/**
		 * @return formula step
		 */
		String getFormulaStep();

	}

}
