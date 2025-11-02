package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;

/**
 * <p>
 * Title: {@link BCiCustomerSecurityCondition}
 * </p>
 * <p>
 * Description: Customer security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.01.2021 21:34
 */
public interface BCiCustomerSecurityCondition extends BCiGeneralMarketSecurityCondition {

	/**
	 * @return customer care type
	 */
	BCnCustomerCareType getCustomerCareType();

	/**
	 * @return sales area type list
	 */
	List<BCnSalesAreaType> getSalesAreaTypeList();

	/**
	 * @return the customer protocol condition
	 */
	BCiCustomerProtocolCondition getCustomerProtocolCondition();

}
