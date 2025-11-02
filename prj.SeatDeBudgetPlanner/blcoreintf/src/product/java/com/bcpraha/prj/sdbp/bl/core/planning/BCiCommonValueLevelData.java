package com.bcpraha.prj.sdbp.bl.core.planning;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCommonValueLevelData}
 * </p>
 * <p>
 * Description: Common budget item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.06.2020 14:38
 */
public interface BCiCommonValueLevelData {

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @param aCustomerCategoryId customer category id
	 */
	void setCustomerCategoryId(BCcDataId aCustomerCategoryId);

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @param aCarModelId car model id
	 */
	void setCarModelId(BCcDataId aCarModelId);
}
