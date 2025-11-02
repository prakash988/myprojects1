package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCigdExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCcgdUserAccountGroupCreationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiAdministrationConsoleOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCiUserAccountGroupCreationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.BCigdUserAccountGroupCreationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.forum.BCiForumTopicArticleReportDataTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.admin.mail.BCiMailingListItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;

/**
 * <p>
 * Title: {@link BCtcAdminFacadeTest}
 * </p>
 * <p>
 * Description: Admin facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:52
 */
public class BCtcAdminFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiAdminFacade adminFacade;

	private final BCiAdminFacadeTestParameter testParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 * @throws Exception ...
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() throws Exception {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		Date filterStartDate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2016-10-01");
		Date filterEndDate = BCsDateTimeUtils.parseDateStringInDefaultFormat("2016-10-04");
		List<BCnWidgetType> expectedMailingListWidgetList = Stream.of(BCnWidgetType.MAILING_LIST).collect(Collectors.toList());

		// [0]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(3L),
						BCsFacadeTestUtils.createSalesmanId(97001L),
						BCsFacadeTestUtils.createSalesmanId(97005L),
						4,
						new BCcUserAccountGroupExpectedExceptions(null)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(null)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(null)),
				new BCcCustomWidgetTestParameter(
						new BCcCustomWidgetExpectedExceptions(null)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						1,
						expectedMailingListWidgetList,
						BCsCommonConsts.IS_MAILING_LIST_ENABLED
								? new BCcMailingListExpectedExceptions(null)
								: new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		//[1]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [2]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [3]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [4]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [5]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate, new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [6]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [7]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [8]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate, new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [9]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [10]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(null)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(null)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(null)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [11]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(null)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [12]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate, new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [13]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate, new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		// [14]
		parameterBag.add(new BCcAdminFacadeTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				new BCcUserAccountGroupTestParameter(
						BCsFacadeTestUtils.createUserAccountGroupId(1L),
						null,
						null,
						0,
						new BCcUserAccountGroupExpectedExceptions(AccessDeniedException.class)),
				new BCcAdminConsoleTestParameter(
						new BCcAdminConsoleExpectedExceptions(AccessDeniedException.class)),
				new BCcForumTopicArticleReportTestParameter(
						filterStartDate,
						filterEndDate,
						new BCcForumTopicArticleReportExpectedExceptions(AccessDeniedException.class)),
				new BCcCustomWidgetTestParameter(new BCcCustomWidgetExpectedExceptions(AccessDeniedException.class)),
				new BCcMailingListTestParameter(
						BCsFacadeTestUtils.createMailingListId(1000020L),
						BCsFacadeTestUtils.createMailingListItemId(1000340L),
						"test@email.cz",
						0,
						expectedMailingListWidgetList,
						new BCcMailingListExpectedExceptions(AccessDeniedException.class))));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcAdminFacadeTest}
	 *
	 * @param aTestParameter the activity test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcAdminFacadeTest(BCiAdminFacadeTestParameter aTestParameter) {
		super();
		testParameter = aTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return testParameter;
	}

	/**
	 * Test {@link BCiAdminFacade#getUserAccountGroupBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetUserAccountGroupBrowseView() {

		BCiUserAccountGroupTestParameter userAccountGroupTestParameter = testParameter.getUserAccountGroupTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
			assertDataBrowseViewMethodCall(() -> {
				BCiUserAccountGroupBrowseViewOTO userAccountGroupBrowseViewOTO = adminFacade.getUserAccountGroupBrowseView(dataFilterITO);
				return userAccountGroupBrowseViewOTO;
			}, userAccountGroupTestParameter.getExpectedUserAccountGroupCount());
			return null;
		}, userAccountGroupTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Test {@link BCiAdminFacade#getUserAccountGroupBrowseExportAsyncProcess(BCiExportDataFilterITO)}  getUserAccountGroupBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetUserAccountGroupBrowseExportAsyncProcess() {

		BCiUserAccountGroupTestParameter userAccountGroupTestParameter = testParameter.getUserAccountGroupTestParameter();

		BCigdExportDataFilterITO<?> filter =
				BCsFilterUtils.createDefaultExportDataFilter(
						new String[] { BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.USER_ACCOUNT_GROUP_ID },
						null);

		assertDataGenerationAsyncMethodCall(
				() -> adminFacade.getUserAccountGroupBrowseExportAsyncProcess(filter),
				userAccountGroupTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Test {@link BCiAdminFacade#getUserAccountCreationAsyncProcess(BCiUserAccountGroupCreationDataITO)}
	 */
	@Test
	public void testGetUserAccountCreationAsyncProcess() {

		BCiUserAccountGroupTestParameter userAccountGroupTestParameter = testParameter.getUserAccountGroupTestParameter();

		BCigdUserAccountGroupCreationDataITO userAccountGroupCreationDataITO = new BCcgdUserAccountGroupCreationDataITO();
		userAccountGroupCreationDataITO.setMasterSalesmanId(userAccountGroupTestParameter.getMasterUserId());
		userAccountGroupCreationDataITO.setSlaveSalesmanId(userAccountGroupTestParameter.getSlaveUserId());

		assertAsyncProcessMethodCall(
				() -> adminFacade.getUserAccountCreationAsyncProcess(userAccountGroupCreationDataITO),
				BCcDataId.class,
				userAccountGroupTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Test {@link BCiAdminFacade#getUserAccountDeletionAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetUserAccountDeletionAsyncProcess() {

		BCiUserAccountGroupTestParameter userAccountGroupTestParameter = testParameter.getUserAccountGroupTestParameter();

		BCsAssert.assertMethodCall(
				() -> adminFacade.getUserAccountDeletionAsyncProcess(userAccountGroupTestParameter.getUserAccountGroupId()),
				userAccountGroupTestParameter.getExpectedExceptions().getExpectedDeletionException());
	}

	/**
	 * Test {@link BCiAdminFacade#getUserAccountGroupCreationAvailableSalesmanList(String, Boolean)}
	 */
	@Test
	public void testGetUserAccountGroupCreationAvailableSalesmanList() {

		BCiUserAccountGroupTestParameter userAccountGroupTestParameter = testParameter.getUserAccountGroupTestParameter();

		BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> userAccountGroupCreationAvailableSalesmanList = adminFacade.getUserAccountGroupCreationAvailableSalesmanList(
							null, true);
					return userAccountGroupCreationAvailableSalesmanList;
				},
				userAccountGroupTestParameter.getExpectedExceptions().getExpectedUserAccountGroupCreationAvailableSalesmanListException());
	}

	/**
	 * Test {@link BCiAdminFacade#getAdministrationConsole()}
	 */
	@Test
	public void testGetAdminConsole() {

		BCiAdminConsoleTestParameter adminConsoleTestParameter = testParameter.getAdminConsoleTestParameter();

		BCiMethodCallResult<BCiAdministrationConsoleOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.getAdministrationConsole(),
				adminConsoleTestParameter.getExpectedExceptions().getExpectedAdminConsoleViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiAdministrationConsoleOTO administrationConsoleOTO = methodCallResult.getResult();
		Assert.assertNotNull(administrationConsoleOTO);
		Assert.assertNotNull(administrationConsoleOTO.getServerInfo());
	}

	/**
	 * Test
	 * {@link BCiAdminFacade#getForumTopicArticleReportAsyncProcess(BCcDataId, Date, Date)}
	 */
	@Test
	public void testGetForumTopicArticleReportAsyncProcess() {

		BCiForumTopicArticleReportTestParameter forumTopicArticleReportTestParameter = testParameter.getForumTopicArticleReportTestParameter();

//		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
//		calendar.set(2017, Calendar.SEPTEMBER, 4);
//		Date startDate = calendar.getTime();
//
//		calendar.add(Calendar.WEEK_OF_YEAR, 2);
//		Date endDate = calendar.getTime();

		assertDataGenerationAsyncMethodCall(
				() -> adminFacade.getForumTopicArticleReportAsyncProcess(
						null,
						forumTopicArticleReportTestParameter.getFilterStartDate(),
						forumTopicArticleReportTestParameter.getFilterEndDate()),
				forumTopicArticleReportTestParameter.getExpectedExceptions().getExpectedForumTopicArticleReportGenerationException());

//		BCcDocumentEO documentEO = getDaoManager().getResourceDAO().getDocument(reportId);
//
//		byte[] bytes = BCsCommonDaoUtils.decodeResourceBinaryData(documentEO.getResourceData());
//
//		Path file = Paths.get("C:\\Temp\\test_service.pdf");
//		Files.write(file, bytes);

	}

	/**
	 * Test {@link BCiAdminFacade#getForumTopicArticleReportData(java.util.Date, java.util.Date)}
	 */
	@Test
	public void testGetForumTopicArticleReportData() {

		BCiForumTopicArticleReportTestParameter forumTopicArticleReportTestParameter = testParameter.getForumTopicArticleReportTestParameter();

		BCiMethodCallResult<BCiForumTopicArticleReportDataTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.getForumTopicArticleReportData(
						forumTopicArticleReportTestParameter.getFilterStartDate(),
						forumTopicArticleReportTestParameter.getFilterEndDate()),
				forumTopicArticleReportTestParameter.getExpectedExceptions().getExpectedForumTopicArticleReportGenerationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiForumTopicArticleReportDataTO forumTopicArticleReportDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(forumTopicArticleReportDataOTO);
	}

	/**
	 * Test {@link BCiAdminFacade#modifyCommunityNotificationMailingListViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyCommunityNotificationMailingListViewConfiguration() {

		BCiMailingListTestParameter mailingListTestParameter = testParameter.getMailingListTestParameter();

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = adminFacade.modifyCommunityNotificationMailingListViewConfiguration(
						BCsTestViewConfigurationHelper.createMailingListViewConfiguration());
				return viewConfigurationOTO;
			}, mailingListTestParameter.getExpectedMailingListWidgetList());

			return null;

		}, mailingListTestParameter.getExpectedExceptions().getExpectedModifyCommunityNotificationMailingListViewConfigurationException());
	}

	/**
	 * Test {@link BCiAdminFacade#getMailingListBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetMailingListBrowseView() {
		BCiMailingListTestParameter mailingListTestParameter = testParameter.getMailingListTestParameter();

		testBrowseViewMethod(
				dataFilter -> adminFacade.getMailingListBrowseView(mailingListTestParameter.getMailingListId(), dataFilter),
				null,
				BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.EMAIL,
				mailingListTestParameter.getExpectedMailingListCount(),
				mailingListTestParameter.getExpectedExceptions());
	}

	/**
	 * Test {@link BCiAdminFacade#getMailingListBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetMailingListBrowseExportAsyncProcess() {
		BCiMailingListTestParameter mailingListTestParameter = testParameter.getMailingListTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> adminFacade.getMailingListBrowseExportAsyncProcess(mailingListTestParameter.getMailingListId(), dataFilter),
				null,
				BCcgTOMetadata.ADMIN_MAILING_LIST_FLAT_ITEM_OTO.class,
				mailingListTestParameter.getExpectedExceptions());
	}

	/**
	 * Test {@link BCiAdminFacade#createMailingListItem(BCcDataId, String)}
	 */
	@Test
	public void testCreateMailingListItem() {
		BCiMailingListTestParameter mailingListTestParameter = testParameter.getMailingListTestParameter();

		BCsAssert.assertMethodCall(
				() -> adminFacade.createMailingListItem(
						mailingListTestParameter.getMailingListId(),
						mailingListTestParameter.getEmail()),
				mailingListTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Test {@link BCiAdminFacade#modifyMailingListItem(BCcDataId, String, Long)}
	 */
	@Test
	public void testModifyMailingListItem() {
		BCiMailingListTestParameter mailingListTestParameter = testParameter.getMailingListTestParameter();

		BCiMethodCallResult<BCiMailingListBrowseViewOTO> result = BCsAssert.assertMethodCall
				(
						() -> adminFacade.getMailingListBrowseView(mailingListTestParameter.getMailingListId(), null),
						mailingListTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiMailingListItemOTO> mailingListItemOTOlist = result.getResult().getData();
		BCiMailingListItemOTO mailingListItemOTO = mailingListItemOTOlist.stream()
				.filter(item -> item.getMailingListItemId().equals(mailingListTestParameter.getMailingListItemId()))
				.findFirst()
				.orElseThrow(() -> new NoSuchElementException(
						"No item with the specified ID: " + mailingListTestParameter.getMailingListItemId() + " was found."));

		BCiMethodCallResult<Void> modifyMethodCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.modifyMailingListItem(
						mailingListTestParameter.getMailingListItemId(),
						mailingListTestParameter.getEmail(),
						mailingListItemOTO.getChangeTimestamp()),
				mailingListTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiMailingListBrowseViewOTO mailingListBrowseView = adminFacade.getMailingListBrowseView(
				mailingListTestParameter.getMailingListId(),
				null);

		BCiMailingListItemOTO modifiedMailingListItemOTO = mailingListBrowseView.getData().get(0);
		String newEmail = modifiedMailingListItemOTO.getEmail();
		Assert.assertEquals(newEmail, mailingListTestParameter.getEmail());
	}

	/**
	 * Test {@link BCiAdminFacade#deleteMailingListItem(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteMailingListItem() {
		BCiMailingListTestParameter mailingListTestParameter = testParameter.getMailingListTestParameter();

		BCiMethodCallResult<BCiMailingListBrowseViewOTO> result = BCsAssert.assertMethodCall
				(
						() -> adminFacade.getMailingListBrowseView(mailingListTestParameter.getMailingListId(), null),
						mailingListTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiMailingListItemOTO> mailingListItemOTOlist = result.getResult().getData();
		BCiMailingListItemOTO mailingListItemOTO = mailingListItemOTOlist.stream()
				.filter(item -> item.getMailingListItemId().equals(mailingListTestParameter.getMailingListItemId()))
				.findFirst()
				.orElseThrow(() -> new NoSuchElementException(
						"No item with the specified ID: " + mailingListTestParameter.getMailingListItemId() + " was found."));

		BCiMethodCallResult<Void> deleteMethodCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.deleteMailingListItem(mailingListTestParameter.getMailingListItemId(), mailingListItemOTO.getChangeTimestamp()),
				mailingListTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (deleteMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiMailingListBrowseViewOTO mailingListBrowseView = adminFacade.getMailingListBrowseView(
				mailingListTestParameter.getMailingListId(),
				null);

		Long totalCount = mailingListBrowseView.getTotalCount();
		Assert.assertEquals(totalCount, mailingListTestParameter.getExpectedMailingListCount() - 1);
	}

}
