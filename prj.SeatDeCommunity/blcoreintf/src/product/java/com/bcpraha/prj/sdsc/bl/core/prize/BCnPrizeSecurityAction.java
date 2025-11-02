package com.bcpraha.prj.sdsc.bl.core.prize;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnPrizeSecurityAction}
 * </p>
 * <p>
 * Description: Prize security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.04.2019 15:05
 */
public enum BCnPrizeSecurityAction implements BCiSecurityAction {

	VIEW_SALESMAN_PRIZE,

	VIEW_NEW_PRIZE_LIST,
	DECIDE_PRIZE_ACCEPTANCE,

	VIEW_ACCEPTED_PRIZE_LIST,
	GENERATE_PROFIT_TAXATION_REPORT,

	VIEW_REFUSED_PRIZE_LIST,

	NOTIFY_PRIZE_REFUSAL_DEADLINE,

	VIEW_PRIZE_LIST,
	MODIFY_PRIZE,
	GENERATE_COMPETITION_PRIZES,
	IMPORT_PRIZES,
	ACCEPT_PRIZES,
	UPDATE_PRIZES_TAXATION

}
