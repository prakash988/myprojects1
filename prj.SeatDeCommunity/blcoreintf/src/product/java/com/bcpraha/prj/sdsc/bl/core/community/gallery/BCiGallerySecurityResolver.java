package com.bcpraha.prj.sdsc.bl.core.community.gallery;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiGallerySecurityResolver}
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
 * @date 3/15/2019 11:20 AM
 */
public interface BCiGallerySecurityResolver extends BCiCommonSecurityResolver<BCnGallerySecurityAction> {

	/**
	 * Resolves the permission level for the gallery list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the permission level for the gallery view
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId Gallery id
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves the permission level for the gallery creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the permission level for the gallery modification
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId Gallery id
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves the permission level for the gallery modification
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId Gallery id
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves permission level for the gallery "activity" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId Gallery Id
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves permission level for the gallery "visibility" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId Gallery Id
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves permission level for the gallery "favourite flag" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId the identifier of the gallery
	 * @return permission level for the gallery "favourite flag" toggling
	 */
	BCnPermissionLevel resolveGalleryFavouriteFlagTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves the security condition for the gallery entity
	 *
	 * @param aSessionUser Session user
	 * @param aWritableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the gallery entity
	 */
	BCiGallerySecurityCondition resolveGallerySecurityCondition(BCiSessionUser aSessionUser, boolean aWritableAccess);

	/* Gallery media */

	/**
	 * Resolves the permission level for the gallery media list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId the identifier of the gallery
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryMediaListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves the permission level for the gallery media list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryMediaViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves permission level for the gallery media creation
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryId the identifier of the gallery
	 * @return permission level for the gallery media creation
	 */
	BCnPermissionLevel resolveGalleryMediaCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryId);

	/**
	 * Resolves the permission level for the gallery media modification
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level for gallery media modification
	 */
	BCnPermissionLevel resolveGalleryMediaModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves the permission level for the gallery media deletion
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level for gallery media deletion
	 */
	BCnPermissionLevel resolveGalleryMediaDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves permission level for the gallery media "activity" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level for gallery media activity toggling
	 */
	BCnPermissionLevel resolveGalleryMediaVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves permission level for the gallery media liking
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level for gallery media activity liking
	 */
	BCnPermissionLevel resolveGalleryMediaLikingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves the permission level for the gallery main media field
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level for the main media field
	 */
	BCnPermissionLevel resolveIsMainMediaFieldModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/* Gallery media articles */

	/**
	 * Resolves the permission level for the gallery media article list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level
	 */
	BCnPermissionLevel resolveGalleryMediaArticleListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves permission level for the gallery media article viewing
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the gallery media article
	 * @return permission level for the gallery media article viewing
	 */
	BCnPermissionLevel resolveGalleryMediaArticleViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the gallery media article creation
	 *
	 * @param aSessionUser Session user
	 * @param aGalleryMediaId the identifier of the gallery media
	 * @return permission level for the gallery media creation
	 */
	BCnPermissionLevel resolveGalleryMediaArticleCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aGalleryMediaId);

	/**
	 * Resolves permission level for the gallery media article modification
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the gallery media article
	 * @return permission level for the gallery media article modification
	 */
	BCnPermissionLevel resolveGalleryMediaArticleModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the gallery media article deletion
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the gallery media article
	 * @return permission level for the gallery media article deletion
	 */
	BCnPermissionLevel resolveGalleryMediaArticleArticleDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the gallery media article "liking"
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the gallery media article
	 * @return permission level for the gallery media article "liking"
	 */
	BCnPermissionLevel resolveGalleryMediaArticleLikingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the gallery viewing of the favourite gallery list
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the gallery view favourite gallery list
	 */
	BCnPermissionLevel resolveGalleryViewingFavouriteGalleryListPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the gallery search result viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the gallery search result viewing
	 */
	BCnPermissionLevel resolveGallerySearchResultViewingPermissionLevel(BCiSessionUser aSessionUser);

}
