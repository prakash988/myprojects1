package com.bcpraha.prj.sdsc.bl.core.community.forum;

import java.util.Collection;
import java.util.Date;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.BCsCommunitySecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.article.BCiArticleDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcForumSecurityResolver}
 * </p>
 * <p>
 * Description: Forum security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 10. 2016 21:40:52
 */
@Service
public class BCcForumSecurityResolver extends BCcCommunitySecurityResolver<BCnForumSecurityAction> implements BCiForumSecurityResolver {

	@Override
	public Class<BCnForumSecurityAction> getSecurityActionClass() {
		return BCnForumSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCcDataId aDataId, BCnForumSecurityAction aSecurityAction) {
		if (BCnForumSecurityAction.VIEW_FORUM.equals(aSecurityAction)) {
			return resolveForumViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.DELETE_FORUM.equals(aSecurityAction)) {
			return resolveForumDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_ACTIVITY.equals(aSecurityAction)) {
			return resolveForumActivityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_VISIBILITY.equals(aSecurityAction)) {
			return resolveForumVisibilityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.VIEW_FORUM_CATEGORY_LIST.equals(aSecurityAction)) {
			return resolveForumCategoryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.VIEW_FORUM_CATEGORY.equals(aSecurityAction)) {
			return resolveForumCategoryViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.CREATE_FORUM_CATEGORY.equals(aSecurityAction)) {
			return resolveForumCategoryCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.DELETE_FORUM_CATEGORY.equals(aSecurityAction)) {
			return resolveForumCategoryDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_ACTIVITY.equals(aSecurityAction)) {
			return resolveForumCategoryActivityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_VISIBILITY.equals(aSecurityAction)) {
			return resolveForumCategoryVisibilityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_PIN.equals(aSecurityAction)) {
			return resolveForumCategoryPinTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.VIEW_FORUM_TOPIC_LIST.equals(aSecurityAction)) {
			return resolveForumTopicListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.VIEW_FORUM_TOPIC.equals(aSecurityAction)) {
			return resolveForumTopicViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.DELETE_FORUM_TOPIC.equals(aSecurityAction)) {
			return resolveForumTopicDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_ACTIVITY.equals(aSecurityAction)) {
			return resolveForumTopicActivityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_VISIBILITY.equals(aSecurityAction)) {
			return resolveForumTopicVisibilityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_PIN.equals(aSecurityAction)) {
			return resolveForumTopicPinTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_FAVOURITE_FLAG.equals(aSecurityAction)) {
			return resolveForumTopicFavouriteFlagTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_NOTIFICATION.equals(aSecurityAction)) {
			return resolveForumTopicNotificationTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.VIEW_FORUM_ARTICLE.equals(aSecurityAction)) {
			return resolveForumArticleViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.CREATE_FORUM_ARTICLE.equals(aSecurityAction)) {
			return resolveForumArticleCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.MODIFY_FORUM_ARTICLE.equals(aSecurityAction)) {
			return resolveForumArticleModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.DELETE_FORUM_ARTICLE.equals(aSecurityAction)) {
			return resolveForumArticleDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnForumSecurityAction.LIKE_FORUM_ARTICLE.equals(aSecurityAction)) {
			return resolveForumArticleLikingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnForumSecurityAction aSecurityAction) {
		if (BCnForumSecurityAction.VIEW_FORUM_LIST.equals(aSecurityAction)) {
			return resolveForumListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnForumSecurityAction.CREATE_FORUM.equals(aSecurityAction)) {
			return resolveForumCreationPermissionLevel(aSessionUser);
		}
		else if (BCnForumSecurityAction.ORDER_FORUM_LIST.equals(aSecurityAction)) {
			return resolveForumListOrderingPermissionLevel(aSessionUser);
		}
		else if (BCnForumSecurityAction.VIEW_FAVOURITE_FORUM_TOPIC_LIST.equals(aSecurityAction)) {
			return resolveFavouriteForumTopicListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnForumSecurityAction.VIEW_FORUM_ARTICLE_SEARCH_RESULT.equals(aSecurityAction)) {
			return resolveForumArticleSearchResultViewingPermissionLevel(aSessionUser);
		}
		else if (BCnForumSecurityAction.UPDATE_FORUM_ARTICLE_DATA.equals(aSecurityAction)) {
			return resolveForumArticleUpdatingData(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveForumListViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumEO forumEO = resolveForum(aForumId);
		permissionLevel = validateForumAccess(aSessionUser, forumEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCreationPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.CREATE_FORUM);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.DELETE_FORUM);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumEO forumEO = resolveForum(aForumId);
		permissionLevel = validateForumAccess(aSessionUser, forumEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.TOGGLE_FORUM_ACTIVITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumEO forumEO = resolveForum(aForumId);
		permissionLevel = validateForumAccess(aSessionUser, forumEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.TOGGLE_FORUM_VISIBILITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumEO forumEO = resolveForum(aForumId);
		permissionLevel = validateForumAccess(aSessionUser, forumEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumListOrderingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.ORDER_FORUM_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		Long forumCount = forumDAO.getForumCount(aSessionUser.getCurrentDepartmentId(), null, null, null);

		if (forumCount == null || forumCount < 2) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCiForumSecurityCondition resolveForumSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess) {

		Boolean isActiveFilter = BCsCommunitySecurityUtils.resolveForumIsActiveFilter(aSessionUser, aWriteableAccess);
		Boolean isVisibleFilter = BCsCommunitySecurityUtils.resolveForumIsVisibleFilter(aSessionUser, aWriteableAccess);
		Date visibleSinceFilter = BCsCommunitySecurityUtils.resolveForumVisibleSinceFilter(aSessionUser, aWriteableAccess);
		Boolean forumCategoryExistFilter = BCsCommunitySecurityUtils.resolveForumCategoryExistFilter(aSessionUser, aWriteableAccess);

		return new BCcForumSecurityCondition(isActiveFilter, isVisibleFilter, visibleSinceFilter, forumCategoryExistFilter);
	}

	/**
	 * Validates whether the forum is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aForumEO Tested forum
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateForumAccess(BCiSessionUser aSessionUser, BCcForumEO aForumEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateForumAccess(aSessionUser, aForumEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aForumId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM_CATEGORY_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aForumId != null) {
			BCcForumEO forumEO = resolveForum(aForumId);
			permissionLevel = validateForumAccess(aSessionUser, forumEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM_CATEGORY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
		permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.CREATE_FORUM_CATEGORY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumEO forumEO = resolveForum(aForumId);
		permissionLevel = validateForumAccess(aSessionUser, forumEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.DELETE_FORUM_CATEGORY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
		permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_ACTIVITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
		permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_VISIBILITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
		permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumCategoryPinTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.TOGGLE_FORUM_CATEGORY_PIN);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
		permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, true);

		return permissionLevel;
	}

	/**
	 * Validates whether the forum category is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryEO Tested forum category
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateForumCategoryAccess(
			BCiSessionUser aSessionUser,
			BCcForumCategoryEO aForumCategoryEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateForumCategoryAccess(aSessionUser, aForumCategoryEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	@Override
	public BCnPermissionLevel resolveForumTopicListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM_TOPIC_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aForumCategoryId != null) {
			BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
			permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, false);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM_TOPIC);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aForumId,
			BCcDataId aForumCategoryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.CREATE_FORUM_TOPIC);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (aForumCategoryId != null) {
			BCcForumCategoryEO forumCategoryEO = resolveForumCategory(aForumCategoryId);
			permissionLevel = validateForumCategoryAccess(aSessionUser, forumCategoryEO, true);
		}
		else if (aForumId != null) {
			permissionLevel = validateForumAccess(aSessionUser, resolveForum(aForumId), true);
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.DELETE_FORUM_TOPIC);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);

		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		boolean isAdminUserRole = BCnUserRole.ADMINISTRATOR.equals(userRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(userRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(userRole);

		if (!isAdminUserRole) {
			Collection<BCcForumTopicArticleEO> forumTopicArticleCollection = forumTopicEO.getForumTopicArticleCollection();
			if (forumTopicArticleCollection.size() > 1) {
				return BCnPermissionLevel.HIDDEN;
			}
			BCcForumTopicArticleEO forumTopicArticleEO = forumTopicArticleCollection.stream().filter(BCcForumTopicArticleEO::isMainArticle).findFirst().orElse(
					null);
			if (forumTopicArticleEO == null) {
				return BCnPermissionLevel.HIDDEN;
			}

			BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
			BCcMemberEO memberEO = articleEO.getMember();
			BCcUserEO userEO = memberEO.getUser();

			if (!BCsObjectUtils.objectsEqual(userEO.getUserId(), aSessionUser.getUserId())) {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_ACTIVITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_VISIBILITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicPinTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_PIN);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicFavouriteFlagTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_FAVOURITE_FLAG);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumTopicNotificationTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.TOGGLE_FORUM_TOPIC_NOTIFICATION);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.VIEW_FORUM_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);
		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();

		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.CREATE_FORUM_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicEO forumTopicEO = resolveForumTopic(aForumTopicId);
		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (!forumTopicEO.isResponseAllowed()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.MODIFY_FORUM_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);
		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();

		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();
		BCcUserEO userEO = memberEO.getUser();

		if (!BCsObjectUtils.objectsEqual(userEO.getUserId(), aSessionUser.getUserId())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.DELETE_FORUM_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);
		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();

		if (forumTopicArticleEO.isMainArticle()) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcArticleEO articleEO = forumTopicArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();
		BCcUserEO userEO = memberEO.getUser();

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		boolean isAdminUserRole = BCnUserRole.ADMINISTRATOR.equals(userRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(userRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(userRole);

		if (!isAdminUserRole && !BCsObjectUtils.objectsEqual(userEO.getUserId(), aSessionUser.getUserId())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleLikingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnForumSecurityAction.LIKE_FORUM_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcForumTopicArticleEO forumTopicArticleEO = resolveForumTopicArticle(aArticleId);
		BCcForumTopicEO forumTopicEO = forumTopicArticleEO.getForumTopic();

		permissionLevel = validateForumTopicAccess(aSessionUser, forumTopicEO, false);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiArticleDAO articleDAO = getDaoManager().getArticleDAO();
		BCcArticleLikeEO articleLikeEO = articleDAO.findArticleLike(aArticleId, aSessionUser.getUserId());

		if (articleLikeEO != null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveFavouriteForumTopicListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.VIEW_FAVOURITE_FORUM_TOPIC_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleSearchResultViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnForumSecurityAction.VIEW_FORUM_ARTICLE_SEARCH_RESULT);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveForumArticleUpdatingData(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnForumSecurityAction.UPDATE_FORUM_ARTICLE_DATA);

		return permissionLevel;
	}

	/**
	 * Validates whether the forum topic is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicEO Tested forum topic
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateForumTopicAccess(
			BCiSessionUser aSessionUser,
			BCcForumTopicEO aForumTopicEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateForumTopicAccess(aSessionUser, aForumTopicEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Resolves forum according to the forum identifier
	 *
	 * @param aForumId Forum identifier
	 * @return the forum
	 */
	private BCcForumEO resolveForum(BCcDataId aForumId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumEO forumEO = forumDAO.getForum(aForumId, LockMode.NONE);

		return forumEO;
	}

	/**
	 * Resolves forum according to the forum category identifier
	 *
	 * @param aForumCategoryId Forum category identifier
	 * @return the forum category
	 */
	private BCcForumCategoryEO resolveForumCategory(BCcDataId aForumCategoryId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumCategoryEO forumCategoryEO = forumDAO.getForumCategory(aForumCategoryId, LockMode.NONE);

		return forumCategoryEO;
	}

	/**
	 * Resolves forum according to the forum topic identifier
	 *
	 * @param aForumTopicId Forum topic identifier
	 * @return the forum topic
	 */
	private BCcForumTopicEO resolveForumTopic(BCcDataId aForumTopicId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicEO forumTopicEO = forumDAO.getForumTopic(aForumTopicId, LockMode.NONE);

		return forumTopicEO;
	}

	/**
	 * Resolves forum topic article according to the article identifier
	 *
	 * @param aArticleId Article identifier
	 * @return the forum topic article
	 */
	private BCcForumTopicArticleEO resolveForumTopicArticle(BCcDataId aArticleId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiForumDAO forumDAO = daoManager.getForumDAO();

		BCcForumTopicArticleEO forumTopicArticleEO = forumDAO.findForumTopicArticle(aArticleId);
		if (forumTopicArticleEO == null) {
			throw new BCxDataNotFoundException("The forum topic article [" + aArticleId + "] wasn't found!");
		}

		return forumTopicArticleEO;
	}

}
