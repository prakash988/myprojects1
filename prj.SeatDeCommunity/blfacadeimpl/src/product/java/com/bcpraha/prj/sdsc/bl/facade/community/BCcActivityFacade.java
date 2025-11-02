package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityGroupType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivityCoreService;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityCondition;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityCondition;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.activity.BCcActivityTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.forum.BCiForumTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.gallery.BCcGalleryTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.gallery.BCiGalleryTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdCommunityActivityBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdForumArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdGalleryActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdGalleryMediaActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdGalleryMediaArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdMemberActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdMemberImageActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiCommunityActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiForumArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiGalleryActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiGalleryMediaActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiGalleryMediaArticleActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiMemberActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCiMemberImageActivityItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberInfoOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.activity.BCiActivityDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.article.BCiArticleDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcForumTopicArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaArticleActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcMemberActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCcActivityFacade}
 * </p>
 * <p>
 * Description: Activity facade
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
 * @date 6.12.2016 13:09:06
 */
@Service
public class BCcActivityFacade extends BCcCommonFacade implements BCiActivityFacade {

	private static final String MEMBER_ID_PARAM_NAME = "aMemberId";

	@Autowired
	private BCiActivityCoreService activityCoreService;

	@Autowired
	private BCcActivityTOHelper activityTOHelper;

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Autowired
	private BCcGalleryTOHelper galleryTOHelper;

	@Autowired
	private BCiForumTOResolver forumTOResolver;

	@Autowired
	private BCiGalleryTOResolver galleryTOResolver;

	@Autowired
	private BCiForumSecurityResolver forumSecurityResolver;

