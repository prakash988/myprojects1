package com.bcpraha.prj.sdsc.bl.facade.to.community.search;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSearchResultViewOTO}
 * </p>
 * <p>
 * Description: Search result view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:35
 */
@PlTO
public interface BCiSearchResultViewOTO extends BCiOutputDataObject {

	/**
	 * @return permission level for viewing the forum article result
	 */
	BCnPermissionLevel getViewForumArticleSearchResultPermissionLevel();

	/**
	 * @return permission level for viewing the member search result
	 */
	BCnPermissionLevel getViewMemberSearchResultPermissionLevel();

	/**
	 * @return permission level for viewing the search history
	 */
	BCnPermissionLevel getViewSearchHistoryPermissionLevel();
}
