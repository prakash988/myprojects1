package com.bcpraha.prj.psafs.bl.core.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;

/**
 * <p>
 * Title: {@link BCcContactSecurityCondition}
 * </p>
 * <p>
 * Description: Contact security condition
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
public class BCcContactSecurityCondition implements BCiContactSecurityCondition {

	private final BCcDataId[] dealerIds;
	private final Boolean dealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;
	private final Boolean isConfidential;

	/**
	 * Constructs {@link BCcContactSecurityCondition}
	 * 
	 * @param aDealerIds Array of available dealers
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aIsConfidential Filter flag
	 */
	public BCcContactSecurityCondition(
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			Boolean aIsConfidential) {
		super();
		dealerIds = aDealerIds;
		dealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
		isConfidential = aIsConfidential;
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

	@Override
	public Boolean getIsConfidential() {
		return isConfidential;
	}

}
