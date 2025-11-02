package com.bcpraha.prj.psafs.bl.common.system;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiMarketCondition}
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
 * @date 01.09.2020 14:50
 */
public interface BCiMarketCondition {

	/**
	 * @return market id set
	 */
	Set<BCcDataId> getMarketIdSet();
}
