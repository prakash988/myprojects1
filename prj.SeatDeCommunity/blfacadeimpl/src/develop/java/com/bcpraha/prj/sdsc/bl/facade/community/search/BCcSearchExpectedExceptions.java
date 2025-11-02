package com.bcpraha.prj.sdsc.bl.facade.community.search;

/**
 * <p>
 * Title: {@link BCcSearchExpectedExceptions}
 * </p>
 * <p>
 * Description: Search expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 14:10
 */
public class BCcSearchExpectedExceptions implements BCiSearchExpectedExceptions {

	private final Class<?> expectedSearchResultViewingException;
	private final Class<?> expectedSearchHistoryViewingException;
	private final Class<?> expectedSearchQueryLoginException;
	private final Class<?> expectedModifySearchResultViewConfigurationException;

	/**
	 * @param aExpectedSearchResultViewingException search result viewing exception
	 * @param aExpectedSearchHistoryViewingException exception
	 * @param aExpectedSearchQueryLoginException exception
	 * @param aExpectedModifySearchResultViewConfigurationException modify search result view configuration exception.
	 */
	public BCcSearchExpectedExceptions(
			Class<?> aExpectedSearchResultViewingException,
			Class<?> aExpectedSearchHistoryViewingException,
			Class<?> aExpectedSearchQueryLoginException, Class<?> aExpectedModifySearchResultViewConfigurationException) {
		expectedSearchResultViewingException = aExpectedSearchResultViewingException;
		expectedSearchHistoryViewingException = aExpectedSearchHistoryViewingException;
		expectedSearchQueryLoginException = aExpectedSearchQueryLoginException;
		expectedModifySearchResultViewConfigurationException = aExpectedModifySearchResultViewConfigurationException;
	}

	/**
	 * Constructs {@link BCcSearchExpectedExceptions}
	 * 
	 * @param aException expected exception
	 */
	public BCcSearchExpectedExceptions(
			Class<?> aException) {
		expectedSearchResultViewingException = aException;
		expectedSearchHistoryViewingException = aException;
		expectedSearchQueryLoginException = aException;
		expectedModifySearchResultViewConfigurationException = aException;
	}

	@Override
	public Class<?> getExpectedSearchResultViewingException() {
		return expectedSearchResultViewingException;
	}

	@Override
	public Class<?> getExpectedSearchHistoryViewingException() {
		return expectedSearchHistoryViewingException;
	}

	@Override
	public Class<?> getExpectedSearchQueryLoginException() {
		return expectedSearchQueryLoginException;
	}

	@Override
	public Class<?> getModifySearchResultViewConfigurationException() {
		return expectedModifySearchResultViewConfigurationException;
	}
}
