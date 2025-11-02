package com.bcpraha.prj.sdsc.bl.core.competition;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnTrophySecurityAction}
 * </p>
 * <p>
 * Description: Trophy security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2019 13:13
 */
public enum BCnTrophySecurityAction implements BCiSecurityAction {

	VIEW_TROPHIES,
	VIEW_TROPHY_OVERVIEW,
	VIEW_TROPHY_LIST

}
