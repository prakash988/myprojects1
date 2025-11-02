package com.bcpraha.prj.sdsc.bl.facade.community.highlight;

/**
 * <p>
 * Title: {@link BCcHighlightExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions for HighlightFacade test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/5/2019 12:39 PM
 */
public class BCcHighlightExpectedExceptions implements BCiHighlightExpectedExceptions {

	private final Class<?> expectedHighlightListViewException;
	private final Class<?> expectedHighlightListExportException;
	private final Class<?> expectedHighlightConfigurationViewException;
	private final Class<?> expectedHighlightConfigurationDataForNewHighlightViewException;
	private final Class<?> expectedHighlightDeletionException;
	private final Class<?> expectedHighlightCreationException;
	private final Class<?> expectedHighlightModificationException;
	private final Class<?> expectedHighlightViewException;

	/**
	 * Constructs {@link BCcHighlightExpectedExceptions}
	 *
	 * @param aExpectedHighlightListViewException expected exception for highlight browse view.
	 * @param aExpectedHighlightListExportException expected exception for highlight browse export.
	 * @param aExpectedHighlightConfigurationViewException expected exception for get highlight.
	 * @param aExpectedHighlightConfigurationForNewHighlightViewException expected exception for the configuration of a new highlight.
	 * @param aExpectedHighlightDeletionException expected exception for delete highlight.
	 * @param aExpectedHighlightCreationException expected exception for create highlight.
	 * @param aExpectedHighlightModificationException expected exception for modify highlight.
	 * @param aExpectedHighlightViewException expected exception for access the highlight details.
	 */
	public BCcHighlightExpectedExceptions(
			Class<?> aExpectedHighlightListViewException,
			Class<?> aExpectedHighlightListExportException,
			Class<?> aExpectedHighlightConfigurationViewException,
			Class<?> aExpectedHighlightConfigurationForNewHighlightViewException,
			Class<?> aExpectedHighlightDeletionException,
			Class<?> aExpectedHighlightCreationException,
			Class<?> aExpectedHighlightModificationException,
			Class<?> aExpectedHighlightViewException) {
		expectedHighlightListViewException = aExpectedHighlightListViewException;
		expectedHighlightListExportException = aExpectedHighlightListExportException;
		expectedHighlightConfigurationViewException = aExpectedHighlightConfigurationViewException;
		expectedHighlightConfigurationDataForNewHighlightViewException = aExpectedHighlightConfigurationForNewHighlightViewException;
		expectedHighlightDeletionException = aExpectedHighlightDeletionException;
		expectedHighlightCreationException = aExpectedHighlightCreationException;
		expectedHighlightModificationException = aExpectedHighlightModificationException;
		expectedHighlightViewException = aExpectedHighlightViewException;
	}

	/**
	 * Constructs {@link BCcHighlightExpectedExceptions}
	 *
	 * @param aExpectedException expected exception
	 */
	public BCcHighlightExpectedExceptions(Class<?> aExpectedException) {
		expectedHighlightListViewException = aExpectedException;
		expectedHighlightListExportException = aExpectedException;
		expectedHighlightConfigurationViewException = aExpectedException;
		expectedHighlightConfigurationDataForNewHighlightViewException = aExpectedException;
		expectedHighlightDeletionException = aExpectedException;
		expectedHighlightCreationException = aExpectedException;
		expectedHighlightModificationException = aExpectedException;
		expectedHighlightViewException = aExpectedException;
	}

	@Override
	public Class<?> getExpectedHighlightListViewException() {
		return expectedHighlightListViewException;
	}

	@Override
	public Class<?> getExpectedHighlightListExportException() {
		return expectedHighlightListExportException;
	}

	@Override
	public Class<?> getExpectedHighlightConfigurationViewException() {
		return expectedHighlightConfigurationViewException;
	}

	@Override
	public Class<?> getExpectedHighlightConfigurationDataForNewHighlightViewException() {
		return expectedHighlightConfigurationDataForNewHighlightViewException;
	}

	@Override
	public Class<?> getExpectedHighlightCreationException() {
		return expectedHighlightCreationException;
	}

	@Override
	public Class<?> getExpectedHighlightModificationException() {
		return expectedHighlightModificationException;
	}

	@Override
	public Class<?> getExpectedHighlightDeletionException() {
		return expectedHighlightDeletionException;
	}

	@Override
	public Class<?> getExpectedHighlightViewException() {
		return expectedHighlightViewException;
	}
}
