package com.bcpraha.prj.sdsc.bl.facade.community.forum;

/**
 * <p>
 * Title: {@link BCiForumExpectedExceptions}
 * </p>
 * <p>
 * Description: Forum expected exceptions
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
 * @date 17. 10. 2016 21:59:13
 */
public interface BCiForumExpectedExceptions {

	/**
	 * @return expected exception for forum list view
	 */
	Class<?> getExpectedForumListViewException();

	/**
	 * @return expected exception for forum view
	 */
	Class<?> getExpectedForumViewException();

	/**
	 * @return expected exception for forum creation
	 */
	Class<?> getExpectedForumCreationException();

	/**
	 * @return expected exception for forum deletion
	 */
	Class<?> getExpectedForumDeletionException();

	/**
	 * @return expected exception for forum "activity" toggling
	 */
	Class<?> getExpectedForumActivityTogglingException();

	/**
	 * @return expected exception for forum "visibility" toggling
	 */
	Class<?> getExpectedForumVisibilityTogglingException();

	/**
	 * @return expected exception for forum list ordering
	 */
	Class<?> getExpectedForumListOrderingException();

	/**
	 * @return expected exception for forum category list view
	 */
	Class<?> getExpectedForumCategoryListViewingException();

	/**
	 * @return expected exception for forum category view
	 */
	Class<?> getExpectedForumCategoryViewException();

	/**
	 * @return expected exception for forum category creation
	 */
	Class<?> getExpectedForumCategoryCreationException();

	/**
	 * @return expected exception for forum category deletion
	 */
	Class<?> getExpectedForumCategoryDeletionException();

	/**
	 * @return expected exception for forum category "activity" toggling
	 */
	Class<?> getExpectedForumCategoryActivityTogglingException();

	/**
	 * @return expected exception for forum category "visibility" toggling
	 */
	Class<?> getExpectedForumCategoryVisibilityTogglingException();

	/**
	 * @return expected exception for forum category "pin" toggling
	 */
	Class<?> getExpectedForumCategoryPinTogglingException();

	/**
	 * @return expected exception for forum topic list view
	 */
	Class<?> getExpectedForumTopicListViewingException();

	/**
	 * @return expected exception for forum topic view
	 */
	Class<?> getExpectedForumTopicViewException();

	/**
	 * @return expected exception for forum topic creation
	 */
	Class<?> getExpectedForumTopicCreationException();

	/**
	 * @return expected exception for forum topic deletion
	 */
	Class<?> getExpectedForumTopicDeletionException();

	/**
	 * @return expected exception for forum topic "activity" toggling
	 */
	Class<?> getExpectedForumTopicActivityTogglingException();

	/**
	 * @return expected exception for forum topic "visibility" toggling
	 */
	Class<?> getExpectedForumTopicVisibilityTogglingException();

	/**
	 * @return expected exception for forum topic "pin" toggling
	 */
	Class<?> getExpectedForumTopicPinTogglingException();

	/**
	 * @return expected exception for forum topic "favourite flag" toggling
	 */
	Class<?> getExpectedForumTopicFavouriteFlagTogglingException();

	/**
	 * @return expected exception for forum topic "notification" toggling
	 */
	Class<?> getExpectedForumTopicNotificationTogglingException();

	/**
	 * @return expected exception for forum article view
	 */
	Class<?> getExpectedForumArticleViewException();

	/**
	 * @return expected exception for forum article creation
	 */
	Class<?> getExpectedForumArticleCreationException();

	/**
	 * @return expected exception for forum article modification
	 */
	Class<?> getExpectedForumArticleModificationException();

	/**
	 * @return expected exception for forum article deletion
	 */
	Class<?> getExpectedForumArticleDeletionException();

	/**
	 * @return expected exception for forum article liking
	 */
	Class<?> getExpectedForumArticleLikingException();

	/**
	 * @return expected exception for the forum article updating data
	 */
	Class<?> getExpectedForumArticleUpdatingData();

	/**
	 * @return expected exception for favourite forum topic list view
	 */
	Class<?> getExpectedFavouriteForumTopicListViewingException();

	/**
	 * @return expected exception for forum search result viewing
	 */
	Class<?> getExpectedForumArticleSearchResultViewingException();

	/**
	 * @return expected exception for modify forum list view configuration
	 */
	Class<?> getExpectedModifyForumListViewConfigurationException();

}
