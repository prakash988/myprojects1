package com.bcpraha.prj.psafs.bl.core.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcDealerSecurityCondition}
 * </p>
 * <p>
 * Description: Dealer security condition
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
public class BCcDealerSecurityCondition implements BCiDealerSecurityCondition {

	private final BCcDataId[] dealerIds;
	private final Boolean dealerBroker;

	/**
	 * Constructs {@link BCcDealerSecurityCondition}
	 * 
	 * @param aDealerIds Array of available dealers
	 * @param aIsDealerBroker the filter for the "dealer broker" flag
	 */
	public BCcDealerSecurityCondition(BCcDataId[] aDealerIds, Boolean aIsDealerBroker) {
		super();
		dealerIds = aDealerIds;
		dealerBroker = aIsDealerBroker;
	}

	@Override
	public BCcDataId[] getDealerIds() {
		return dealerIds;
	}

	@Override
	public Boolean getIsDealerBroker() {
		return dealerBroker;
	}

}
