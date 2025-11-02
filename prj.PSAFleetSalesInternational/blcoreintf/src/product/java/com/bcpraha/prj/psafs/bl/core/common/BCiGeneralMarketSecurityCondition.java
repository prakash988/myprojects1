package com.bcpraha.prj.psafs.bl.core.common;

import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;

/**
 * <p>
 * Title: {@link BCiGeneralMarketSecurityCondition}
 * </p>
 * <p>
 * Description: General market security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2020 11:53
 */
public interface BCiGeneralMarketSecurityCondition {

	/**
	 * @return market condition
	 */
	BCiMarketCondition getMarketCondition();

}
