package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

/**
 * <p>
 * Title: {@link BCiGalleryExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions for the Gallery Facade test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 10:03 AM
 */
public interface BCiGalleryExpectedExceptions {

	/**
	 * @return expected exception for the get gallery item
	 */
	Class<?> getExpectedGalleryViewException();

	/**
	 * @return expected exception for testing the method get gallery browse view
	 */
	Class<?> getExpectedGalleryListViewException();

	/**
	 * @return expected exception for the method modify gallery list view configuration
	 */
	Class<?> getExpectedGalleryListViewConfigurationModificationException();

	/**
	 * @return expected exception for the method gallery modification data for new gallery
	 */
	Class<?> getExpectedGalleryModificationDataForNewGalleryViewException();

	/**
	 * @return expected exception for creation of new gallery
	 */
	Class<?> getExpectedGalleryCreationException();

	/**
	 * @return expected exception for get gallery modification data
	 */
	Class<?> getExpectedGalleryModificationDataViewException();

	/**
	 * @return expected exception for the modify gallery
	 */
	Class<?> getExpectedGalleryModificationException();

	/**
	 * @return expected exception for the method modify gallery view configuration
	 */
	Class<?> getExpectedGalleryViewConfigurationModificationException();

	/**
	 * @return expected exception for toggling gallery (activity)
	 */
	Class<?> getExpectedGalleryActivityTogglingException();

	/**
	 * @return expected exception for toggling gallery (visibility)
	 */
	Class<?> getExpectedGalleryVisibilityTogglingException();

	/**
	 * @return expected exception for toggling gallery (favorite flag)
	 */
	Class<?> getExpectedGalleryFavoriteFlagTogglingException();

	// Gallery Media

	/**
	 * @return expected exception for gallery media creation
	 */
	Class<?> getExpectedGalleryMediaListViewException();

	/**
	 * @return expected exception for gallery media view
	 */
	Class<?> getExpectedGalleryMediaViewException();

	/**
	 * @return expected exception for gallery media creation
	 */
	Class<?> getExpectedGalleryMediaCreationException();

	/**
	 * @return expected exception for get gallery media modification data
	 */
	Class<?> getExpectedGetGalleryMediaModificationDataException();

	/**
	 * @return expected exception for the gallery media modification
	 */
	Class<?> getExpectedGalleryMediaModificationException();

	/**
	 * @return expected exception for gallery media deletion
	 */
	Class<?> getExpectedGalleryMediaDeletionException();

	/**
	 * @return expected exception for toggling the gallery media visibility
	 */
	Class<?> getExpectedGalleryMediaVisibilityTogglingException();

	/**
	 * @return expected exception for like gallery media
	 */
	Class<?> getExpectedGalleryMediaLikeException();

	// Article

	/**
	 * @return expected exception for the gallery media article browse view
	 */
	Class<?> getExpectedGalleryMediaArticleListViewException();

	/**
	 * @return expected exception for gallery media article view
	 */
	Class<?> getExpectedGalleryMediaArticleViewException();

	/**
	 * @return expected exception for gallery media article creation
	 */
	Class<?> getExpectedGalleryMediaArticleCreationException();

	/**
	 * @return expected exception for gallery media article modification
	 */
	Class<?> getExpectedGalleryMediaArticleModificationException();

	/**
	 * @return expected exception for gallery media article deletion
	 */
	Class<?> getExpectedGalleryMediaArticleDeletionException();

	/**
	 * @return expected exception for gallery media article liking
	 */
	Class<?> getExpectedGalleryMediaArticleLikingException();

	/**
	 * @return expected exception for gallery media complaint email
	 */
	Class<?> getExpectedGalleryMediaComplaintEmailException();

	/**
	 * @return expected exception for gallery media article complaint email
	 */
	Class<?> getExpectedGalleryMediaArticleComplaintEmailException();

	/**
	 * @return expected exception for gallery search result view
	 */
	Class<?> getExpectedGallerySearchResultViewException();

}
