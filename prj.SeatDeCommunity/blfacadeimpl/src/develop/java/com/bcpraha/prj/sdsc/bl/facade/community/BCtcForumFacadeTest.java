package com.bcpraha.prj.sdsc.bl.facade.community;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.forum.BCcForumExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.community.forum.BCcForumTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.community.forum.BCiForumTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCcgdChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCigdChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCcgdChangedVisibilityITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiVisibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCigdChangedVisibilityITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCcgdNewForumTopicITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiFavouriteForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleComplaintEmailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumArticleSearchResultItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumCategoryViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumTopicViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiForumViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdNewForumArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdNewForumCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdNewForumITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCigdNewForumTopicITO;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.forum.BCcForumTopicArticleEO;

/**
 * <p>
 * Title: {@link BCtcForumFacadeTest}
 * </p>
 * <p>
 * Description: Forum facade test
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
 * @date 17.10.2016 22:14:03
 */
public class BCtcForumFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiForumFacade forumFacade;

	private final BCiForumTestParameter forumTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedForumWidgetList = Stream.of(
				BCnWidgetType.SEARCH,
				BCnWidgetType.FORUM_LIST,
				BCnWidgetType.FAVOURITE_FORUM_TOPIC_LIST).collect(Collectors.toList());

		BCcForumExpectedExceptions articleModificationAccessDenied = new BCcForumExpectedExceptions(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				null,
				null);

		BCcForumExpectedExceptions articleModificationAndDeletionAccessDenied = new BCcForumExpectedExceptions(
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				null);

		BCcForumExpectedExceptions articleModificationAndDeletionAndLikeAccessDenied = new BCcForumExpectedExceptions(
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null,
				null);

		// [0]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createForumId(2L),
				7,
				0,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				"leon",
				3,
				expectedForumWidgetList,
				articleModificationAccessDenied));

		// [1]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				0,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				"leon",
				3,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [2]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				1,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				null,
				3,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [3]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				1,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				null,
				3,
				expectedForumWidgetList,
				new BCcForumExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null)));

		// [4]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				0,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				null,
				3,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [5]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				0,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				null,
				3,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [6]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				0,
				BCsFacadeTestUtils.createForumCategoryId(31L),
				1,
				0,
				0,
				null,
				null,
				0,
				0,
				0,
				null,
				BCsFacadeTestUtils.createArticleId(2L),
				null,
				3,
				expectedForumWidgetList,
				articleModificationAndDeletionAndLikeAccessDenied));

		// [7]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(10001L),
				2,
				1,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createForumTopicId(100011L),
				1,
				0,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [8]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(10001L),
				2,
				1,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createForumTopicId(100011L),
				1,
				0,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [9]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(10002L),
				2,
				0,
				0,
				null,
				null,
				0,
				0,
				0,
				null,
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [10]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				1,
				BCsFacadeTestUtils.createForumCategoryId(10002L),
				2,
				0,
				0,
				null,
				null,
				0,
				0,
				0,
				null,
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				new BCcForumExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null)));

		// [11]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createForumId(2L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				2,
				0,
				0,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				0,
				0,
				0,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				null,
				1,
				expectedForumWidgetList,
				new BCcForumExpectedExceptions(
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [12]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createForumId(2L),
				1,
				1,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				2,
				0,
				0,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				0,
				0,
				0,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				null,
				1,
				expectedForumWidgetList,
				new BCcForumExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [13]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(10001L),
				2,
				1,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createForumTopicId(100011L),
				1,
				0,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				new BCcForumExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null)));

		// [14]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(10001L),
				2,
				1,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createForumTopicId(100011L),
				1,
				0,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [15]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createForumId(1000L),
				1,
				0,
				BCsFacadeTestUtils.createForumCategoryId(10001L),
				2,
				1,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createForumTopicId(100011L),
				1,
				0,
				1,
				BCsFacadeTestUtils.createArticleId(1001L),
				BCsFacadeTestUtils.createArticleId(1001L),
				null,
				1,
				expectedForumWidgetList,
				articleModificationAndDeletionAccessDenied));

		// [16]
		parameterBag.add(new BCcForumTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createForumId(2L),
				6,
				0,
				BCsFacadeTestUtils.createForumCategoryId(21L),
				1,
				1,
				3,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createForumTopicId(211L),
				3,
				2,
				12,
				BCsFacadeTestUtils.createArticleId(3L),
				BCsFacadeTestUtils.createArticleId(3L),
				"leon",
				3,
				expectedForumWidgetList,
				new BCcForumExpectedExceptions(AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcForumFacadeTest}
	 *
	 * @param aForumTestParameter the forum test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcForumFacadeTest(BCiForumTestParameter aForumTestParameter) {
		super();
		forumTestParameter = aForumTestParameter;
	}

	/**
	 * Tests {@link BCiForumFacade#getForumBrowseView(Integer, Integer)}}
	 */
	@Test
	public void testGetForumBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiForumBrowseViewOTO forumBrowseViewOTO = forumFacade.getForumBrowseView(null, null);
						Assert.assertNotNull(forumBrowseViewOTO);

						return forumBrowseViewOTO;
					}, forumTestParameter.getExpectedForumCount());
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumListViewException());
	}

	/**
	 * Tests {@link BCiForumFacade#getForumDetail(BCcDataId)}
	 */
	@Test
	public void testGetForumDetail() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumDetail(forumId),
				forumTestParameter.getExpectedExceptions().getExpectedForumViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumDetailOTO forumDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumDetailOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#getForumView()}
	 */
	@Test
	public void testGetForumView() {

		BCiMethodCallResult<BCiForumViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumView(),
				forumTestParameter.getExpectedExceptions().getExpectedForumListViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumViewOTO forumViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumViewOTO);

		List<BCiForumItemOTO> forumList = forumViewOTO.getForumList();
		Assert.assertEquals(forumList.size(), forumTestParameter.getExpectedForumCount().intValue());

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId != null) {

			BCiForumCategoryItemOTO forumCategoryItemOTO = forumList.stream()
					.flatMap(item -> item.getForumCategoryList().stream())
					.filter(
							item -> BCsObjectUtils.objectsEqual(forumCategoryId, item.getForumCategoryId()))
					.findFirst()
					.orElse(null);

			if (forumCategoryItemOTO == null) {
				Assert.assertNotNull(forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());
			}
			else {
				Assert.assertNull(forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

				Assert.assertEquals(forumCategoryItemOTO.getTopicCount(), forumTestParameter.getExpectedForumCategoryTopicCount());
				Assert.assertEquals(forumCategoryItemOTO.getArticleCount(), forumTestParameter.getExpectedForumCategoryArticleCount());

				BCcDataId lastArticleId = forumTestParameter.getExpectedForumCategoryLastArticleId();
				BCiForumArticleInfoOTO lastForumArticleInfoOTO = forumCategoryItemOTO.getLastArticle();
				if (lastArticleId == null) {
					Assert.assertNull(lastForumArticleInfoOTO);
				}
				else {
					Assert.assertNotNull(lastForumArticleInfoOTO);
					Assert.assertEquals(lastForumArticleInfoOTO.getArticleId(), lastArticleId);
				}
			}
		}

		List<BCiForumTopicItemOTO> favouriteForumTopicList = forumViewOTO.getFavouriteForumTopicList();
		Assert.assertEquals(favouriteForumTopicList.size(), forumTestParameter.getExpectedFavouriteForumTopicCount().intValue());
	}

	/**
	 * Tests {@link BCiForumFacade#getForumItem(BCcDataId)}
	 */
	@Test
	public void testGetForumItem() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumItem(forumId),
				forumTestParameter.getExpectedExceptions().getExpectedForumViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumItemOTO forumItemOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumItemOTO);
	}

	/**
	 * Tests
	 * {@link BCiForumFacade#createForum(com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumITO)}
	 */
	@Test
	public void testCreateForum() {

		BCigdNewForumITO newForumITO = new BCcgdNewForumITO();
		newForumITO.setForumName("Forum name #test#!");

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.createForum(newForumITO),
				forumTestParameter.getExpectedExceptions().getExpectedForumCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId forumId = methodCallResult.getResult();

		BCiForumItemOTO forumItemOTO = forumFacade.getForumItem(forumId);
		Assert.assertNotNull(forumItemOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#deleteForum(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteForum() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumItem(forumId),
				forumTestParameter.getExpectedExceptions().getExpectedForumViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumItemOTO forumItemOTO = methodCallResult.getResult();

		BCiMethodCallResult<Void> deleteCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.deleteForum(forumId, forumItemOTO.getChangeTimestamp());
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumDeletionException());

		if (deleteCallResult.isTestSkipped()) {
			return;
		}

		methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumItem(forumId),
				BCxDataNotFoundException.class);

		Assert.assertTrue(methodCallResult.isTestSkipped());
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumActivity(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumActivity() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumItem(forumId),
				forumTestParameter.getExpectedExceptions().getExpectedForumViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumItemOTO forumItemOTO = methodCallResult.getResult();
		boolean active = forumItemOTO.isActive();
		Long changeTimestamp = forumItemOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumActivity(forumId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumActivityTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumItemOTO = forumFacade.getForumItem(forumId);

		Assert.assertEquals(forumItemOTO.isActive(), !active);
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumVisibility(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumVisibility() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumItem(forumId),
				forumTestParameter.getExpectedExceptions().getExpectedForumViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumItemOTO forumItemOTO = methodCallResult.getResult();
		boolean visible = forumItemOTO.isVisible();
		Long changeTimestamp = forumItemOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumVisibility(forumId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumVisibilityTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumItemOTO = forumFacade.getForumItem(forumId);

		Assert.assertEquals(forumItemOTO.isVisible(), !visible);
	}

	/**
	 * Tests {@link BCiForumFacade#orderForumList(List)}
	 */
	@Test
	public void testOrderForumList() {

		BCiMethodCallResult<BCiForumViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumView(),
				forumTestParameter.getExpectedExceptions().getExpectedForumListViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumViewOTO forumViewOTO = methodCallResult.getResult();
		List<BCiForumItemOTO> forumList = forumViewOTO.getForumList();

		List<BCcDataId> forumItemList = forumList.stream()
				.map(BCiForumItemOTO::getForumId)
				.sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());

		BCiMethodCallResult<Void> orderForumListResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.orderForumList(forumItemList);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumListOrderingException());

		if (orderForumListResult.isTestSkipped()) {
			return;
		}

		forumViewOTO = forumFacade.getForumView();

		forumList = forumViewOTO.getForumList();

		List<BCcDataId> newForumItemList = forumList.stream()
				.map(BCiForumItemOTO::getForumId)
				.collect(Collectors.toList());

		Assert.assertEquals(newForumItemList, forumItemList);
	}

	/**
	 * Tests {@link BCiForumFacade#getAvailableForumList()}
	 */
	@Test
	public void testGetAvailableForumList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getAvailableForumList(),
				forumTestParameter.getExpectedExceptions().getExpectedForumListViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> forumList = methodCallResult.getResult();
		Assert.assertNotNull(forumList);
		Assert.assertEquals(forumList.size(), forumTestParameter.getExpectedForumCount().intValue());
	}

	/**
	 * Tests {@link BCiForumFacade#getForumCategoryBrowseView(BCcDataId, Integer, Integer)}
	 */
	@Test(enabled = false)
	public void testGetForumCategoryBrowseView() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiForumCategoryBrowseViewOTO forumCategoryBrowseViewOTO = forumFacade.getForumCategoryBrowseView(forumId, null, null);
						Assert.assertNotNull(forumCategoryBrowseViewOTO);

						return forumCategoryBrowseViewOTO;
					}, forumTestParameter.getExpectedForumCategoryCount());
					return null;
				});
	}

	/**
	 * Tests {@link BCiForumFacade#getForumCategoryDetail(BCcDataId)}
	 */
	@Test
	public void testGetForumCategoryDetail() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryDetail(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumCategoryDetailOTO forumCategoryDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumCategoryDetailOTO);

	}

	/**
	 * Tests {@link BCiForumFacade#getForumCategoryView(BCcDataId)}
	 */
	@Test
	public void testGetForumCategoryView() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryView(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumCategoryViewOTO forumCategoryViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumCategoryViewOTO);

		List<BCiForumTopicItemOTO> forumTopicList = forumCategoryViewOTO.getForumTopicList();
		Assert.assertEquals(forumTopicList.size(), forumTestParameter.getExpectedForumCategoryTopicCount().intValue());

		assertForumTopicList(forumTopicList);
	}

	private void assertForumTopicList(List<BCiForumTopicItemOTO> aForumTopicList) {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId != null) {

			BCiForumTopicItemOTO forumTopicItemOTO = aForumTopicList.stream()
					.filter(
							item -> BCsObjectUtils.objectsEqual(forumTopicId, item.getForumTopicId()))
					.findFirst()
					.orElse(null);

			if (forumTopicItemOTO == null) {
				Assert.assertNotNull(forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());
			}
			else {
				Assert.assertNull(forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

				Assert.assertEquals(forumTopicItemOTO.getArticleCount(), forumTestParameter.getExpectedForumTopicResponseCount());
				Assert.assertEquals(forumTopicItemOTO.getVisitCount(), forumTestParameter.getExpectedForumTopicVisitCount());

				BCcDataId lastArticleId = forumTestParameter.getExpectedForumTopicLastArticleId();
				BCiForumArticleInfoOTO lastForumArticleInfoOTO = forumTopicItemOTO.getLastArticle();
				if (lastArticleId == null) {
					Assert.assertNull(lastForumArticleInfoOTO);
				}
				else {
					Assert.assertNotNull(lastForumArticleInfoOTO);
					Assert.assertEquals(lastForumArticleInfoOTO.getArticleId(), lastArticleId);
				}
			}
		}
	}

	/**
	 * Tests {@link BCiForumFacade#getForumCategoryItem(BCcDataId)}
	 */
	@Test
	public void testGetForumCategoryItem() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryItem(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumCategoryItemOTO forumCategoryItemOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumCategoryItemOTO);
	}

	/**
	 * Tests
	 * {@link BCiForumFacade#createForumCategory(com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumCategoryITO)}
	 */
	@Test
	public void testCreateForumCategory() {

		BCcDataId forumId = forumTestParameter.getForumId();
		if (forumId == null) {
			return;
		}

		BCigdNewForumCategoryITO newForumCategoryITO = new BCcgdNewForumCategoryITO();
		newForumCategoryITO.setForumId(forumId);
		newForumCategoryITO.setForumCategoryName("Forum category name #test#!");

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.createForumCategory(newForumCategoryITO),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId forumCategoryId = methodCallResult.getResult();

		BCiForumCategoryViewOTO forumCategoryViewOTO = forumFacade.getForumCategoryView(forumCategoryId);
		Assert.assertNotNull(forumCategoryViewOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#deleteForumCategory(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteForumCategory() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryView(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumCategoryViewOTO forumCategoryViewOTO = methodCallResult.getResult();

		BCiMethodCallResult<Void> deleteCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.deleteForumCategory(forumCategoryId, forumCategoryViewOTO.getChangeTimestamp());
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryDeletionException());

		if (deleteCallResult.isTestSkipped()) {
			return;
		}

		methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryView(forumCategoryId),
				BCxDataNotFoundException.class);

		Assert.assertTrue(methodCallResult.isTestSkipped());
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumCategoryActivity(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumCategoryActivity() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryView(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumCategoryViewOTO forumCategoryViewOTO = methodCallResult.getResult();
		boolean active = forumCategoryViewOTO.isActive();
		Long changeTimestamp = forumCategoryViewOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumCategoryActivity(forumCategoryId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryActivityTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumCategoryViewOTO = forumFacade.getForumCategoryView(forumCategoryId);

		Assert.assertEquals(forumCategoryViewOTO.isActive(), !active);
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumCategoryVisibility(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumCategoryVisibility() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryView(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumCategoryViewOTO forumCategoryViewOTO = methodCallResult.getResult();
		boolean visible = forumCategoryViewOTO.isVisible();
		Long changeTimestamp = forumCategoryViewOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumCategoryVisibility(forumCategoryId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryVisibilityTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumCategoryViewOTO = forumFacade.getForumCategoryView(forumCategoryId);

		Assert.assertEquals(forumCategoryViewOTO.isVisible(), !visible);
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumCategoryPin(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumCategoryPin() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumCategoryViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumCategoryView(forumCategoryId),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumCategoryViewOTO forumCategoryViewOTO = methodCallResult.getResult();
		boolean pinned = forumCategoryViewOTO.isPinned();
		Long changeTimestamp = forumCategoryViewOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumCategoryPin(forumCategoryId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryPinTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumCategoryViewOTO = forumFacade.getForumCategoryView(forumCategoryId);

		Assert.assertEquals(forumCategoryViewOTO.isPinned(), !pinned);
	}

	/**
	 * Tests {@link BCiForumFacade#getAvailableForumCategoryList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableForumCategoryList() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getAvailableForumCategoryList(forumTestParameter.getForumId()),
				forumTestParameter.getExpectedExceptions().getExpectedForumCategoryListViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> forumCategoryList = methodCallResult.getResult();
		Assert.assertNotNull(forumCategoryList);
	}

	/**
	 * Tests {@link BCiForumFacade#getForumTopicBrowseView(BCcDataId, Integer, Integer)}}
	 */
	@Test
	public void testGetForumTopicBrowseView() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiForumTopicBrowseViewOTO forumTopicBrowseViewOTO = forumFacade.getForumTopicBrowseView(forumCategoryId, null, null);
						Assert.assertNotNull(forumTopicBrowseViewOTO);

						assertForumTopicList(forumTopicBrowseViewOTO.getData());

						return forumTopicBrowseViewOTO;
					}, forumTestParameter.getExpectedForumCategoryTopicCount());
					return null;
				}, forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());
	}

	/**
	 * Tests {@link BCiForumFacade#getForumTopicDetail(BCcDataId, BCcDataId, Integer)}
	 */
	@Test
	public void testGetForumTopicDetail() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicDetail(forumTopicId, null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicDetailOTO forumTopicDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumTopicDetailOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#getForumTopicView(BCcDataId, BCcDataId, Integer)}
	 */
	@Test
	public void testGetForumTopicView() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicView(forumTopicId, null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicViewOTO forumTopicViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumTopicViewOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#getForumTopicItem(BCcDataId)}
	 */
	@Test
	public void testGetForumTopicItem() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicItem(forumTopicId),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicItemOTO forumTopicItemOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumTopicItemOTO);
	}

	/**
	 * Tests
	 * {@link BCiForumFacade#createForumTopic(com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumTopicITO)}
	 */
	@Test
	public void testCreateForumTopic() {

		BCcDataId forumCategoryId = forumTestParameter.getForumCategoryId();
		if (forumCategoryId == null) {
			return;
		}

		BCigdNewForumTopicITO newForumTopicITO = new BCcgdNewForumTopicITO();
		newForumTopicITO.setForumCategoryId(forumCategoryId);
		newForumTopicITO.setForumTopicName("Forum topic #test#!");
		newForumTopicITO.setArticleText("<p>This is the first article!</p>");

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.createForumTopic(newForumTopicITO),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId forumTopicId = methodCallResult.getResult();

		BCiForumTopicViewOTO forumTopicViewOTO = forumFacade.getForumTopicView(forumTopicId, null, null);
		Assert.assertNotNull(forumTopicViewOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#deleteForumTopic(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteForumTopic() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicView(forumTopicId, null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumTopicViewOTO forumTopicViewOTO = methodCallResult.getResult();

		BCiMethodCallResult<Void> deleteCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.deleteForumTopic(forumTopicId, forumTopicViewOTO.getChangeTimestamp());
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicDeletionException());

		if (deleteCallResult.isTestSkipped()) {
			return;
		}

		methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicView(forumTopicId, null, null),
				BCxDataNotFoundException.class);

		Assert.assertTrue(methodCallResult.isTestSkipped());
	}

	/**
	 * Tests {@link BCiForumFacade#visitForumTopic(BCcDataId)}
	 */
	@Test
	public void testVisitForumTopic() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicItem(forumTopicId),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicItemOTO forumTopicItemOTO = methodCallResult.getResult();
		Integer visitCount = forumTopicItemOTO.getVisitCount();

		BCiMethodCallResult<Void> visitCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.visitForumTopic(forumTopicId);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (visitCallResult.isTestSkipped()) {
			return;
		}

		forumTopicItemOTO = forumFacade.getForumTopicItem(forumTopicId);

		Assert.assertEquals(forumTopicItemOTO.getVisitCount().intValue(), visitCount + 1);
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumTopicActivity(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumTopicActivity() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicView(forumTopicId, null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicViewOTO forumTopicViewOTO = methodCallResult.getResult();
		boolean active = forumTopicViewOTO.isActive();
		Long changeTimestamp = forumTopicViewOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumTopicActivity(forumTopicId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicActivityTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumTopicViewOTO = forumFacade.getForumTopicView(forumTopicId, null, null);

		Assert.assertEquals(forumTopicViewOTO.isActive(), !active);
	}

	/**
	 * Tests
	 * {@link BCiForumFacade#toggleForumTopicVisibility(com.bcpraha.prj.sdsc.bl.facade.to.community.common.BCiChangedVisibilityITO)}
	 */
	@Test
	public void testToggleForumTopicVisibility() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiVisibilityOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicVisibility(forumTopicId),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicVisibilityTogglingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiVisibilityOTO forumTopicVisibilityOTO = methodCallResult.getResult();

		BCigdChangedVisibilityITO changedVisibilityITO = new BCcgdChangedVisibilityITO();
		changedVisibilityITO.setDataId(forumTopicVisibilityOTO.getDataId());
		changedVisibilityITO.setVisible(true);
		changedVisibilityITO.setVisibleSince(BCsDateTimeUtils.add(BCsDateTimeUtils.createCurrentDate(), 10000L));
		changedVisibilityITO.setChangeTimestamp(forumTopicVisibilityOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumTopicVisibility(changedVisibilityITO);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicVisibilityTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicViewOTO> viewCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicView(forumTopicId, null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (viewCallResult.isTestSkipped()) {
			return;
		}
		BCiForumTopicViewOTO forumTopicViewOTO = viewCallResult.getResult();

		Assert.assertTrue(forumTopicViewOTO.isVisible());
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumTopicPin(BCcDataId, Long)}
	 */
	@Test
	public void testToggleForumTopicPin() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicView(forumTopicId, null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicViewOTO forumTopicViewOTO = methodCallResult.getResult();
		boolean pinned = forumTopicViewOTO.isPinned();
		Long changeTimestamp = forumTopicViewOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumTopicPin(forumTopicId, changeTimestamp);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicPinTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumTopicViewOTO = forumFacade.getForumTopicView(forumTopicId, null, null);

		Assert.assertEquals(forumTopicViewOTO.isPinned(), !pinned);
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumTopicFavouriteFlag(BCcDataId)}
	 */
	@Test
	public void testToggleForumTopicFavouriteFlag() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicItem(forumTopicId),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicItemOTO forumTopicItemOTO = methodCallResult.getResult();
		boolean favourite = forumTopicItemOTO.isFavourite();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumTopicFavouriteFlag(forumTopicId);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicFavouriteFlagTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumTopicItemOTO = forumFacade.getForumTopicItem(forumTopicId);

		Assert.assertEquals(forumTopicItemOTO.isFavourite(), !favourite);
	}

	/**
	 * Tests {@link BCiForumFacade#toggleForumTopicNotification(BCcDataId)}
	 */
	@Test
	public void testToggleForumTopicNotification() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumTopicItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumTopicItem(forumTopicId),
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicItemOTO forumTopicItemOTO = methodCallResult.getResult();
		boolean notified = forumTopicItemOTO.isNotified();

		BCiMethodCallResult<Void> toggleCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.toggleForumTopicNotification(forumTopicId);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumTopicNotificationTogglingException());

		if (toggleCallResult.isTestSkipped()) {
			return;
		}

		forumTopicItemOTO = forumFacade.getForumTopicItem(forumTopicId);

		Assert.assertEquals(forumTopicItemOTO.isNotified(), !notified);
	}

	/**
	 * Tests {@link BCiForumFacade#getForumArticleBrowseView(BCcDataId, Integer, Integer)}
	 */
	@Test
	public void testGetForumArticleBrowseView() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			assertDataBrowseViewMethodCall(() -> {

				BCiForumArticleBrowseViewOTO forumArticleBrowseViewOTO = forumFacade.getForumArticleBrowseView(forumTopicId, null, null);
				Assert.assertNotNull(forumArticleBrowseViewOTO);

				return forumArticleBrowseViewOTO;
			}, forumTestParameter.getExpectedForumTopicArticleCount());

			return null;

		}, forumTestParameter.getExpectedExceptions().getExpectedForumTopicViewException());
	}

	/**
	 * Tests
	 * {@link BCiForumFacade#createForumArticle(com.bcpraha.prj.sdsc.bl.facade.to.community.forum.BCiNewForumArticleITO)}
	 */
	@Test
	public void testCreateForumArticle() {

		BCcDataId forumTopicId = forumTestParameter.getForumTopicId();
		if (forumTopicId == null) {
			return;
		}

		BCigdNewForumArticleITO newForumArticleITO = new BCcgdNewForumArticleITO();
		newForumArticleITO.setForumTopicId(forumTopicId);
		newForumArticleITO.setArticleText("<div> test <img src=\"\" > <p>This is the second article!</p></div><img src=\"\" >>");

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.createForumArticle(newForumArticleITO),
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId articleId = methodCallResult.getResult();

		BCiForumArticleBrowseViewOTO forumArticleBrowseViewOTO = forumFacade.getForumArticleBrowseView(forumTopicId, null, null);
		Assert.assertNotNull(forumArticleBrowseViewOTO);

		List<BCiForumArticleItemOTO> forumArticleItemList = forumArticleBrowseViewOTO.getData();
		BCiForumArticleItemOTO forumArticleItemOTO = forumArticleItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(articleId, item.getArticleId()))
				.findFirst()
				.orElse(null);
		Assert.assertNotNull(forumArticleItemOTO);
	}

	/**
	 * Tests
	 * {@link BCiForumFacade#modifyForumArticle(BCiChangedArticleITO)}}
	 */
	@Test
	public void testModifyForumArticle() {

		BCcDataId articleId = forumTestParameter.getArticleId();
		if (articleId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumArticleItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumArticleItem(articleId),
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumArticleItemOTO forumArticleItemOTO = methodCallResult.getResult();

		String newArticleText =
				"<img src=\"system/readImage.downmedia?imageId=D:DRE_IMAGE.IMAGE_ID:40101\"/> "
						+ "<img src=\"system/readImage.downmedia?imageId=D:DRE_IMAGE.IMAGE_ID:40101\"/> "
						+ "<img src=\"data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GIAXDIBKE0DHxgljNBAAO9TXL0Y4OHwAAAABJRU5ErkJggg==\"/> "
						+ "<img src=\"data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAUAAAAFCAYAAACNbyblAAAAHElEQVQI12P4//8/w38GIAXDIBKE0DHxgljNBAAO9TXL0Y4OHwAAAABJRU5ErkJggg==\"/> ";

		BCigdChangedArticleITO changedArticleITO = new BCcgdChangedArticleITO();
		changedArticleITO.setArticleId(articleId);
		changedArticleITO.setArticleText(newArticleText);
		changedArticleITO.setChangeTimestamp(forumArticleItemOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.modifyForumArticle(changedArticleITO);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleModificationException());

		if (modifyCallResult.isTestSkipped()) {
			return;
		}

		forumArticleItemOTO = forumFacade.getForumArticleItem(articleId);
		Assert.assertNotNull(forumArticleItemOTO);

		Document doc = Jsoup.parse(forumArticleItemOTO.getText(), "", Parser.xmlParser());
		Elements imageElements = doc.getElementsByTag("img");
		Assert.assertEquals(imageElements.size(), 4);

		for (Element element : imageElements) {
			Assert.assertFalse(element.attr("src").contains("data:image"));
		}

	}

	/**
	 * Tests {@link BCiForumFacade#deleteForumArticle(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteForumArticle() {

		BCcDataId articleId = forumTestParameter.getArticleId();
		if (articleId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumArticleItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumArticleItem(articleId),
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumArticleItemOTO forumArticleItemOTO = methodCallResult.getResult();

		BCiMethodCallResult<Void> deleteCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.deleteForumArticle(articleId, forumArticleItemOTO.getChangeTimestamp());
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleDeletionException());

		if (deleteCallResult.isTestSkipped()) {
			return;
		}

		methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumArticleItem(articleId),
				BCxDataNotFoundException.class);

		Assert.assertTrue(methodCallResult.isTestSkipped());
	}

	/**
	 * Tests {@link BCiForumFacade#likeForumArticle(BCcDataId)}
	 */
	@Test
	public void testLikeForumArticle() {

		BCcDataId articleId = forumTestParameter.getArticleId();
		if (articleId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumArticleItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumArticleItem(articleId),
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumArticleItemOTO forumArticleItemOTO = methodCallResult.getResult();
		Integer likeCount = forumArticleItemOTO.getLikeCount();

		BCiMethodCallResult<Void> likeCallResult = BCsAssert.assertMethodCall(
				() -> {
					forumFacade.likeForumArticle(articleId);
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleLikingException());

		if (likeCallResult.isTestSkipped()) {
			return;
		}

		forumArticleItemOTO = forumFacade.getForumArticleItem(articleId);

		Assert.assertEquals(forumArticleItemOTO.getLikeCount().intValue(), likeCount + 1);
		Assert.assertNotEquals(forumArticleItemOTO.getArticleLikingPermissionLevel(), BCnPermissionLevel.ENABLED);
	}

	/**
	 * Tests {@link BCiForumFacade#getForumArticleComplaintEmail(BCcDataId)}
	 */
	@Test
	public void testGetForumArticleComplainEmail() {

		BCcDataId articleId = forumTestParameter.getArticleId();
		if (articleId == null) {
			return;
		}

		BCiMethodCallResult<BCiForumArticleComplaintEmailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumArticleComplaintEmail(articleId),
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiForumArticleComplaintEmailOTO forumArticleComplainEmailOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumArticleComplainEmailOTO);
	}

	/**
	 * Tests {@link BCiForumFacade#getFavouriteForumTopicBrowseView(Integer, Integer)}}
	 */
	@Test
	public void testGetFavouriteForumTopicBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiFavouriteForumTopicBrowseViewOTO favouriteForumTopicBrowseViewOTO = forumFacade.getFavouriteForumTopicBrowseView(null, null);
						Assert.assertNotNull(favouriteForumTopicBrowseViewOTO);

						return favouriteForumTopicBrowseViewOTO;
					}, forumTestParameter.getExpectedFavouriteForumTopicCount());
					return null;
				},
				forumTestParameter.getExpectedExceptions().getExpectedFavouriteForumTopicListViewingException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return forumTestParameter;
	}

	/**
	 * Hibernate search test
	 */
	@Test(enabled = false)
	public void testHibernateSearch() {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		forumDAO.initFullTextIndex();
		List<BCcForumTopicArticleEO> forumTopicArticleList = forumDAO.getForumTopicArticleList(
				null,
				null,
				null,
				true,
				true,
				null,
				"leon kommt",
				null, 1);
		Assert.assertNotNull(forumTopicArticleList);

	}

	/**
	 * Tests {@link BCiForumFacade#getForumArticleSearchResultBrowseView(String, Integer, Integer)}
	 */
	@Test
	public void testGetForumArticleSearchResultBrowseView() {

		BCiForumDAO forumDAO = getDaoManager().getForumDAO();
		forumDAO.initFullTextIndex();

		BCiMethodCallResult<BCiForumArticleSearchResultBrowseViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> forumFacade.getForumArticleSearchResultBrowseView(forumTestParameter.getSearchPattern(), null, null),
				forumTestParameter.getExpectedExceptions().getExpectedForumArticleSearchResultViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumArticleSearchResultBrowseViewOTO browseViewOTO = methodCallResult.getResult();
		List<BCiForumArticleSearchResultItemOTO> forumArticleSearchResultItemList = browseViewOTO.getData();

		Assert.assertEquals(forumArticleSearchResultItemList.size(), forumTestParameter.getExpectedSearchResultCount().intValue());
		Assert.assertNotNull(forumArticleSearchResultItemList);

	}

	/**
	 * Test {@link BCiForumFacade#modifyForumViewConfiguration(BCiViewConfigurationOTO, BCcDataId)}
	 */
	@Test
	public void testModifyForumListViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = forumFacade.modifyForumListViewConfiguration(
						BCsTestViewConfigurationHelper.createForumListViewConfiguration());
				return viewConfigurationOTO;
			}, forumTestParameter.getExpectedForumWidgetList());

			return null;

		}, forumTestParameter.getExpectedExceptions().getExpectedModifyForumListViewConfigurationException());
	}
}
