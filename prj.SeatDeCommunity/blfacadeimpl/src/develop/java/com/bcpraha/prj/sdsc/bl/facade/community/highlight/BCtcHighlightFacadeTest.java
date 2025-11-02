package com.bcpraha.prj.sdsc.bl.facade.community.highlight;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.community.BCiHighlightFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCiHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdChangedHighlightITO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCigdHighlightITO;

/**
 * <p>
 * Title: {@link BCtcHighlightFacadeTest}
 * </p>
 * <p>
 * Description: test case for the highlight facade.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/5/2019 12:26 PM
 */
public class BCtcHighlightFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiHighlightTestParameter highlightTestParameter;

	@Autowired
	private BCiHighlightFacade highlightFacade;

	/**
	 * Constructs {@link BCtcHighlightFacadeTest}
	 *
	 * @param aHighlightTestParameter highlight test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcHighlightFacadeTest(
			BCiHighlightTestParameter aHighlightTestParameter) {
		super();
		highlightTestParameter = aHighlightTestParameter;
	}

	/**
	 * Data provider method.
	 *
	 * @return list of data to test.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// 0.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null)
		));

		// 1.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// 2.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// 3.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// 4.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// 5.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// 6.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)
		));

		// 7.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.UNREGISTERED_SALESMAN_TOMEK,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)
		));

		// 9.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_SALESMAN,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 10.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK_SALESMAN,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 11.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 12.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createHighlightId(1000L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 13.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createHighlightId(1000L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 14.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createHighlightId(1000L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 15.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createHighlightId(1000L),
				1,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(null)
		));

		// 16.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createHighlightId(1000L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 17.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createHighlightId(1000L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		// 18.
		parameterBag.add(new BCcHighlightTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createHighlightId(1L),
				2,
				"New Highlight Title",
				"New Highlight Text",
				"New Highlight LinkUrl",
				true,
				1,
				new BCcHighlightExpectedExceptions(AccessDeniedException.class)
		));

		return parameterBag.getData();
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return highlightTestParameter;
	}

	/**
	 * {@link BCiHighlightFacade#getHighlightBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testHighlightBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(() -> {

						BCigdExportDataFilterITO<?> filter =
								BCsFilterUtils.createDefaultExportDataFilter(
										new String[] { BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.TITLE },
										null);

						BCiHighlightBrowseViewOTO highlightBrowseViewOTO = highlightFacade.getHighlightBrowseView(filter);
						return highlightBrowseViewOTO;

					}, highlightTestParameter.getExpectedHighlightCount());

					return null;
				},
				highlightTestParameter.getExpectedExceptions().getExpectedHighlightListViewException());
	}

	/**
	 * {@link BCiHighlightFacade#getHighlightBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetHighlightBrowseExportAsyncProcess() {

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.COMMUNITY_HIGHLIGHT_HIGHLIGHT_ITEM_OTO.TEXT },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> highlightFacade.getHighlightBrowseExportAsyncProcess(filter),
				highlightTestParameter.getExpectedExceptions().getExpectedHighlightListExportException());
	}

	/**
	 * {@link BCiHighlightFacade#getHighlightConfiguration(BCcDataId)}
	 */
	@Test(enabled = false)
	/* HPTASK simon.kohout 19.03.2019 13:37 why? */
	public void testHighlightConfiguration() {

		BCsAssert.assertMethodCall(
				() -> highlightFacade.getHighlightConfiguration(highlightTestParameter.getHighlightId()),
				highlightTestParameter.getExpectedExceptions().getExpectedHighlightConfigurationViewException());
	}

	/**
	 * {@link BCiHighlightFacade#getHighlightConfigurationDataForNewHighlight()}
	 */
	@Test()
	public void testHighlightConfigurationDataForNewHighlight() {

		BCsAssert.assertMethodCall(
				() -> highlightFacade.getHighlightConfigurationDataForNewHighlight(),
				highlightTestParameter.getExpectedExceptions().getExpectedHighlightConfigurationDataForNewHighlightViewException());
	}

	/**
	 * {@link BCiHighlightFacade#createNewHighlight(BCiHighlightITO, BCiDocumentITO)}
	 *
	 * @throws Exception expected exception
	 */
	@Test
	public void testCreateHighlight() throws Exception {

		BCiDocumentITO imageITO = createImageDescriptor("exampleImageSmall.jpg");

		BCigdHighlightITO highlightITO = new BCcgdHighlightITO();
		highlightITO.setTitle(highlightTestParameter.getHighlightArticleTitle());
		highlightITO.setText(highlightTestParameter.getHighlightArticleText());
		highlightITO.setLinkUrl(highlightTestParameter.getHighlightLinkUrl());
		highlightITO.setActive(highlightTestParameter.getHighlightArticleStatus());
		highlightITO.setSortOrder(highlightTestParameter.getHighlightSortOrder());

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> highlightFacade.createNewHighlight(highlightITO, imageITO),
				highlightTestParameter.getExpectedExceptions().getExpectedHighlightCreationException()
		);

		if (!methodCallResult.isTestSkipped()) {
			BCiHighlightConfigurationOTO highlightConfigurationOTO = highlightFacade.getHighlightConfiguration(methodCallResult.getResult());
			Assert.assertNotNull(highlightConfigurationOTO);
		}
	}

	/**
	 * {@link BCiHighlightFacade#modifyHighlight(BCiChangedHighlightITO, BCiDocumentITO)}
	 *
	 * @throws Exception expected exceptions
	 */
	@Test
	public void testModifyHighlight() throws Exception {

		BCiMethodCallResult<BCiHighlightConfigurationOTO> methodCallResultGetConfiguration = BCsAssert.assertMethodCall(
				() -> {
					BCiHighlightConfigurationOTO highlightConfigurationOTO = highlightFacade.getHighlightConfiguration(highlightTestParameter.getHighlightId());
					return highlightConfigurationOTO;
				}, highlightTestParameter.getExpectedExceptions().getExpectedHighlightConfigurationViewException());

		if (methodCallResultGetConfiguration.isTestSkipped()) {
			return;
		}

		BCiDocumentITO imageITO = createImageDescriptor("exampleImageBig.jpg");
		BCiHighlightConfigurationOTO highlightConfigurationOTO = methodCallResultGetConfiguration.getResult();

		BCigdChangedHighlightITO changedHighlightITO = new BCcgdChangedHighlightITO();
		changedHighlightITO.setHighlightId(highlightConfigurationOTO.getHighlightId());
		changedHighlightITO.setTitle(highlightTestParameter.getHighlightArticleTitle());
		changedHighlightITO.setText(highlightTestParameter.getHighlightArticleText());
		changedHighlightITO.setLinkUrl(highlightTestParameter.getHighlightLinkUrl());
		changedHighlightITO.setActive(highlightTestParameter.getHighlightArticleStatus());
		changedHighlightITO.setSortOrder(highlightTestParameter.getHighlightSortOrder());
		changedHighlightITO.setChangeTimestamp(highlightConfigurationOTO.getChangeTimestamp());
		changedHighlightITO.setImageId(null);

		BCiMethodCallResult<BCcDataId> methodCallResultModification = BCsAssert.assertMethodCall(
				() -> {
					highlightFacade.modifyHighlight(changedHighlightITO, imageITO);
					return null;
				}, highlightTestParameter.getExpectedExceptions().getExpectedHighlightModificationException());

		if (!methodCallResultModification.isTestSkipped()) {
			BCiHighlightConfigurationOTO highlightConfigurationModifiedOTO = highlightFacade.getHighlightConfiguration(highlightTestParameter.getHighlightId());
			Assert.assertNotEquals(highlightConfigurationOTO.getImageId(), highlightConfigurationModifiedOTO.getImageId());
		}

	}

	/**
	 * {@link BCiHighlightFacade#deleteHighlight(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteHighlight() {

		BCiMethodCallResult<BCiHighlightConfigurationOTO> methodCallResultGetConfiguration = BCsAssert.assertMethodCall(
				() -> {
					BCiHighlightConfigurationOTO highlightConfigurationOTO = highlightFacade.getHighlightConfiguration(highlightTestParameter.getHighlightId());
					return highlightConfigurationOTO;
				}, highlightTestParameter.getExpectedExceptions().getExpectedHighlightConfigurationViewException());

		if (methodCallResultGetConfiguration.isTestSkipped()) {
			return;
		}

		BCiHighlightConfigurationOTO highlightConfigurationOTO = methodCallResultGetConfiguration.getResult();

		BCsAssert.assertMethodCall(
				() -> {
					highlightFacade.deleteHighlight(highlightConfigurationOTO.getHighlightId(), highlightConfigurationOTO.getChangeTimestamp());
					return null;
				}, highlightTestParameter.getExpectedExceptions().getExpectedHighlightDeletionException()
		);

		methodCallResultGetConfiguration = BCsAssert.assertMethodCall(
				() -> highlightFacade.getHighlightConfiguration(highlightTestParameter.getHighlightId()),
				BCxDataNotFoundException.class);
		Assert.assertTrue(methodCallResultGetConfiguration.isTestSkipped());
	}
}
