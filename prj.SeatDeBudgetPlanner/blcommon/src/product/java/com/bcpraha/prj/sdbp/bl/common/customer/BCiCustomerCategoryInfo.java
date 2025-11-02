package com.bcpraha.prj.sdbp.bl.common.customer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryInfo}
 * </p>
 * <p>
 * Description: Customer category info
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.06.2021 11:41
 */
public interface BCiCustomerCategoryInfo {

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @return customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * @return customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * @return is channel
	 */
	boolean isChannel();

}
