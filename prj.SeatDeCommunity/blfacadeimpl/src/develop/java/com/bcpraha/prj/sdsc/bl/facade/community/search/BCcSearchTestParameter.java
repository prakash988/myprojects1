package com.bcpraha.prj.sdsc.bl.facade.community.search;

import java.util.List;

import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcSearchTestParameter}
 * </p>
 * <p>
 * Description: Search test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 14:12
 */
public class BCcSearchTestParameter extends BCcCommonTestParameter implements BCiSearchTestParameter {

	private final String searchQuery;
	private final Integer expectedSearchHistoryCount;
	private final BCiSearchExpectedExceptions expectedExceptions;
	private final List<BCnWidgetType> expectedSearchWidgetList;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aSearchQuery search query
	 * @param aExpectedSearchHistoryCount search history count
	 * @param aExpectedSearchWidgetList list of expected widgets.
	 * @param aExpectedExceptions exceptions
	 */
	public BCcSearchTestParameter(
			BCiUserTestParameter aUserTestParameter,
			String aSearchQuery,
			Integer aExpectedSearchHistoryCount,
			List<BCnWidgetType> aExpectedSearchWidgetList,
			BCiSearchExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);
		searchQuery = aSearchQuery;
		expectedSearchHistoryCount = aExpectedSearchHistoryCount;
		expectedSearchWidgetList = aExpectedSearchWidgetList;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiSearchExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public String getSearchQuery() {
		return searchQuery;
	}

	@Override
	public Integer getExpectedSearchHistoryCount() {
		return expectedSearchHistoryCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedSearchWidgetList() {
		return expectedSearchWidgetList;
	}
}