	@Autowired
	private BCiGallerySecurityResolver gallerySecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ACTIVITY_SECURITY_ACTION.VIEW_ACTIVITY_LIST, paramName = MEMBER_ID_PARAM_NAME)
	public BCiCommunityActivityBrowseViewOTO getActivityBrowseView(
			BCcDataId aMemberId,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiActivityDAO activityDAO = daoManager.getActivityDAO();
		BCiArticleDAO articleDAO = daoManager.getArticleDAO();

		BCiForumSecurityCondition forumSecurityCondition = forumSecurityResolver.resolveForumSecurityCondition(sessionUser, false);
		BCiGallerySecurityCondition gallerySecurityCondition = gallerySecurityResolver.resolveGallerySecurityCondition(sessionUser, false);

		Collection<BCnCommunityActivityType> activityTypeCollection = null;
		if (aMemberId == null) {
			activityTypeCollection = Arrays.asList(
					BCnCommunityActivityType.NEW_FORUM_TOPIC_ARTICLE,
					BCnCommunityActivityType.NEW_FORUM_TOPIC_RESPONSE,
					BCnCommunityActivityType.NEW_GALLERY,
					BCnCommunityActivityType.NEW_GALLERY_MEDIA_ARTICLE,
					BCnCommunityActivityType.NEW_GALLERY_MEDIA);
		}

		Long activityCount = activityDAO.getActivityCount(
				sessionUser.getCurrentDepartmentId(),
				aMemberId,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible(),
				activityTypeCollection);

		List<BCcActivityEO> activityList = activityDAO.getActivityList(
				sessionUser.getCurrentDepartmentId(),
				aMemberId,
				forumSecurityCondition.getIsActive(),
				forumSecurityCondition.getIsVisible(),
				forumSecurityCondition.getVisibleSince(),
				gallerySecurityCondition.getIsActive(),
				gallerySecurityCondition.getIsVisible(),
				activityTypeCollection,
				aStartIndex,
				aRecordCount
		);

		Set<BCcDataId> articleIdSet = activityList.stream()
				.filter(e -> {
					BCnCommunityActivityType activityType = e.getActivityType();
					return BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE.equals(activityType.getActivityGroupType())
							|| BCnCommunityActivityGroupType.GALLERY_MEDIA_ARTICLE.equals(activityType.getActivityGroupType());
				}).map(e -> {
					BCnCommunityActivityGroupType activityGroupType = e.getActivityType().getActivityGroupType();
					BCcArticleEO articleEO;

					if (BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE.equals(activityGroupType)) {
						BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = activityDAO.getActivity(
								BCcForumTopicArticleActivityEO.class,
								e.getActivityId(),
								LockMode.NONE);
						articleEO = forumTopicArticleActivityEO.getForumTopicArticle().getArticle();
					}
					else {
						BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = activityDAO.getActivity(
								BCcGalleryMediaArticleActivityEO.class,
								e.getActivityId(),
								LockMode.NONE);

						articleEO = galleryMediaArticleActivityEO.getGalleryMediaArticle().getArticle();
					}
					return articleEO.getArticleId();
				}).collect(Collectors.toSet());

		Map<BCcDataId, Long> articleLikeCountMap = !articleIdSet.isEmpty()
				? articleDAO.getArticleLikeCountMap(articleIdSet)
				: Collections.emptyMap();
		Map<BCcMemberEO, BCiMemberInfoOTO> memberMap = new HashMap<>();

		List<BCiCommunityActivityItemOTO> activityItemList = activityList.stream()
				.map(item -> resolveActivityItem(sessionUser, item, articleLikeCountMap, memberMap))
				.collect(Collectors.toList());

		BCnPermissionLevel forumTopicCreationPermissionLevel;
		if (aMemberId == null) {
			forumTopicCreationPermissionLevel = forumSecurityResolver.resolveForumTopicCreationPermissionLevel(
					sessionUser,
					null, null
			);
		}
		else {
			forumTopicCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCiCommunityActivityBrowseViewOTO activityBrowseViewOTO = activityTOHelper.fillCommunityActivityBrowseViewOTO(
				new BCcgdCommunityActivityBrowseViewOTO(),
				activityItemList,
				activityCount,
				forumTopicCreationPermissionLevel);
		return activityBrowseViewOTO;
	}

	/**
	 * Resolves the activity item
	 *
	 * @param aSessionUser the session user
	 * @param aActivityEO the activity EO
	 * @param aArticleLikeCountMap the article like count map
	 * @param aMemberMap the map with cached members
	 * @return the activity item
	 */
	private BCiCommunityActivityItemOTO resolveActivityItem(
			BCiSessionUser aSessionUser,
			BCcActivityEO aActivityEO,
			Map<BCcDataId, Long> aArticleLikeCountMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCiActivityDAO activityDAO = getDaoManager().getActivityDAO();

		BCnCommunityActivityType activityType = aActivityEO.getActivityType();
		BCnCommunityActivityGroupType activityGroupType = activityType.getActivityGroupType();

		if (BCnCommunityActivityGroupType.MEMBER.equals(activityGroupType)) {
			BCcMemberActivityEO memberActivityEO = activityDAO.getActivity(BCcMemberActivityEO.class, aActivityEO.getActivityId(), LockMode.NONE);

			return resolveMemberActivityItem(aSessionUser, memberActivityEO, aMemberMap);
		}
		else if (BCnCommunityActivityGroupType.MEMBER_IMAGE.equals(activityGroupType)) {
			BCcMemberActivityEO memberActivityEO = activityDAO.getActivity(BCcMemberActivityEO.class, aActivityEO.getActivityId(), LockMode.NONE);

			return resolveMemberImageActivityItem(aSessionUser, memberActivityEO, aMemberMap);
		}
		else if (BCnCommunityActivityGroupType.FORUM_TOPIC_ARTICLE.equals(activityGroupType)) {
			BCcForumTopicArticleActivityEO forumTopicArticleActivityEO = activityDAO.getActivity(
					BCcForumTopicArticleActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			return resolveForumArticleActivityItem(aSessionUser, forumTopicArticleActivityEO, aArticleLikeCountMap, aMemberMap);
		}
		else if (BCnCommunityActivityGroupType.GALLERY.equals(activityGroupType)) {
			BCcGalleryActivityEO galleryActivityEO = activityDAO.getActivity(
					BCcGalleryActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			return resolveGalleryActivityItem(aSessionUser, galleryActivityEO, aMemberMap);
		}
		else if (BCnCommunityActivityGroupType.GALLERY_MEDIA.equals(activityGroupType)) {
			BCcGalleryMediaActivityEO galleryMediaActivityEO = activityDAO.getActivity(
					BCcGalleryMediaActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			return resolveGalleryMediaActivityItem(aSessionUser, galleryMediaActivityEO, aMemberMap);
		}
		else if (BCnCommunityActivityGroupType.GALLERY_MEDIA_ARTICLE.equals(activityGroupType)) {
			BCcGalleryMediaArticleActivityEO galleryMediaArticleActivityEO = activityDAO.getActivity(
					BCcGalleryMediaArticleActivityEO.class,
					aActivityEO.getActivityId(),
					LockMode.NONE);

			return resolveGalleryMediaArticleActivityItem(aSessionUser, galleryMediaArticleActivityEO, aArticleLikeCountMap, aMemberMap);
		}
		else {
			throw new IllegalArgumentException("Unknown activity group type [" + activityGroupType + "]!");
		}
	}

	/**
	 * Resolves the member activity item
	 *
	 * @param aSessionUser the session user
	 * @param aMemberActivityEO the member activity EO
	 * @param aMemberMap the map with cached members
	 * @return the member activity item
	 */
	private BCiMemberActivityItemOTO resolveMemberActivityItem(
			BCiSessionUser aSessionUser, BCcMemberActivityEO aMemberActivityEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcMemberEO memberEO = aMemberActivityEO.getMember();
		String text = activityCoreService.resolveActivityText(aMemberActivityEO.getActivityId(), memberEO.getUserId());

		BCiMemberInfoOTO memberInfoOTO = aMemberMap.computeIfAbsent(memberEO, k -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));

		BCiMemberActivityItemOTO memberActivityItemOTO = activityTOHelper.fillMemberActivityItemOTO(
				new BCcgdMemberActivityItemOTO(),
				aMemberActivityEO,
				memberInfoOTO,
				text);

		return memberActivityItemOTO;
	}

	/**
	 * Resolves the member image activity item
	 *
	 * @param aSessionUser the session user
	 * @param aMemberActivityEO the member activity EO
	 * @param aMemberMap the map with cached members
	 * @return the member image activity item
	 */
	private BCiMemberImageActivityItemOTO resolveMemberImageActivityItem(
			BCiSessionUser aSessionUser,
			BCcMemberActivityEO aMemberActivityEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcMemberEO memberEO = aMemberActivityEO.getMember();
		String text = activityCoreService.resolveActivityText(aMemberActivityEO.getActivityId(), memberEO.getUserId());

		BCiMemberInfoOTO memberInfoOTO = aMemberMap.computeIfAbsent(memberEO, k -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));

		BCiMemberImageActivityItemOTO memberImageActivityItemOTO = activityTOHelper.fillMemberImageActivityItemOTO(
				new BCcgdMemberImageActivityItemOTO(),
				aMemberActivityEO,
				memberInfoOTO,
				text);

		return memberImageActivityItemOTO;
	}

	/**
	 * Fills {@link BCiForumArticleActivityItemOTO}
	 *
	 * @param aSessionUser the session user
	 * @param aForumTopicArticleActivityEO the source data
	 * @param aArticleLikeCountMap article like count map
	 * @param aMemberMap the map with cached members
	 * @return the forum article activity item
	 */
	private BCiForumArticleActivityItemOTO resolveForumArticleActivityItem(
			BCiSessionUser aSessionUser,
			BCcForumTopicArticleActivityEO aForumTopicArticleActivityEO,
			Map<BCcDataId, Long> aArticleLikeCountMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcForumTopicArticleEO forumTopicArticleEO = aForumTopicArticleActivityEO.getForumTopicArticle();
		BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		String text = activityCoreService.resolveActivityText(aForumTopicArticleActivityEO.getActivityId(), memberEO.getUserId());
		BCiForumArticleInfoOTO forumArticleInfoOTO = forumTOResolver.resolveForumArticleInfo(aSessionUser, forumTopicArticleEO, aMemberMap);

		Integer articleLikeCount = BCsCommonUtils.coalesce(aArticleLikeCountMap.get(articleEO.getArticleId()), 0L).intValue();

		BCnPermissionLevel forumArticleCreationPermissionLevel = forumSecurityResolver.resolveForumArticleCreationPermissionLevel(
				aSessionUser,
				forumTopicArticleEO.getForumTopic().getForumTopicId());
		BCnPermissionLevel forumArticleLikingPermissionLevel = forumSecurityResolver.resolveForumArticleLikingPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());

		BCiForumArticleActivityItemOTO forumArticleActivityItemOTO = activityTOHelper.fillForumArticleActivityItemOTO(
				new BCcgdForumArticleActivityItemOTO(),
				aForumTopicArticleActivityEO,
				forumArticleInfoOTO,
				text, articleLikeCount,
				forumArticleCreationPermissionLevel,
				forumArticleLikingPermissionLevel);

		return forumArticleActivityItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryActivityItemOTO}
	 *
	 * @param aSessionUser the session user
	 * @param aGalleryActivityEO the source data
	 * @param aMemberMap the map with cached members
	 * @return gallery media article activity item
	 */
	private BCiGalleryActivityItemOTO resolveGalleryActivityItem(
			BCiSessionUser aSessionUser,
			BCcGalleryActivityEO aGalleryActivityEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcGalleryEO galleryEO = aGalleryActivityEO.getGallery();
		BCcMemberEO memberEO = galleryEO.getMember();

		BCiMemberInfoOTO memberInfoOTO = aMemberMap.computeIfAbsent(memberEO, k -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));
		String text = activityCoreService.resolveActivityText(aGalleryActivityEO.getActivityId(), memberEO.getUserId());

		BCiGalleryInfoOTO galleryInfoOTO = galleryTOHelper.fillGalleryInfoOTO(new BCcgdGalleryInfoOTO(), galleryEO);

		BCiGalleryActivityItemOTO galleryActivityItemOTO = activityTOHelper.fillGalleryActivityItemOTO(
				new BCcgdGalleryActivityItemOTO(),
				aGalleryActivityEO,
				galleryInfoOTO,
				memberInfoOTO,
				text);

		return galleryActivityItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaArticleActivityItemOTO}
	 *
	 * @param aSessionUser the session user
	 * @param aGalleryMediaArticleActivityEO the source data
	 * @param aArticleLikeCountMap article like count map
	 * @param aMemberMap the map with cached members
	 * @return gallery media article activity item
	 */
	private BCiGalleryMediaArticleActivityItemOTO resolveGalleryMediaArticleActivityItem(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaArticleActivityEO aGalleryMediaArticleActivityEO,
			Map<BCcDataId, Long> aArticleLikeCountMap,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcGalleryMediaArticleEO galleryMediaArticleEO = aGalleryMediaArticleActivityEO.getGalleryMediaArticle();
		BCcArticleEO articleEO = galleryMediaArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		String text = activityCoreService.resolveActivityText(aGalleryMediaArticleActivityEO.getActivityId(), memberEO.getUserId());
		BCiGalleryMediaArticleInfoOTO galleryMediaArticleInfoOTO = galleryTOResolver.resolveGalleryMediaArticleInfo(
				aSessionUser,
				galleryMediaArticleEO,
				aMemberMap);

		Integer articleLikeCount = BCsCommonUtils.coalesce(aArticleLikeCountMap.get(articleEO.getArticleId()), 0L).intValue();

		BCnPermissionLevel galleryMediaArticleCreationPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleCreationPermissionLevel(
				aSessionUser,
				galleryMediaArticleEO.getGalleryMedia().getGalleryMediaId());

		BCnPermissionLevel galleryMediaArticleLikingPermissionLevel = gallerySecurityResolver.resolveGalleryMediaArticleLikingPermissionLevel(
				aSessionUser,
				articleEO.getArticleId());

		BCiGalleryMediaArticleActivityItemOTO galleryMediaArticleActivityItemOTO = activityTOHelper.fillGalleryMediaArticleActivityItemOTO(
				new BCcgdGalleryMediaArticleActivityItemOTO(),
				aGalleryMediaArticleActivityEO,
				galleryMediaArticleInfoOTO,
				text,
				articleLikeCount,
				galleryMediaArticleCreationPermissionLevel,
				galleryMediaArticleLikingPermissionLevel);

		return galleryMediaArticleActivityItemOTO;
	}

	/**
	 * Fills {@link BCiGalleryMediaActivityItemOTO}
	 *
	 * @param aSessionUser the session user
	 * @param aGalleryMediaActivityEO the source data
	 * @param aMemberMap the map with cached members
	 * @return the gallery media activity item
	 */
	private BCiGalleryMediaActivityItemOTO resolveGalleryMediaActivityItem(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaActivityEO aGalleryMediaActivityEO,
			Map<BCcMemberEO, BCiMemberInfoOTO> aMemberMap) {

		BCcGalleryMediaEO galleryMediaEO = aGalleryMediaActivityEO.getGalleryMedia();
		BCcMemberEO memberEO = galleryMediaEO.getMember();

		BCiMemberInfoOTO memberInfoOTO = aMemberMap.computeIfAbsent(memberEO, k -> memberTOResolver.getMemberInfo(aSessionUser, memberEO));
		BCiGalleryMediaInfoOTO galleryMediaInfoOTO = galleryTOResolver.resolveGalleryMediaInfo(
				aSessionUser,
				aGalleryMediaActivityEO,
				aMemberMap);
		String text = activityCoreService.resolveActivityText(aGalleryMediaActivityEO.getActivityId(), memberEO.getUserId());

		BCiGalleryMediaActivityItemOTO galleryMediaActivityItemOTO = activityTOHelper.fillGalleryMediaActivityItemOTO(
				new BCcgdGalleryMediaActivityItemOTO(),
				aGalleryMediaActivityEO,
				galleryMediaInfoOTO,
				memberInfoOTO,
				text);

		return galleryMediaActivityItemOTO;
	}
}
