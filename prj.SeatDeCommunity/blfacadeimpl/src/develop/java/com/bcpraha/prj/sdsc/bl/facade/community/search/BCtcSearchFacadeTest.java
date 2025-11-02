package com.bcpraha.prj.sdsc.bl.facade.community.search;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiSearchFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.search.BCiSearchResultViewOTO;

/**
 * <p>
 * Title: {@link BCtcSearchFacadeTest}
 * </p>
 * <p>
 * Description: Search facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 14:15
 */
public class BCtcSearchFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSearchFacade searchFacade;

	private final BCiSearchTestParameter searchTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedSearchWidgetList = Stream.of(BCnWidgetType.SEARCH_QUERY, BCnWidgetType.SEARCH_HISTORY,
				BCnWidgetType.SEARCH_FORUM_ARTICLE_SEARCH_RESULT,
				BCnWidgetType.GALLERY_SEARCH_RESULT,
				BCnWidgetType.MEMBER_SEARCH_RESULT).collect(
				Collectors.toList());

		// [0]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [1]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [2]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [3]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [4]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [5]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [6]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [7]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [8]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [9]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [10]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				"leon",
				1,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [11]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [12]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(null)));

		// [13]
		parameterBag.add(new BCcSearchTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				"leon",
				0,
				expectedSearchWidgetList,
				new BCcSearchExpectedExceptions(AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSearchFacadeTest}
	 *
	 * @param aTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSearchFacadeTest(BCiSearchTestParameter aTestParameter) {
		super();
		searchTestParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return searchTestParameter;
	}

	/**
	 * Test {@link BCiSearchFacade#getSearchResultView(Boolean, Boolean)}
	 */
	@Test
	public void testSearchResultView() {

		BCiMethodCallResult<BCiSearchResultViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> searchFacade.getSearchResultView(true, true),
				searchTestParameter.getExpectedExceptions().getExpectedSearchResultViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSearchResultViewOTO searchResultViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(searchResultViewOTO);

	}

	/**
	 * Test {@link BCiSearchFacade#getSearchHistoryBrowseView(Integer, Integer)}
	 */
	@Test
	public void testSearchHistoryBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					assertDataBrowseViewMethodCall(
							() -> searchFacade.getSearchHistoryBrowseView(null, null),
							searchTestParameter.getExpectedSearchHistoryCount());

					return null;
				},
				searchTestParameter.getExpectedExceptions().getExpectedSearchResultViewingException());
	}

	/**
	 * Test {@link BCiSearchFacade#findMemberSearchQueryList(String)}
	 */
	@Test
	public void testFindMemberSearchQuery() {

		BCiMethodCallResult<List<String>> methodCallResult = BCsAssert.assertMethodCall(
				() -> searchFacade.findMemberSearchQueryList(searchTestParameter.getSearchQuery()),
				searchTestParameter.getExpectedExceptions().getExpectedSearchResultViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<String> list = methodCallResult.getResult();
		Assert.assertNotNull(list);

	}

	/**
	 * Test {@link BCiSearchFacade#logMemberSearchQuery(String)}
	 */
	@Test
	public void testLogMemberSearchQuery() {

		BCsAssert.assertMethodCall(
				() -> {
					searchFacade.logMemberSearchQuery(searchTestParameter.getSearchQuery());
					return null;
				}, searchTestParameter.getExpectedExceptions().getExpectedSearchQueryLoginException());
	}

	/**
	 * Test {@link BCiSearchFacade#modifySearchResultViewConfiguration(Boolean, Boolean, Boolean, String, BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifySearchResultViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = searchFacade.modifySearchResultViewConfiguration(
						true,
						true,
						true,
						searchTestParameter.getSearchQuery(),
						BCsTestViewConfigurationHelper.createSearchResultViewConfiguration());
				return viewConfigurationOTO;
			}, searchTestParameter.getExpectedSearchWidgetList());

			return null;

		}, searchTestParameter.getExpectedExceptions().getModifySearchResultViewConfigurationException());
	}
}
