package com.bcpraha.prj.psafs.bl.core.system;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;

/**
 * <p>
 * Title: {@link BCcMarketCondition}
 * </p>
 * <p>
 * Description: Market condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2020 12:13
 */
public class BCcMarketCondition implements BCiMarketCondition {

	private final Set<BCcDataId> marketIdSet;

	/**
	 * @param aMarketIdSet market id set
	 */
	public BCcMarketCondition(Set<BCcDataId> aMarketIdSet) {
		marketIdSet = aMarketIdSet;
	}

	@Override
	public Set<BCcDataId> getMarketIdSet() {
		return marketIdSet;
	}
}
