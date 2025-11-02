package com.bcpraha.prj.sdsc.bl.core.community.search;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSearchSecurityResolver}
 * </p>
 * <p>
 * Description: Search security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:43
 */
public interface BCiSearchSecurityResolver extends BCiCommonSecurityResolver<BCnSearchSecurityAction> {

	/**
	 * Resolves permission level for the search result viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the search result viewing
	 */
	BCnPermissionLevel resolveSearchResultViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the search history viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the search history viewing
	 */
	BCnPermissionLevel resolveSearchHistoryViewingPermissionLevel(BCiSessionUser aSessionUser);

}
