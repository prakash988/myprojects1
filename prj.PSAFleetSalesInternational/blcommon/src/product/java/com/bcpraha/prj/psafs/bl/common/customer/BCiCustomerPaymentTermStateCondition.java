package com.bcpraha.prj.psafs.bl.common.customer;

import java.util.Collection;

import com.bcpraha.common.util.datatype.BCcDateRange;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermStateCondition}
 * </p>
 * <p>
 * Description: Customer payment term state collection
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.06.2023 11:06
 */
public interface BCiCustomerPaymentTermStateCondition {

	/**
	 * @return valid since
	 */
	BCcDateRange getValidSince();

	/**
	 * @return valid until
	 */
	BCcDateRange getValidUntil();

	/**
	 * @return customer payment term state collection
	 */
	Collection<BCnCustomerPaymentTermState> getCustomerPaymentTermStateCollection();

}
