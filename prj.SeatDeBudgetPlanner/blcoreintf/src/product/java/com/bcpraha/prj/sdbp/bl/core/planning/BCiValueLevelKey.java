package com.bcpraha.prj.sdbp.bl.core.planning;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiValueLevelKey}
 * </p>
 * <p>
 * Description: Value level key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2020 17:04
 */
public interface BCiValueLevelKey {

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

}
