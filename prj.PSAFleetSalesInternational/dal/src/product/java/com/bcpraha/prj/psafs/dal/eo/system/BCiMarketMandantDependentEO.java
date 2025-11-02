package com.bcpraha.prj.psafs.dal.eo.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiMarketMandantDependentEO}
 * </p>
 * <p>
 * Description: Market mandant dependent EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.08.2020 12:42
 */
public interface BCiMarketMandantDependentEO extends BCiMarketDependentEO, BCiMandantDependentEO {

	/**
	 * @return market mandant
	 */
	BCcMarketMandantEO getMarketMandant();

	/**
	 * Gets identifier of the market
	 *
	 * @return identifier of the market
	 */
	default BCcDataId getMarketMandantId() {

		BCcMarketMandantEO marketMandantEO = getMarketMandant();

		if (marketMandantEO == null) {
			return null;
		}
		else {
			return marketMandantEO.getMarketMandantId();
		}
	}

	/**
	 * @return market
	 */
	default BCcMarketEO getMarket() {
		BCcMarketMandantEO marketMandantEO = getMarketMandant();

		if (marketMandantEO == null) {
			return null;
		}
		else {
			return marketMandantEO.getMarket();
		}
	}

	/**
	 * @return mandant
	 */
	default BCcMandantEO getMandant() {
		BCcMarketMandantEO marketMandantEO = getMarketMandant();

		if (marketMandantEO == null) {
			return null;
		}
		else {
			return marketMandantEO.getMandant();
		}
	}
}
