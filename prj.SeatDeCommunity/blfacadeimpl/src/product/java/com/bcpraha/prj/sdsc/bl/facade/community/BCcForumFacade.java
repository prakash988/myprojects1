package com.bcpraha.prj.sdsc.bl.facade.community;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringEscapeUtils;
import org.hibernate.LockMode;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.mail.BCiEmailConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCcgdForumArticleComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.community.forum.BCiForumArticleComplaintMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivityCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumArticleComplaintMailService;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityCondition;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.search.BCiSearchSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.article.BCiArticleTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.forum.BCcForumTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.forum.BCiForumTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCcgdVisibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiChangedVisibilityITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiVisibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdFavouriteForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumArticleSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumArticleSearchResultItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumTopicContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumTopicInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumTopicItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdForumViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiFavouriteForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumTopicITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberExtendedInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.article.BCiArticleDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicSettingEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicVisitEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;

/**
 * <p>
 * Title: {@link BCcForumFacade}
 * </p>
 * <p>
 * Description: Forum facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 367 $
 * @date 17.10.2016 21:47:06
 */
@Service
public class BCcForumFacade extends BCcCommonFacade implements BCiForumFacade {

	private static final String FORUM_ID_PARAM_NAME = "aForumId";
	private static final String FORUM_CATEGORY_ID_PARAM_NAME = "aForumCategoryId";
	private static final String FORUM_TOPIC_ID_PARAM_NAME = "aForumTopicId";
	private static final String FORUM_ARTICLE_ID_PARAM_NAME = "aArticleId";

	@Autowired
	private BCcForumTOHelper forumTOHelper;

	@Autowired
	private BCiForumSecurityResolver forumSecurityResolver;

	@Autowired
	private BCiSearchSecurityResolver searchSecurityResolver;

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Autowired
	private BCiForumTOResolver forumTOResolver;

	@Autowired
	private BCiArticleTOResolver articleTOResolver;

	@Autowired
	private BCiForumCoreService forumCoreService;

	@Autowired
	private BCiActivityCoreService activityCoreService;

