package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;

/**
 * <p>
 * Title: {@link BCcCustomerSecurityCondition}
 * </p>
 * <p>
 * Description: Customer security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 21. 11. 2013 11:45:00
 * @version $Rev$
 */
public class BCcCustomerSecurityCondition implements BCiCustomerSecurityCondition {

	private final BCcDataId[] dealerIds;
	private final Boolean dealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;

	/**
	 * Constructs {@link BCcCustomerSecurityCondition}
	 * 
	 * @param aDealerIds Array of available dealers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 */
	public BCcCustomerSecurityCondition(
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions) {
		super();
		dealerIds = aDealerIds;
		dealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
	}

	@Override
	public BCcDataId[] getDealerIds() {
		return dealerIds;
	}

	@Override
	public Boolean getIsDealerBroker() {
		return dealerBroker; 
	}

	@Override
	public BCcDataId[] getExcludedCustomerIds() {
		return excludedCustomerIds;
	}

	@Override
	public BCiCustomerDealerCondition[] getCustomerDealerConditions() {
		return customerDealerConditions;
	}

}
