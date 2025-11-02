package com.bcpraha.prj.psafs.bl.core.system;

import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;

/**
 * <p>
 * Title: {@link BCcMarketMandantCondition}
 * </p>
 * <p>
 * Description: Market mandant
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.08.2020 14:36
 */
public class BCcMarketMandantCondition implements BCiMarketMandantCondition {

	private final BCcDataId marketMandantId;
	private final Map<BCcDataId, Set<BCcDataId>> marketMandantMap;

	/**
	 * @param aMarketMandantId the market mandant id
	 * @param aMarketMandantMap market mandant map
	 */
	public BCcMarketMandantCondition(
			BCcDataId aMarketMandantId,
			Map<BCcDataId, Set<BCcDataId>> aMarketMandantMap) {
		marketMandantId = aMarketMandantId;
		marketMandantMap = aMarketMandantMap;
	}

	@Override
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	@Override
	public Map<BCcDataId, Set<BCcDataId>> getMarketMandantIdMap() {
		return marketMandantMap;
	}
}
