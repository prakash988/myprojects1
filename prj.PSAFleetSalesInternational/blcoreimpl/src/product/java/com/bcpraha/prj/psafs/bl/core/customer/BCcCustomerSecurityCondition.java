package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.core.common.BCcGeneralMarketSecurityCondition;

/**
 * <p>
 * Title: {@link BCcCustomerSecurityCondition}
 * </p>
 * <p>
 * Description: Customer security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/18/2020 4:44 PM
 */
public class BCcCustomerSecurityCondition extends BCcGeneralMarketSecurityCondition implements BCiCustomerSecurityCondition {

	private final BCnCustomerCareType customerCareType;
	private final List<BCnSalesAreaType> salesAreaTypeList;
	private final BCiCustomerProtocolCondition customerProtocolCondition;

	/**
	 * Constructs {@link BCcCustomerSecurityCondition}
	 *
	 * @param aMarketCondition the a market condition
	 * @param aCustomerCareType the customer care type
	 * @param aSalesAreaTypeList sales area type list
	 * @param aCustomerProtocolCondition the customer protocol condition
	 */
	public BCcCustomerSecurityCondition(
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			List<BCnSalesAreaType> aSalesAreaTypeList,
			BCiCustomerProtocolCondition aCustomerProtocolCondition) {
		super(aMarketCondition);
		customerCareType = aCustomerCareType;
		salesAreaTypeList = aSalesAreaTypeList;
		customerProtocolCondition = aCustomerProtocolCondition;
	}

	@Override
	public BCnCustomerCareType getCustomerCareType() {
		return customerCareType;
	}

	@Override
	public List<BCnSalesAreaType> getSalesAreaTypeList() {
		return salesAreaTypeList;
	}

	@Override
	public BCiCustomerProtocolCondition getCustomerProtocolCondition() {
		return customerProtocolCondition;
	}
}
