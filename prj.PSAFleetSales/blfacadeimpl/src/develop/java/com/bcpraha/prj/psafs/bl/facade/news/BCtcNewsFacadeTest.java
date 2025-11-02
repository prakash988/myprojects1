package com.bcpraha.prj.psafs.bl.facade.news;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdChangedNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCcgdNewNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiChangedNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCiNewsOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdChangedNewsITO;
import com.bcpraha.prj.psafs.bl.facade.to.news.BCigdNewNewsITO;

/**
 * <p>
 * Title: {@link BCtcNewsFacadeTest}
 * </p>
 * <p>
 * Description: News facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 5.2.2013 22:08:04
 */
public class BCtcNewsFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiNewsFacade newsFacade;

	private final BCiNewsTestParameter newsTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiNewsExpectedExceptions noExpectedExceptions = new BCcNewsExpectedExceptions(null);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				3,
				BCsFacadeTestUtils.createNewsId(2L),
				noExpectedExceptions));

		// [1]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				2,
				BCsFacadeTestUtils.createNewsId(1002L),
				noExpectedExceptions));

		// BACK OFFICE

		// [2]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				1,
				BCsFacadeTestUtils.createNewsId(1L),
				noExpectedExceptions));

		// [3]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				1,
				BCsFacadeTestUtils.createNewsId(1001L),
				noExpectedExceptions));

		// [4]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				1,
				BCsFacadeTestUtils.createNewsId(1L),
				new BCcNewsExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// HEAD of B2B

		// [5]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				1,
				BCsFacadeTestUtils.createNewsId(1L),
				noExpectedExceptions));

		// [6]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				1,
				BCsFacadeTestUtils.createNewsId(1001L),
				noExpectedExceptions));

		// B2B

		// [7]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				1,
				BCsFacadeTestUtils.createNewsId(1L),
				new BCcNewsExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [8]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				1,
				BCsFacadeTestUtils.createNewsId(1001L),
				new BCcNewsExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// KAM

		// [9]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.PFEIFFER_PEUGEOT,
				1,
				BCsFacadeTestUtils.createNewsId(1L),
				new BCcNewsExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [10]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				1,
				BCsFacadeTestUtils.createNewsId(1001L),
				new BCcNewsExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// CUSTOMER

		// [11]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				1,
				BCsFacadeTestUtils.createNewsId(1L),
				new BCcNewsExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// [12]
		parameterBag.add(new BCcNewsTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				1,
				BCsFacadeTestUtils.createNewsId(1001L),
				new BCcNewsExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcNewsFacadeTest}
	 *
	 * @param aNewsTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcNewsFacadeTest(BCiNewsTestParameter aNewsTestParameter) {
		super();
		newsTestParameter = aNewsTestParameter;
	}

	/**
	 * Tests {@link BCiNewsFacade#getNewsBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetNewsBrowseView() {

		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(() -> assertDataBrowseViewMethodCall(() -> {
			BCiNewsBrowseViewOTO newsBrowseViewOTO = newsFacade.getNewsBrowseView(dataFilterITO);
			Assert.assertNotNull(newsBrowseViewOTO);

			return newsBrowseViewOTO;

		}, newsTestParameter.getExpectedNewsCount()), newsTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiNewsFacade#getNewsBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetNewsBrowseExportAsyncProcess() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.NEWS_ID, BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.DESCRIPTION
			}, null);

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = newsFacade.getNewsBrowseExportAsyncProcess(filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, newsTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiNewsFacade#getNewsBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetNewsBrowseExport() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.NEWS_ID, BCcgTOMetadata.NEWS_NEWS_ITEM_OTO.DESCRIPTION
			}, null);

			assertDataGenerationMethodCall(() -> newsFacade.getNewsBrowseExport(filter));
		}, newsTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiNewsFacade#getNewsOverview()}
	 *
	 */
	@Test
	public void testGetNewsOverview() {

		BCiMethodCallResult<BCiNewsOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCiNewsOverviewOTO newsOverviewOTO = newsFacade.getNewsOverview();
			return newsOverviewOTO;
		}, newsTestParameter.getExpectedExceptions().getExpectedNewsOverviewViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiNewsOverviewOTO result = methodCallResult.getResult();

		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiNewsFacade#getNewsDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetNewsDetail() {

		final BCcDataId newsId = newsTestParameter.getNewsId();
		if (newsId == null) {
			return;
		}

		BCiMethodCallResult<BCiNewsDetailOTO> newsDetailResult = BCsAssert.assertMethodCall(() -> {
			BCiNewsDetailOTO newsDetailOTO = newsFacade.getNewsDetail(newsId);
			return newsDetailOTO;
		}, newsTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (newsDetailResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(newsDetailResult.getResult());
	}

	/**
	 * Tests {@link BCiNewsFacade#getNewsDetailForNewNews()}
	 *
	 */
	@Test
	public void testGetNewsDetailForNewNews() {

		BCiMethodCallResult<BCiNewsDetailOTO> newsDetailForNewNewsResult = BCsAssert.assertMethodCall(() -> {
			BCiNewsDetailOTO newsDetailOTO = newsFacade.getNewsDetailForNewNews();
			return newsDetailOTO;
		}, newsTestParameter.getExpectedExceptions().getExpectedCreationException());
		if (newsDetailForNewNewsResult.isTestSkipped()) {
			return;
		}

		BCiNewsDetailOTO newsDetailOTO = newsDetailForNewNewsResult.getResult();
		Assert.assertNotNull(newsDetailOTO);
	}

	/**
	 * Tests {@link BCiNewsFacade#createNews(BCiNewNewsITO)}
	 *
	 */
	@Test
	public void testCreateNews() {

		BCiSessionUser sessionUser = getSessionUser();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCnUserRole> allowedUserRoleList = Collections.singletonList(BCnUserRole.MANAGEMENT);

		final BCigdNewNewsITO newNewsITO = new BCcgdNewNewsITO();
		newNewsITO.setTitle("Test");
		newNewsITO.setDescription("Test description");
		newNewsITO.setIsActive(true);
		newNewsITO.setValidSince(currentDate);
		newNewsITO.setValidUntil(BCsDateTimeUtils.add(currentDate, BCsDateTimeUtils.MILLISECONDS_PER_HOUR));
		newNewsITO.setDocumentId(null);
		newNewsITO.setAllowedUserRoleList(allowedUserRoleList);

		BCiMethodCallResult<BCcDataId> createNewsResult = BCsAssert.assertMethodCall(() -> {
			BCcDataId newsId = newsFacade.createNews(newNewsITO);
			return newsId;
		}, newsTestParameter.getExpectedExceptions().getExpectedCreationException());
		if (createNewsResult.isTestSkipped()) {
			return;
		}

		BCcDataId newsId = createNewsResult.getResult();

		BCiNewsDetailOTO newsDetailOTO = newsFacade.getNewsDetail(newsId);
		Assert.assertNotNull(newsDetailOTO);

		Assert.assertEquals(newsDetailOTO.getTitle(), newNewsITO.getTitle());
		Assert.assertEquals(newsDetailOTO.getDescription(), newNewsITO.getDescription());
		Assert.assertEquals(newsDetailOTO.getIsActive(), newNewsITO.getIsActive());
		Assert.assertEquals(
				newsDetailOTO.getValidSince(),
				BCsDateTimeUtils.resolveStartOfDay(newNewsITO.getValidSince(), sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale()));
		Assert.assertEquals(
				newsDetailOTO.getValidUntil(),
				BCsDateTimeUtils.resolveEndOfDay(newNewsITO.getValidUntil(), sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale()));
		Assert.assertEquals(newsDetailOTO.getDocument() == null ? null : newsDetailOTO.getDocument().getId(), newNewsITO.getDocumentId());
		BCsAssert.assertListsEqual(newNewsITO.getAllowedUserRoleList(), newsDetailOTO.getAllowedUserRoleList());
	}

	/**
	 * Tests {@link BCiNewsFacade#modifyNews(BCiChangedNewsITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testModifyNews() throws Exception {

		BCcDataId newsId = newsTestParameter.getNewsId();
		if (newsId == null || newsTestParameter.getExpectedExceptions().getExpectedViewDetailException() != null) {
			return;
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiNewsDetailOTO newsDetailOTO = newsFacade.getNewsDetail(newsId);
		Assert.assertNotNull(newsDetailOTO);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcDataId documentId = generateAndUploadDocument(100);
		List<BCnUserRole> allowedUserRoleList = Collections.singletonList(BCnUserRole.MANAGEMENT);

		final BCigdChangedNewsITO changedNewsITO = new BCcgdChangedNewsITO();
		changedNewsITO.setNewsId(newsId);
		changedNewsITO.setTitle("Test #2");
		changedNewsITO.setDescription("Test description #2");
		changedNewsITO.setIsActive(true);
		changedNewsITO.setValidSince(currentDate);
		changedNewsITO.setValidUntil(BCsDateTimeUtils.add(currentDate, BCsDateTimeUtils.MILLISECONDS_PER_HOUR));
		changedNewsITO.setDocumentId(documentId);
		changedNewsITO.setAllowedUserRoleList(allowedUserRoleList);
		changedNewsITO.setChangeTimestamp(newsDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyNewsResult = BCsAssert.assertMethodCall(
				() -> newsFacade.modifyNews(changedNewsITO),
				newsTestParameter.getExpectedExceptions().getExpectedModificationException());
		if (modifyNewsResult.isTestSkipped()) {
			return;
		}
		documentId = generateAndUploadDocument(100);
		changedNewsITO.setDocumentId(documentId);
		modifyNewsResult = BCsAssert.assertMethodCall(
				() -> newsFacade.modifyNews(changedNewsITO),
				newsTestParameter.getExpectedExceptions().getExpectedModificationException());
		if (modifyNewsResult.isTestSkipped()) {
			return;
		}

		newsDetailOTO = newsFacade.getNewsDetail(newsId);
		Assert.assertNotNull(newsDetailOTO);

		Assert.assertEquals(newsDetailOTO.getTitle(), changedNewsITO.getTitle());
		Assert.assertEquals(newsDetailOTO.getDescription(), changedNewsITO.getDescription());
		Assert.assertEquals(newsDetailOTO.getIsActive(), changedNewsITO.getIsActive());
		Assert.assertEquals(
				newsDetailOTO.getValidSince(),
				BCsDateTimeUtils.resolveStartOfDay(
						changedNewsITO.getValidSince(),
						sessionUser.getCurrentTimeZone(),
						sessionUser.getCurrentLocale()));
		Assert.assertEquals(
				newsDetailOTO.getValidUntil(),
				BCsDateTimeUtils.resolveEndOfDay(changedNewsITO.getValidUntil(), sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale()));
		Assert.assertEquals(newsDetailOTO.getDocument() == null ? null : newsDetailOTO.getDocument().getId(), changedNewsITO.getDocumentId());
		BCsAssert.assertListsEqual(newsDetailOTO.getAllowedUserRoleList(), changedNewsITO.getAllowedUserRoleList());
	}

	/**
	 * Tests {@link BCiNewsFacade#deleteNews(BCcDataId)}
	 *
	 */
	@Test
	public void testDeleteNews() {

		final BCcDataId newsId = newsTestParameter.getNewsId();
		if (newsId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteNewsResult = BCsAssert.assertMethodCall(() -> {
			newsFacade.deleteNews(newsId);
			return null;
		}, newsTestParameter.getExpectedExceptions().getExpectedDeletionException());
		if (deleteNewsResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiNewsDetailOTO newsDetailOTO = newsFacade.getNewsDetail(newsId);
			return newsDetailOTO;
		}, BCxDataNotFoundException.class);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return newsTestParameter;
	}

}
