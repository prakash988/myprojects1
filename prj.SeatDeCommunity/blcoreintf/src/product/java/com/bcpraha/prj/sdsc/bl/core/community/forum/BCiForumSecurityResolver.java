package com.bcpraha.prj.sdsc.bl.core.community.forum;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiForumSecurityResolver}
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
 * @date 17. 10. 2016 21:38:55
 */
public interface BCiForumSecurityResolver extends BCiCommonSecurityResolver<BCnForumSecurityAction> {

	/**
	 * Resolves permission level for the forum list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the forum list viewing
	 */
	BCnPermissionLevel resolveForumListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the forum viewing
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum
	 * @return permission level for the forum viewing
	 */
	BCnPermissionLevel resolveForumViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId);

	/**
	 * Resolves permission level for the forum creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the forum creation
	 */
	BCnPermissionLevel resolveForumCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the forum deletion
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum
	 * @return permission level for the forum deletion
	 */
	BCnPermissionLevel resolveForumDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId);

	/**
	 * Resolves permission level for the forum "activity" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum
	 * @return permission level for the forum "activity" toggling
	 */
	BCnPermissionLevel resolveForumActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId);

	/**
	 * Resolves permission level for the forum "visibility" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum
	 * @return permission level for the forum "visibility" toggling
	 */
	BCnPermissionLevel resolveForumVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId);

	/**
	 * Resolves permission level for the forum list ordering
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the forum list ordering
	 */
	BCnPermissionLevel resolveForumListOrderingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves the security condition for the forum entity
	 *
	 * @param aSessionUser Session user
	 * @param aWriteableAccess Indicates whether the readonly or writeable access is required
	 * @return the security condition for the forum entity
	 */
	BCiForumSecurityCondition resolveForumSecurityCondition(BCiSessionUser aSessionUser, boolean aWriteableAccess);

	/**
	 * Resolves permission level for the forum category list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum
	 * @return permission level for the forum list viewing
	 */
	BCnPermissionLevel resolveForumCategoryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId);

	/**
	 * Resolves permission level for the forum category viewing
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryId the identifier of the forum category
	 * @return permission level for the forum category viewing
	 */
	BCnPermissionLevel resolveForumCategoryViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum category creation
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum
	 * @return permission level for the forum category creation
	 */
	BCnPermissionLevel resolveForumCategoryCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumId);

	/**
	 * Resolves permission level for the forum category deletion
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryId the identifier of the forum category
	 * @return permission level for the forum category deletion
	 */
	BCnPermissionLevel resolveForumCategoryDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum category "activity" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryId the identifier of the forum category
	 * @return permission level for the forum category "activity" toggling
	 */
	BCnPermissionLevel resolveForumCategoryActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum category "visibility" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryId the identifier of the forum category
	 * @return permission level for the forum category "visibility" toggling
	 */
	BCnPermissionLevel resolveForumCategoryVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum category "pin" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryId the identifier of the forum category
	 * @return permission level for the forum category "pin" toggling
	 */
	BCnPermissionLevel resolveForumCategoryPinTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum topic list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aForumCategoryId the identifier of the forum topic
	 * @return permission level for the forum list viewing
	 */
	BCnPermissionLevel resolveForumTopicListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum topic viewing
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic viewing
	 */
	BCnPermissionLevel resolveForumTopicViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum topic creation
	 *
	 * @param aSessionUser Session user
	 * @param aForumId the identifier of the forum category
	 * @param aForumCategoryId the identifier of the forum category
	 * @return permission level for the forum topic creation
	 */
	BCnPermissionLevel resolveForumTopicCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aForumId,
			BCcDataId aForumCategoryId);

	/**
	 * Resolves permission level for the forum topic deletion
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic deletion
	 */
	BCnPermissionLevel resolveForumTopicDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum topic "activity" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic "activity" toggling
	 */
	BCnPermissionLevel resolveForumTopicActivityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum topic "visibility" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic "visibility" toggling
	 */
	BCnPermissionLevel resolveForumTopicVisibilityTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum topic "pin" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic "pin" toggling
	 */
	BCnPermissionLevel resolveForumTopicPinTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum topic "favourite flag" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic "favourite flag" toggling
	 */
	BCnPermissionLevel resolveForumTopicFavouriteFlagTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum topic "email notification" toggling
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum topic "email notification" toggling
	 */
	BCnPermissionLevel resolveForumTopicNotificationTogglingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum article viewing
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the forum article
	 * @return permission level for the forum article viewing
	 */
	BCnPermissionLevel resolveForumArticleViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the forum article creation
	 *
	 * @param aSessionUser Session user
	 * @param aForumTopicId the identifier of the forum topic
	 * @return permission level for the forum article creation
	 */
	BCnPermissionLevel resolveForumArticleCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aForumTopicId);

	/**
	 * Resolves permission level for the forum article modification
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the forum article
	 * @return permission level for the forum article modification
	 */
	BCnPermissionLevel resolveForumArticleModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the forum article deletion
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the forum article
	 * @return permission level for the forum article deletion
	 */
	BCnPermissionLevel resolveForumArticleDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the forum article "liking"
	 *
	 * @param aSessionUser Session user
	 * @param aArticleId the identifier of the forum article
	 * @return permission level for the forum article "liking"
	 */
	BCnPermissionLevel resolveForumArticleLikingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aArticleId);

	/**
	 * Resolves permission level for the favourite forum topic list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the favourite forum topic list viewing
	 */
	BCnPermissionLevel resolveFavouriteForumTopicListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the forum article search result viewing permission level
	 *
	 * @param aSessionUser session user
	 * @return permission level for the forum article search result viewing
	 */
	BCnPermissionLevel resolveForumArticleSearchResultViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the forum article updating data
	 *
	 * @param aSessionUser session user
	 * @return permission level for the forum article updating data
	 */
	BCnPermissionLevel resolveForumArticleUpdatingData(BCiSessionUser aSessionUser);

}
