package com.bcpraha.prj.psafs.dal.eo.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiMarketDependentEO}
 * </p>
 * <p>
 * Description: Market dependent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 16.7.2020 15:38:56
 */
public interface BCiMarketDependentEO {

	/**
	 * Gets market EO
	 *
	 * @return market EO
	 */
	BCcMarketEO getMarket();

	/**
	 * Gets identifier of the market
	 *
	 * @return identifier of the market
	 */
	default BCcDataId getMarketId() {

		BCcMarketEO marketEO = getMarket();

		if (marketEO == null) {
			return null;
		}
		else {
			return marketEO.getMarketId();
		}
	}

}
