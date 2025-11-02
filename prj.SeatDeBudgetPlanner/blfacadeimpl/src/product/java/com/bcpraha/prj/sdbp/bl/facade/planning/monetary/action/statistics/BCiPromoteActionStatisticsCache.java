package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.util.List;

import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsCache}
 * </p>
 * <p>
 * Description: Statistics data cache
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 5/19/2020 9:07 AM
 */
public interface BCiPromoteActionStatisticsCache {

	/**
	 * @param aCarBrand car brand
	 * @return the list of car model list of the given brand
	 */
	List<BCcCarModelEO> getPromoteActionCarModelList(BCnCarBrand aCarBrand);

	/**
	 * @return the list of effective customer category structure
	 */
	List<BCcEffectiveCustomerCategoryStructureEO> getCustomerCategoryList();
}
