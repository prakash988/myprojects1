package com.bcpraha.prj.sdsc.bl.core.community.gallery;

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
import com.bcpraha.prj.sdsc.dal.dao.community.gallery.BCiGalleryDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaEO;
import com.bcpraha.prj.sdsc.dal.eo.community.gallery.BCcGalleryMediaLikeEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;

/**
 * <p>
 * Title: {@link BCcGallerySecurityResolver}
 * </p>
 * <p>
 * Description: Gallery security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 11:30 AM
 */
@Service
public class BCcGallerySecurityResolver extends BCcCommunitySecurityResolver<BCnGallerySecurityAction> implements
		BCiGallerySecurityResolver {

	@Override
	public Class<BCnGallerySecurityAction> getSecurityActionClass() {
		return BCnGallerySecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnGallerySecurityAction aSecurityAction) {

		if (BCnGallerySecurityAction.VIEW_GALLERY.equals(aSecurityAction)) {
			return resolveGalleryViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.MODIFY_GALLERY.equals(aSecurityAction)) {
			return resolveGalleryModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.DELETE_GALLERY.equals(aSecurityAction)) {
			return resolveGalleryDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.TOGGLE_GALLERY_ACTIVITY.equals(aSecurityAction)) {
			return resolveGalleryActivityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.TOGGLE_GALLERY_VISIBILITY.equals(aSecurityAction)) {
			return resolveGalleryVisibilityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.TOGGLE_GALLERY_FAVOURITE_FLAG.equals(aSecurityAction)) {
			return resolveGalleryFavouriteFlagTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_LIST.equals(aSecurityAction)) {
			return resolveGalleryMediaListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.VIEW_GALLERY_MEDIA.equals(aSecurityAction)) {
			return resolveGalleryMediaViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.CREATE_GALLERY_MEDIA.equals(aSecurityAction)) {
			return resolveGalleryMediaCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.MODIFY_GALLERY_MEDIA.equals(aSecurityAction)) {
			return resolveGalleryMediaModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.DELETE_GALLERY_MEDIA.equals(aSecurityAction)) {
			return resolveGalleryMediaDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.TOGGLE_GALLERY_MEDIA_VISIBILITY.equals(aSecurityAction)) {
			return resolveGalleryMediaVisibilityTogglingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.LIKE_GALLERY_MEDIA.equals(aSecurityAction)) {
			return resolveGalleryMediaLikingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_ARTICLE_LIST.equals(aSecurityAction)) {
			return resolveGalleryMediaArticleListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_ARTICLE.equals(aSecurityAction)) {
			return resolveGalleryMediaArticleViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.CREATE_GALLERY_MEDIA_ARTICLE.equals(aSecurityAction)) {
			return resolveGalleryMediaArticleCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.MODIFY_GALLERY_MEDIA_ARTICLE.equals(aSecurityAction)) {
			return resolveGalleryMediaArticleModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.DELETE_GALLERY_MEDIA_ARTICLE.equals(aSecurityAction)) {
			return resolveGalleryMediaArticleArticleDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnGallerySecurityAction.LIKE_GALLERY_MEDIA_ARTICLE.equals(aSecurityAction)) {
			return resolveGalleryMediaArticleLikingPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnGallerySecurityAction aSecurityAction) {

		if (BCnGallerySecurityAction.VIEW_GALLERY_LIST.equals(aSecurityAction)) {
			return resolveGalleryListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnGallerySecurityAction.CREATE_GALLERY.equals(aSecurityAction)) {
			return resolveGalleryCreationPermissionLevel(aSessionUser);
		}
		else if (BCnGallerySecurityAction.VIEW_GALLERY_SEARCH_RESULT.equals(aSecurityAction)) {
			return resolveGallerySearchResultViewingPermissionLevel(aSessionUser);
		}
		else if (BCnGallerySecurityAction.VIEW_FAVOURITE_GALLERY_LIST.equals(aSecurityAction)) {
			return resolveGalleryViewingFavouriteGalleryListPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveGalleryListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.VIEW_GALLERY_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.VIEW_GALLERY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.CREATE_GALLERY);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.MODIFY_GALLERY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, true);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveGalleryDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.DELETE_GALLERY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.TOGGLE_GALLERY_ACTIVITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.TOGGLE_GALLERY_VISIBILITY);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryFavouriteFlagTogglingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.TOGGLE_GALLERY_FAVOURITE_FLAG);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, false);

		return permissionLevel;

	}

	@Override
	public BCiGallerySecurityCondition resolveGallerySecurityCondition(BCiSessionUser aSessionUser, boolean aWritableAccess) {

		Boolean isActiveFilter = BCsCommunitySecurityUtils.resolveGalleryIsActiveFilter(aSessionUser, aWritableAccess);
		Boolean isVisibleFilter = BCsCommunitySecurityUtils.resolveGalleryIsVisibleFilter(aSessionUser, aWritableAccess);

		return new BCcGallerySecurityCondition(isActiveFilter, isVisibleFilter);
	}

	/* Gallery media */

	@Override
	public BCnPermissionLevel resolveGalleryMediaListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.VIEW_GALLERY_MEDIA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.CREATE_GALLERY_MEDIA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryEO galleryEO = resolveGallery(aGalleryId);
		permissionLevel = validateGalleryAccess(aSessionUser, galleryEO, true);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.MODIFY_GALLERY_MEDIA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, true);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.DELETE_GALLERY_MEDIA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		if (galleryMediaEO.isMainMedia()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaVisibilityTogglingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.TOGGLE_GALLERY_MEDIA_VISIBILITY);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaLikingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnGallerySecurityAction.LIKE_GALLERY_MEDIA);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiGalleryDAO galleryDAO = daoManager.getGalleryDAO();

		BCcMemberEO memberEO = memberDAO.getMemberByUser(aSessionUser.getUserId(), aSessionUser.getCurrentDepartmentId());
		BCcGalleryMediaLikeEO galleryMediaLikeEO = galleryDAO.findGalleryMediaLike(aGalleryMediaId, memberEO.getMemberId());

		if (galleryMediaLikeEO != null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveIsMainMediaFieldModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveGalleryMediaModificationPermissionLevel(aSessionUser, aGalleryMediaId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		if (galleryMediaEO.isMainMedia()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		if (BCnUserRole.ADMINISTRATOR.equals(userRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(userRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(userRole)) {
			return BCnPermissionLevel.ENABLED;
		}
		else {
			return BCnPermissionLevel.DISABLED;
		}
	}

	/* Gallery media articles */

	@Override
	public BCnPermissionLevel resolveGalleryMediaArticleListViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_ARTICLE_LIST);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaArticleViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.VIEW_GALLERY_MEDIA_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();

		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaArticleCreationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.CREATE_GALLERY_MEDIA_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaEO galleryMediaEO = resolveGalleryMedia(aGalleryMediaId);
		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaArticleModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.MODIFY_GALLERY_MEDIA_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();

		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcArticleEO articleEO = galleryMediaArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		if (!BCsObjectUtils.objectsEqual(memberEO.getUserId(), aSessionUser.getUserId())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaArticleArticleDeletionPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.DELETE_GALLERY_MEDIA_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();

		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCcArticleEO articleEO = galleryMediaArticleEO.getArticle();
		BCcMemberEO memberEO = articleEO.getMember();

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();
		boolean isAdminUserRole = BCnUserRole.ADMINISTRATOR.equals(userRole) || BCnUserRole.SALES_COMPETITION_STAFF.equals(userRole)
				|| BCnUserRole.AFTER_SALES_COMMUNITY_STAFF.equals(userRole);

		if (!isAdminUserRole && !BCsObjectUtils.objectsEqual(memberEO.getUserId(), aSessionUser.getUserId())) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGalleryMediaArticleLikingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aArticleId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.LIKE_GALLERY_MEDIA_ARTICLE);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcGalleryMediaArticleEO galleryMediaArticleEO = resolveGalleryMediaArticle(aArticleId);
		BCcGalleryMediaEO galleryMediaEO = galleryMediaArticleEO.getGalleryMedia();

		permissionLevel = validateGalleryMediaAccess(aSessionUser, galleryMediaEO, false);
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
	public BCnPermissionLevel resolveGalleryViewingFavouriteGalleryListPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.VIEW_FAVOURITE_GALLERY_LIST);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveGallerySearchResultViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnGallerySecurityAction.VIEW_GALLERY_SEARCH_RESULT);

		return permissionLevel;
	}

	/**
	 * Resolves gallery EO
	 *
	 * @param aGalleryId the identifier of the gallery
	 * @return gallery
	 */
	private BCcGalleryEO resolveGallery(BCcDataId aGalleryId) {
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();
		BCcGalleryEO galleryEO = galleryDAO.getGallery(aGalleryId, LockMode.NONE);

		return galleryEO;
	}

	/**
	 * Resolves gallery media EO
	 *
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return gallery media
	 */
	private BCcGalleryMediaEO resolveGalleryMedia(BCcDataId aGalleryMediaId) {
		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();
		BCcGalleryMediaEO galleryMediaEO = galleryDAO.getGalleryMedia(aGalleryMediaId, LockMode.NONE);

		return galleryMediaEO;
	}

	/**
	 * Resolves gallery media article according to the article identifier
	 *
	 * @param aArticleId Article identifier
	 * @return the forum topic article
	 */
	private BCcGalleryMediaArticleEO resolveGalleryMediaArticle(BCcDataId aArticleId) {

		BCiGalleryDAO galleryDAO = getDaoManager().getGalleryDAO();

		BCcGalleryMediaArticleEO galleryMediaArticleEO = galleryDAO.findGalleryMediaArticle(aArticleId);
		if (galleryMediaArticleEO == null) {
			throw new BCxDataNotFoundException("The gallery media article [" + aArticleId + "] wasn't found!");
		}

		return galleryMediaArticleEO;
	}

	/**
	 * Validates whether the gallery is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryEO Tested gallery
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateGalleryAccess(BCiSessionUser aSessionUser, BCcGalleryEO aGalleryEO, boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateGalleryAccess(aSessionUser, aGalleryEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

	/**
	 * Validates whether the gallery media is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaEO Tested gallery media
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateGalleryMediaAccess(
			BCiSessionUser aSessionUser,
			BCcGalleryMediaEO aGalleryMediaEO,
			boolean aWritableAccess) {
		BCnSecurityAccessType securityAccessType = BCsCommunitySecurityUtils.validateGalleryMediaAccess(aSessionUser, aGalleryMediaEO);

		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}

}
