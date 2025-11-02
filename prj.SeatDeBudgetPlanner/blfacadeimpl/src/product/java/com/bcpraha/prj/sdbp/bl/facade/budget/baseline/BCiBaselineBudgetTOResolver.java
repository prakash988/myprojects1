package com.bcpraha.prj.sdbp.bl.facade.budget.baseline;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanTemplateReportDataOTO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetItemEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetTOResolver}
 * </p>
 * <p>
 * Description: The baseline budget TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.03.2021 20:32
 */
public interface BCiBaselineBudgetTOResolver {

	/**
	 * @param aPlanningYearEO planning year EO
	 * @param aCustomerCategoryStructureEO customer category structure EO
	 * @param aCarModelSetEO car model set EO
	 * @param aCarBrand car brand
	 * @param aBaselineBudgetEO baseline budget EO
	 * @return baseline budget plan data OTO
	 */
	BCiBaselineBudgetPlanDataOTO resolveBaselineBudgetPlanData(
			BCcPlanningYearEO aPlanningYearEO,
			BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO,
			BCcCarModelSetEO aCarModelSetEO,
			BCnCarBrand aCarBrand,
			BCcBaselineBudgetEO aBaselineBudgetEO);

	/**
	 * @param aBaselineBudgetId baseline budget id
	 * @return baseline budget plan data OTO
	 */
	BCiBaselineBudgetPlanTemplateReportDataOTO resolveBaselineBudgetPlanTemplateReportData(BCcDataId aBaselineBudgetId);

	/**
	 * Updates {@link BCcBaselineBudgetItemEO} of the given baseline budget EO according to the document uploaded for the given EO
	 *
	 * @param aBaselineBudgetEO baseline budget EO
	 */
	void updateBaselineBudgetPlanData(BCcBaselineBudgetEO aBaselineBudgetEO);

}
