package com.bcpraha.prj.sdsc.bl.core.participation;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnParticipationSecurityAction}
 * </p>
 * <p>
 * Description: Participation security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 16:27
 */
public enum BCnParticipationSecurityAction implements BCiSecurityAction {

	VIEW_PARTICIPATION,
	VIEW_TOC,
	VIEW_TOC_NOTIFICATION,

	VIEW_TOC_USER_AGREEMENT,
	VIEW_TOC_USER_SUMMARY,

	ACCEPT_TOC,
	REJECT_TOC,

	VIEW_DEALER_PARTICIPATION,
	VIEW_TOC_DEALER_AGREEMENT,
	ACCEPT_DEALER_TOC,
	REJECT_DEALER_TOC,

	MODIFY_SALE_COMPETITION_EMAIL,
	REGISTER_SALESMAN,

	VIEW_USER_LIST,
	GENERATE_USER_LIST_REPORT,

}
