package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiMarketMandantCondition}
 * </p>
 * <p>
 * Description: Market mandant condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.08.2020 13:10
 */
public interface BCiMarketMandantCondition extends BCiMarketCondition {

	/**
	 * @return the market mandant identifier
	 */
	BCcDataId getMarketMandantId();

	/**
	 * Map represent relation condition between market and mandants in the context of given market
	 *
	 * @return market mandant id map
	 */
	Map<BCcDataId, Set<BCcDataId>> getMarketMandantIdMap();

	@Override
	default Set<BCcDataId> getMarketIdSet() {
		return getMarketMandantIdMap().keySet();
	}
}
