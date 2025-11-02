package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnMeineAnfrageSecurityAction}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 25-05-2023 08:23
 */
public enum BCnMeineAnfrageSecurityAction implements BCiSecurityAction {
	VIEW_BROWSE,
	EXPORT_BROWSE,

	VIEW_MEINE_FAHRZEUGE_PORTLET,

	FILTER_BY_REGION_IN_PORTLET,
	FILTER_BY_DISTRICT_IN_PORTLET,
	SEARCH_HAENDLER_IN_PORTLET,
}
