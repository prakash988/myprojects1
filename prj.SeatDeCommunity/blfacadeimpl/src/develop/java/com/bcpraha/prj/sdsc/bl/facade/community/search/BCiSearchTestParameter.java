package com.bcpraha.prj.sdsc.bl.facade.community.search;

import java.util.List;

import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiSearchTestParameter}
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
public interface BCiSearchTestParameter extends BCiCommonTestParameter {

	/**
	 * @return search query
	 */
	String getSearchQuery();

	/**
	 * @return expected search history count
	 */
	Integer getExpectedSearchHistoryCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedSearchWidgetList();

	/**
	 * @return expected exceptions
	 */
	BCiSearchExpectedExceptions getExpectedExceptions();
}
