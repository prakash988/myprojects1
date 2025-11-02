package com.bcpraha.prj.sdsc.bl.facade.community.forum;

/**
 * <p>
 * Title: {@link BCcForumExpectedExceptions}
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
 * @date 17. 10. 2016 22:07:32
 */
public class BCcForumExpectedExceptions implements BCiForumExpectedExceptions {

	private final Class<?> expectedForumListViewException;
	private final Class<?> expectedForumViewException;
	private final Class<?> expectedForumCreationException;
	private final Class<?> expectedForumDeletionException;
	private final Class<?> expectedForumActivityTogglingException;
	private final Class<?> expectedForumVisibilityTogglingException;
	private final Class<?> expectedForumListOrderingException;

	private final Class<?> expectedForumCategoryListViewingException;
	private final Class<?> expectedForumCategoryViewException;
	private final Class<?> expectedForumCategoryCreationException;
	private final Class<?> expectedForumCategoryDeletionException;
	private final Class<?> expectedForumCategoryActivityTogglingException;
	private final Class<?> expectedForumCategoryVisibilityTogglingException;
	private final Class<?> expectedForumCategoryPinTogglingException;

	private final Class<?> expectedForumTopicListViewingException;
	private final Class<?> expectedForumTopicViewException;
	private final Class<?> expectedForumTopicCreationException;
	private final Class<?> expectedForumTopicDeletionException;
	private final Class<?> expectedForumTopicActivityTogglingException;
	private final Class<?> expectedForumTopicVisibilityTogglingException;
	private final Class<?> expectedForumTopicPinTogglingException;
	private final Class<?> expectedForumTopicFavouriteFlagTogglingException;
	private final Class<?> expectedForumTopicNotificationTogglingException;

	private final Class<?> expectedForumArticleViewException;
	private final Class<?> expectedForumArticleCreationException;
	private final Class<?> expectedForumArticleModificationException;
	private final Class<?> expectedForumArticleDeletionException;
	private final Class<?> expectedForumArticleLikingException;
	private final Class<?> expectedForumArticleUpdatingData;

	private final Class<?> expectedFavouriteForumTopicListViewingException;

	private final Class<?> expectedForumArticleSearchViewingException;

	private final Class<?> expectedModifyForumListViewConfigurationException;

