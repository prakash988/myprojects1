package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;

/**
 * <p>
 * Title: {@link BCcCustomerContractSecurityCondition}
 * </p>
 * <p>
 * Description: Customer contract security condition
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
public class BCcCustomerContractSecurityCondition implements BCiCustomerContractSecurityCondition {

	private final BCcDataId[] dealerIds;
	private final BCcDataId[] excludedCustomerIds;
	private final BCiCustomerDealerCondition[] customerDealerConditions;

	/**
	 * Constructs {@link BCcCustomerContractSecurityCondition}
	 * 
	 * @param aDealerIds Array of available dealers
	 * @param aExcludedCustomerIds Array of excluded customers
	 * @param aCustomerDealerConditions Array of customer dealer conditions
	 */
	public BCcCustomerContractSecurityCondition(
			BCcDataId[] aDealerIds,
			BCcDataId[] aExcludedCustomerIds,
			BCiCustomerDealerCondition[] aCustomerDealerConditions) {
		super();
		dealerIds = aDealerIds;
		excludedCustomerIds = aExcludedCustomerIds;
		customerDealerConditions = aCustomerDealerConditions;
	}

	@Override
	public BCcDataId[] getDealerIds() {
		return dealerIds;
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
