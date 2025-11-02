package com.bcpraha.prj.sdsc.bl.core.competition;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnCompetitionSecurityAction}
 * </p>
 * <p>
 * Description: Competition security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 14:32
 */
public enum BCnCompetitionSecurityAction implements BCiSecurityAction {

	VIEW_COMPETITION,
	VIEW_COMPETITION_OVERVIEW,
	VIEW_INTRODUCTION,
	VIEW_INFORMATION,
	VIEW_RULES,
	VIEW_RANKING_LIST,
	VIEW_SALESMAN_RANKING_LIST,
	VIEW_DISTRICT_RANKING_LIST,
	VIEW_REGION_RANKING_LIST,
	VIEW_SALES_RATING,
	VIEW_SALE_REGISTRATION_LIST,
	VIEW_SALESMAN_TROPHIES,
	VIEW_SALE_REGISTRATION_STATISTICS,

	GENERATE_SALESMAN_RANKING_LIST_REPORT,
	GENERATE_INVALID_SALE_REGISTRATION_REPORT,

	VIEW_SLOT_MACHINE,
	PLAY_SLOT_MACHINE,
	SELECT_SLOT_MACHINE_PRIZE,

	VIEW_SPINNING_WHEEL

}
