package com.bcpraha.prj.psafs.bl.core.common;

import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;

/**
 * <p>
 * Title: {@link BCcGeneralMarketSecurityCondition}
 * </p>
 * <p>
 * Description: General marekt security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2020 11:54
 */
public class BCcGeneralMarketSecurityCondition implements BCiGeneralMarketSecurityCondition {

	private final BCiMarketCondition marketCondition;

	/**
	 * @param aMarketCondition makret condition
	 */
	public BCcGeneralMarketSecurityCondition(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	/**
	 * @return the marketCondition
	 */
	@Override
	public BCiMarketCondition getMarketCondition() {
		return marketCondition;
	}
}