	@Autowired
	private BCiForumArticleComplaintMailService forumArticleComplaintMailService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_LIST)
	public BCiViewConfigurationOTO modifyForumListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.FORUM_LIST);

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();

		BCnPermissionLevel forumListViewingPermissionLevel = forumSecurityResolver.resolveForumListViewingPermissionLevel(sessionUser);
		widgetPermissionLevelMap.put(BCnWidgetType.FORUM_LIST, forumListViewingPermissionLevel);

		resolveFavouriteForumTopicArticleWidgetConfiguration(sessionUser, widgetPermissionLevelMap, null);
		resolveSearchQueryWidgetConfiguration(sessionUser, widgetPermissionLevelMap, null);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, null);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_LIST)
	public BCiForumBrowseViewOTO getForumBrowseView(Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		List<BCcForumEO> forumList = forumDAO.getForumList(
				sessionUser.getCurrentDepartmentId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getForumCategoryExist(),
				aStartIndex, aRecordCount);
		Long forumCount = forumDAO.getForumCount(
				sessionUser.getCurrentDepartmentId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getForumCategoryExist());

		List<BCiForumItemOTO> forumItemList = Collections.emptyList();

		if (!forumList.isEmpty()) {

			BCcDataId[] forumIds = forumList.stream().map(BCcForumEO::getForumId).toArray(BCcDataId[]::new);

			Map<BCcDataId, Long> forumCategoryTopicCountMap = forumDAO.getForumCategoryTopicCountMap(
					null,
					forumIds,
					forumSecurityCondition.getIsActive(),
					forumSecurityCondition.getIsVisible(),
					forumSecurityCondition.getVisibleSince());

			Map<BCcDataId, Long> forumCategoryArticleCountMap = forumDAO.getForumCategoryArticleCountMap(
					null,
					forumIds,
					forumSecurityCondition.getIsActive(),
					forumSecurityCondition.getIsVisible(),
					forumSecurityCondition.getVisibleSince());

			Map<BCcDataId, BCcDataId> forumCategoryLastForumTopicArticleMap = forumDAO.getForumCategoryLastForumTopicArticleMap(
					null,
					forumIds,
					forumSecurityCondition.getIsActive(),
					forumSecurityCondition.getIsVisible(),
					forumSecurityCondition.getVisibleSince());

			Map<BCcMemberEO, BCiMemberInfoOTO> memberMap = new HashMap<>();
			forumItemList = forumList.stream()
					.map(e -> {
						BCnPermissionLevel forumCategoryCreationPermissionLevel = forumSecurityResolver.resolveForumCategoryCreationPermissionLevel(
								sessionUser,
								e.getForumId());
						BCnPermissionLevel forumDeletionPermissionLevel = forumSecurityResolver.resolveForumDeletionPermissionLevel(
								sessionUser,
								e.getForumId());
						BCnPermissionLevel forumActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumActivityTogglingPermissionLevel(
								sessionUser,
								e.getForumId());
						BCnPermissionLevel forumVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumVisibilityTogglingPermissionLevel(
								sessionUser,
								e.getForumId());

						List<BCiForumCategoryItemOTO> forumCategoryItemList = resolveForumCategoryItemList(
								sessionUser,
								e.getForumId(),
								forumSecurityCondition,
								false,
								null,
								null,
								forumCategoryTopicCountMap,
								forumCategoryArticleCountMap,
								forumCategoryLastForumTopicArticleMap,
								memberMap);

						BCiForumItemOTO forumItemOTO = forumTOHelper.fillForumItemOTO(
								new BCcgdForumItemOTO(),
								e,
								forumCategoryItemList,
								forumDeletionPermissionLevel,
								forumCategoryCreationPermissionLevel,
								forumActivityTogglingPermissionLevel,
								forumVisibilityTogglingPermissionLevel);

						return forumItemOTO;
					}).collect(Collectors.toList());
		}

		BCnPermissionLevel forumCreationPermissionLevel = forumSecurityResolver.resolveForumCreationPermissionLevel(sessionUser);
		BCnPermissionLevel forumTopicCreationPermissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
				sessionUser,
				null,
				null);
		BCnPermissionLevel forumListOrderingPermissionLevel = forumSecurityResolver.resolveForumListOrderingPermissionLevel(sessionUser);

		BCiForumBrowseViewOTO forumBrowseViewOTO = forumTOHelper.fillForumBrowseViewOTO(
				new BCcgdForumBrowseViewOTO(),
				forumItemList,
				forumCount,
				forumCreationPermissionLevel,
				forumTopicCreationPermissionLevel,
				forumListOrderingPermissionLevel);

		return forumBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM, paramName = FORUM_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyForumViewConfiguration(
			BCiViewConfigurationOTO aViewConfigurationOTO, BCcDataId aForumId) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.FORUM);

		BCiSessionUser sessionUser = getSessionUser();
		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.NONE);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCnPermissionLevel forumViewingPermissionLevel = forumSecurityResolver.resolveForumViewingPermissionLevel(sessionUser, aForumId);
		BCiForumContextDataOTO forumContextDataOTO = forumTOHelper.fillForumContextDataOTO(new BCcgdForumContextDataOTO(), forumEO);

		widgetPermissionLevelMap.put(BCnWidgetType.FORUM_DETAIL, forumViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.FORUM_DETAIL, forumContextDataOTO);

		resolveFavouriteForumTopicArticleWidgetConfiguration(sessionUser, widgetPermissionLevelMap, widgetContextMap);
		resolveSearchQueryWidgetConfiguration(sessionUser, widgetPermissionLevelMap, widgetContextMap);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM, paramName = FORUM_ID_PARAM_NAME)
	public BCiForumDetailOTO getForumDetail(BCcDataId aForumId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.NONE);

		BCnPermissionLevel forumCategoryCreationPermissionLevel = forumSecurityResolver.resolveForumCategoryCreationPermissionLevel(
				sessionUser,
				forumEO.getForumId());
		BCnPermissionLevel forumTopicCreationPermissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
				sessionUser,
				forumEO.getForumId(),
				null);
		BCnPermissionLevel forumDeletionPermissionLevel = forumSecurityResolver.resolveForumDeletionPermissionLevel(
				sessionUser,
				forumEO.getForumId());
		BCnPermissionLevel forumActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumActivityTogglingPermissionLevel(
				sessionUser,
				forumEO.getForumId());
		BCnPermissionLevel forumVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumVisibilityTogglingPermissionLevel(
				sessionUser,
				forumEO.getForumId());

		BCiForumDetailOTO forumDetailOTO = forumTOHelper.fillForumDetailOTO(
				new BCcgdForumDetailOTO(),
				forumEO,
				forumCategoryCreationPermissionLevel,
				forumTopicCreationPermissionLevel,
				forumDeletionPermissionLevel,
				forumActivityTogglingPermissionLevel,
				forumVisibilityTogglingPermissionLevel);

		return forumDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_LIST)
	public BCiForumViewOTO getForumView() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);
		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		List<BCcForumEO> forumList = forumDAO.getForumList(
				sessionUser.getCurrentDepartmentId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getForumCategoryExist(),
				null,
				null);

		Map<BCcDataId, Long> forumCategoryTopicCountMap = forumDAO.getForumCategoryTopicCountMap(
				sessionUser.getCurrentDepartmentId(),
				null,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, Long> forumCategoryArticleCountMap = forumDAO.getForumCategoryArticleCountMap(
				sessionUser.getCurrentDepartmentId(),
				null,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumCategoryLastForumTopicArticleMap = forumDAO.getForumCategoryLastForumTopicArticleMap(
				sessionUser.getCurrentDepartmentId(),
				null,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());

		Map<BCcMemberEO, BCiMemberInfoOTO> memberMap = new HashMap<>();

		List<BCiForumItemOTO> forumItemList = new ArrayList<>(forumList.size());
		for (BCcForumEO forumEO : forumList) {
			BCnPermissionLevel forumViewingPermissionLevel = forumSecurityResolver.resolveForumViewingPermissionLevel(
					sessionUser,
					forumEO.getForumId());
			if (!BCnPermissionLevel.ENABLED.equals(forumViewingPermissionLevel)) {
				continue;
			}

			BCiForumItemOTO forumItemOTO = resolveForumItem(
					sessionUser,
					forumSecurityCondition,
					forumEO,
					forumCategoryTopicCountMap,
					forumCategoryArticleCountMap,
					forumCategoryLastForumTopicArticleMap,
					memberMap);

			forumItemList.add(forumItemOTO);
		}
		List<BCiForumTopicItemOTO> favouriteForumTopicItemList = resolveFavouriteTopicItemList(
				sessionUser,
				memberEO.getMemberId(),
				forumSecurityCondition,
				null,
				null);

		BCnPermissionLevel forumCreationPermissionLevel = forumSecurityResolver.resolveForumCreationPermissionLevel(sessionUser);
		BCnPermissionLevel forumListOrderingPermissionLevel = forumSecurityResolver.resolveForumListOrderingPermissionLevel(sessionUser);

		BCiForumViewOTO forumViewOTO = forumTOHelper.fillForumViewOTO(
				new BCcgdForumViewOTO(),
				favouriteForumTopicItemList,
				forumItemList,
				forumCreationPermissionLevel,
				forumListOrderingPermissionLevel);

		return forumViewOTO;
	}

	/**
	 * Resolves the forum item
	 *
	 * @param aSessionUser the session user
	 * @param aForumSecurityCondition forum security condition
	 * @param aForumEO the forum EO
	 * @param aForumCategoryTopicCountMap ...
	 * @param aForumCategoryArticleCountMap ...
	 * @param aForumCategoryLastForumTopicArticleMap ...
	 * @param aMemberMap ...
	 * @return the forum item
	 */
	private BCiForumItemOTO resolveForumItem(
			BCiSessionUser aSessionUser,
			BCiForumSecurityCondition aForumSecurityCondition,
			BCcForumEO aForumEO,
			Map<BCcDataId, Long> aForumCategoryTopicCountMap,
			Map<BCcDataId, Long> aForumCategoryArticleCountMap,
			Map<BCcDataId, BCcDataId> aForumCategoryLastForumTopicArticleMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		List<BCiForumCategoryItemOTO> forumCategoryItemList = resolveForumCategoryItemList(
				aSessionUser,
				aForumEO.getForumId(),
				aForumSecurityCondition,
				false,
				null,
				null,
				aForumCategoryTopicCountMap,
				aForumCategoryArticleCountMap,
				aForumCategoryLastForumTopicArticleMap,
				aMemberMap);

		BCnPermissionLevel forumCategoryCreationPermissionLevel = forumSecurityResolver.resolveForumCategoryCreationPermissionLevel(
				aSessionUser,
				aForumEO.getForumId());
		BCnPermissionLevel forumDeletionPermissionLevel = forumSecurityResolver.resolveForumDeletionPermissionLevel(
				aSessionUser,
				aForumEO.getForumId());
		BCnPermissionLevel forumActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumActivityTogglingPermissionLevel(
				aSessionUser,
				aForumEO.getForumId());
		BCnPermissionLevel forumVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumVisibilityTogglingPermissionLevel(
				aSessionUser,
				aForumEO.getForumId());

		BCiForumItemOTO forumItemOTO = forumTOHelper.fillForumItemOTO(
				new BCcgdForumItemOTO(),
				aForumEO,
				forumCategoryItemList,
				forumDeletionPermissionLevel,
				forumCategoryCreationPermissionLevel,
				forumActivityTogglingPermissionLevel,
				forumVisibilityTogglingPermissionLevel);

		return forumItemOTO;
	}

	private List<BCiForumCategoryItemOTO> resolveForumCategoryItemList(
			BCiSessionUser aSessionUser,
			BCcDataId aForumId,
			BCiForumSecurityCondition aForumSecurityCondition,
			boolean aApplyLastArticleSortOrder,
			Integer aStartIndex,
			Integer aRecordCount,
			Map<BCcDataId, Long> aForumCategoryTopicCountMap,
			Map<BCcDataId, Long> aForumCategoryArticleCountMap,
			Map<BCcDataId, BCcDataId> aForumCategoryLastForumTopicArticleMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		List<BCcForumCategoryEO> forumCategoryList = forumDAO.getForumCategoryList(
				aForumId,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(),
				aApplyLastArticleSortOrder,
				aStartIndex,
				aRecordCount);

		Stream<BCcForumCategoryEO> forumCategoryStream = forumCategoryList.stream();
		if (!aApplyLastArticleSortOrder) {
			forumCategoryStream = forumCategoryStream
					.sorted((aO1, aO2) -> {

						boolean same = aO1.isPinned() == aO2.isPinned();
						if (!same) {
							return aO1.isPinned() ? -1 : 1;
						}

						if (aO1.isPinned()) {
							int result = aO2.getPinChangedAt().compareTo(aO1.getPinChangedAt());
							if (result != 0) {
								return result;
							}
						}
						else {
							Collator collator = Collator.getInstance(LocaleContextHolder.getLocale());

							int result = collator.compare(aO1.getForumCategoryName(), aO2.getForumCategoryName());
							if (result != 0) {
								return result;
							}
						}

						return aO1.getForumCategoryId().compareTo(aO2.getForumCategoryId());
					});
		}

		List<BCiForumCategoryItemOTO> forumCategoryItemList = forumCategoryStream.map(forumCategoryEO -> {
			BCiForumCategoryItemOTO forumCategoryItemOTO = resolveForumCategoryItem(
					aSessionUser,
					forumCategoryEO,
					aForumCategoryTopicCountMap,
					aForumCategoryArticleCountMap,
					aForumCategoryLastForumTopicArticleMap,
					aMemberMap);

			return forumCategoryItemOTO;
		}).collect(Collectors.toList());

		return forumCategoryItemList;
	}

	/**
	 * Resolves the forum category item
	 *
	 * @param aSessionUser the session user
	 * @param aForumCategoryEO the forum category EO
	 * @param aForumCategoryTopicCountMap ...
	 * @param aForumCategoryArticleCountMap ...
	 * @param aForumCategoryLastForumTopicArticleMap ...
	 * @param aMemberMap ...
	 * @return the forum category item
	 */
	private BCiForumCategoryItemOTO resolveForumCategoryItem(
			BCiSessionUser aSessionUser,
			BCcForumCategoryEO aForumCategoryEO,
			Map<BCcDataId, Long> aForumCategoryTopicCountMap,
			Map<BCcDataId, Long> aForumCategoryArticleCountMap,
			Map<BCcDataId, BCcDataId> aForumCategoryLastForumTopicArticleMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcDataId forumCategoryId = aForumCategoryEO.getForumCategoryId();

		Long topicCount = aForumCategoryTopicCountMap.get(forumCategoryId);
		Long articleCount = aForumCategoryArticleCountMap.get(forumCategoryId);
		BCcDataId forumTopicArticleId = aForumCategoryLastForumTopicArticleMap.get(forumCategoryId);

		BCiForumArticleInfoOTO lastForumArticleInfoOTO = null;
		if (forumTopicArticleId != null) {
			BCiForumDAO forumDAO = getDaoManager().getForumDAO();

			BCcForumTopicArticleEO forumTopicArticleEO = forumDAO.getForumTopicArticle(forumTopicArticleId, LockMode.NONE);

			lastForumArticleInfoOTO = forumTOResolver.resolveForumArticleInfo(aSessionUser, forumTopicArticleEO, aMemberMap);
		}

		BCiForumCategoryItemOTO forumCategoryItemOTO = forumTOHelper.fillForumCategoryItemOTO(
				new BCcgdForumCategoryItemOTO(),
				aForumCategoryEO,
				topicCount == null ? 0 : topicCount.intValue(),
				articleCount == null ? 0 : articleCount.intValue(),
				lastForumArticleInfoOTO);

		return forumCategoryItemOTO;

	}

	/**
	 * Resolves the list of favourite forum topic items
	 *
	 * @param aSessionUser the session user
	 * @param aMemberId the member id
	 * @param aForumSecurityCondition security condition
	 * @param aStartIndex start index
	 * @param aRecordCount record count
	 * @return the list of favourite forum topic items
	 */

	private List<BCiForumTopicItemOTO> resolveFavouriteTopicItemList(
			BCiSessionUser aSessionUser,
			BCcDataId aMemberId,
			BCiForumSecurityCondition aForumSecurityCondition,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCiDaoManager daoManager = getDaoManager();

		BCiForumDAO forumDAO = daoManager.getForumDAO();

		List<BCcForumTopicEO> favouriteForumTopicList = forumDAO.getFavouriteForumTopicList(
				aMemberId,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(),
				aForumSecurityCondition.getVisibleSince(),
				aStartIndex,
				aRecordCount);

		if (favouriteForumTopicList.isEmpty()) {
			return Collections.emptyList();
		}

		BCcDataId[] favouriteForumTopicIds = favouriteForumTopicList.stream()
				.map(BCcForumTopicEO::getForumTopicId)
				.toArray(BCcDataId[]::new);
		List<BCiForumTopicItemOTO> favouriteForumTopicItemList = resolveForumTopicItemList(
				aSessionUser,
				favouriteForumTopicList,
				aForumSecurityCondition,
				null,
				favouriteForumTopicIds,
				aMemberId);

		return favouriteForumTopicItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM, paramName = FORUM_ID_PARAM_NAME)
	public BCiForumItemOTO getForumItem(BCcDataId aForumId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.NONE);

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		Map<BCcDataId, Long> forumCategoryTopicCountMap = forumDAO.getForumCategoryTopicCountMap(
				null,
				new BCcDataId[] { aForumId },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, Long> forumCategoryArticleCountMap = forumDAO.getForumCategoryArticleCountMap(
				null,
				new BCcDataId[] { aForumId },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumCategoryLastForumTopicArticleMap = forumDAO.getForumCategoryLastForumTopicArticleMap(
				null,
				new BCcDataId[] { aForumId },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());

		Map<BCcMemberEO, BCiMemberInfoOTO> memberMap = new HashMap<>();

		BCiForumItemOTO forumItemOTO = resolveForumItem(
				sessionUser,
				forumSecurityCondition,
				forumEO,
				forumCategoryTopicCountMap,
				forumCategoryArticleCountMap,
				forumCategoryLastForumTopicArticleMap,
				memberMap);

		return forumItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.CREATE_FORUM)
	public BCcDataId createForum(BCiNewForumITO aNewForumITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(sessionUser.getCurrentDepartmentId());

		validateForumName(null, departmentEO, aNewForumITO.getForumName());

		Integer sortOrder = forumDAO.getMaximalForumSortOrder();
		sortOrder++;

		BCcForumEO forumEO = new BCcForumEO();
		forumEO.setDepartment(departmentEO);
		forumEO.setForumName(aNewForumITO.getForumName());
		forumEO.setActive(true);
		forumEO.setVisible(true);
		forumEO.setSortOrder(sortOrder);

		forumEO = forumDAO.insertForum(forumEO);

		return forumEO.getForumId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.DELETE_FORUM, paramName = FORUM_ID_PARAM_NAME)
	public void deleteForum(BCcDataId aForumId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.PESSIMISTIC_WRITE);

		forumEO.setChangeTimestamp(aChangeTimestamp);

		forumDAO.deleteForum(forumEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_ACTIVITY, paramName = FORUM_ID_PARAM_NAME)
	public void toggleForumActivity(BCcDataId aForumId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.PESSIMISTIC_WRITE);

		forumEO.setActive(!forumEO.isActive());
		forumEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_VISIBILITY, paramName = FORUM_ID_PARAM_NAME)
	public void toggleForumVisibility(BCcDataId aForumId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.PESSIMISTIC_WRITE);

		forumEO.setVisible(!forumEO.isVisible());
		forumEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.ORDER_FORUM_LIST)
	public void orderForumList(List<BCcDataId> aForumItemList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		List<BCcForumEO> forumList = forumDAO.getForumList(sessionUser.getCurrentDepartmentId(), null, null, null, null, null);
		if (forumList.size() != aForumItemList.size()) {
			throw new IllegalArgumentException("Invalid size of the forum items!");
		}

		Integer sortOrder = forumDAO.getMaximalForumSortOrder();

		Map<BCcDataId, BCcForumEO> forumMap = forumList.stream().collect(Collectors.toMap(BCcForumEO::getForumId, item -> item));
		for (BCcDataId forumId : aForumItemList) {
			BCcForumEO forumEO = forumMap.get(forumId);
			if (forumEO == null) {
				throw new BCxDataNotFoundException("The forum [" + forumId + "] hasn't been found!");
			}

			forumEO.setSortOrder(++sortOrder);
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_LIST)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		List<BCcForumEO> forumList = forumDAO.getForumList(
				sessionUser.getCurrentDepartmentId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getForumCategoryExist(),
				null, null);

		List<BCiKeyValueOTO<BCcDataId, String>> forumItemList = new ArrayList<>(forumList.size());
		for (BCcForumEO forumEO : forumList) {
			BCnPermissionLevel forumViewingPermissionLevel = forumSecurityResolver.resolveForumViewingPermissionLevel(
					sessionUser,
					forumEO.getForumId());
			if (!BCnPermissionLevel.ENABLED.equals(forumViewingPermissionLevel)) {
				continue;
			}

			BCiKeyValueOTO<BCcDataId, String> forumItemOTO = forumTOHelper.fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					forumEO.getForumId(),
					forumEO.getForumName());

			forumItemList.add(forumItemOTO);
		}

		return forumItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_CATEGORY_LIST, paramName = FORUM_ID_PARAM_NAME)
	public BCiForumCategoryBrowseViewOTO getForumCategoryBrowseView(BCcDataId aForumId, Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		Map<BCcDataId, Long> forumCategoryTopicCountMap = forumDAO.getForumCategoryTopicCountMap(
				null,
				new BCcDataId[] { aForumId },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, Long> forumCategoryArticleCountMap = forumDAO.getForumCategoryArticleCountMap(
				null,
				new BCcDataId[] { aForumId },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumCategoryLastForumTopicArticleMap = forumDAO.getForumCategoryLastForumTopicArticleMap(
				null,
				new BCcDataId[] { aForumId },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());

		List<BCiForumCategoryItemOTO> forumCategoryList = resolveForumCategoryItemList(
				sessionUser,
				aForumId,
				forumSecurityCondition,
				true,
				aStartIndex,
				aRecordCount,
				forumCategoryTopicCountMap,
				forumCategoryArticleCountMap,
				forumCategoryLastForumTopicArticleMap,
				new HashMap<>());

		Long forumCategoryCount = forumDAO.getForumCategoryCount(
				aForumId,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible());

		BCiForumCategoryBrowseViewOTO forumCategoryBrowseViewOTO = forumTOHelper.fillForumCategoryBrowseViewOTO(
				new BCcgdForumCategoryBrowseViewOTO(),
				forumCategoryList,
				forumCategoryCount);

		return forumCategoryBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_CATEGORY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyForumCategoryViewConfiguration(
			BCiViewConfigurationOTO aViewConfigurationOTO, BCcDataId aForumCategoryId) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.FORUM_CATEGORY);

		BCiSessionUser sessionUser = getSessionUser();
		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.NONE);

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCnPermissionLevel forumCategoryViewingPermissionLevel = forumSecurityResolver.resolveForumCategoryViewingPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCiForumCategoryContextDataOTO forumCategoryContextDataOTO = forumTOHelper.fillForumCategoryContextDataOTO(
				new BCcgdForumCategoryContextDataOTO(),
				forumCategoryEO);

		widgetPermissionLevelMap.put(BCnWidgetType.FORUM_CATEGORY_DETAIL, forumCategoryViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.FORUM_CATEGORY_DETAIL, forumCategoryContextDataOTO);

		resolveFavouriteForumTopicArticleWidgetConfiguration(sessionUser, widgetPermissionLevelMap, widgetContextMap);
		resolveSearchQueryWidgetConfiguration(sessionUser, widgetPermissionLevelMap, widgetContextMap);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_CATEGORY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public BCiForumCategoryDetailOTO getForumCategoryDetail(BCcDataId aForumCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.NONE);

		BCnPermissionLevel forumTopicCreationPermissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
				sessionUser,
				null,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryDeletionPermissionLevel = forumSecurityResolver.resolveForumCategoryDeletionPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumCategoryActivityTogglingPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumCategoryVisibilityTogglingPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryPinTogglingPermissionLevel = forumSecurityResolver.resolveForumCategoryPinTogglingPermissionLevel(
				sessionUser,
				aForumCategoryId);

		BCigdForumCategoryDetailOTO forumCategoryDetailOTO = forumTOHelper.fillForumCategoryDetailOTO(
				new BCcgdForumCategoryDetailOTO(),
				forumCategoryEO,
				forumTopicCreationPermissionLevel,
				forumCategoryDeletionPermissionLevel,
				forumCategoryActivityTogglingPermissionLevel,
				forumCategoryVisibilityTogglingPermissionLevel,
				forumCategoryPinTogglingPermissionLevel);

		return forumCategoryDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_CATEGORY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public BCiForumCategoryViewOTO getForumCategoryView(BCcDataId aForumCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.NONE);

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		List<BCcForumTopicEO> forumTopicList = forumDAO.getForumTopicList(
				null,
				forumCategoryEO.getForumCategoryId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				memberEO.getUserId(),
				null,
				null,
				false, null,
				null);
		List<BCiForumTopicItemOTO> forumTopicItemList = resolveForumTopicItemList(
				sessionUser,
				forumTopicList,
				forumSecurityCondition,
				aForumCategoryId,
				null,
				memberEO.getMemberId());

		forumTopicItemList.sort((aO1, aO2) -> {
			boolean same = aO1.isPinned() == aO2.isPinned();
			if (!same) {
				return aO1.isPinned() ? -1 : 1;
			}

			Date createdAt1 = aO1.getLastArticle().getCreatedAt();
			Date createdAt2 = aO2.getLastArticle().getCreatedAt();

			int result = createdAt2.compareTo(createdAt1);
			if (result != 0) {
				return result;
			}

			return aO1.getForumTopicId().compareTo(aO2.getForumTopicId());
		});

		BCnPermissionLevel forumTopicCreationPermissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
				sessionUser,
				null,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryDeletionPermissionLevel = forumSecurityResolver.resolveForumCategoryDeletionPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumCategoryActivityTogglingPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumCategoryVisibilityTogglingPermissionLevel(
				sessionUser,
				aForumCategoryId);
		BCnPermissionLevel forumCategoryPinTogglingPermissionLevel = forumSecurityResolver.resolveForumCategoryPinTogglingPermissionLevel(
				sessionUser,
				aForumCategoryId);

		BCiForumCategoryViewOTO forumCategoryViewOTO = forumTOHelper.fillForumCategoryViewOTO(
				new BCcgdForumCategoryViewOTO(),
				forumCategoryEO,
				forumTopicItemList,
				forumTopicCreationPermissionLevel,
				forumCategoryDeletionPermissionLevel,
				forumCategoryActivityTogglingPermissionLevel,
				forumCategoryVisibilityTogglingPermissionLevel,
				forumCategoryPinTogglingPermissionLevel);
		return forumCategoryViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_CATEGORY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public BCiForumCategoryItemOTO getForumCategoryItem(BCcDataId aForumCategoryId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.NONE);
		BCcForumEO forumEO = forumCategoryEO.getForum();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		Map<BCcDataId, Long> forumCategoryTopicCountMap = forumDAO.getForumCategoryTopicCountMap(
				null,
				new BCcDataId[] { forumEO.getForumId() },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());

		Map<BCcDataId, Long> forumCategoryArticleCountMap = forumDAO.getForumCategoryArticleCountMap(
				null,
				new BCcDataId[] { forumEO.getForumId() },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumCategoryLastForumTopicArticleMap = forumDAO.getForumCategoryLastForumTopicArticleMap(
				null,
				new BCcDataId[] { forumEO.getForumId() },
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());

		Map<BCcMemberEO, BCiMemberInfoOTO> memberMap = new HashMap<>();

		BCiForumCategoryItemOTO forumCategoryItemOTO = resolveForumCategoryItem(
				sessionUser,
				forumCategoryEO,
				forumCategoryTopicCountMap,
				forumCategoryArticleCountMap,
				forumCategoryLastForumTopicArticleMap,
				memberMap);

		return forumCategoryItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.CREATE_FORUM_CATEGORY, paramName = "aNewForumCategoryITO.forumId")
	public BCcDataId createForumCategory(BCiNewForumCategoryITO aNewForumCategoryITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcDataId forumId = aNewForumCategoryITO.getForumId();
		BCcForumEO forumEO = forumDAO.getForum(forumId, LockMode.PESSIMISTIC_WRITE);

		validateForumCategoryName(null, forumEO, aNewForumCategoryITO.getForumCategoryName());

		BCcForumCategoryEO forumCategoryEO = new BCcForumCategoryEO();
		forumCategoryEO.setForum(forumEO);
		forumCategoryEO.setForumCategoryName(aNewForumCategoryITO.getForumCategoryName());
		forumCategoryEO.setActive(true);
		forumCategoryEO.setVisible(true);
		forumCategoryEO.setPinned(false);
		forumCategoryEO.setPinChangedAt(BCsDateTimeUtils.createCurrentDate());

		forumCategoryEO = forumDAO.insertForumCategory(forumCategoryEO);

		return forumCategoryEO.getForumCategoryId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.DELETE_FORUM_CATEGORY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public void deleteForumCategory(BCcDataId aForumCategoryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.PESSIMISTIC_WRITE);

		forumCategoryEO.setChangeTimestamp(aChangeTimestamp);

		forumDAO.deleteForumCategory(forumCategoryEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_CATEGORY_ACTIVITY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public void toggleForumCategoryActivity(BCcDataId aForumCategoryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.PESSIMISTIC_WRITE);

		forumCategoryEO.setActive(!forumCategoryEO.isActive());
		forumCategoryEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_CATEGORY_VISIBILITY, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public void toggleForumCategoryVisibility(BCcDataId aForumCategoryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.PESSIMISTIC_WRITE);

		forumCategoryEO.setVisible(!forumCategoryEO.isVisible());
		forumCategoryEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_CATEGORY_PIN, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public void toggleForumCategoryPin(BCcDataId aForumCategoryId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.PESSIMISTIC_WRITE);

		forumCategoryEO.setPinned(!forumCategoryEO.isPinned());
		forumCategoryEO.setPinChangedAt(BCsDateTimeUtils.createCurrentDate());
		forumCategoryEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM, paramName = FORUM_ID_PARAM_NAME)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumCategoryList(BCcDataId aForumId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.NONE);

		Collection<BCcForumCategoryEO> forumCategoryCollection = forumEO.getForumCategoryCollection();

		List<BCiKeyValueOTO<BCcDataId, String>> forumCategoryItemList = new ArrayList<>(forumCategoryCollection.size());

		forumCategoryCollection.stream()
				.sorted((aO1, aO2) -> {

					Collator collator = Collator.getInstance(LocaleContextHolder.getLocale());

					int result = collator.compare(aO1.getForumCategoryName(), aO2.getForumCategoryName());
					if (result != 0) {
						return result;
					}

					return aO1.getForumCategoryId().compareTo(aO2.getForumCategoryId());
				})
				.forEach(forumCategoryEO -> {
					BCcDataId forumCategoryId = forumCategoryEO.getForumCategoryId();

					BCnPermissionLevel forumCategoryViewingPermissionLevel = forumSecurityResolver.resolveForumCategoryViewingPermissionLevel(
							sessionUser,
							forumCategoryId);
					if (!BCnPermissionLevel.ENABLED.equals(forumCategoryViewingPermissionLevel)) {
						return;
					}

					BCiKeyValueOTO<BCcDataId, String> forumCategoryItemOTO = forumTOHelper.fillKeyValueOTO(
							new BCcgdKeyValueOTO<>(),
							forumCategoryEO.getForumCategoryId(),
							forumCategoryEO.getForumCategoryName());

					forumCategoryItemList.add(forumCategoryItemOTO);
				});

		return forumCategoryItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC_LIST, paramName = FORUM_CATEGORY_ID_PARAM_NAME)
	public BCiForumTopicBrowseViewOTO getForumTopicBrowseView(
			BCcDataId aForumCategoryId, Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiForumDAO forumDAO = daoManager.getForumDAO();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);
		BCcMemberEO memberEO = memberDAO.findMember(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		List<BCcForumTopicEO> forumTopicList = forumDAO.getForumTopicList(
				null,
				aForumCategoryId,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				memberEO.getUserId(),
				null,
				null,
				true,
				aStartIndex,
				aRecordCount);

		Long forumTopicCount = forumDAO.getForumTopicCount(
				aForumCategoryId,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				sessionUser.getUserId());

		List<BCiForumTopicItemOTO> forumTopicItemList = resolveForumTopicItemList(
				sessionUser,
				forumTopicList,
				forumSecurityCondition,
				aForumCategoryId,
				null,
				memberEO.getMemberId());

		BCiForumTopicBrowseViewOTO forumTopicBrowseViewOTO = forumTOHelper.fillForumTopicBrowseViewOTO(
				new BCcgdForumTopicBrowseViewOTO(),
				forumTopicItemList,
				forumTopicCount);

		return forumTopicBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyForumTopicViewConfiguration(
			BCiViewConfigurationOTO aViewConfigurationOTO, BCcDataId aForumTopicId, BCcDataId aArticleId) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.FORUM_TOPIC);

		BCiSessionUser sessionUser = getSessionUser();
		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);
		BCcForumTopicArticleEO forumTopicArticleEO = aArticleId != null ? resolveForumTopicArticle(aArticleId) : null;

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextMap = new HashMap<>();

		BCnPermissionLevel forumTopicViewingPermissionLevel = forumSecurityResolver.resolveForumTopicViewingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCiForumTopicContextDataOTO forumTopicContextDataOTO = forumTOHelper.fillForumTopicContextDataOTO(
				new BCcgdForumTopicContextDataOTO(),
				forumTopicEO,
				forumTopicArticleEO);

		widgetPermissionLevelMap.put(BCnWidgetType.FORUM_TOPIC_DETAIL, forumTopicViewingPermissionLevel);
		widgetContextMap.put(BCnWidgetType.FORUM_TOPIC_DETAIL, forumTopicContextDataOTO);

		resolveFavouriteForumTopicArticleWidgetConfiguration(sessionUser, widgetPermissionLevelMap, widgetContextMap);
		resolveSearchQueryWidgetConfiguration(sessionUser, widgetPermissionLevelMap, widgetContextMap);

		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public BCiForumTopicDetailOTO getForumTopicDetail(
			BCcDataId aForumTopicId, BCcDataId aArticleId, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCcForumTopicSettingEO forumTopicSettingEO = forumDAO.findForumTopicSetting(aForumTopicId, memberEO.getMemberId());

		BCiRecordPositionInResultSetOTO articleRecordPositionOTO = null;
		if ((aArticleId != null) && (aRecordCount != null)) {
			articleRecordPositionOTO = forumDAO.getForumTopicArticlePositionByFilter(aForumTopicId, aArticleId, aRecordCount);
		}

		BCnPermissionLevel forumArticleCreationPermissionLevel = forumSecurityResolver.resolveForumArticleCreationPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicDeletionPermissionLevel = forumSecurityResolver.resolveForumTopicDeletionPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicActivityTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicVisibilityTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicPinTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicPinTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicFavouriteFlagTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicFavouriteFlagTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicNotificationTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicNotificationTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);

		BCiForumTopicDetailOTO forumTopicDetailOTO = forumTOHelper.fillForumTopicDetailOTO(
				new BCcgdForumTopicDetailOTO(),
				forumTopicEO,
				forumTopicSettingEO,
				articleRecordPositionOTO,
				forumArticleCreationPermissionLevel,
				forumTopicDeletionPermissionLevel,
				forumTopicActivityTogglingPermissionLevel,
				forumTopicVisibilityTogglingPermissionLevel,
				forumTopicPinTogglingPermissionLevel,
				forumTopicFavouriteFlagTogglingPermissionLevel,
				forumTopicNotificationTogglingPermissionLevel);

		return forumTopicDetailOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public BCiForumTopicViewOTO getForumTopicView(BCcDataId aForumTopicId, BCcDataId aArticleId, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCcForumTopicSettingEO forumTopicSettingEO = forumDAO.findForumTopicSetting(aForumTopicId, memberEO.getMemberId());

		BCiRecordPositionInResultSetOTO articleRecordPositionOTO = null;
		if ((aArticleId != null) && (aRecordCount != null)) {
			articleRecordPositionOTO = forumDAO.getForumTopicArticlePositionByFilter(aForumTopicId, aArticleId, aRecordCount);
		}

		BCnPermissionLevel forumArticleCreationPermissionLevel = forumSecurityResolver.resolveForumArticleCreationPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicDeletionPermissionLevel = forumSecurityResolver.resolveForumTopicDeletionPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicActivityTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicActivityTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicVisibilityTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicVisibilityTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicPinTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicPinTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicFavouriteFlagTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicFavouriteFlagTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);
		BCnPermissionLevel forumTopicNotificationTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicNotificationTogglingPermissionLevel(
				sessionUser,
				aForumTopicId);

		BCiForumTopicViewOTO forumTopicViewOTO = forumTOHelper.fillForumTopicViewOTO(
				new BCcgdForumTopicViewOTO(),
				forumTopicEO,
				forumTopicSettingEO,
				articleRecordPositionOTO,
				forumArticleCreationPermissionLevel,
				forumTopicDeletionPermissionLevel,
				forumTopicActivityTogglingPermissionLevel,
				forumTopicVisibilityTogglingPermissionLevel,
				forumTopicPinTogglingPermissionLevel,
				forumTopicFavouriteFlagTogglingPermissionLevel,
				forumTopicNotificationTogglingPermissionLevel);
		return forumTopicViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public BCiForumTopicItemOTO getForumTopicItem(BCcDataId aForumTopicId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();

		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		BCcDataId[] forumTopicIds = new BCcDataId[] {
				aForumTopicId
		};

		Map<BCcDataId, Long> forumTopicArticleCountMap = forumDAO.getForumTopicArticleCountMap(
				null,
				forumTopicIds,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, Long> forumTopicVisitCountMap = forumDAO.getForumTopicVisitCountMap(
				null,
				null,
				forumTopicIds,
				null,
				null,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(), forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumTopicAuthorMap = forumDAO.getForumTopicAuthorMap(
				null,
				forumTopicIds,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumTopicLastForumTopicArticleMap = forumDAO.getForumTopicLastForumTopicArticleMap(
				null,
				forumTopicIds,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());
		List<BCcForumTopicSettingEO> forumTopicSettingList = forumDAO.getForumTopicSettingList(
				null,
				forumTopicIds,
				memberEO.getMemberId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());

		Map<BCcDataId, BCcForumTopicSettingEO> forumTopicSettingMap = forumTopicSettingList.stream()
				.collect(Collectors.toMap(item -> item.getForumTopic().getForumTopicId(), item -> item));

		BCiForumTopicItemOTO forumTopicItemOTO = resolveForumTopicItem(
				sessionUser,
				forumTopicEO,
				forumTopicArticleCountMap,
				forumTopicVisitCountMap,
				forumTopicAuthorMap,
				forumTopicLastForumTopicArticleMap,
				forumTopicSettingMap,
				null);

		return forumTopicItemOTO;
	}

	/**
	 * Resolves the forum topic item
	 *
	 * @param aSessionUser the session user
	 * @param aForumTopicEO the forum topic EO
	 * @param aForumTopicArticleCountMap the map of the forum topic article count
	 * @param aForumTopicVisitCountMap the map of the forum topic visit count
	 * @param aForumTopicAuthorMap the map of the forum topic author
	 * @param aForumTopicLastForumTopicArticleMap the map of the forum topic last forum topic articles
	 * @param aForumTopicSettingMap the map of the forum topic settings
	 * @param aMemberMap the map with the cached members
	 * @return the forum topic item
	 */
	private BCiForumTopicItemOTO resolveForumTopicItem(
			BCiSessionUser aSessionUser,
			BCcForumTopicEO aForumTopicEO,
			Map<BCcDataId, Long> aForumTopicArticleCountMap,
			Map<BCcDataId, Long> aForumTopicVisitCountMap,
			Map<BCcDataId, BCcDataId> aForumTopicAuthorMap,
			Map<BCcDataId, BCcDataId> aForumTopicLastForumTopicArticleMap,
			Map<BCcDataId, BCcForumTopicSettingEO> aForumTopicSettingMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcDataId forumTopicId = aForumTopicEO.getForumTopicId();

		Long articleCount = aForumTopicArticleCountMap.get(forumTopicId);
		Long visitCount = aForumTopicVisitCountMap.get(forumTopicId);
		BCcDataId memberId = aForumTopicAuthorMap.get(forumTopicId);
		BCcDataId forumTopicArticleId = aForumTopicLastForumTopicArticleMap.get(forumTopicId);

		BCiMemberInfoOTO authorOTO = null;
		if (memberId != null) {
			authorOTO = memberTOResolver.getMemberInfo(aSessionUser, memberId);
		}

		BCiForumArticleInfoOTO lastArticleInfoOTO = null;
		if (forumTopicArticleId != null) {
			BCiForumDAO forumDAO = getDaoManager().getForumDAO();

			BCcForumTopicArticleEO forumTopicArticleEO = forumDAO.getForumTopicArticle(forumTopicArticleId, LockMode.NONE);

			lastArticleInfoOTO = forumTOResolver.resolveForumArticleInfo(aSessionUser, forumTopicArticleEO, aMemberMap);
		}

		BCcForumTopicSettingEO forumTopicSettingEO = aForumTopicSettingMap.get(forumTopicId);

		BCnPermissionLevel forumTopicFavouriteFlagTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicFavouriteFlagTogglingPermissionLevel(
				aSessionUser,
				forumTopicId);
		BCnPermissionLevel forumTopicNotificationTogglingPermissionLevel = forumSecurityResolver.resolveForumTopicNotificationTogglingPermissionLevel(
				aSessionUser,
				forumTopicId);

		BCiForumTopicItemOTO forumTopicItemOTO = forumTOHelper.fillForumTopicItemOTO(
				new BCcgdForumTopicItemOTO(),
				aForumTopicEO,
				forumTopicSettingEO,
				articleCount == null ? 0 : articleCount.intValue() - 1,
				visitCount == null ? 0 : visitCount.intValue(),
				authorOTO,
				lastArticleInfoOTO,
				forumTopicFavouriteFlagTogglingPermissionLevel,
				forumTopicNotificationTogglingPermissionLevel);

		return forumTopicItemOTO;
	}

	/**
	 * Resolves the forum topic items
	 *
	 * @param aSessionUser the session user
	 * @param aForumSecurityCondition forum security condition
	 * @param aForumCategoryId forum category id
	 * @param aForumTopicIds forum topic id
	 * @param aMemberId member id
	 * @return the forum topic item
	 */
	private List<BCiForumTopicItemOTO> resolveForumTopicItemList(
			BCiSessionUser aSessionUser,
			Collection<BCcForumTopicEO> aForumTopicCollection,
			BCiForumSecurityCondition aForumSecurityCondition,
			BCcDataId aForumCategoryId,
			BCcDataId[] aForumTopicIds,
			BCcDataId aMemberId) {

		if (aForumTopicCollection.isEmpty()) {
			return Collections.emptyList();
		}

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();

		Map<BCcDataId, Long> forumTopicArticleCountMap = forumDAO.getForumTopicArticleCountMap(
				aForumCategoryId,
				aForumTopicIds,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(), aForumSecurityCondition.getVisibleSince());
		Map<BCcDataId, Long> forumTopicVisitCountMap = forumDAO.getForumTopicVisitCountMap(
				null,
				aForumCategoryId,
				aForumTopicIds,
				null,
				null,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(), aForumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumTopicLastForumTopicArticleMap = forumDAO.getForumTopicLastForumTopicArticleMap(
				aForumCategoryId,
				aForumTopicIds,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(),
				aForumSecurityCondition.getVisibleSince());
		Map<BCcDataId, BCcDataId> forumTopicAuthorMap = forumDAO.getForumTopicAuthorMap(
				aForumCategoryId,
				aForumTopicIds,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(),
				aForumSecurityCondition.getVisibleSince());
		List<BCcForumTopicSettingEO> forumTopicSettingList = forumDAO.getForumTopicSettingList(
				aForumCategoryId,
				aForumTopicIds,
				aMemberId,
				aForumSecurityCondition.getIsActive(),
				aForumSecurityCondition.getIsVisible(),
				aForumSecurityCondition.getVisibleSince());

		Map<BCcDataId, BCcForumTopicSettingEO> forumTopicSettingMap = forumTopicSettingList.stream()
				.collect(Collectors.toMap(item -> item.getForumTopic().getForumTopicId(), item -> item));

		Map<BCcMemberEO, BCiMemberInfoOTO> memberMap = new HashMap<>();

		List<BCiForumTopicItemOTO> forumTopicItemList = new ArrayList<>(aForumTopicCollection.size());
		for (BCcForumTopicEO forumTopicEO : aForumTopicCollection) {

			BCcDataId forumTopicId = forumTopicEO.getForumTopicId();

			BCnPermissionLevel forumTopicViewingPermissionLevel = forumSecurityResolver.resolveForumTopicViewingPermissionLevel(
					aSessionUser,
					forumTopicId);
			if (!BCnPermissionLevel.ENABLED.equals(forumTopicViewingPermissionLevel)) {
				continue;
			}

			BCiForumTopicItemOTO forumTopicItemOTO = resolveForumTopicItem(
					aSessionUser,
					forumTopicEO,
					forumTopicArticleCountMap,
					forumTopicVisitCountMap,
					forumTopicAuthorMap,
					forumTopicLastForumTopicArticleMap,
					forumTopicSettingMap,
					memberMap);
			forumTopicItemList.add(forumTopicItemOTO);
		}

		return forumTopicItemList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createForumTopic(BCiNewForumTopicITO aNewForumTopicITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
				sessionUser,
				null,
				aNewForumTopicITO.getForumCategoryId());
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cant create forum topic!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcDataId forumCategoryId = aNewForumTopicITO.getForumCategoryId();
		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(forumCategoryId, LockMode.PESSIMISTIC_WRITE);

		validateForumTopicName(null, forumCategoryEO, aNewForumTopicITO.getForumTopicName());

		BCcForumTopicEO forumTopicEO = new BCcForumTopicEO();
		forumTopicEO.setForumCategory(forumCategoryEO);
		forumTopicEO.setForumTopicName(StringEscapeUtils.escapeHtml4(aNewForumTopicITO.getForumTopicName()));
		forumTopicEO.setActive(true);
		forumTopicEO.setVisible(true);
		forumTopicEO.setVisibleSince(null);
		forumTopicEO.setResponseAllowed(true);
		forumTopicEO.setPinned(false);
		forumTopicEO.setPinChangedAt(BCsDateTimeUtils.createCurrentDate());

		forumTopicEO = forumDAO.insertForumTopic(forumTopicEO);

		BCcForumTopicArticleEO forumTopicArticleEO = createForumTopicArticle(
				sessionUser,
				forumTopicEO,
				aNewForumTopicITO.getForumTopicName(),
				aNewForumTopicITO.getArticleText(),
				true);

		activityCoreService.insertForumTopicArticleActivity(
				sessionUser,
				BCnCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE,
				forumTopicArticleEO.getForumTopicArticleId());

		return forumTopicEO.getForumTopicId();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumListForNewTopic() {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(sessionUser, null, null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cant create forum topic!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, true);

		List<BCcForumEO> forumList = forumDAO.getForumList(
				sessionUser.getCurrentDepartmentId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getForumCategoryExist(),
				null, null);

		List<BCiKeyValueOTO<BCcDataId, String>> forumItemList = forumList.stream()
				.map(e -> forumTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getForumId(),
						e.getForumName()))
				.collect(Collectors.toList());

		return forumItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableForumCategoryListForNewTopic(BCcDataId aForumId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(sessionUser, aForumId, null);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cant create forum topic!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, true);

		List<BCcForumCategoryEO> forumCategoryList = forumDAO.getForumCategoryList(
				aForumId,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				false,
				null,
				null);

		List<BCiKeyValueOTO<BCcDataId, String>> forumCategoryItemList = forumCategoryList.stream()
				.filter(e -> {
					BCnPermissionLevel topicCreationPermissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
							sessionUser,
							null,
							e.getForumCategoryId());
					return BCnPermissionLevel.ENABLED.equals(topicCreationPermissionLevel);
				})
				.sorted((aO1, aO2) -> {

					Collator collator = Collator.getInstance(LocaleContextHolder.getLocale());

					int result = collator.compare(aO1.getForumCategoryName(), aO2.getForumCategoryName());
					if (result != 0) {
						return result;
					}

					return aO1.getForumCategoryId().compareTo(aO2.getForumCategoryId());
				})
				.map(e -> forumTOHelper.fillKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e.getForumCategoryId(),
						e.getForumCategoryName()))
				.collect(Collectors.toList());

		return forumCategoryItemList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.DELETE_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public void deleteForumTopic(BCcDataId aForumTopicId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.PESSIMISTIC_WRITE);

		forumTopicEO.setChangeTimestamp(aChangeTimestamp);

		Date deletedForumTopicCreationDate = forumTopicEO.getLastArticleCreatedAt();
		BCcForumCategoryEO forumCategoryEO = forumTopicEO.getForumCategory();

		forumDAO.deleteForumTopic(forumTopicEO);

		if (forumCategoryEO.getLastArticleCreatedAt() == null || (deletedForumTopicCreationDate != null
				&& !forumCategoryEO.getLastArticleCreatedAt().after(deletedForumTopicCreationDate))) {
			updateForumCategoryLastArticleCreatedAt(forumCategoryEO);
		}
	}

	private void updateForumCategoryLastArticleCreatedAt(BCcForumCategoryEO aForumCategoryEO) {

		Optional<Date> mostRecentForumTopicCreationDate = aForumCategoryEO.getForumTopicCollection().stream()
				.filter(item -> item.getLastArticleCreatedAt() != null)
				.map(BCcForumTopicEO::getLastArticleCreatedAt)
				.max(Date::compareTo);

		if (mostRecentForumTopicCreationDate.isPresent()) {
			aForumCategoryEO.setLastArticleCreatedAt(mostRecentForumTopicCreationDate.get());
		}
		else {
			aForumCategoryEO.setLastArticleCreatedAt(null);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public void visitForumTopic(BCcDataId aForumTopicId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);
		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());

		BCcForumTopicVisitEO forumTopicVisitEO = new BCcForumTopicVisitEO();
		forumTopicVisitEO.setForumTopic(forumTopicEO);
		forumTopicVisitEO.setMember(memberEO);
		forumTopicVisitEO.setVisitedAt(BCsDateTimeUtils.createCurrentDate());

		forumDAO.insertForumTopicVisit(forumTopicVisitEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_TOPIC_ACTIVITY, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public void toggleForumTopicActivity(BCcDataId aForumTopicId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.PESSIMISTIC_WRITE);

		forumTopicEO.setActive(!forumTopicEO.isActive());
		forumTopicEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_TOPIC_VISIBILITY, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public BCiVisibilityOTO getForumTopicVisibility(BCcDataId aForumTopicId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);

		BCiVisibilityOTO forumTopicVisibilityOTO = forumTOHelper.fillForumTopicVisibilityOTO(new BCcgdVisibilityOTO(), forumTopicEO);
		return forumTopicVisibilityOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_TOPIC_VISIBILITY, paramName = "aChangedVisibilityITO.dataId")
	public void toggleForumTopicVisibility(BCiChangedVisibilityITO aChangedVisibilityITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcDataId forumTopicId = aChangedVisibilityITO.getDataId();

		validateVisibility(aChangedVisibilityITO);

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(forumTopicId, LockMode.PESSIMISTIC_WRITE);

		forumTopicEO.setVisible(aChangedVisibilityITO.isVisible());
		forumTopicEO.setVisibleSince(aChangedVisibilityITO.getVisibleSince());
		forumTopicEO.setChangeTimestamp(aChangedVisibilityITO.getChangeTimestamp());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_TOPIC_PIN, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public void toggleForumTopicPin(BCcDataId aForumTopicId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.PESSIMISTIC_WRITE);

		forumTopicEO.setPinned(!forumTopicEO.isPinned());
		forumTopicEO.setPinChangedAt(BCsDateTimeUtils.createCurrentDate());
		forumTopicEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_TOPIC_FAVOURITE_FLAG, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public void toggleForumTopicFavouriteFlag(BCcDataId aForumTopicId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcForumTopicSettingEO forumTopicSettingEO = findOrCreateForumTopicSetting(sessionUser, aForumTopicId);

		forumTopicSettingEO.setFavourite(!forumTopicSettingEO.isFavourite());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.TOGGLE_FORUM_TOPIC_NOTIFICATION, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public void toggleForumTopicNotification(BCcDataId aForumTopicId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcForumTopicSettingEO forumTopicSettingEO = findOrCreateForumTopicSetting(sessionUser, aForumTopicId);

		forumTopicSettingEO.setNotified(!forumTopicSettingEO.isNotified());
	}

	/**
	 * Finds or creates the forum topic setting for the given user
	 *
	 * @param aSessionUser the session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return the forum topic setting
	 */
	private BCcForumTopicSettingEO findOrCreateForumTopicSetting(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.PESSIMISTIC_WRITE);

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());

		BCcForumTopicSettingEO forumTopicSettingEO = forumDAO.findForumTopicSetting(aForumTopicId, memberEO.getMemberId());
		if (forumTopicSettingEO == null) {
			forumTopicSettingEO = new BCcForumTopicSettingEO();
			forumTopicSettingEO.setForumTopic(forumTopicEO);
			forumTopicSettingEO.setMember(memberEO);
			forumTopicSettingEO.setFavourite(false);
			forumTopicSettingEO.setNotified(false);

			forumTopicSettingEO = forumDAO.insertForumTopicSetting(forumTopicSettingEO);
		}

		return forumTopicSettingEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_TOPIC, paramName = FORUM_TOPIC_ID_PARAM_NAME)
	public BCiForumArticleBrowseViewOTO getForumArticleBrowseView(BCcDataId aForumTopicId, Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCnPermissionLevel forumArticleCreationPermissionLevel = forumSecurityResolver.resolveForumArticleCreationPermissionLevel(
				sessionUser,
				aForumTopicId);

		List<BCcForumTopicArticleEO> forumTopicArticleList = forumDAO.getForumTopicArticleList(aForumTopicId, aStartIndex, aRecordCount);

		Map<BCcMemberEO, BCiMemberExtendedInfoOTO> memberMap = new HashMap<>();

		List<BCiForumArticleItemOTO> forumArticleItemList = forumTopicArticleList.stream()
				.map(item -> resolveForumArticleItem(sessionUser, item, memberMap, forumArticleCreationPermissionLevel))
				.collect(Collectors.toList());

		Long articleCount = forumDAO.getForumTopicArticleCount(aForumTopicId);

		BCiForumArticleBrowseViewOTO forumArticleBrowseViewOTO = forumTOHelper.fillForumArticleBrowseViewOTO(
				new BCcgdForumArticleBrowseViewOTO(),
				forumArticleItemList,
				articleCount);
		return forumArticleBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_ARTICLE, paramName = FORUM_ARTICLE_ID_PARAM_NAME)
	public BCiForumArticleItemOTO getForumArticleItem(BCcDataId aArticleId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);
		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();

		BCnPermissionLevel forumArticleCreationPermissionLevel = forumSecurityResolver.resolveForumArticleCreationPermissionLevel(
				sessionUser,
				forumTopicEO.getForumTopicId());

		BCiForumArticleItemOTO forumArticleItemOTO = resolveForumArticleItem(
				sessionUser,
				forumTopicArticleEO,
				null,
				forumArticleCreationPermissionLevel);
		return forumArticleItemOTO;
	}

	/**
	 * Resolves the forum article item
	 *
	 * @param aSessionUser the session user
	 * @param aForumTopicArticleEO the forum topic article EO
	 * @param aMemberMap the map with the members
	 * @param aForumArticleCreationPermissionLevel the permission level
	 * @return the forum article item
	 */
	private BCiForumArticleItemOTO resolveForumArticleItem(
			BCiSessionUser aSessionUser,
			BCcForumTopicArticleEO aForumTopicArticleEO,
			Map<BCcMemberEO, BCiMemberExtendedInfoOTO> aMemberMap,
			BCnPermissionLevel aForumArticleCreationPermissionLevel) {

		BCcArticleEO articleEO = aForumTopicArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		BCiMemberExtendedInfoOTO authorOTO = aMemberMap == null ? null : aMemberMap.get(memberEO);
		if (authorOTO == null) {
			authorOTO = memberTOResolver.getExtendedMemberInfo(aSessionUser, memberEO);
			if (aMemberMap != null) {
				aMemberMap.put(memberEO, authorOTO);
			}
		}

		BCnPermissionLevel forumArticleModificationPermissionLevel = forumSecurityResolver.resolveForumArticleModificationPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());
		BCnPermissionLevel forumArticleDeletionPermissionLevel = forumSecurityResolver.resolveForumArticleDeletionPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());
		BCnPermissionLevel forumArticleLikingPermissionLevel = forumSecurityResolver.resolveForumArticleLikingPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());

		BCiForumArticleItemOTO forumArticleItemOTO = forumTOHelper.fillForumArticleItemOTO(
				new BCcgdForumArticleItemOTO(),
				aForumTopicArticleEO,
				authorOTO,
				aForumArticleCreationPermissionLevel,
				forumArticleModificationPermissionLevel,
				forumArticleDeletionPermissionLevel,
				forumArticleLikingPermissionLevel);
		return forumArticleItemOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.CREATE_FORUM_ARTICLE, paramName = "aNewForumArticleITO.forumTopicId")
	public BCcDataId createForumArticle(BCiNewForumArticleITO aNewForumArticleITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aNewForumArticleITO.getForumTopicId(), LockMode.PESSIMISTIC_WRITE);

		BCcForumTopicArticleEO forumTopicArticleEO = createForumTopicArticle(
				sessionUser,
				forumTopicEO,
				null,
				aNewForumArticleITO.getArticleText(),
				false);
		BCcArticleEO articleEO = forumTopicArticleEO.getArticle();

		activityCoreService.insertForumTopicArticleActivity(
				sessionUser,
				BCnCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE,
				forumTopicArticleEO.getForumTopicArticleId());

		return articleEO.getArticleId();
	}

	/**
	 * Creates the forum topic article
	 *
	 * @param aSessionUser the session user
	 * @param aForumTopicEO the forum topic
	 * @param aArticleTitle the article title
	 * @param aArticleText the article text if null default title will be generated
	 * @param aIsMainArticle the main article "flag"
	 * @return the forum topic article
	 */
	private BCcForumTopicArticleEO createForumTopicArticle(
			BCiSessionUser aSessionUser,
			BCcForumTopicEO aForumTopicEO,
			String aArticleTitle,
			String aArticleText,
			boolean aIsMainArticle) {

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());

		BCcArticleEO articleEO = articleTOResolver.createArticle(memberEO, aArticleTitle, aArticleText);

		BCcForumTopicArticleEO forumTopicArticleEO = new BCcForumTopicArticleEO();
		forumTopicArticleEO.setForumTopic(aForumTopicEO);
		forumTopicArticleEO.setArticle(articleEO);
		forumTopicArticleEO.setMainArticle(aIsMainArticle);

		forumTopicArticleEO = forumDAO.insertForumTopicArticle(forumTopicArticleEO);

		forumCoreService.updateForumTopicArticleSearchIndex(forumTopicArticleEO.getForumTopicArticleId());
		updateForumTopicLastArticleCreatedAt(forumTopicArticleEO.getForumTopic());

		return forumTopicArticleEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.MODIFY_FORUM_ARTICLE, paramName = "aChangedArticleITO.articleId")
	public void modifyForumArticle(BCiChangedArticleITO aChangedArticleITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		BCcArticleEO articleEO = articleDAO.getArticle(aChangedArticleITO.getArticleId(), LockMode.PESSIMISTIC_WRITE);

		if (!BCsObjectUtils.objectsEqual(aChangedArticleITO.getArticleText(), articleEO.getArticleText())) {
			articleTOResolver.updateArticle(articleEO, aChangedArticleITO);

			BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(articleEO.getArticleId());
			forumCoreService.updateForumTopicArticleSearchIndex(forumTopicArticleEO.getForumTopicArticleId());
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.DELETE_FORUM_ARTICLE, paramName = FORUM_ARTICLE_ID_PARAM_NAME)
	public void deleteForumArticle(BCcDataId aArticleId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);

		BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
		articleEO.setChangeTimestamp(aChangeTimestamp);

		Date deletedForumTopicArticleCreationDate = forumTopicArticleEO.getArticle().getCreatedAt();
		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();

		forumDAO.deleteForumTopicArticle(forumTopicArticleEO);

		if (forumTopicEO.getLastArticleCreatedAt() == null || !forumTopicEO.getLastArticleCreatedAt().after(
				deletedForumTopicArticleCreationDate)) {

			updateForumTopicLastArticleCreatedAt(forumTopicEO);
		}

		articleDAO.deleteArticle(articleEO);
	}

	private void updateForumTopicLastArticleCreatedAt(BCcForumTopicEO aForumTopicEO) {

		Optional<Date> mostRecentTopicArticleCreationDate = aForumTopicEO.getForumTopicArticleCollection().stream()
				.map(i -> i.getArticle().getCreatedAt())
				.max(Date::compareTo);

		if (mostRecentTopicArticleCreationDate.isPresent()) {
			aForumTopicEO.setLastArticleCreatedAt(mostRecentTopicArticleCreationDate.get());
			updateForumCategoryLastArticleCreatedAt(aForumTopicEO.getForumCategory());
		}
		else {
			aForumTopicEO.setLastArticleCreatedAt(null);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.LIKE_FORUM_ARTICLE, paramName = FORUM_ARTICLE_ID_PARAM_NAME)
	public Integer likeForumArticle(BCcDataId aArticleId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		BCcArticleEO articleEO = articleDAO.getArticle(aArticleId, LockMode.PESSIMISTIC_WRITE);
		Integer likeCount = articleTOResolver.likeArticle(sessionUser, articleEO);

		return likeCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_ARTICLE, paramName = FORUM_ARTICLE_ID_PARAM_NAME)
	public BCiForumArticleComplaintEmailOTO getForumArticleComplaintEmail(BCcDataId aArticleId) {

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);

		BCiForumArticleComplaintMailDataOTO forumArticleComplaintMailDataOTO = forumTOHelper.fillForumArticleComplaintMailDataOTO(
				new BCcgdForumArticleComplaintMailDataOTO(),
				forumTopicArticleEO);

		BCiEmailConfigurationOTO emailConfigurationOTO = forumArticleComplaintMailService.prepareEmailConfiguration(
				forumArticleComplaintMailDataOTO);

		BCiForumArticleComplaintEmailOTO forumArticleComplainEmailOTO = forumTOHelper.fillForumArticleComplainEmailOTO(
				new BCcgdForumArticleComplaintEmailOTO(),
				emailConfigurationOTO);
		return forumArticleComplainEmailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FAVOURITE_FORUM_TOPIC_LIST)
	public BCiFavouriteForumTopicBrowseViewOTO getFavouriteForumTopicBrowseView(
			Integer aStartIndex, Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(sessionUser.getUserId(), sessionUser.getCurrentDepartmentId());
		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		List<BCiForumTopicItemOTO> favouriteTopicItemList = resolveFavouriteTopicItemList(
				sessionUser,
				memberEO.getMemberId(),
				forumSecurityCondition,
				aStartIndex,
				aRecordCount);
		Long count = forumDAO.getFavouriteForumTopicCount(
				memberEO.getMemberId(),
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince());

		BCiFavouriteForumTopicBrowseViewOTO favouriteForumTopicBrowseViewOTO = forumTOHelper.fillFavouriteForumTopicBrowseViewOTO(
				new BCcgdFavouriteForumTopicBrowseViewOTO(),
				favouriteTopicItemList,
				count);

		return favouriteForumTopicBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.VIEW_FORUM_ARTICLE_SEARCH_RESULT)
	public BCiForumArticleSearchResultBrowseViewOTO getForumArticleSearchResultBrowseView(
			String aSearchPattern,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSessionUser sessionUser = getSessionUser();

		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);

		List<BCcForumTopicArticleEO> forumTopicArticleList = forumDAO.getForumTopicArticleList(
				sessionUser.getCurrentDepartmentId(),
				null,
				null,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				aSearchPattern,
				aStartIndex, aRecordCount);
		Long forumTopicArticleTotalCount = forumDAO.getForumTopicArticleCount(
				sessionUser.getCurrentDepartmentId(),
				null,
				null,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				aSearchPattern);

		Map<BCcDataId, String> articleTextHighlightedMap = forumDAO.getArticleTextHighlightedMap(
				aSearchPattern,
				e -> Jsoup.parse(e).text(),
				forumTopicArticleList);

		Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap = new HashMap<>();
		Map<BCcForumCategoryEO, BCiForumCategoryInfoOTO> forumCategoryMap = new HashMap<>();
		Map<BCcForumEO, BCiForumInfoOTO> forumEOMap = new HashMap<>();
		Map<BCcForumTopicEO, BCiForumTopicInfoOTO> forumTopicMap = new HashMap<>();

		List<BCiForumArticleSearchResultItemOTO> forumArticleSearchResultItemList = forumTopicArticleList.stream().map(forumTopicArticleEO -> {

			BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
			BCcMemberEO memberEO = articleEO.getMember();
			BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();
			BCcForumCategoryEO forumCategoryEO = forumTopicEO.getForumCategory();
			BCcForumEO forumEO = forumCategoryEO.getForum();

			BCiMemberInfoOTO memberInfoOTO = forumTOResolver.resolveOTOMap(
					memberEO,
					aMemberMap,
					e -> memberTOResolver.getMemberInfo(sessionUser, memberEO));
			BCiForumCategoryInfoOTO forumCategoryInfoOTO = forumTOResolver.resolveOTOMap(
					forumCategoryEO,
					forumCategoryMap,
					e -> forumTOHelper.fillForumCategoryInfoOTO(new BCcgdForumCategoryInfoOTO(), forumCategoryEO));
			BCiForumInfoOTO forumInfoOTO = forumTOResolver.resolveOTOMap(
					forumEO,
					forumEOMap,
					e -> forumTOHelper.fillForumInfoOTO(new BCcgdForumInfoOTO(), forumEO));
			BCiForumTopicInfoOTO forumTopicInfoOTO = forumTOResolver.resolveOTOMap(
					forumTopicEO,
					forumTopicMap,
					e -> forumTOHelper.fillForumTopicInfoOTO(new BCcgdForumTopicInfoOTO(), forumTopicEO));

			String articleText = articleTextHighlightedMap.get(forumTopicArticleEO.getForumTopicArticleId());
			if (StringUtils.isEmpty(articleText)) {
				articleText = Jsoup.parse(articleEO.getArticleText()).text();
				articleText = BCsCommonUtils.createTextSnippet(articleText, 300);
			}

			return forumTOHelper.fillForumArticleSearchResultItemOTO(
					new BCcgdForumArticleSearchResultItemOTO(),
					forumTopicInfoOTO,
					forumCategoryInfoOTO,
					forumInfoOTO,
					memberInfoOTO,
					articleEO,
					articleText);

		}).collect(Collectors.toList());

		BCiForumArticleSearchResultBrowseViewOTO forumArticleSearchResultBrowseViewOTO = forumTOHelper.fillForumArticleSearchResultBrowseViewOTO(
				new BCcgdForumArticleSearchResultBrowseViewOTO(),
				forumArticleSearchResultItemList,
				forumTopicArticleTotalCount);

		return forumArticleSearchResultBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.FORUM_SECURITY_ACTION.UPDATE_FORUM_ARTICLE_DATA)
	public void updateForumArticleData() {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		List<BCcForumTopicArticleEO> forumTopicArticleList = forumDAO.getForumTopicArticleList(null, -1, -1);

		forumTopicArticleList.forEach(forumTopicArticleItemEO -> {
			BCcDataId articleId = forumTopicArticleItemEO.getArticle().getArticleId();

			getTransactionalConcurrencyMediator().execute(
					() -> {
						BCcArticleEO articleEO = articleDAO.getArticle(articleId, LockMode.NONE);
						articleTOResolver.updateArticle(articleEO, articleEO.getArticleText());
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"The article [" + articleId + "] to be updated"
			);
		});
	}

	/**
	 * Resolves favourite forum topic article widget configuration
	 *
	 * @param aSessionUser the session user
	 * @param aWidgetPermissionLevelMap widget permission map
	 * @param aWidgetContextMap widget context map (optional)
	 */
	private void resolveFavouriteForumTopicArticleWidgetConfiguration(
			BCiSessionUser aSessionUser,
			Map<BCnWidgetType, BCnPermissionLevel> aWidgetPermissionLevelMap,
			Map<BCnWidgetType, BCiWidgetContextDataOTO> aWidgetContextMap) {

		BCnPermissionLevel favouriteForumTopicListViewingPermissionLevel = forumSecurityResolver.resolveFavouriteForumTopicListViewingPermissionLevel(
				aSessionUser);
		aWidgetPermissionLevelMap.put(BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST, favouriteForumTopicListViewingPermissionLevel);

		if (aWidgetContextMap != null) {
			aWidgetContextMap.put(BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST, null);
		}
	}

	/**
	 * Resolves search query widget configuration
	 *
	 * @param aSessionUser the session user
	 * @param aWidgetPermissionLevelMap widget permission map
	 * @param aWidgetContextMap widget context map (optional)
	 */
	private void resolveSearchQueryWidgetConfiguration(
			BCiSessionUser aSessionUser,
			Map<BCnWidgetType, BCnPermissionLevel> aWidgetPermissionLevelMap,
			Map<BCnWidgetType, BCiWidgetContextDataOTO> aWidgetContextMap) {

		BCnPermissionLevel searchResultViewingPermissionLevel = searchSecurityResolver.resolveSearchResultViewingPermissionLevel(aSessionUser);
		aWidgetPermissionLevelMap.put(BCnWidgetType.SEARCH, searchResultViewingPermissionLevel);

		if (aWidgetContextMap != null) {
			aWidgetContextMap.put(BCnWidgetType.SEARCH, null);
		}
	}

	/**
	 * Resolves forum topic article for the common article
	 *
	 * @param aArticleId the identifier of the article
	 * @return the forum topic article
	 */
	private BCcForumTopicArticleEO resolveForumTopicArticle(BCcDataId aArticleId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicArticleEO forumTopicArticleEO = forumDAO.findForumTopicArticle(aArticleId);
		if (forumTopicArticleEO == null) {
			throw new IllegalStateException("The forum topic article [" + aArticleId + "] doesn't exist!");
		}
		return forumTopicArticleEO;
	}

	/**
	 * Validates the forum name
	 *
	 * @param aForumEO the tested forum
	 * @param aDepartmentEO the department
	 * @param aNewForumName the new forum name
	 */
	private void validateForumName(BCcForumEO aForumEO, BCcDepartmentEO aDepartmentEO, String aNewForumName) {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		BCcDepartmentEO departmentEO = aForumEO != null ? aForumEO.getDepartment() : aDepartmentEO;

		BCcForumEO foundForumEO = forumDAO.findForumByName(departmentEO.getDepartmentId(), aNewForumName);

		if (foundForumEO == null || BCsObjectUtils.objectsEqual(aForumEO, foundForumEO)) {
			return;
		}

		throw localizableException(
				BCsLocalizator.getText(
						BCrgSDSCBundle.COMMUNITY_FORUM_FACADE_FORUMNAMEALREADYEXIST,
						aNewForumName),
				BCnMessageType.WARNING);

	}

	/**
	 * Validates the forum category name
	 *
	 * @param aForumCategoryEO the tested forum category
	 * @param aForumEO the forum
	 * @param aNewForumCategoryName the new forum topic category
	 */
	private void validateForumCategoryName(BCcForumCategoryEO aForumCategoryEO, BCcForumEO aForumEO, String aNewForumCategoryName) {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		BCcForumEO forumEO = aForumCategoryEO != null ? aForumCategoryEO.getForum() : aForumEO;

		BCcForumCategoryEO foundForumCategoryEO = forumDAO.findForumCategoryByName(forumEO.getForumId(), aNewForumCategoryName);

		if (foundForumCategoryEO == null || BCsObjectUtils.objectsEqual(aForumCategoryEO, foundForumCategoryEO)) {
			return;
		}

		throw localizableException(
				BCsLocalizator.getText(
						BCrgSDSCBundle.COMMUNITY_FORUM_FACADE_FORUMCATEGORYNAMEALREADYEXIST,
						aNewForumCategoryName),
				BCnMessageType.WARNING);

	}

	/**
	 * Validates the forum topic name
	 *
	 * @param aForumTopicEO the tested forum topic
	 * @param aForumCategoryEO the forum category
	 * @param aNewForumTopicName the new forum topic name
	 */
	private void validateForumTopicName(BCcForumTopicEO aForumTopicEO, BCcForumCategoryEO aForumCategoryEO, String aNewForumTopicName) {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		BCcForumCategoryEO forumCategoryEO = aForumTopicEO != null ? aForumTopicEO.getForumCategory() : aForumCategoryEO;

		BCcForumTopicEO foundForumTopicEO = forumDAO.findForumTopicByName(forumCategoryEO.getForumCategoryId(), aNewForumTopicName);

		if (foundForumTopicEO == null || BCsObjectUtils.objectsEqual(aForumTopicEO, foundForumTopicEO)) {
			return;
		}
		throw localizableException(
				BCsLocalizator.getText(
						BCrgSDSCBundle.COMMUNITY_FORUM_FACADE_FORUMTOPICNAMEALREADYEXIST,
						aNewForumTopicName),
				BCnMessageType.WARNING);

	}

	/**
	 * Validate the "visibility" data
	 *
	 * @param aChangedVisibilityITO the visibility data
	 */
	private void validateVisibility(BCiChangedVisibilityITO aChangedVisibilityITO) {

		boolean visible = aChangedVisibilityITO.isVisible();
		Date visibleSince = aChangedVisibilityITO.getVisibleSince();

		if (!visible && (visibleSince != null)) {
			throw new IllegalArgumentException("Invalid \"visibility\" data!");
		}

	}

}
