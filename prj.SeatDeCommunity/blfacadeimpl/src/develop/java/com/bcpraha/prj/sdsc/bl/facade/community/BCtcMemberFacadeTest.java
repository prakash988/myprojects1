package com.bcpraha.prj.sdsc.bl.facade.community;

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

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCnEmailNotificationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsTestViewConfigurationHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCcMemberExpectedExceptions;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCcMemberTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTestParameter;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberListViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberSearchResultBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCiMemberViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.member.BCnMemberListType;

/**
 * <p>
 * Title: {@link BCtcMemberFacadeTest}
 * </p>
 * <p>
 * Description: Member facade test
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
 * @date 20.10.2016 22:15:03
 */
public class BCtcMemberFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiMemberFacade memberFacade;

	private final BCiMemberTestParameter memberTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnWidgetType> expectedMemberWidgetList = Stream.of(
				BCnWidgetType.SEARCH,
				BCnWidgetType.MEMBER_LIST,
				BCnWidgetType.ACTIVITY_LIST).collect(Collectors.toList());

		// [0]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				null,
				null,
				null,
				8,
				0,
				8,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(null)));

		// [1]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createMemberId(990012L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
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
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null)));

		// [2]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
						null,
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
						null,
						null)));

		// [3]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createMemberId(99003L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				null,
				null,
				null,
				8,
				0,
				8,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(null)));

		// [4]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(99001L),
				BCsFacadeTestUtils.createMemberId(10604L),
				BCsFacadeTestUtils.createMemberId(10604L),
				BCsFacadeTestUtils.createMemberId(10602L),
				"MA",
				8,
				0,
				0,
				3,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(null)));

		// [5]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(99001L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				"e",
				8,
				0,
				0,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [6]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				8,
				0,
				8,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class,
						null,
						null)));

		// [7]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				8,
				0,
				8,
				1,
				expectedMemberWidgetList, new BCcMemberExpectedExceptions(
				null,
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				null,
				null,
				null)));

		// [8]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10605L),
				null,
				null,
				null,
				null,
				8,
				0,
				8,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
						null,
						null,
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						null,
						null,
						null,
						null)));

		// [9]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createMemberId(1001L),
				BCsFacadeTestUtils.createMemberId(1002L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
						null,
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
						null)));

		// [10]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createMemberId(1001L),
				BCsFacadeTestUtils.createMemberId(1002L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(null)));

		// [11]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createMemberId(1002L),
				BCsFacadeTestUtils.createMemberId(1001L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(null)));

		// [12]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createMemberId(1000L),
				BCsFacadeTestUtils.createMemberId(1001L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(null)));

		// [13]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createMemberId(10601L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				1,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
						null,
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
						null,
						null)));

		// [14]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createMemberId(1003L),
				BCsFacadeTestUtils.createMemberId(1003L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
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
						null)));

		// [15]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createMemberId(1004L),
				BCsFacadeTestUtils.createMemberId(1004L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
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
						null)));

		// [16]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createMemberId(1005L),
				BCsFacadeTestUtils.createMemberId(1005L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(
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
						null)));

		// [17]
		parameterBag.add(new BCcMemberTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createMemberId(99003L),
				BCsFacadeTestUtils.createMemberId(10601L),
				null,
				null,
				null,
				null,
				7,
				0,
				7,
				0,
				expectedMemberWidgetList,
				new BCcMemberExpectedExceptions(AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcMemberFacadeTest}
	 *
	 * @param aMemberTestParameter the forum test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcMemberFacadeTest(BCiMemberTestParameter aMemberTestParameter) {
		super();
		memberTestParameter = aMemberTestParameter;
	}

	/**
	 * Tests {@link BCiMemberFacade#getMemberListView()}
	 */
	@Test
	public void testGetMemberListView() {

		BCiMethodCallResult<BCiMemberListViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberListView(),
				memberTestParameter.getExpectedExceptions().getExpectedMemberListViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberListViewOTO memberListViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberListViewOTO);
	}

	/**
	 * Tests {@link BCiMemberFacade#getMemberBrowseView(BCnMemberListType, BCcDataId, Integer, Integer)}
	 */
	@Test
	public void testGetMemberBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(
							() -> {
								BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getMemberBrowseView(
										BCnMemberListType.ALL, null,
										null,
										null
								);
								Assert.assertNotNull(memberBrowseViewOTO);

								return memberBrowseViewOTO;
							},
							memberTestParameter.getExpectedMemberCount());

					return null;

				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberListViewException());
	}

	/**
	 * Tests {@link BCiMemberFacade#getLoggedInMemberBrowseView(Integer, Integer)}
	 */
	@Test
	public void testGetLoggedIdMemberBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(
							() -> {

								BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getLoggedInMemberBrowseView(
										null,
										null);
								Assert.assertNotNull(memberBrowseViewOTO);

								return memberBrowseViewOTO;
							},
							1);

					return null;

				},
				memberTestParameter.getExpectedExceptions().getExpectedLoggedInMemberListViewException());
	}

	/**
	 * Tests {@link BCiMemberFacade#getNewMemberBrowseView(Integer, Integer)}
	 */
	@Test
	public void testGetNewMemberBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(
							() -> {

								BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getNewMemberBrowseView(
										null,
										null);
								Assert.assertNotNull(memberBrowseViewOTO);

								return memberBrowseViewOTO;
							},
							memberTestParameter.getExpectedNewMemberCount());

					return null;

				},
				memberTestParameter.getExpectedExceptions().getExpectedNewMemberListViewException());
	}

	/**
	 * Tests {@link BCiMemberFacade#getMemberView(BCcDataId)}
	 */
	@Test
	public void testGetMemberView() {

		BCiMethodCallResult<BCiMemberViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberView(memberTestParameter.getMemberId()),
				memberTestParameter.getExpectedExceptions().getExpectedMemberViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberViewOTO memberViewOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberViewOTO);
	}

	/**
	 * Tests {@link BCiMemberFacade#getMemberDetail(BCcDataId)}
	 */
	@Test
	public void testGetMemberDetail() {

		BCcDataId memberId = memberTestParameter.getMemberId();
		if (memberId == null) {
			return;
		}

		BCiMethodCallResult<BCiMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberDetail(memberId),
				memberTestParameter.getExpectedExceptions().getExpectedMemberViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberDetailOTO memberDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberDetailOTO);
		/* At least the default image is there */
		Assert.assertNotNull(memberDetailOTO.getMemberImageId());
	}

	/**
	 * Tests
	 * {@link BCiMemberFacade#modifyMemberImage(BCcDataId, BCiDocumentITO, com.bcpraha.prj.sdsc.bl.facade.to.resource.BCiImageCropDataITO, Long)}
	 *
	 * @throws Exception exception
	 */
	@Test
	public void testModifyMemberImage() throws Exception {

		BCcDataId memberId = memberTestParameter.getMemberId();
		if (memberId == null) {
			return;
		}

		BCiMethodCallResult<BCiMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberDetail(memberId),
				memberTestParameter.getExpectedExceptions().getExpectedMemberViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberDetailOTO memberDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberDetailOTO);

		BCiDocumentITO imageITO = createImageDescriptor("exampleImageSmall.jpg");
		Long changeTimestamp = memberDetailOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> modifyCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.modifyMemberImage(memberId, imageITO, null, changeTimestamp);
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberImageModificationException());

		if (modifyCallResult.isTestSkipped()) {
			return;
		}

		memberDetailOTO = memberFacade.getMemberDetail(memberId);
		Assert.assertNotNull(memberDetailOTO);

		Assert.assertNotNull(memberDetailOTO.getMemberImageId());
	}

	/**
	 * Tests {@link BCiMemberFacade#modifyMemberHobbyDescription(BCcDataId, String, Long)}
	 */
	@Test
	public void testModifyMemberHobbyDescription() {

		BCcDataId memberId = memberTestParameter.getMemberId();
		if (memberId == null) {
			return;
		}

		BCiMethodCallResult<BCiMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberDetail(memberId),
				memberTestParameter.getExpectedExceptions().getExpectedMemberViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberDetailOTO memberDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberDetailOTO);

		String hobbyDescription = "test hobby";
		Long changeTimestamp = memberDetailOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> modifyCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.modifyMemberHobbyDescription(memberId, hobbyDescription, changeTimestamp);
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberHobbyDescriptionModificationException());

		if (modifyCallResult.isTestSkipped()) {
			return;
		}

		memberDetailOTO = memberFacade.getMemberDetail(memberId);
		Assert.assertNotNull(memberDetailOTO);

		Assert.assertEquals(memberDetailOTO.getHobbyDescription(), hobbyDescription);
	}

	/**
	 * Tests {@link BCiMemberFacade#modifyMemberSignature(BCcDataId, String, Long)}
	 */
	@Test
	public void testModifyMemberSignature() {

		BCcDataId memberId = memberTestParameter.getMemberId();
		if (memberId == null) {
			return;
		}

		BCiMethodCallResult<BCiMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberDetail(memberId),
				memberTestParameter.getExpectedExceptions().getExpectedMemberViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberDetailOTO memberDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberDetailOTO);

		String signature = memberDetailOTO.getDisplayName();
		Long changeTimestamp = memberDetailOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> modifyCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.modifyMemberSignature(memberId, signature, changeTimestamp);
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberSignatureModificationException());

		if (modifyCallResult.isTestSkipped()) {
			return;
		}

		memberDetailOTO = memberFacade.getMemberDetail(memberId);
		Assert.assertNotNull(memberDetailOTO);

		Assert.assertEquals(memberDetailOTO.getSignature(), signature);
	}

	/**
	 * Tests
	 * {@link BCiMemberFacade#modifyMemberEmailNotification(BCcDataId, BCnEmailNotificationType, Long)}
	 */
	@Test
	public void testModifyMemberEmailNotification() {

		BCcDataId memberId = memberTestParameter.getMemberId();
		if (memberId == null) {
			return;
		}

		BCiMethodCallResult<BCiMemberDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> memberFacade.getMemberDetail(memberId),
				memberTestParameter.getExpectedExceptions().getExpectedMemberViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberDetailOTO memberDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(memberDetailOTO);

		BCnEmailNotificationType emailNotificationType = BCnEmailNotificationType.WEEKLY;
		Long changeTimestamp = memberDetailOTO.getChangeTimestamp();

		BCiMethodCallResult<Void> modifyCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.modifyMemberEmailNotification(memberId, emailNotificationType, changeTimestamp);
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberEmailNotificationTypeModificationException());

		if (modifyCallResult.isTestSkipped()) {
			return;
		}

		memberDetailOTO = memberFacade.getMemberDetail(memberId);
		Assert.assertNotNull(memberDetailOTO);

		Assert.assertEquals(memberDetailOTO.getEmailNotificationType(), emailNotificationType);
	}

	/**
	 * Tests {@link BCiMemberFacade#getMemberBrowseView(BCnMemberListType, BCcDataId, Integer, Integer)}
	 */
	@Test
	public void testGetMemberContactBrowseView() {

		BCcDataId memberId = memberTestParameter.getMemberId();
		if (memberId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(
							() -> {
								BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getMemberBrowseView(
										BCnMemberListType.ALL_CONTACTS, memberId,
										null,
										null
								);
								Assert.assertNotNull(memberBrowseViewOTO);

								return memberBrowseViewOTO;
							},
							memberTestParameter.getExpectedMemberContactCount());

					return null;

				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberContactListViewException());
	}

	/**
	 * Tests {@link BCiMemberFacade#sendMemberContactRequest(BCcDataId, Long)}
	 */
	@Test
	public void testSendMemberContactRequest() {

		BCcDataId contactMemberId = memberTestParameter.getSendRequestContactMemberId();
		if (contactMemberId == null) {
			return;
		}

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiMemberDetailOTO memberDetailOTO = memberFacade.getMemberDetail(contactMemberId);
					memberFacade.sendMemberContactRequest(contactMemberId, memberDetailOTO.getChangeTimestamp());
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberContactRequestSendingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberViewOTO memberViewOTO = memberFacade.getMemberView(null);
		BCcDataId memberId = memberViewOTO.getMemberId();

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getMemberBrowseView(
				BCnMemberListType.ALL_CONTACTS, memberId,
				null,
				null
		);

		List<BCiMemberItemOTO> memberItemList = memberBrowseViewOTO.getData();
		BCiMemberItemOTO memberItemOTO = memberItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getMemberId(), contactMemberId))
				.findFirst()
				.orElse(null);
		Assert.assertNotNull(memberItemOTO);
		Assert.assertEquals(memberItemOTO.getMemberContactState(), BCnMemberContactState.OUTGOING_REQUEST);
	}

	/**
	 * Tests {@link BCiMemberFacade#acceptMemberContactRequest(BCcDataId, Long)}
	 */
	@Test
	public void testAcceptMemberContactRequest() {

		BCcDataId contactMemberId = memberTestParameter.getAcceptRequestContactMemberId();
		if (contactMemberId == null) {
			return;
		}

		BCiMemberViewOTO memberViewOTO = memberFacade.getMemberView(null);
		BCcDataId memberId = memberViewOTO.getMemberId();

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getMemberBrowseView(
				BCnMemberListType.ALL_CONTACTS, memberId,
				null,
				null
		);

		List<BCiMemberItemOTO> memberItemList = memberBrowseViewOTO.getData();
		BCiMemberItemOTO memberItemOTO = memberItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getMemberId(), contactMemberId))
				.findFirst()
				.orElse(null);
		Assert.assertNotNull(memberItemOTO);

		BCcDataId memberContactId = memberItemOTO.getMemberContactId();
		Long memberContactChangeTimestamp = memberItemOTO.getMemberContactChangeTimestamp();

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.acceptMemberContactRequest(memberContactId, memberContactChangeTimestamp);
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberContactRequestAcceptingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		memberBrowseViewOTO = memberFacade.getMemberBrowseView(
				BCnMemberListType.ALL_CONTACTS, memberId,
				null,
				null
		);

		memberItemList = memberBrowseViewOTO.getData();
		memberItemOTO = memberItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getMemberId(), contactMemberId))
				.findFirst()
				.orElse(null);
		Assert.assertNotNull(memberItemOTO);
		Assert.assertEquals(memberItemOTO.getMemberContactState(), BCnMemberContactState.ACCEPTED);
	}

	/**
	 * Tests {@link BCiMemberFacade#refuseMemberContactRequest(BCcDataId, Long)}
	 */
	@Test
	public void testRefuseMemberContactRequest() {

		BCcDataId contactMemberId = memberTestParameter.getRefuseRequestContactMemberId();
		if (contactMemberId == null) {
			return;
		}

		BCiMemberViewOTO memberViewOTO = memberFacade.getMemberView(null);
		BCcDataId memberId = memberViewOTO.getMemberId();

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getMemberBrowseView(
				BCnMemberListType.ALL_CONTACTS, memberId,
				null,
				null
		);

		List<BCiMemberItemOTO> memberItemList = memberBrowseViewOTO.getData();
		BCiMemberItemOTO memberItemOTO = memberItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getMemberId(), contactMemberId))
				.findFirst()
				.orElse(null);
		Assert.assertNotNull(memberItemOTO);

		BCcDataId memberContactId = memberItemOTO.getMemberContactId();
		Long memberContactChangeTimestamp = memberItemOTO.getMemberContactChangeTimestamp();

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.refuseMemberContactRequest(memberContactId, memberContactChangeTimestamp);
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberContactRequestRefusingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		memberBrowseViewOTO = memberFacade.getMemberBrowseView(
				BCnMemberListType.ALL_CONTACTS, memberId,
				null,
				null
		);

		memberItemList = memberBrowseViewOTO.getData();
		memberItemOTO = memberItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getMemberId(), contactMemberId))
				.findFirst()
				.orElse(null);
		Assert.assertNull(memberItemOTO);
	}

	/**
	 * Tests {@link BCiMemberFacade#deleteMemberContact(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteMemberContact() {

		BCcDataId contactMemberId = memberTestParameter.getDeleteContactMemberId();
		if (contactMemberId == null) {
			return;
		}

		BCiMemberDetailOTO memberDetailOTO = memberFacade.getMemberDetail(contactMemberId);

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					memberFacade.deleteMemberContact(contactMemberId, memberDetailOTO.getChangeTimestamp());
					return null;
				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberContactDeletionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiMemberViewOTO memberViewOTO = memberFacade.getMemberView(null);
		BCcDataId memberId = memberViewOTO.getMemberId();

		BCiMemberBrowseViewOTO memberBrowseViewOTO = memberFacade.getMemberBrowseView(
				BCnMemberListType.ALL_CONTACTS, memberId,
				null,
				null
		);

		List<BCiMemberItemOTO> memberItemList = memberBrowseViewOTO.getData();
		BCiMemberItemOTO memberItemOTO = memberItemList.stream()
				.filter(item -> BCsObjectUtils.objectsEqual(item.getMemberId(), contactMemberId))
				.findFirst()
				.orElse(null);
		Assert.assertNull(memberItemOTO);
	}

	/**
	 * Tests {@link BCiMemberFacade#deleteMemberContact(BCcDataId, Long)}
	 */
	@Test
	public void testGetMemberSearchResultBrowseView() {

		getDaoManager().getSystemDAO().initFullTextIndex();

		BCsAssert.assertMethodCall(
				() -> {
					assertDataBrowseViewMethodCall(
							() -> {
								BCiMemberSearchResultBrowseViewOTO memberSearchResultBrowseViewOTO = memberFacade.getMemberSearchResultBrowseView(
										memberTestParameter.getSearchPattern(),
										null,
										null);
								Assert.assertNotNull(memberSearchResultBrowseViewOTO);

								return memberSearchResultBrowseViewOTO;
							},
							memberTestParameter.getExpectedSearchResultMemberCount());

					return null;

				},
				memberTestParameter.getExpectedExceptions().getExpectedMemberSearchResultViewException());

	}

	/**
	 * Test {@link BCiMemberFacade#modifyMemberListViewConfiguration(BCiViewConfigurationOTO)}
	 */
	@Test
	public void testModifyMemberListViewConfiguration() {

		BCsAssert.assertMethodCall(() -> {

			assertViewConfigurationModificationMethodCall(() -> {
				BCiViewConfigurationOTO viewConfigurationOTO = memberFacade.modifyMemberListViewConfiguration(
						BCsTestViewConfigurationHelper.createMemberListViewConfiguration());
				return viewConfigurationOTO;
			}, memberTestParameter.getExpectedMemberWidgetList());

			return null;

		}, memberTestParameter.getExpectedExceptions().getExpectedModifyMemberListViewConfigurationException());

	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return memberTestParameter;
	}

}
