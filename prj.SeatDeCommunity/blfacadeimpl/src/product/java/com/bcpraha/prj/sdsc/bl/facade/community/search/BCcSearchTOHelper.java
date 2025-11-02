package com.bcpraha.prj.sdsc.bl.facade.community.search;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchHistoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchQueryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCigdSearchHistoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCigdSearchQueryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCigdSearchResultContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCigdSearchResultViewOTO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberSearchQueryEO;

/**
 * <p>
 * Title: {@link BCcSearchTOHelper}
 * </p>
 * <p>
 * Description: Search TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:40
 */
@Service
public class BCcSearchTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSearchQueryContextDataOTO}
	 *
	 * @param aSearchQueryContextDataOTO TO to fill
	 * @param aSearchForumArticles search forum articles
	 * @param aSearchMembers search member
	 * @param aSearchGalleries search galleries
	 * @param aSearchQuery search query
	 * @return filled TO
	 */
	public BCigdSearchQueryContextDataOTO fillSearchQueryContextDataOTO(
			BCigdSearchQueryContextDataOTO aSearchQueryContextDataOTO,
			Boolean aSearchForumArticles,
			Boolean aSearchMembers,
			Boolean aSearchGalleries,
			String aSearchQuery) {

		aSearchQueryContextDataOTO.setSearchForumArticles(aSearchForumArticles);
		aSearchQueryContextDataOTO.setSearchMembers(aSearchMembers);
		aSearchQueryContextDataOTO.setSearchGalleries(aSearchGalleries);
		aSearchQueryContextDataOTO.setSearchQuery(aSearchQuery);

		return aSearchQueryContextDataOTO;
	}

	/**
	 * Fills {@link BCiSearchResultContextDataOTO}
	 *
	 * @param aSearchResultContextDataOTO TO to fill
	 * @param aSearchQuery search query
	 * @return filled TO
	 */
	public BCigdSearchResultContextDataOTO fillSearchResultContextDataOTO(
			BCigdSearchResultContextDataOTO aSearchResultContextDataOTO,
			String aSearchQuery) {

		aSearchResultContextDataOTO.setSearchQuery(aSearchQuery);

		return aSearchResultContextDataOTO;
	}

	/**
	 * Fills {@link com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultViewOTO}
	 *
	 * @param aSearchResultViewOTO TO to fill
	 * @param aViewForumArticleSearchResultPermissionLevel permission level
	 * @param aViewMemberSearchResultPermissionLevel permission level
	 * @param aViewSearchHistoryPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSearchResultViewOTO fillSearchResultViewOTO(
			BCigdSearchResultViewOTO aSearchResultViewOTO,
			BCnPermissionLevel aViewForumArticleSearchResultPermissionLevel,
			BCnPermissionLevel aViewMemberSearchResultPermissionLevel,
			BCnPermissionLevel aViewSearchHistoryPermissionLevel) {

		aSearchResultViewOTO.setViewForumArticleSearchResultPermissionLevel(aViewForumArticleSearchResultPermissionLevel);
		aSearchResultViewOTO.setViewMemberSearchResultPermissionLevel(aViewMemberSearchResultPermissionLevel);
		aSearchResultViewOTO.setViewSearchHistoryPermissionLevel(aViewSearchHistoryPermissionLevel);

		return aSearchResultViewOTO;
	}

	/**
	 * Fills {@link BCiSearchHistoryItemOTO}
	 *
	 * @param aSearchHistoryQueryItemOTO TO to fill
	 * @param aMemberSearchQueryEO query
	 * @return filled TO
	 */
	public BCigdSearchHistoryItemOTO fillSearchHistoryQueryItemOTO(
			BCigdSearchHistoryItemOTO aSearchHistoryQueryItemOTO,
			BCcMemberSearchQueryEO aMemberSearchQueryEO) {

		aSearchHistoryQueryItemOTO.setQuery(aMemberSearchQueryEO.getSearchQuery());

		return aSearchHistoryQueryItemOTO;
	}
}
