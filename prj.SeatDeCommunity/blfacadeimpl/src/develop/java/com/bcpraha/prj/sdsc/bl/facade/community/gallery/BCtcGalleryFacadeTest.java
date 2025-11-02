package com.bcpraha.prj.sdsc.bl.facade.community.gallery;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiGalleryFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCcgdChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCiChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.article.BCigdChangedArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdChangedGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdGalleryMediaITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdNewGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCcgdNewGalleryMediaArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiChangedGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaArticleItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryMediaItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiGalleryModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiNewGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCiNewGalleryMediaArticleITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdChangedGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdGalleryMediaITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdNewGalleryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.gallery.BCigdNewGalleryMediaArticleITO;

/**
 * <p>
 * Title: {@link BCtcGalleryFacadeTest}
 * </p>
 * <p>
 * Description: test case for the gallery facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/15/2019 10:04 AM
 */
public class BCtcGalleryFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiGalleryTestParameter galleryTestParameter;

	@Autowired
	private BCiGalleryFacade galleryFacade;

	/**
	 * Constructs {@link BCtcGalleryFacadeTest}
	 *
	 * @param aGalleryTestParameter gallery test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcGalleryFacadeTest(BCiGalleryTestParameter aGalleryTestParameter) {
		super();
		galleryTestParameter = aGalleryTestParameter;
	}

	/**
	 * Data provider method
	 *
	 * @return list of gallery test parameters by user to be tested
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		List<BCnWidgetType> expectedGalleryListWidgetList = Stream.of(
				BCnWidgetType.GALLERY_LIST,
				BCnWidgetType.SEARCH).collect(Collectors.toList());
		List<BCnWidgetType> expectedGalleryWidgetList = Stream.of(
				BCnWidgetType.GALLERY_DETAIL,
				BCnWidgetType.SEARCH).collect(Collectors.toList());

		List<BCcDataId> imageIdList = new ArrayList<>();
		imageIdList.add(BCsFacadeTestUtils.createImageId(101L));
		imageIdList.add(BCsFacadeTestUtils.createImageId(102L));

		// [0].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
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
						null)
		));

		// [1].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [2].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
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
						null,
						null,
						null,
						null,
						BCxInvalidDataException.class,
						null,
						null)
		));

		// [3].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [4].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [5].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [6].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [7].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.UNREGISTERED_SALESMAN_TOMEK,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				0,
				new BCcGalleryExpectedExceptions(
						AccessDeniedException.class)
		));

		// [8].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_SALESMAN,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(AccessDeniedException.class)
		));

		// [9].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK_SALESMAN,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(AccessDeniedException.class)
		));

		// [10].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [11].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [12].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [13].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// [14].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createGalleryId(1L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				1,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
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
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// [15].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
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
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// [16].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [17].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createGalleryId(1000L),
				1,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(1000L),
				1,
				BCsFacadeTestUtils.createArticleId(1002L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)
		));

		// [18].
		parameterBag.add(new BCcGalleryTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createGalleryId(1L),
				2,
				expectedGalleryListWidgetList,
				expectedGalleryWidgetList,
				imageIdList,
				BCsFacadeTestUtils.createGalleryMediaId(102L),
				2,
				BCsFacadeTestUtils.createArticleId(10102L),
				1,
				"test",
				1,
				new BCcGalleryExpectedExceptions(AccessDeniedException.class)
		));

		return parameterBag.getData();
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return galleryTestParameter;
	}

	/**
	 * {@link BCiGalleryFacade#getGalleryBrowseView(Integer, Integer)}
	 */
	@Test
	public void testGetGalleryBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiGalleryBrowseViewOTO galleryBrowseViewOTO = galleryFacade.getGalleryBrowseView(
								null,
								null);
						return galleryBrowseViewOTO;
					}, galleryTestParameter.getExpectedGalleryCount());
					return null;
				}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryListViewException());
	}

	/**
	 * {@link BCiGalleryFacade#getFavouriteGalleryBrowseView(Integer, Integer)}
	 */
	@Test
	public void testGetFavouriteGalleryBrowseView() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getFavouriteGalleryBrowseView(null, null),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryListViewException());
	}

	/**
	 * Test {@link BCiGalleryFacade#modifyGalleryListViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyGalleryListViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = galleryFacade.modifyGalleryListViewConfiguration(
						BCsTestViewConfigurationHelper.createGalleryListViewConfiguration());
				return viewConfigurationOTO;
			}, galleryTestParameter.getExpectedGalleryListWidgetList());

			return null;

		}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryListViewConfigurationModificationException());

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryModificationDataForNewGallery()}  }
	 */
	@Test()
	public void testGalleryModificationDataForNewHighlight() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryModificationDataForNewGallery(),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryModificationDataForNewGalleryViewException());
	}

	/**
	 * {@link BCiGalleryFacade#getGalleryModificationData(BCcDataId)}
	 */
	@Test()
	public void testGetGalleryModificationData() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryModificationData(galleryTestParameter.getGalleryId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryModificationDataViewException());
	}

	/**
	 * {@link BCiGalleryFacade#modifyGallery(BCiChangedGalleryITO)}
	 */
	@Test()
	public void testModifyGallery() {

		BCiMethodCallResult<BCiGalleryModificationDataOTO> methodCallResultGetGalleryModificationData = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryModificationData(galleryTestParameter.getGalleryId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryModificationDataViewException());

		if (methodCallResultGetGalleryModificationData.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {

					BCiGalleryModificationDataOTO galleryModificationDataOTO = methodCallResultGetGalleryModificationData.getResult();

					BCigdChangedGalleryITO changeGalleryITO = new BCcgdChangedGalleryITO();
					changeGalleryITO.setGalleryId(galleryModificationDataOTO.getGalleryId());
					changeGalleryITO.setGalleryName(galleryModificationDataOTO.getGalleryName());
					changeGalleryITO.setGalleryDescription(galleryModificationDataOTO.getGalleryDescription());
					changeGalleryITO.setActive(galleryModificationDataOTO.isActive());
					changeGalleryITO.setVisible(galleryModificationDataOTO.isVisible());
					changeGalleryITO.setChangeTimestamp(galleryModificationDataOTO.getChangeTimestamp());

					galleryFacade.modifyGallery(changeGalleryITO);

					return null;
				},
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryModificationException());
	}

	/**
	 * {@link BCiGalleryFacade#toggleGalleryActivity(BCcDataId, Long)}
	 */
	@Test()
	public void testToggleGalleryActivity() {

		assertGalleryFieldToggling(
				BCiGalleryItemOTO::isActive,
				(aGalleryId, aChangeTimeStamp) -> galleryFacade.toggleGalleryActivity(
						aGalleryId,
						aChangeTimeStamp),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryActivityTogglingException());

	}

	/**
	 * {@link BCiGalleryFacade#toggleGalleryVisibility(BCcDataId, Long)}
	 */
	@Test()
	public void testToggleGalleryVisibility() {

		assertGalleryFieldToggling(
				BCiGalleryItemOTO::isVisible,
				(aGalleryId, aChangeTimeStamp) -> galleryFacade.toggleGalleryVisibility(
						aGalleryId,
						aChangeTimeStamp),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryVisibilityTogglingException());

	}

	/**
	 * {@link BCiGalleryFacade#toggleGalleryFavouriteFlag(BCcDataId)}
	 */
	@Test()
	public void testToggleGalleryFavouriteFlag() {

		assertGalleryFieldToggling(
				BCiGalleryItemOTO::isFavourite,
				(aGalleryId, aChangeTimeStamp) -> galleryFacade.toggleGalleryFavouriteFlag(
						aGalleryId),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryFavoriteFlagTogglingException());

	}

	/**
	 * Assert gallery toggle methods
	 *
	 * @param aToggledValueSupplier toggled value extractor
	 * @param aTestedFunction tested function
	 * @param aExpectedException exc
	 */
	private void assertGalleryFieldToggling(
			Function<BCiGalleryItemOTO, Boolean> aToggledValueSupplier,
			BiConsumer<BCcDataId, Long> aTestedFunction,
			Class<?> aExpectedException) {

		BCiMethodCallResult<BCiGalleryItemOTO> getItemMethodCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryItem(galleryTestParameter.getGalleryId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewException());

		if (getItemMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiGalleryItemOTO originalGalleryItemOTO = getItemMethodCallResult.getResult();
		Assert.assertNotNull(originalGalleryItemOTO);

		Boolean originalValue = aToggledValueSupplier.apply(originalGalleryItemOTO);
		Assert.assertNotNull(originalValue);

		BCiMethodCallResult<Object> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					aTestedFunction.accept(galleryTestParameter.getGalleryId(), originalGalleryItemOTO.getChangeTimestamp());
					return null;
				}, aExpectedException);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryItemOTO updatedGalleryItemOTO = galleryFacade.getGalleryItem(galleryTestParameter.getGalleryId());
		Boolean toggledValue = aToggledValueSupplier.apply(updatedGalleryItemOTO);
		Assert.assertNotNull(toggledValue);

		Assert.assertNotEquals(originalValue, toggledValue);

	}

	/**
	 * Assert gallery media toggle methods
	 *
	 * @param aToggledValueSupplier toggled value extractor
	 * @param aTestedFunction tested function
	 * @param aExpectedException exc
	 */
	private void assertGalleryMediaFieldToggling(
			Function<BCiGalleryMediaItemOTO, Boolean> aToggledValueSupplier,
			BiConsumer<BCcDataId, Long> aTestedFunction,
			Class<?> aExpectedException) {

		BCiMethodCallResult<BCiGalleryMediaItemOTO> getItemMethodCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaItem(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewException());

		if (getItemMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaItemOTO originalGalleryMediaItemOTO = getItemMethodCallResult.getResult();
		Assert.assertNotNull(originalGalleryMediaItemOTO);

		Boolean originalValue = aToggledValueSupplier.apply(originalGalleryMediaItemOTO);
		Assert.assertNotNull(originalValue);

		BCiMethodCallResult<Object> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					aTestedFunction.accept(galleryTestParameter.getGalleryMediaId(), originalGalleryMediaItemOTO.getChangeTimestamp());
					return null;
				}, aExpectedException);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaItemOTO updatedGalleryItemOTO = galleryFacade.getGalleryMediaItem(galleryTestParameter.getGalleryMediaId());
		Boolean toggledValue = aToggledValueSupplier.apply(updatedGalleryItemOTO);
		Assert.assertNotNull(toggledValue);

		Assert.assertNotEquals(originalValue, toggledValue);

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryItem(BCcDataId)}
	 */
	@Test()
	public void testGetGalleryItem() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryItem(galleryTestParameter.getGalleryId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewException());
	}

	/**
	 * {@link BCiGalleryFacade#createGallery(BCiNewGalleryITO)}
	 */
	@Test()
	public void testCreateNewGallery() {

		BCsAssert.assertMethodCall(
				() -> {
					BCigdNewGalleryITO newGalleryITO = new BCcgdNewGalleryITO();
					newGalleryITO.setActive(true);
					newGalleryITO.setVisible(true);
					newGalleryITO.setGalleryName("Gallery Test");
					newGalleryITO.setGalleryDescription("Gallery for testing");
					newGalleryITO.setImageIdList(galleryTestParameter.getImageIdList());
					return galleryFacade.createGallery(newGalleryITO);
				},
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryCreationException());
	}

	/**
	 * Test {@link BCiGalleryFacade#modifyGalleryViewConfiguration(BCiViewConfigurationOTO, BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testModifyGalleryViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = galleryFacade.modifyGalleryViewConfiguration(
						BCsTestViewConfigurationHelper.createGalleryViewConfiguration(),
						galleryTestParameter.getGalleryId(),
						null,
						null);
				return viewConfigurationOTO;
			}, galleryTestParameter.getExpectedGalleryWidgetList());

			return null;

		}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewConfigurationModificationException());

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryDetail(BCcDataId, BCcDataId, BCcDataId, Integer, Integer)}
	 */
	@Test
	public void testGetGalleryDetail() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryDetail(galleryTestParameter.getGalleryId(), null, null, null, null),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewException());
	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaBrowseView(BCcDataId, Integer, Integer)}
	 */
	@Test(enabled = false)
	public void testGetGalleryMediaBrowseView() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryDetail(galleryTestParameter.getGalleryId(), null, null, null, null),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewException());

		BCsAssert.assertMethodCall(() -> {
			assertDataBrowseViewMethodCall(
					() -> galleryFacade.getGalleryMediaBrowseView(galleryTestParameter.getGalleryId(), null, null),
					galleryTestParameter.getExpectedGalleryMediaCount());

			return null;
		}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaListViewException());

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaItem(BCcDataId)}
	 */
	@Test
	public void testGetGalleryMediaItem() {

		BCiMethodCallResult<BCiGalleryMediaItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaItem(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaItemOTO galleryMediaItemOTO = methodCallResult.getResult();
		Assert.assertNotNull(galleryMediaItemOTO);
	}

	/**
	 * {@link BCiGalleryFacade#createGalleryMedia(BCcDataId, List)}
	 */
	@Test
	public void testCreateGalleryMedia() {

		BCiMethodCallResult<BCiGalleryItemOTO> getItemMethodCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryItem(galleryTestParameter.getGalleryId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryViewException());

		if (getItemMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryItemOTO galleryItemOTO = getItemMethodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					galleryFacade.createGalleryMedia(galleryItemOTO.getGalleryId(), galleryTestParameter.getImageIdList());
					return null;
				}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaCreationException());
	}

	/**
	 * {@link BCiGalleryFacade#modifyGalleryMedia(BCiGalleryMediaITO)}
	 */
	@Test
	public void testModifyGalleryMedia() {

		BCiMethodCallResult<BCiGalleryMediaItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaItem(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaItemOTO galleryMediaItemOTO = methodCallResult.getResult();

		BCigdGalleryMediaITO galleryMediaITO = new BCcgdGalleryMediaITO();
		galleryMediaITO.setGalleryMediaId(galleryTestParameter.getGalleryMediaId());
		galleryMediaITO.setMainMedia(true);
		galleryMediaITO.setMediaDescription("New media description");
		galleryMediaITO.setMediaName("New media name");
		galleryMediaITO.setChangeTimestamp(galleryMediaItemOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> {
					galleryFacade.modifyGalleryMedia(galleryMediaITO);
					return null;
				}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaModificationException());
	}

	/**
	 * {@link BCiGalleryFacade#deleteGalleryMedia(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteGalleryMedia() {

		BCiMethodCallResult<BCiGalleryMediaItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaItem(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaItemOTO galleryMediaItemOTO = methodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					galleryFacade.deleteGalleryMedia(galleryMediaItemOTO.getGalleryMediaId(), galleryMediaItemOTO.getChangeTimestamp());
					return null;
				},
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaDeletionException());
	}

	/**
	 * {@link BCiGalleryFacade#toggleGalleryMediaVisibility(BCcDataId, Long)}
	 */
	@Test
	public void testToggleGalleryMediaVisibility() {

		assertGalleryMediaFieldToggling(
				BCiGalleryMediaItemOTO::isVisible,
				(aGalleryMediaId, aChangeTimeStamp) -> galleryFacade.toggleGalleryMediaVisibility(
						aGalleryMediaId,
						aChangeTimeStamp),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaVisibilityTogglingException());
	}

	/**
	 * {@link BCiGalleryFacade#likeGalleryMedia(BCcDataId)}
	 */
	@Test
	public void testLikeGalleryMedia() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.likeGalleryMedia(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaLikeException());
	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaModificationData(BCcDataId)}
	 */
	@Test
	public void testGetGalleryMediaModificationData() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaModificationData(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGetGalleryMediaModificationDataException());
	}

	/**
	 * {@link BCiGalleryFacade#getGallerySearchResultBrowseView(String, Integer, Integer)}
	 */
	@Test
	public void testGetGallerySearchResultBrowseView(){

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiGalleryBrowseViewOTO galleryBrowseViewOTO = galleryFacade.getGallerySearchResultBrowseView(
								galleryTestParameter.getSearchPattern(),
								null,
								null);
						return galleryBrowseViewOTO;
					}, galleryTestParameter.getExpectedSearchResultGalleryCount());
					return null;
				}, galleryTestParameter.getExpectedExceptions().getExpectedGallerySearchResultViewException());
	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaArticleBrowseView(BCcDataId, Integer, Integer)}
	 */
	@Test
	public void testGetGalleryMediaArticleBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {
						BCiGalleryMediaArticleBrowseViewOTO galleryMediaArticleBrowseViewOTO = galleryFacade.getGalleryMediaArticleBrowseView(
								galleryTestParameter.getGalleryMediaId(),
								null,
								null);
						return galleryMediaArticleBrowseViewOTO;
					}, galleryTestParameter.getExpectedGalleryMediaArticleCount());
					return null;
				}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleListViewException());

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaArticleItem(BCcDataId)}
	 */
	@Test
	public void testGetGalleryMediaArticleItem() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaArticleItem(galleryTestParameter.getArticleId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleViewException());

	}

	/**
	 * {@link BCiGalleryFacade#createGalleryMediaArticle(BCiNewGalleryMediaArticleITO)}
	 */
	@Test
	public void testCreateGalleryMediaArticle() {

		BCiMethodCallResult<BCiGalleryMediaItemOTO> getGalleryMediaItemCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaItem(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaViewException());

		if (getGalleryMediaItemCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaItemOTO galleryMediaItemOTO = getGalleryMediaItemCallResult.getResult();

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCigdNewGalleryMediaArticleITO galleryMediaArticleITO = new BCcgdNewGalleryMediaArticleITO();

					galleryMediaArticleITO.setGalleryMediaId(galleryMediaItemOTO.getGalleryMediaId());
					galleryMediaArticleITO.setArticleText("new gallery media article");
					BCcDataId galleryMediaArticleId = galleryFacade.createGalleryMediaArticle(galleryMediaArticleITO);
					return galleryMediaArticleId;
				},
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId newGalleryMediaArticleId = methodCallResult.getResult();
		Assert.assertNotNull(newGalleryMediaArticleId);

	}

	/**
	 * {@link BCiGalleryFacade#modifyGalleryMediaArticle(BCiChangedArticleITO)}
	 */
	@Test
	public void testModifyGalleryMediaArticle() {

		BCiMethodCallResult<BCiGalleryMediaArticleItemOTO> getGalleryMediaArticleItemCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaArticleItem(galleryTestParameter.getArticleId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleViewException());

		if (getGalleryMediaArticleItemCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaArticleItemOTO galleryMediaArticleItemOTO = getGalleryMediaArticleItemCallResult.getResult();

		BCigdChangedArticleITO changedArticleITO = new BCcgdChangedArticleITO();
		changedArticleITO.setArticleId(galleryMediaArticleItemOTO.getArticleId());
		changedArticleITO.setArticleText("modified gallery media article text");
		changedArticleITO.setChangeTimestamp(galleryMediaArticleItemOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> {
					galleryFacade.modifyGalleryMediaArticle(changedArticleITO);
					return null;
				},
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleModificationException());
	}

	/**
	 * {@link BCiGalleryFacade#deleteGalleryMediaArticle(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteGalleryMediaArticle() {

		BCiMethodCallResult<BCiGalleryMediaArticleItemOTO> getGalleryMediaArticleItemCallResult = BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaArticleItem(galleryTestParameter.getArticleId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleViewException());

		if (getGalleryMediaArticleItemCallResult.isTestSkipped()) {
			return;
		}

		BCiGalleryMediaArticleItemOTO galleryMediaArticleItemOTO = getGalleryMediaArticleItemCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					galleryFacade.deleteGalleryMediaArticle(
							galleryMediaArticleItemOTO.getArticleId(),
							galleryMediaArticleItemOTO.getChangeTimestamp());
					return null;
				},
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleDeletionException());
	}

	/**
	 * {@link BCiGalleryFacade#likeGalleryMediaArticle(BCcDataId)}
	 */
	@Test
	public void testLikeGalleryMediaArticle() {

		BCsAssert.assertMethodCall(() -> {
			galleryFacade.likeGalleryMediaArticle(galleryTestParameter.getArticleId());
			return null;
		}, galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleLikingException());

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaComplaintEmail(BCcDataId)}
	 */
	@Test
	public void testGetGalleryMediaComplaintEmail() {

		BCsAssert.assertMethodCall(
				() ->
						galleryFacade.getGalleryMediaComplaintEmail(galleryTestParameter.getGalleryMediaId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaComplaintEmailException());

	}

	/**
	 * {@link BCiGalleryFacade#getGalleryMediaArticleComplaintEmail(BCcDataId)}
	 */
	@Test()
	public void testGetGalleryMediaArticleComplaintEmail() {

		BCsAssert.assertMethodCall(
				() -> galleryFacade.getGalleryMediaArticleComplaintEmail(galleryTestParameter.getArticleId()),
				galleryTestParameter.getExpectedExceptions().getExpectedGalleryMediaArticleComplaintEmailException());
	}

}
