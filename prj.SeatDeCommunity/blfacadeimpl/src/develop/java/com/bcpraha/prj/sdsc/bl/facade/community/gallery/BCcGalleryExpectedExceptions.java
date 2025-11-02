package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

/**
 * <p>
 * Title: {@link BCcGalleryExpectedExceptions}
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
public class BCcGalleryExpectedExceptions implements BCiGalleryExpectedExceptions {

	private final Class<?> expectedGalleryListViewException;
	private final Class<?> expectedGalleryListViewConfigurationModificationException;
	private final Class<?> expectedGalleryViewConfigurationModificationException;
	private final Class<?> expectedGalleryModificationDataForNewGalleryViewException;
	private final Class<?> expectedGalleryViewException;
	private final Class<?> expectedGalleryModificationDataViewException;
	private final Class<?> expectedGalleryModificationException;
	private final Class<?> expectedGalleryActivityTogglingException;
	private final Class<?> expectedGalleryVisibilityTogglingException;
	private final Class<?> expectedGalleryFavouriteFlagTogglingException;
	private final Class<?> expectedGalleryCreationException;
	private final Class<?> expectedGalleryMediaListViewException;
	private final Class<?> expectedGalleryMediaViewException;
	private final Class<?> expectedGalleryMediaCreationException;
	private final Class<?> expectedGalleryMediaArticleListViewException;
	private final Class<?> expectedGalleryMediaArticleViewException;
	private final Class<?> expectedGalleryMediaArticleCreationException;
	private final Class<?> expectedGalleryMediaArticleModificationException;
	private final Class<?> expectedGalleryMediaArticleDeletionException;
	private final Class<?> expectedGalleryMediaArticleLikingException;
	private final Class<?> expectedGalleryMediaModificationException;
	private final Class<?> expectedGalleryMediaDeletionException;
	private final Class<?> expectedGalleryMediaVisibilityTogglingException;
	private final Class<?> expectedLikeGalleryMediaException;
	private final Class<?> expectedGetGalleryMediaModificationDataException;
	private final Class<?> expectedGallerySearchResultViewException;
	private final Class<?> expectedGalleryMediaComplaintEmailException;
	private final Class<?> expectedGalleryMediaArticleComplaintEmailException;

	/**
	 * Constructs {@link BCcGalleryExpectedExceptions}
	 *
	 * @param aExpectedGalleryListViewException expected gallery browse view exception
	 * @param aExpectedGalleryListViewConfigurationModificationException expected modify gallery view configuration exception
	 * @param aExpectedGalleryViewConfigurationModificationException exception
	 * @param aExpectedGalleryViewException expected get gallery item exception
	 * @param aExpectedGalleryModificationDataForNewGalleryViewException expected gallery modification for new gallery exception
	 * @param aExpectedGalleryCreationException expected create new gallery exception
	 * @param aExpectedGalleryModificationDataViewException expected get gallery modification data exception
	 * @param aExpectedGalleryModificationException expected modify gallery exception
	 * @param aExpectedGalleryActivityTogglingException expected toggling gallery exception
	 * @param aExpectedGalleryVisibilityTogglingException expected toggling gallery exception
	 * @param aExpectedGalleryFavouriteFlagTogglingException expected toggling gallery exception
	 * @param aExpectedGalleryMediaListViewException exception
	 * @param aEExpectedGalleryMediaViewException exception
	 * @param aExpectedGalleryMediaCreationException expected create gallery media exception
	 * @param aExpectedGalleryMediaArticleListViewException expected gallery media article list view exception
	 * @param aExpectedGalleryMediaVisibilityTogglingException expected toggling gallery media visibility exception
	 * @param aExpectedLikeGalleryMediaException expected like gallery media exception
	 * @param aExpectedGetGalleryMediaModificationDataException expected get gallery media modification data exception
	 * @param aExpectedGalleryMediaDeletionException expected deletion gallery media exception
	 * @param aExpectedGalleryMediaArticleViewException exception
	 * @param aExpectedGalleryMediaArticleCreationException exception
	 * @param aExpectedGalleryMediaArticleModificationException exception
	 * @param aExpectedGalleryMediaArticleDeletionException exception
	 * @param aExpectedGalleryMediaArticleLikingException exception
	 * @param aExpectedGallerySearchResultViewException exception
	 * @param aExpectedGalleryMediaModificationException expected gallery media modification exception
	 * @param aExpectedGalleryMediaComplaintEmailException expected gallery media complaint email exception
	 * @param aExpectedGalleryMediaArticleComplaintEmailException expected gallery media article complaint email exception
	 */
	public BCcGalleryExpectedExceptions(
			Class<?> aExpectedGalleryListViewException,
			Class<?> aExpectedGalleryListViewConfigurationModificationException,
			Class<?> aExpectedGalleryViewConfigurationModificationException,
			Class<?> aExpectedGalleryViewException,
			Class<?> aExpectedGalleryModificationDataForNewGalleryViewException,
			Class<?> aExpectedGalleryCreationException,
			Class<?> aExpectedGalleryModificationDataViewException,
			Class<?> aExpectedGalleryModificationException,
			Class<?> aExpectedGalleryActivityTogglingException,
			Class<?> aExpectedGalleryVisibilityTogglingException,
			Class<?> aExpectedGalleryFavouriteFlagTogglingException,
			Class<?> aExpectedGalleryMediaListViewException,
			Class<?> aEExpectedGalleryMediaViewException,
			Class<?> aExpectedGalleryMediaCreationException,
			Class<?> aExpectedGalleryMediaArticleListViewException,
			Class<?> aExpectedGalleryMediaVisibilityTogglingException,
			Class<?> aExpectedLikeGalleryMediaException,
			Class<?> aExpectedGetGalleryMediaModificationDataException,
			Class<?> aExpectedGalleryMediaDeletionException,
			Class<?> aExpectedGalleryMediaArticleViewException,
			Class<?> aExpectedGalleryMediaArticleCreationException,
			Class<?> aExpectedGalleryMediaArticleModificationException,
			Class<?> aExpectedGalleryMediaArticleDeletionException,
			Class<?> aExpectedGalleryMediaArticleLikingException,
			Class<?> aExpectedGallerySearchResultViewException,
			Class<?> aExpectedGalleryMediaModificationException,
			Class<?> aExpectedGalleryMediaComplaintEmailException,
			Class<?> aExpectedGalleryMediaArticleComplaintEmailException) {

		expectedGalleryListViewException = aExpectedGalleryListViewException;
		expectedGalleryListViewConfigurationModificationException = aExpectedGalleryListViewConfigurationModificationException;
		expectedGalleryViewConfigurationModificationException = aExpectedGalleryViewConfigurationModificationException;
		expectedGalleryModificationDataForNewGalleryViewException = aExpectedGalleryModificationDataForNewGalleryViewException;
		expectedGalleryModificationDataViewException = aExpectedGalleryModificationDataViewException;
		expectedGalleryModificationException = aExpectedGalleryModificationException;
		expectedGalleryActivityTogglingException = aExpectedGalleryActivityTogglingException;
		expectedGalleryVisibilityTogglingException = aExpectedGalleryVisibilityTogglingException;
		expectedGalleryFavouriteFlagTogglingException = aExpectedGalleryFavouriteFlagTogglingException;
		expectedGalleryViewException = aExpectedGalleryViewException;
		expectedGalleryCreationException = aExpectedGalleryCreationException;
		expectedGalleryMediaListViewException = aExpectedGalleryMediaListViewException;
		expectedGalleryMediaViewException = aEExpectedGalleryMediaViewException;
		expectedGalleryMediaCreationException = aExpectedGalleryMediaCreationException;
		expectedGalleryMediaArticleListViewException = aExpectedGalleryMediaArticleListViewException;
		expectedGalleryMediaArticleViewException = aExpectedGalleryMediaArticleViewException;
		expectedGalleryMediaArticleCreationException = aExpectedGalleryMediaArticleCreationException;
		expectedGalleryMediaArticleModificationException = aExpectedGalleryMediaArticleModificationException;
		expectedGalleryMediaArticleDeletionException = aExpectedGalleryMediaArticleDeletionException;
		expectedGalleryMediaArticleLikingException = aExpectedGalleryMediaArticleLikingException;
		expectedGalleryMediaDeletionException = aExpectedGalleryMediaDeletionException;
		expectedGalleryMediaVisibilityTogglingException = aExpectedGalleryMediaVisibilityTogglingException;
		expectedLikeGalleryMediaException = aExpectedLikeGalleryMediaException;
		expectedGetGalleryMediaModificationDataException = aExpectedGetGalleryMediaModificationDataException;
		expectedGallerySearchResultViewException = aExpectedGallerySearchResultViewException;
		expectedGalleryMediaModificationException = aExpectedGalleryMediaModificationException;
		expectedGalleryMediaComplaintEmailException = aExpectedGalleryMediaComplaintEmailException;
		expectedGalleryMediaArticleComplaintEmailException = aExpectedGalleryMediaArticleComplaintEmailException;
	}

	/**
	 * Constructs {@link BCcGalleryExpectedExceptions}
	 *
	 * @param aExpectedException exception
	 */
	public BCcGalleryExpectedExceptions(Class<?> aExpectedException) {
		expectedGalleryListViewException = aExpectedException;
		expectedGalleryListViewConfigurationModificationException = aExpectedException;
		expectedGalleryViewConfigurationModificationException = aExpectedException;
		expectedGalleryModificationDataForNewGalleryViewException = aExpectedException;
		expectedGalleryModificationDataViewException = aExpectedException;
		expectedGalleryModificationException = aExpectedException;
		expectedGalleryActivityTogglingException = aExpectedException;
		expectedGalleryVisibilityTogglingException = aExpectedException;
		expectedGalleryFavouriteFlagTogglingException = aExpectedException;
		expectedGalleryViewException = aExpectedException;
		expectedGalleryCreationException = aExpectedException;
		expectedGalleryMediaListViewException = aExpectedException;
		expectedGalleryMediaViewException = aExpectedException;
		expectedGalleryMediaCreationException = aExpectedException;
		expectedGalleryMediaArticleListViewException = aExpectedException;
		expectedGalleryMediaArticleViewException = aExpectedException;
		expectedGalleryMediaArticleCreationException = aExpectedException;
		expectedGalleryMediaArticleModificationException = aExpectedException;
		expectedGalleryMediaArticleDeletionException = aExpectedException;
		expectedGalleryMediaArticleLikingException = aExpectedException;
		expectedGalleryMediaDeletionException = aExpectedException;
		expectedGalleryMediaVisibilityTogglingException = aExpectedException;
		expectedLikeGalleryMediaException = aExpectedException;
		expectedGetGalleryMediaModificationDataException = aExpectedException;
		expectedGallerySearchResultViewException = aExpectedException;
		expectedGalleryMediaModificationException = aExpectedException;
		expectedGalleryMediaComplaintEmailException = aExpectedException;
		expectedGalleryMediaArticleComplaintEmailException = aExpectedException;
	}

	@Override
	public Class<?> getExpectedGalleryViewException() {
		return expectedGalleryViewException;
	}

	@Override
	public Class<?> getExpectedGalleryListViewException() {
		return expectedGalleryListViewException;
	}

	@Override
	public Class<?> getExpectedGalleryListViewConfigurationModificationException() {
		return expectedGalleryListViewConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedGalleryModificationDataForNewGalleryViewException() {
		return expectedGalleryModificationDataForNewGalleryViewException;
	}

	@Override
	public Class<?> getExpectedGalleryCreationException() {
		return expectedGalleryCreationException;
	}

	@Override
	public Class<?> getExpectedGalleryModificationDataViewException() {
		return expectedGalleryModificationDataViewException;
	}

	@Override
	public Class<?> getExpectedGalleryModificationException() {
		return expectedGalleryModificationException;
	}

	@Override
	public Class<?> getExpectedGalleryViewConfigurationModificationException() {
		return expectedGalleryViewConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedGalleryActivityTogglingException() {
		return expectedGalleryActivityTogglingException;
	}

	@Override
	public Class<?> getExpectedGalleryVisibilityTogglingException() {
		return expectedGalleryVisibilityTogglingException;
	}

	@Override
	public Class<?> getExpectedGalleryFavoriteFlagTogglingException() {
		return expectedGalleryFavouriteFlagTogglingException;
	}

	// Gallery Media

	@Override
	public Class<?> getExpectedGalleryMediaListViewException() {
		return expectedGalleryMediaListViewException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaViewException() {
		return expectedGalleryMediaViewException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaCreationException() {
		return expectedGalleryMediaCreationException;
	}

	@Override
	public Class<?> getExpectedGetGalleryMediaModificationDataException() {
		return expectedGetGalleryMediaModificationDataException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaModificationException() {
		return expectedGalleryMediaModificationException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaDeletionException() {
		return expectedGalleryMediaDeletionException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaVisibilityTogglingException() {
		return expectedGalleryMediaVisibilityTogglingException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaLikeException() {
		return expectedLikeGalleryMediaException;
	}

	// Article

	@Override
	public Class<?> getExpectedGalleryMediaArticleListViewException() {
		return expectedGalleryMediaArticleListViewException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaArticleViewException() {
		return expectedGalleryMediaArticleViewException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaArticleCreationException() {
		return expectedGalleryMediaArticleCreationException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaArticleModificationException() {
		return expectedGalleryMediaArticleModificationException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaArticleDeletionException() {
		return expectedGalleryMediaArticleDeletionException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaArticleLikingException() {
		return expectedGalleryMediaArticleLikingException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaComplaintEmailException() {
		return expectedGalleryMediaComplaintEmailException;
	}

	@Override
	public Class<?> getExpectedGalleryMediaArticleComplaintEmailException() {
		return expectedGalleryMediaArticleComplaintEmailException;
	}

	@Override
	public Class<?> getExpectedGallerySearchResultViewException() {
		return expectedGallerySearchResultViewException;
	}
}