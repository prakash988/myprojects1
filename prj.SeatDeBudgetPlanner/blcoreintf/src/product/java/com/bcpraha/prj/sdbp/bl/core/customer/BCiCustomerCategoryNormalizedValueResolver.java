package com.bcpraha.prj.sdbp.bl.core.customer;

import com.bcpraha.prj.sdbp.bl.common.customer.BCiCustomerCategoryInfo;

/**
 * <p>
 * Title: {@link BCiCustomerCategoryNormalizedValueResolver}
 * </p>
 * <p>
 * Description: Customer category normalized value resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.10.2021 17:45
 */
public interface BCiCustomerCategoryNormalizedValueResolver<S> {

	/**
	 * Resolves value
	 *
	 * @param aCustomerCategoryInfo customer category info
	 * @param aIsActiveCustomerCategory is part of active structure
	 * @return value
	 */
	S resolveValue(BCiCustomerCategoryInfo aCustomerCategoryInfo, boolean aIsActiveCustomerCategory);

}
