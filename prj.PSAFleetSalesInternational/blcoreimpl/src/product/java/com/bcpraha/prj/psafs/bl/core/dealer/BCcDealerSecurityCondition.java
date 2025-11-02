package com.bcpraha.prj.psafs.bl.core.dealer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;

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
 * @version $Rev$
 * @date 21. 11. 2013 11:45:00
 */
public class BCcDealerSecurityCondition implements BCiDealerSecurityCondition {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final List<BCcDataId> dealerIdList;

	/**
	 * Constructs {@link BCcDealerSecurityCondition}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList List of available dealers
	 */
	public BCcDealerSecurityCondition(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList) {
		super();
		marketMandantCondition = aMarketMandantCondition;
		dealerIdList = aDealerIdList;
	}

	/**
	 * @return the marketMandantCondition
	 */
	@Override
	public BCiMarketMandantCondition getMarketMandantCondition() {
		return marketMandantCondition;
	}

	@Override
	public List<BCcDataId> getDealerIdList() {
		return dealerIdList;
	}

}