	/**
	 * Constructs {@link BCcForumExpectedExceptions}
	 *
	 * @param aExpectedForumListViewException forum list view exception
	 * @param aExpectedForumViewException forum view exception
	 * @param aExpectedForumCreationException forum creation exception
	 * @param aExpectedForumDeletionException forum deletion exception
	 * @param aExpectedForumActivityTogglingException forum activity toggling exception
	 * @param aExpectedForumVisibilityTogglingException forum visibility toggling exception
	 * @param aExpectedForumListOrderingException forum list ordering exception
	 * @param aExpectedForumCategoryListViewingException forum category list view exception
	 * @param aExpectedForumCategoryViewException forum category view exception
	 * @param aExpectedForumCategoryCreationException forum category creation exception
	 * @param aExpectedForumCategoryDeletionException forum category deletion exception
	 * @param aExpectedForumCategoryActivityTogglingException forum category activity toggling exception
	 * @param aExpectedForumCategoryVisibilityTogglingException forum category visibility toggling exception
	 * @param aExpectedForumCategoryPinTogglingException forum category "pin" toggling exception
	 * @param aExpectedForumTopicListViewingException forum topic list view exception
	 * @param aExpectedForumTopicViewException forum topic view exception
	 * @param aExpectedForumTopicCreationException forum topic creation exception
	 * @param aExpectedForumTopicDeletionException forum topic deletion exception
	 * @param aExpectedForumTopicActivityTogglingException forum topic activity toggling exception
	 * @param aExpectedForumTopicVisibilityTogglingException forum topic visibility toggling exception
	 * @param aExpectedForumTopicPinTogglingException forum topic "pin" toggling exception
	 * @param aExpectedForumTopicFavouriteFlagTogglingException forum topic "favourite" flag" toggling exception
	 * @param aExpectedForumTopicNotificationTogglingException forum topic "notification" toggling exception
	 * @param aExpectedForumArticleViewException forum article view exception
	 * @param aExpectedForumArticleCreationException forum article creation exception
	 * @param aExpectedForumArticleModificationException forum article modification exception
	 * @param aExpectedForumArticleDeletionException forum article deletion exception
	 * @param aExpectedForumArticleLikingException forum article liking exception
	 * @param aExpectedForumArticleUpdatingData forum article updating data exception.
	 * @param aExpectedFavouriteForumTopicListViewingException expected exception
	 * @param aExpectedForumArticleSearchResultViewingException forum article search result viewing exception
	 * @param aExpectedModifyForumListViewConfigurationException modify forum list view configuration exception.
	 */
	public BCcForumExpectedExceptions(
			Class<?> aExpectedForumListViewException,
			Class<?> aExpectedForumViewException,
			Class<?> aExpectedForumCreationException,
			Class<?> aExpectedForumDeletionException,
			Class<?> aExpectedForumActivityTogglingException,
			Class<?> aExpectedForumVisibilityTogglingException,
			Class<?> aExpectedForumListOrderingException,
			Class<?> aExpectedForumCategoryListViewingException,
			Class<?> aExpectedForumCategoryViewException,
			Class<?> aExpectedForumCategoryCreationException,
			Class<?> aExpectedForumCategoryDeletionException,
			Class<?> aExpectedForumCategoryActivityTogglingException,
			Class<?> aExpectedForumCategoryVisibilityTogglingException,
			Class<?> aExpectedForumCategoryPinTogglingException,
			Class<?> aExpectedForumTopicListViewingException,
			Class<?> aExpectedForumTopicViewException,
			Class<?> aExpectedForumTopicCreationException,
			Class<?> aExpectedForumTopicDeletionException,
			Class<?> aExpectedForumTopicActivityTogglingException,
			Class<?> aExpectedForumTopicVisibilityTogglingException,
			Class<?> aExpectedForumTopicPinTogglingException,
			Class<?> aExpectedForumTopicFavouriteFlagTogglingException,
			Class<?> aExpectedForumTopicNotificationTogglingException,
			Class<?> aExpectedForumArticleViewException,
			Class<?> aExpectedForumArticleCreationException,
			Class<?> aExpectedForumArticleModificationException,
			Class<?> aExpectedForumArticleDeletionException,
			Class<?> aExpectedForumArticleLikingException,
			Class<?> aExpectedForumArticleUpdatingData,
			Class<?> aExpectedFavouriteForumTopicListViewingException,
			Class<?> aExpectedForumArticleSearchResultViewingException,
			Class<?> aExpectedModifyForumListViewConfigurationException) {

		expectedForumListViewException = aExpectedForumListViewException;
		expectedForumViewException = aExpectedForumViewException;
		expectedForumCreationException = aExpectedForumCreationException;
		expectedForumDeletionException = aExpectedForumDeletionException;
		expectedForumActivityTogglingException = aExpectedForumActivityTogglingException;
		expectedForumVisibilityTogglingException = aExpectedForumVisibilityTogglingException;
		expectedForumListOrderingException = aExpectedForumListOrderingException;
		expectedForumCategoryListViewingException = aExpectedForumCategoryListViewingException;
		expectedForumCategoryViewException = aExpectedForumCategoryViewException;
		expectedForumCategoryCreationException = aExpectedForumCategoryCreationException;
		expectedForumCategoryDeletionException = aExpectedForumCategoryDeletionException;
		expectedForumCategoryActivityTogglingException = aExpectedForumCategoryActivityTogglingException;
		expectedForumCategoryVisibilityTogglingException = aExpectedForumCategoryVisibilityTogglingException;
		expectedForumCategoryPinTogglingException = aExpectedForumCategoryPinTogglingException;
		expectedForumTopicListViewingException = aExpectedForumTopicListViewingException;
		expectedForumTopicViewException = aExpectedForumTopicViewException;
		expectedForumTopicCreationException = aExpectedForumTopicCreationException;
		expectedForumTopicDeletionException = aExpectedForumTopicDeletionException;
		expectedForumTopicActivityTogglingException = aExpectedForumTopicActivityTogglingException;
		expectedForumTopicVisibilityTogglingException = aExpectedForumTopicVisibilityTogglingException;
		expectedForumTopicPinTogglingException = aExpectedForumTopicPinTogglingException;
		expectedForumTopicFavouriteFlagTogglingException = aExpectedForumTopicFavouriteFlagTogglingException;
		expectedForumTopicNotificationTogglingException = aExpectedForumTopicNotificationTogglingException;
		expectedForumArticleViewException = aExpectedForumArticleViewException;
		expectedForumArticleCreationException = aExpectedForumArticleCreationException;
		expectedForumArticleModificationException = aExpectedForumArticleModificationException;
		expectedForumArticleDeletionException = aExpectedForumArticleDeletionException;
		expectedForumArticleLikingException = aExpectedForumArticleLikingException;
		expectedForumArticleUpdatingData = aExpectedForumArticleUpdatingData;
		expectedFavouriteForumTopicListViewingException = aExpectedFavouriteForumTopicListViewingException;
		expectedForumArticleSearchViewingException = aExpectedForumArticleSearchResultViewingException;
		expectedModifyForumListViewConfigurationException = aExpectedModifyForumListViewConfigurationException;
	}

