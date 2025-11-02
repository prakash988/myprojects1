package com.bcpraha.prj.sdbp.bl.core.budget;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiBudgetCoreService}
 * </p>
 * <p>
 * Description: Busget Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 30.10.2023 13:45
 */
public interface BCiBudgetCoreService {

	/**
	 * Generates baseline budget contexts for customer category structure
	 *
	 * @param aCustomerCategoryStructureId customer category structure id
	 */
	void generateBaselineBudgetContextsForCustomerCategoryStructure(BCcDataId aCustomerCategoryStructureId);

	/**
	 * Generates baseline budget context for planning year
	 *
	 * @param aPlanningYearId planning year id
	 */
	void generateBaselineBudgetContextsForPlanningYear(BCcDataId aPlanningYearId);

}
