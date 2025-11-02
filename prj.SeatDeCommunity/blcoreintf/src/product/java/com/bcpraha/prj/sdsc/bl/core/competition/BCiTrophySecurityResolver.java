package com.bcpraha.prj.sdsc.bl.core.competition;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiTrophySecurityResolver}
 * </p>
 * <p>
 * Description: Trophy security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2019 13:22
 */
public interface BCiTrophySecurityResolver extends BCiCommonSecurityResolver<BCnTrophySecurityAction> {

	/**
	 * Resolves permission level for the salesman trophies viewing
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the salesman trophies viewing
	 */
	BCnPermissionLevel resolveTrophiesViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the trophy overview viewing
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the trophy overview viewing
	 */
	BCnPermissionLevel resolveTrophyOverviewViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the trophy list viewing
	 *
	 * @param aSessionUser the session user
	 * @return permission level for the trophy list viewing
	 */
	BCnPermissionLevel resolveTrophyListViewingPermissionLevel(BCiSessionUser aSessionUser);

}
