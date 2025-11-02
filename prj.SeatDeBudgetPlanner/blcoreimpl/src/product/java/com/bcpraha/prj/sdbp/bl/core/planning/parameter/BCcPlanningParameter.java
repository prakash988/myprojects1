package com.bcpraha.prj.sdbp.bl.core.planning.parameter;

/**
 * <p>
 * Title: {@link BCcPlanningParameter}
 * </p>
 * <p>
 * Description: Planning Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.09.2021 14:25
 */
public class BCcPlanningParameter implements BCiPlanningParameter {

	private final BCiPlanningParameterValue stockInDays;
	private final BCiPlanningParameterValue transitInDays;
	private final BCiPlanningParameterValue transshipInDays;
	private final BCiPlanningParameterValue transitToDealerInDays;

	/**
	 * @param aStockInDays stock in days
	 * @param aTransitInDays transit in days
	 * @param aTransshipInDays transship in days
	 * @param aTransitToDealerInDays transit to dealer in days
	 */
	public BCcPlanningParameter(
			BCiPlanningParameterValue aStockInDays,
			BCiPlanningParameterValue aTransitInDays,
			BCiPlanningParameterValue aTransshipInDays,
			BCiPlanningParameterValue aTransitToDealerInDays) {

		stockInDays = aStockInDays;
		transitInDays = aTransitInDays;
		transshipInDays = aTransshipInDays;
		transitToDealerInDays = aTransitToDealerInDays;
	}

	@Override
	public BCiPlanningParameterValue getStockInDays() {
		return stockInDays;
	}

	@Override
	public BCiPlanningParameterValue getTransitInDays() {
		return transitInDays;
	}

	@Override
	public BCiPlanningParameterValue getTransshipInDays() {
		return transshipInDays;
	}

	@Override
	public BCiPlanningParameterValue getTransitToDealerInDays() {
		return transitToDealerInDays;
	}
}
