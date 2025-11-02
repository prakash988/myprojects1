package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.search.BCiSearchSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.search.BCcSearchTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCcgdSearchHistoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCcgdSearchHistoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCcgdSearchQueryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCcgdSearchResultContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCcgdSearchResultViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchHistoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchHistoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchQueryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultViewOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberSearchQueryEO;

/**
 * <p>
 * Title: {@link BCcSearchFacade}
 * </p>
 * <p>
 * Description: Search facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:38
 */
@Service
public class BCcSearchFacade extends BCcCommonFacade implements BCiSearchFacade {

	@Autowired
	private BCiSearchSecurityResolver searchSecurityResolver;

	@Autowired
	private BCiForumSecurityResolver forumSecurityResolver;

	@Autowired
	private BCiMemberSecurityResolver memberSecurityResolver;

	@Autowired
	private BCiGallerySecurityResolver gallerySecurityResolver;

	@Autowired
	private BCcSearchTOHelper searchTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SEARCH_SECURITY_ACTION.VIEW_SEARCH_RESULT)
	public BCiSearchResultViewOTO getSearchResultView(Boolean aSearchForumArticles, Boolean aSearchMembers) {
		if (!Boolean.TRUE.equals(aSearchMembers) && !Boolean.TRUE.equals(aSearchForumArticles)) {
			throw new IllegalArgumentException("At least one search result have to be selected!");
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel memberSearchResultViewingPermissionLevel = Boolean.TRUE.equals(aSearchMembers)
				? memberSecurityResolver.resolveMemberSearchResultViewingPermissionLevel(sessionUser)
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel forumArticleSearchResultViewingPermissionLevel = Boolean.TRUE.equals(aSearchForumArticles)
				? forumSecurityResolver.resolveForumArticleSearchResultViewingPermissionLevel(
				sessionUser)
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel searchHistoryViewingPermissionLevel = searchSecurityResolver.resolveSearchHistoryViewingPermissionLevel(sessionUser);

		BCiSearchResultViewOTO searchResultViewOTO = searchTOHelper.fillSearchResultViewOTO(
				new BCcgdSearchResultViewOTO(),
				forumArticleSearchResultViewingPermissionLevel,
				memberSearchResultViewingPermissionLevel,
				searchHistoryViewingPermissionLevel);

		return searchResultViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SEARCH_SECURITY_ACTION.VIEW_SEARCH_RESULT)
	public BCiViewConfigurationOTO modifySearchResultViewConfiguration(
			Boolean aSearchForumArticles,
			Boolean aSearchGalleries,
			Boolean aSearchMembers,
			String aSearchQuery,
			BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.SEARCH_RESULT);

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCiSearchResultContextDataOTO searchResultContextDataOTO = searchTOHelper.fillSearchResultContextDataOTO(
				new BCcgdSearchResultContextDataOTO(),
				aSearchQuery);

		BCnPermissionLevel forumArticleSearchResultViewingPermissionLevel = Boolean.TRUE.equals(aSearchForumArticles)
				? forumSecurityResolver.resolveForumArticleSearchResultViewingPermissionLevel(
				sessionUser)
				: BCnPermissionLevel.HIDDEN;
		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT, forumArticleSearchResultViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT, searchResultContextDataOTO);

		BCnPermissionLevel gallerySearchResultViewingPermissionLevel = Boolean.TRUE.equals(aSearchGalleries)
				? gallerySecurityResolver.resolveGallerySearchResultViewingPermissionLevel(sessionUser)
				: BCnPermissionLevel.HIDDEN;
		widgetPermissionLevelMap.put(BCnWidgetType.GALLERY_SEARCH_RESULT, gallerySearchResultViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.GALLERY_SEARCH_RESULT, searchResultContextDataOTO);

		BCnPermissionLevel memberSearchResultViewingPermissionLevel = Boolean.TRUE.equals(aSearchMembers)
				? memberSecurityResolver.resolveMemberSearchResultViewingPermissionLevel(sessionUser)
				: BCnPermissionLevel.HIDDEN;
		widgetPermissionLevelMap.put(BCnWidgetType.MEMBER_SEARCH_RESULT, memberSearchResultViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.MEMBER_SEARCH_RESULT, searchResultContextDataOTO);

		BCnPermissionLevel searchHistoryViewingPermissionLevel = searchSecurityResolver.resolveSearchHistoryViewingPermissionLevel(sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH_HISTORY, searchHistoryViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.SEARCH_HISTORY, null);

		BCiSearchQueryContextDataOTO searchQueryContextDataOTO = searchTOHelper.fillSearchQueryContextDataOTO(
				new BCcgdSearchQueryContextDataOTO(),
				aSearchForumArticles,
				aSearchMembers,
				aSearchGalleries,
				aSearchQuery);
		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH_QUERY, BCnPermissionLevel.ENABLED);
		widgetContextMap.put(BCnWidgetType.SEARCH_QUERY, searchQueryContextDataOTO);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SEARCH_SECURITY_ACTION.VIEW_SEARCH_RESULT)
	public void logMemberSearchQuery(String aSearchQuery) {

		String searchQuery = StringUtils.trim(aSearchQuery);
		if (StringUtils.isEmpty(searchQuery)) {
			return;
		}
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcDataId userId = sessionUser.getUserId();
		BCcMemberEO memberEO = memberDAO.findMember(userId, sessionUser.getCurrentDepartmentId());

		BCcMemberSearchQueryEO memberSearchQueryEO = memberDAO.findMemberSearchQuery(searchQuery, memberEO.getMemberId());
		int usageCount;
		if (memberSearchQueryEO == null) {
			memberSearchQueryEO = new BCcMemberSearchQueryEO();
			memberSearchQueryEO.setMember(memberEO);
			memberSearchQueryEO.setSearchQuery(searchQuery);
			usageCount = 1;
		}
		else {
			memberSearchQueryEO = memberDAO.getMemberSearchQuery(memberSearchQueryEO.getMemberSearchQueryId(), LockMode.PESSIMISTIC_WRITE);
			usageCount = BCsCommonUtils.coalesce(memberSearchQueryEO.getUsageCount(), 0) + 1;
		}
		memberSearchQueryEO.setUsageCount(usageCount);
		memberSearchQueryEO.setLastUsageAt(BCsDateTimeUtils.createCurrentDate());

		if (memberSearchQueryEO.getMemberSearchQueryId() == null) {
			memberDAO.insertMemberSearchQuery(memberSearchQueryEO);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SEARCH_SECURITY_ACTION.VIEW_SEARCH_RESULT)
	public List<String> findMemberSearchQueryList(String aSearchPattern) {
		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();

		List<String> queryList = memberDAO.getMemberSearchQueryList(aSearchPattern, 0, 20);
		return queryList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SEARCH_SECURITY_ACTION.VIEW_SEARCH_HISTORY)
	public BCiSearchHistoryBrowseViewOTO getSearchHistoryBrowseView(Integer aStartIndex, Integer aRecordCount) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCcDataId userId = sessionUser.getUserId();
		BCcMemberEO memberEO = memberDAO.findMember(userId, sessionUser.getCurrentDepartmentId());

		List<BCcMemberSearchQueryEO> memberSearchQueryList = memberDAO.getMemberSearchQueryList(
				memberEO.getMemberId(),
				aStartIndex,
				aRecordCount);
		Long totalCount = memberDAO.getMemberSearchQueryCount(memberEO.getMemberId());

		List<BCiSearchHistoryItemOTO> list = memberSearchQueryList.stream().map(
				e -> searchTOHelper.fillSearchHistoryQueryItemOTO(new BCcgdSearchHistoryItemOTO(), e)).collect(
				Collectors.toList());

		BCiSearchHistoryBrowseViewOTO searchHistoryQueryBrowseViewOTO = searchTOHelper.fillBaseDataList(
				new BCcgdSearchHistoryBrowseViewOTO(),
				list,
				totalCount);
		return searchHistoryQueryBrowseViewOTO;
	}

}
