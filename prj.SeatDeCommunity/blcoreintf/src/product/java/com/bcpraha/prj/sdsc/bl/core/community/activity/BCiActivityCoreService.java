package com.bcpraha.prj.sdsc.bl.core.community.activity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiActivityCoreService}
 * </p>
 * <p>
 * Description: Activity core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 24 $
 * @date 5.12.2016 23:17:52
 */
public interface BCiActivityCoreService {

	/**
	 * Inserts the member activity
	 *
	 * @param aSessionUser the session user
	 * @param aActivityType the activity type
	 * @param aMemberId the identifier of the member
	 * @return the identifier of the activity
	 */
	BCcDataId insertMemberActivity(BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aMemberId);

	/**
	 * Inserts the forum topic article activity
	 *
	 * @param aSessionUser the session user
	 * @param aActivityType the activity type
	 * @param aForumTopicArticleId the identifier of the forum topic article
	 * @return the identifier of the activity
	 */
	BCcDataId insertForumTopicArticleActivity(
			BCiSessionUser aSessionUser,
			BCnCommunityActivityType aActivityType,
			BCcDataId aForumTopicArticleId);

	/**
	 * Inserts gallery activity
	 *
	 * @param aSessionUser the session user
	 * @param aActivityType the activity type
	 * @param aGalleryId the identifier of the gallery
	 * @return the identifier of the activity
	 */
	BCcDataId insertGalleryActivity(BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aGalleryId);

	/**
	 * Inserts gallery media activity
	 *
	 * @param aSessionUser the session user
	 * @param aActivityType the activity type
	 * @param aGalleryMediaId the identifier of the
	 * @return the identifier of the gallery
	 */
	BCcDataId insertGalleryMediaActivity(BCiSessionUser aSessionUser, BCnCommunityActivityType aActivityType, BCcDataId aGalleryMediaId);

	/**
	 * Inserts gallery media article activity
	 *
	 * @param aSessionUser the session user
	 * @param aActivityType the activity type
	 * @param aGalleryMediaArticleId the identifier of teh gallery media article
	 * @return the identifier of the activity
	 */
	BCcDataId insertGalleryMediaArticleActivity(
			BCiSessionUser aSessionUser,
			BCnCommunityActivityType aActivityType,
			BCcDataId aGalleryMediaArticleId);

	/**
	 * Resolves activity text
	 *
	 * @param aActivityId Identifier of the activity
	 * @param aUserId Identifier of the user
	 * @return activity text
	 */
	String resolveActivityText(BCcDataId aActivityId, BCcDataId aUserId);

}
