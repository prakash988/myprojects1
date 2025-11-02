package com.bcpraha.prj.psafs.bl.core.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;

/**
 * <p>
 * Title: {@link BCcCarBonusApplicationSecurityCondition}
 * </p>
 * <p>
 * Description: Car bonus application security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 17.03.2014 10:26:00
 * @version $Rev$
 */
public class BCcCarBonusApplicationSecurityCondition implements BCiCarBonusApplicationSecurityCondition {

	private final BCcDataId[] dealerIds;
	private final Boolean dealerBroker;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;
	private final BCcDataId[] createdByDealerIds;

	/**
	 * Constructs {@link BCcCarBonusApplicationSecurityCondition}
	 * 
	 * @param aDealerIds Array of available dealers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 * @param aCreatedByDealerIds Array of dealers that created the car bonus application
	 */
	public BCcCarBonusApplicationSecurityCondition(
			BCcDataId[] aDealerIds,
			Boolean aIsDealerBroker,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions,
			BCcDataId[] aCreatedByDealerIds) {
		super();
		dealerIds = aDealerIds;
		dealerBroker = aIsDealerBroker;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
		createdByDealerIds = aCreatedByDealerIds;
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
	public BCcDataId[] getCreatedByDealerIds() {
		return createdByDealerIds;
	}

}