	/**
	 * Constructs {@link BCcForumExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcForumExpectedExceptions(Class<?> aExceptionClass) {

		expectedForumListViewException = aExceptionClass;
		expectedForumViewException = aExceptionClass;
		expectedForumCreationException = aExceptionClass;
		expectedForumDeletionException = aExceptionClass;
		expectedForumActivityTogglingException = aExceptionClass;
		expectedForumVisibilityTogglingException = aExceptionClass;
		expectedForumListOrderingException = aExceptionClass;
		expectedForumCategoryListViewingException = aExceptionClass;
		expectedForumCategoryViewException = aExceptionClass;
		expectedForumCategoryCreationException = aExceptionClass;
		expectedForumCategoryDeletionException = aExceptionClass;
		expectedForumCategoryActivityTogglingException = aExceptionClass;
		expectedForumCategoryVisibilityTogglingException = aExceptionClass;
		expectedForumCategoryPinTogglingException = aExceptionClass;
		expectedForumTopicListViewingException = aExceptionClass;
		expectedForumTopicViewException = aExceptionClass;
		expectedForumTopicCreationException = aExceptionClass;
		expectedForumTopicDeletionException = aExceptionClass;
		expectedForumTopicActivityTogglingException = aExceptionClass;
		expectedForumTopicVisibilityTogglingException = aExceptionClass;
		expectedForumTopicPinTogglingException = aExceptionClass;
		expectedForumTopicFavouriteFlagTogglingException = aExceptionClass;
		expectedForumTopicNotificationTogglingException = aExceptionClass;
		expectedForumArticleViewException = aExceptionClass;
		expectedForumArticleCreationException = aExceptionClass;
		expectedForumArticleModificationException = aExceptionClass;
		expectedForumArticleDeletionException = aExceptionClass;
		expectedForumArticleLikingException = aExceptionClass;
		expectedForumArticleUpdatingData = aExceptionClass;
		expectedFavouriteForumTopicListViewingException = aExceptionClass;
		expectedForumArticleSearchViewingException = aExceptionClass;
		expectedModifyForumListViewConfigurationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedForumListViewException() {
		return expectedForumListViewException;
	}

	@Override
	public Class<?> getExpectedForumViewException() {
		return expectedForumViewException;
	}

	@Override
	public Class<?> getExpectedForumCreationException() {
		return expectedForumCreationException;
	}

	@Override
	public Class<?> getExpectedForumDeletionException() {
		return expectedForumDeletionException;
	}

	@Override
	public Class<?> getExpectedForumActivityTogglingException() {
		return expectedForumActivityTogglingException;
	}

	@Override
	public Class<?> getExpectedForumVisibilityTogglingException() {
		return expectedForumVisibilityTogglingException;
	}

	@Override
	public Class<?> getExpectedForumListOrderingException() {
		return expectedForumListOrderingException;
	}

	@Override
	public Class<?> getExpectedForumCategoryListViewingException() {
		return expectedForumCategoryListViewingException;
	}

	@Override
	public Class<?> getExpectedForumCategoryViewException() {
		return expectedForumCategoryViewException;
	}

	@Override
	public Class<?> getExpectedForumCategoryCreationException() {
		return expectedForumCategoryCreationException;
	}

	@Override
	public Class<?> getExpectedForumCategoryDeletionException() {
		return expectedForumCategoryDeletionException;
	}

	@Override
	public Class<?> getExpectedForumCategoryActivityTogglingException() {
		return expectedForumCategoryActivityTogglingException;
	}

	@Override
	public Class<?> getExpectedForumCategoryVisibilityTogglingException() {
		return expectedForumCategoryVisibilityTogglingException;
	}

	@Override
	public Class<?> getExpectedForumCategoryPinTogglingException() {
		return expectedForumCategoryPinTogglingException;
	}

	@Override
	public Class<?> getExpectedForumTopicListViewingException() {
		return expectedForumTopicListViewingException;
	}

	@Override
	public Class<?> getExpectedForumTopicViewException() {
		return expectedForumTopicViewException;
	}

	@Override
	public Class<?> getExpectedForumTopicCreationException() {
		return expectedForumTopicCreationException;
	}

	@Override
	public Class<?> getExpectedForumTopicDeletionException() {
		return expectedForumTopicDeletionException;
	}

	@Override
	public Class<?> getExpectedForumTopicActivityTogglingException() {
		return expectedForumTopicActivityTogglingException;
	}

	@Override
	public Class<?> getExpectedForumTopicVisibilityTogglingException() {
		return expectedForumTopicVisibilityTogglingException;
	}

	@Override
	public Class<?> getExpectedForumTopicPinTogglingException() {
		return expectedForumTopicPinTogglingException;
	}

	@Override
	public Class<?> getExpectedForumTopicFavouriteFlagTogglingException() {
		return expectedForumTopicFavouriteFlagTogglingException;
	}

	@Override
	public Class<?> getExpectedForumTopicNotificationTogglingException() {
		return expectedForumTopicNotificationTogglingException;
	}

	@Override
	public Class<?> getExpectedForumArticleViewException() {
		return expectedForumArticleViewException;
	}

	@Override
	public Class<?> getExpectedForumArticleCreationException() {
		return expectedForumArticleCreationException;
	}

	@Override
	public Class<?> getExpectedForumArticleModificationException() {
		return expectedForumArticleModificationException;
	}

	@Override
	public Class<?> getExpectedForumArticleDeletionException() {
		return expectedForumArticleDeletionException;
	}

	@Override
	public Class<?> getExpectedForumArticleLikingException() {
		return expectedForumArticleLikingException;
	}

	@Override
	public Class<?> getExpectedForumArticleUpdatingData() {
		return expectedForumArticleUpdatingData;
	}

	@Override
	public Class<?> getExpectedFavouriteForumTopicListViewingException() {
		return expectedFavouriteForumTopicListViewingException;
	}

	@Override
	public Class<?> getExpectedForumArticleSearchResultViewingException() {
		return expectedForumArticleSearchViewingException;
	}

	@Override
	public Class<?> getExpectedModifyForumListViewConfigurationException() {
		return expectedModifyForumListViewConfigurationException;
	}

}
