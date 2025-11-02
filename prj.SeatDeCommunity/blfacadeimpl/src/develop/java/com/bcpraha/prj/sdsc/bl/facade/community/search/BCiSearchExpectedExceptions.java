package com.bcpraha.prj.sdsc.bl.facade.community.search;

/**
 * <p>
 * Title: {@link BCiSearchExpectedExceptions}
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
 * @date 26.05.2017 14:07
 */
public interface BCiSearchExpectedExceptions {

	/**
	 * @return search result viewing expected exceptions
	 */
	Class<?> getExpectedSearchResultViewingException();

	/**
	 * @return search result viewing expected exceptions
	 */
	Class<?> getExpectedSearchHistoryViewingException();

	/**
	 * @return search result viewing expected exceptions
	 */
	Class<?> getExpectedSearchQueryLoginException();

	/**
	 * @return modify search result view configuration expected exception
	 */
	Class<?> getModifySearchResultViewConfigurationException();
}
