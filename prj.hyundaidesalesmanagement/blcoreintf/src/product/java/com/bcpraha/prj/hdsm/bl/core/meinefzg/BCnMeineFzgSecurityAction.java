package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnMeineFzgSecurityAction}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 29.10.2019 11:49:09
 */
public enum BCnMeineFzgSecurityAction implements BCiSecurityAction {
	VIEW_BROWSE,
	EXPORT_BROWSE,

	VIEW_MEINE_FAHRZEUGE_PORTLET,

	FILTER_BY_REGION_IN_PORTLET,
	FILTER_BY_DISTRICT_IN_PORTLET,
	SEARCH_HAENDLER_IN_PORTLET,
}
