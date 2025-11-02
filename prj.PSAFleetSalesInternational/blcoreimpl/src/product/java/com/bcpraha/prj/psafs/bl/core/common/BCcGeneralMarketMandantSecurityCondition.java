package com.bcpraha.prj.psafs.bl.core.common;

import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;

/**
 * <p>
 * Title: {@link BCcGeneralMarketMandantSecurityCondition}
 * </p>
 * <p>
 * Description: General market mandant security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 01. 09. 2020 20:52:00
 */
public class BCcGeneralMarketMandantSecurityCondition implements BCiGeneralMarketMandantSecurityCondition {

	private final BCiMarketMandantCondition marketMandantCondition;

	/**
	 * Constructs {@link BCcGeneralMarketMandantSecurityCondition}
	 *
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcGeneralMarketMandantSecurityCondition(BCiMarketMandantCondition aMarketMandantCondition) {
		super();
		marketMandantCondition = aMarketMandantCondition;
	}

	/**
	 * @return the marketMandantCondition
	 */
	@Override
	public BCiMarketMandantCondition getMarketMandantCondition() {
		return marketMandantCondition;
	}

}
