package com.bcpraha.prj.psafs.bl.core.common;

import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;

/**
 * <p>
 * Title: {@link BCiGeneralMarketMandantSecurityCondition}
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
 * @author simon.kohout
 * @date 02.09.2020 9:41
 */
public interface BCiGeneralMarketMandantSecurityCondition {

	/**
	 * @return market mandant condition
	 */
	BCiMarketMandantCondition getMarketMandantCondition();

}
