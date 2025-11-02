package com.bcpraha.prj.sdbp.bl.core.planning;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiPlanningCoreService}
 * </p>
 * <p>
 * Description: Planning core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.10.2023 12:18
 */
public interface BCiPlanningCoreService {

	/**
	 * Generates value levels for input customer categories
	 *
	 * @param aCustomerCategoryIdList list of customer category ids
	 */
	void generateValueLevelsForCustomerCategories(List<BCcDataId> aCustomerCategoryIdList);

	/**
	 * Generates value levels for input car models
	 *
	 * @param aCarModelIdList list of car model ids
	 */
	void generateValueLevelsForCarModels(List<BCcDataId> aCarModelIdList);

}
