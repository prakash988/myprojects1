package com.bcpraha.prj.sdbp.bl.facade.planning.common;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;

/**
 * <p>Title: {@link BCiCommonPlanningSheetTOResolver}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:$
 */

public interface BCiCommonPlanningSheetTOResolver<PlanningSheetEO extends BCcPlanningSheetEO, PlanningSheetValueEO extends BCcPlanningSheetCommonValueEO<PlanningSheetEO>, PlanningSheetDataContext extends BCiCommonPlanningSheetDataContext<PlanningSheetEO, PlanningSheetValueEO>> {

	/**
	 * Resolves planning sheet values in map
	 *
	 * @param aPlanningSheetEO Planning sheet
	 * @param aPlanningSheetValueList List with all planning sheet values
	 * @return all planning sheet volume values in map
	 */
	Map<BCnValueContextType, Map<BCcDataId, PlanningSheetValueEO[]>> getPlanningSheetValueMap(
			PlanningSheetEO aPlanningSheetEO,
			List<PlanningSheetValueEO> aPlanningSheetValueList);

	/**
	 * Resolves planning sheet forecast period
	 *
	 * @param aPlanningSheetEO Planning sheet EO
	 * @return Forecast period type, if the planning sheet is connected with any forecast instrument
	 */
	BCnForecastPeriodType getPlanningSheetForecastPeriod(PlanningSheetEO aPlanningSheetEO);

	/**
	 * Resolves planning sheet year
	 *
	 * @param aPlanningSheetEO Planning sheet EO
	 * @return planning sheet year
	 */
	Integer getPlanningSheetYear(PlanningSheetEO aPlanningSheetEO);

	/**
	 * Creates planning sheet data context
	 *
	 * @param aPlanningSheetEO Planning sheet EO
	 * @param aValueContextType Value context type
	 * @return Planning sheet data context
	 */
	PlanningSheetDataContext createPlanningSheetDataContext(
			PlanningSheetEO aPlanningSheetEO,
			BCnValueContextType aValueContextType);

	/**
	 * Resolves set of customer categories where the user can plan
	 *
	 * @param aPlanningSheetEO Planning sheet EO
	 * @return Set of planning customer categories
	 */
	Set<BCcDataId> getPlanningCustomerCategorySet(PlanningSheetEO aPlanningSheetEO);

}
