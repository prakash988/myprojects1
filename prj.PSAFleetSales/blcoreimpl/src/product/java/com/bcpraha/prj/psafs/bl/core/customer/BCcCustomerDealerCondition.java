package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;

/**
 * <p>
 * Title: {@link BCcCustomerDealerCondition}
 * </p>
 * <p>
 * Description: Customer dealer condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 16. 4. 2014 18:43:23
 * @version $Rev$
 */
public class BCcCustomerDealerCondition implements BCiCustomerDealerCondition {

	private final BCcDataId[] dealerIds;
	private final BCnCustomerType[] customerTypes;

	/**
	 * Constructs {@link BCcCustomerDealerCondition}
	 * 
	 * @param aDealerIds Array of dealers
	 * @param aCustomerTypes Array of customer types
	 */
	public BCcCustomerDealerCondition(BCcDataId[] aDealerIds, BCnCustomerType[] aCustomerTypes) {
		super();
		dealerIds = aDealerIds;
		customerTypes = aCustomerTypes;
	}

	@Override
	public BCcDataId[] getDealerIds() {
		return dealerIds;
	}

	@Override
	public BCnCustomerType[] getCustomerTypes() {
		return customerTypes;
	}

}
