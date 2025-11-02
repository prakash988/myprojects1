package com.bcpraha.prj.psafs.bl.facade.admin;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.lib.customers.psade.sso.BCsPsaSsoCodecUtils;
import com.bcpraha.lib.customers.psade.sso.token.BCcPsaSsoToken;
import com.bcpraha.lib.customers.psade.sso.token.BCiPsaSsoToken;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCustomerContractConditionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiMandantUserInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCustomerContractConditionImportDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdNewUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCcgdUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCiUserLoginStatisticsReportFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.report.BCigdUserLoginStatisticsReportFilterITO;

/**
 * <p>
 * Title: {@link BCtcAdminFacadeTest}
 * </p>
 * <p>
 * Description: Admin facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 24.6.2013 15:23:52
 */
public class BCtcAdminFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiAdminFacade adminFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	private final BCiAdminFacadeTestParameter adminFacadeTestParameter;

	/**
	 * Constructs {@link BCtcAdminFacadeTest}
	 *
	 * @param aAdminFacadeTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsAdminFacadeTestParameterProvider.class)
	public BCtcAdminFacadeTest(BCiAdminFacadeTestParameter aAdminFacadeTestParameter) {
		super();
		adminFacadeTestParameter = aAdminFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiAdminFacade#changeUserPassword(BCcDataId, String)}
	 *
	 */
	@Test
	public void testChangeUserPassword() {

		final BCcDataId userId = adminFacadeTestParameter.getAdminUserTestParameter().getUserId();
		final String password = adminFacadeTestParameter.getAdminUserTestParameter().getUserPasswordForModification();

		BCsAssert.assertMethodCall(
				() -> adminFacade.changeUserPassword(userId, password),
				adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiAdminFacade#getUserBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetUserBrowseView() {

		BCsAssert.assertMethodCall(() -> {

			final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

			assertDataBrowseViewMethodCall(() -> {
				BCiUserBrowseViewOTO userBrowseViewOTO = adminFacade.getUserBrowseView(dataFilterITO);
				Assert.assertNotNull(userBrowseViewOTO);

				return userBrowseViewOTO;
			}, adminFacadeTestParameter.getAdminUserTestParameter().getExpectedUserCount());

		}, adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests {@link BCiAdminFacade#getUserBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetUserBrowseExport() {
		final BCiExportDataFilterITO<Object> userCondition = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.FIRST_NAME
		}, null);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> adminFacade.getUserBrowseExport(userCondition)),
				adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedBrowseExportException());

	}

	/**
	 * Tests {@link BCiAdminFacade#getUserBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetUserBrowseExportAsyncProcess() {
		final BCiExportDataFilterITO<Object> userCondition = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.FIRST_NAME
		}, null);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {
					String pId = adminFacade.getUserBrowseExportAsyncProcess(userCondition);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedBrowseExportException());

	}

	/**
	 * Tests {@link BCiAdminFacade#getUserDetail}
	 *
	 */
	@Test
	public void testGetUserDetail() {

		BCiMethodCallResult<BCiUserDetailOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCiUserDetailOTO userDetailOTO = adminFacade.getUserDetail(adminFacadeTestParameter.getAdminUserTestParameter().getUserId());
			return userDetailOTO;
		}, adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiUserDetailOTO userDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(userDetailOTO);

		List<BCnMandant> mandanList = adminFacadeTestParameter.getAdminUserTestParameter().getMandants();
		List<BCnMandant> ssoMandantList = new ArrayList<>();
		for (BCnMandant mandant : mandanList) {
			if (adminFacadeTestParameter.getAdminUserTestParameter().isUserExternal(mandant)) {
				ssoMandantList.add(mandant);
			}
		}

		List<BCiMandantUserInfoOTO> mandantUserList = userDetailOTO.getMandantUserList();
		for (BCiMandantUserInfoOTO mandantUserInfoOTO : mandantUserList) {
			BCnMandant mandant = mandantUserInfoOTO.getMandant();
			Assert.assertTrue(ssoMandantList.remove(mandant));
		}
		Assert.assertTrue(ssoMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiAdminFacade#createUser}
	 *
	 */
	@Test
	public void testCreateUser() {

		final BCigdNewUserITO newUserITO = new BCcgdNewUserITO();
		newUserITO.setEmail("john@doe.com");
		newUserITO.setFirstName("John");
		newUserITO.setLastName("Doe");
		newUserITO.setLoginName("JohnDoe");
		newUserITO.setPassword("password");

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCcDataId userId = adminFacade.createUser(newUserITO);
			return userId;
		}, adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId userId = methodCallResult.getResult();
		Assert.assertNotNull(userId);
	}

	/**
	 * Tests {@link BCiAdminFacade#mergeUsers(BCcDataId, BCcDataId)}
	 *
	 */
	@Test
	public void testMergeUsers() {

		BCsAssert.assertMethodCall(() -> {
			BCcDataId userId = adminFacadeTestParameter.getAdminUserTestParameter().getUserId();
			BCcDataId mergeUserId = adminFacadeTestParameter.getAdminUserTestParameter().getMergeUserId();
			// if (System.currentTimeMillis() % 2 == 0) {
			adminFacade.mergeUsers(userId, mergeUserId);
			// }
			// else {
			// adminFacade.mergeUsers(mergeUserId, userId);
			// }
		}, adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedAdminUserMergeExceptionClass());
	}

	/**
	 * Tests {@link BCiAdminFacade#getAvailableUserRoleList}
	 *
	 */
	@Test
	public void testGetAvailableUserRoleList() {

		final BCcDataId userId = adminFacadeTestParameter.getAdminUserTestParameter().getUserId();

		List<BCnMandant> mandants = adminFacadeTestParameter.getAdminUserTestParameter().getMandants();

		BCiExpectedExceptions noExpectedExceptions = new BCcExpectedExceptions(null);

		boolean isUserExternal = false;
		List<BCnMandant> mandantsForUser = adminFacadeTestParameter.getAdminUserTestParameter().getMandants();
		for (BCnMandant mandant : mandantsForUser) {
			if (adminFacadeTestParameter.getAdminUserTestParameter().isUserExternal(mandant)) {
				isUserExternal = true;
				break;
			}

		}

		// Test sso users
		for (final BCnMandant mandant : mandants) {
			BCiMethodCallResult<List<BCnUserRole>> methodCallResult = BCsAssert.assertMethodCall(() -> {
				List<BCnUserRole> userRoleList = adminFacade.getAvailableUserRoleList(mandant, userId);
				return userRoleList;
			}, noExpectedExceptions.getExpectedViewDetailException());

			if (methodCallResult.isTestSkipped()) {
				continue;
			}
			Boolean isUserExternalForMandant = adminFacadeTestParameter.getAdminUserTestParameter().isUserExternal(mandant);
			List<BCnUserRole> expectedUserRoles = Collections.emptyList();
			List<BCnUserRole> userRoles = methodCallResult.getResult();

			if (isUserExternalForMandant) {
				expectedUserRoles = adminFacadeTestParameter.getAdminUserTestParameter().getExternalUserRoles(mandant);
			}
			else if (!isUserExternal) {
				expectedUserRoles = adminFacadeTestParameter.getAdminUserTestParameter().getInternalUserRoles();
			}
			BCsAssert.assertListsEqual(userRoles, expectedUserRoles);

		}

	}

	// /**
	// * Tests {@link BCiAdminFacade#modifyUser(BCiChangedUserITO)}
	// *
	// * @throws Exception Exception
	// */
	// @Test
	// public void testModifyUser() throws Exception {
	//
	// BCiUserDetailOTO userDetail;
	//
	// BCiMethodCallResult<BCiUserDetailOTO> methodCallResult = BCsAssert.assertMethodCall(new
	// BCiMethodCall<BCiUserDetailOTO>() {
	//
	// @Override
	// public BCiUserDetailOTO execute() {
	// BCiUserDetailOTO userDetailOTO =
	// adminFacade.getUserDetail(adminTestParameter.getAdminUserTestParameter().getUserId());
	// return userDetailOTO;
	// }
	// },
	// adminTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedViewDetailException());
	//
	// if (methodCallResult.isTestSkipped()) {
	// return;
	// }
	//
	// userDetail = methodCallResult.getResult();
	// Assert.assertNotNull(userDetail);
	//
	// List<BCiUserSalesAreaITO> userSalesAreaList =
	// adminTestParameter.getAdminUserTestParameter().getSalesAreaListForModification();
	// List<BCiUserRoleITO> userRoleList =
	// adminTestParameter.getAdminUserTestParameter().getUserRoleForModification();
	//
	// final BCigdChangedUserITO changedUser = new BCcgdChangedUserITO();
	//
	// changedUser.setChangeTimestamp(userDetail.getChangeTimestamp());
	// changedUser.setUserId(userDetail.getUserId());
	// changedUser.setEmail(userDetail.getEmail());
	// changedUser.setFirstName(userDetail.getFirstName());
	// changedUser.setLastName(userDetail.getLastName());
	// changedUser.setLoginName(userDetail.getLoginName());
	//
	// changedUser.setUserRoleList(userRoleList);
	// changedUser.setUserSalesAreaList(userSalesAreaList);
	//
	// BCsAssert.assertMethodCall(new BCiMethodCall<Void>() {
	//
	// @Override
	// public Void execute() {
	// adminFacade.modifyUser(changedUser);
	// return null;
	// }
	// },
	// adminTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedModificationException());
	//
	// BCiUserDetailOTO modifiedUserDetail = adminFacade.getUserDetail(userDetail.getUserId());
	//
	// Assert.assertNotNull(modifiedUserDetail);
	//
	// List<BCiUserRoleOTO> modifiedUserRoleList = modifiedUserDetail.getUserRoleList();
	// List<BCiUserSalesAreaOTO> modifiedUserSalesAreaList =
	// modifiedUserDetail.getUserSalesAreaList();
	//
	// if (userRoleList != null) {
	// Assert.assertNotNull(modifiedUserRoleList);
	// Assert.assertEquals(modifiedUserRoleList.size(), userRoleList.size());
	//
	// for (BCiUserRoleITO userRole : userRoleList) {
	// boolean containsUserRole = false;
	// BCnMandant userRoleMandant = userRole.getMandant();
	// BCnUserRole userRoleDefinition = userRole.getUserRole();
	//
	// for (BCiUserRoleOTO modifiedUserRole : modifiedUserRoleList) {
	// if (userRoleMandant.equals(modifiedUserRole.getMandant()) &&
	// userRoleDefinition.equals(modifiedUserRole.getUserRole())) {
	// containsUserRole = true;
	// break;
	// }
	//
	// Assert.assertEquals(containsUserRole, true);
	// }
	//
	// }
	// }
	//
	// if (userSalesAreaList != null) {
	// Assert.assertNotNull(modifiedUserSalesAreaList);
	// Assert.assertEquals(modifiedUserSalesAreaList.size(), userSalesAreaList.size());
	//
	// for (BCiUserSalesAreaITO userSalesArea : userSalesAreaList) {
	//
	// boolean containsUserSalesArea = false;
	// BCnMandant userSalesAreaMandant = userSalesArea.getMandant();
	// BCcDataId userSalesAreaId = userSalesArea.getSalesAreaId();
	//
	// for (BCiUserSalesAreaOTO modifiedUserSalesArea : modifiedUserSalesAreaList) {
	//
	// BCiKeyValueOTO<BCcDataId, String> salesAreaKeyValue = modifiedUserSalesArea.getSalesArea();
	// Assert.assertNotNull(salesAreaKeyValue);
	//
	// if (userSalesAreaMandant.equals(modifiedUserSalesArea.getMandant()) &&
	// userSalesAreaId.equals(salesAreaKeyValue.getId())) {
	// containsUserSalesArea = true;
	// break;
	// }
	// }
	//
	// Assert.assertEquals(containsUserSalesArea, true);
	// }
	// }
	// }

	/**
	 * Tests {@link BCiAdminFacade#getVisibleUserRoleList}
	 */
	@Test
	public void testGetVisibleUserRoleList() {

		List<BCnUserRole> visibleUserRoleList = adminFacade.getVisibleUserRoleList();

		Assert.assertNotNull(visibleUserRoleList);
		Assert.assertFalse(visibleUserRoleList.isEmpty());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerInterestBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerInterestBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

					assertDataBrowseViewMethodCall(
							() -> adminFacade.getCustomerInterestBrowseView(dataFilterITO),
							adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedCustomerInterestCount());

				},
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerInterestBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerInterestBrowseExport() {

		final BCiExportDataFilterITO<Object> condition = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_BY_USER_NAME
		}, null);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> adminFacade.getCustomerInterestBrowseExport(condition)),
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedBrowseExportException());

	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#getCustomerInterestBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCustomerInterestBrowseExportAsyncProcess() {

		final BCiExportDataFilterITO<Object> condition = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.CREATED_BY_USER_NAME
		}, null);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {
					String pId = adminFacade.getCustomerInterestBrowseExportAsyncProcess(condition);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerInterestDetail}
	 *
	 */
	@Test
	public void testGetCustomerInterestDetail() {

		final BCcDataId customerInterestId = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getCustomerInterestId();
		if (customerInterestId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerInterestDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerInterestDetailOTO customerInterestDetail = adminFacade.getCustomerInterestDetail(customerInterestId);
					return customerInterestDetail;
				},
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInterestDetailOTO ciDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(ciDetailOTO);

		Assert.assertNotNull(ciDetailOTO.getCustomerInterestGroup());
		Assert.assertNotNull(ciDetailOTO.getCustomerInterestName());
		Assert.assertNotNull(ciDetailOTO.getCustomerInterestType());
	}

	/**
	 * Tests {@link BCiAdminFacade#createCustomerInterest}
	 *
	 */
	@Test
	public void testCreateCustomerInterest() {

		BCcDataId customerInterestGroupId = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getCustomerInterestGroupId();
		if (customerInterestGroupId == null) {
			return;
		}

		final BCigdNewCustomerInterestITO newCiITO = new BCcgdNewCustomerInterestITO();
		newCiITO.setActive(true);
		newCiITO.setCustomerInterestGroupId(customerInterestGroupId);
		newCiITO.setCustomerInterestNameList(Collections.singletonList("Name"));

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.createCustomerInterest(newCiITO),
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiAdminFacade#modifyCustomerInterest}
	 *
	 */
	@Test
	public void testModifyCustomerInterest() {

		BCcDataId customerInterestGroupId = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getCustomerInterestGroupId();
		final BCcDataId customerInterestIdForModification = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getCustomerInterestIdForModification();
		if (customerInterestGroupId == null || customerInterestIdForModification == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerInterestDetailOTO> detailCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerInterestDetailOTO customerInterestDetail = adminFacade.getCustomerInterestDetail(customerInterestIdForModification);
					return customerInterestDetail;
				},
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (detailCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInterestDetailOTO ciDetailOTO = detailCallResult.getResult();

		final BCigdChangedCustomerInterestITO changedCiITO = new BCcgdChangedCustomerInterestITO();
		changedCiITO.setActive(false);
		changedCiITO.setChangeTimestamp(ciDetailOTO.getChangeTimestamp());
		changedCiITO.setCustomerInterestGroupId(customerInterestGroupId);
		changedCiITO.setCustomerInterestId(customerInterestIdForModification);
		changedCiITO.setCustomerInterestName("ChangedName");

		BCiMethodCallResult<Void> modificationCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.modifyCustomerInterest(changedCiITO),
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (modificationCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInterestDetailOTO modifiedCiDetailOTO = adminFacade.getCustomerInterestDetail(customerInterestIdForModification);
		Assert.assertNotNull(modifiedCiDetailOTO);

		Assert.assertEquals(changedCiITO.isActive(), modifiedCiDetailOTO.isActive());
		Assert.assertEquals(changedCiITO.getCustomerInterestGroupId(), modifiedCiDetailOTO.getCustomerInterestGroup().getId());
		Assert.assertEquals(changedCiITO.getCustomerInterestName(), modifiedCiDetailOTO.getCustomerInterestName());
	}

	/**
	 * Tests {@link BCiAdminFacade#deleteCustomerInterest(BCcDataId)}
	 *
	 */
	@Test
	public void testDeleteCustomerInterest() {

		final BCcDataId customerInterestId = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getCustomerInterestIdForModification();
		if (customerInterestId == null) {
			return;
		}

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> adminFacade.deleteCustomerInterest(customerInterestId),
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions().getExpectedDeletionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiCustomerInterestDetailOTO ciDetailOTO = adminFacade.getCustomerInterestDetail(customerInterestId);
			return ciDetailOTO;
		}, BCxDataNotFoundException.class);
	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#getCustomerInterestGroupList(com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType)}
	 *
	 */
	@Test
	public void getCustomerInterestGroupList() {

		final BCnCustomerInterestType customerInterestType = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getCustomerInterestType();
		Integer expectedCustomerInterestGroupCount = adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedCustomerInterestGroupCount();
		if (customerInterestType == null || expectedCustomerInterestGroupCount == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> customerInterestGroupList = adminFacade.getCustomerInterestGroupList(
							customerInterestType);
					return customerInterestGroupList;
				},
				(Class<?>[]) null);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> result = methodCallResult.getResult();
		Assert.assertEquals(result.size(), expectedCustomerInterestGroupCount.intValue());
	}

	/**
	 * Tests {@link BCiAdminFacade#getUserBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetEssorExternalSystemLogBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

					assertDataBrowseViewMethodCall(
							() -> adminFacade.getEssorExportLogBrowseView(dataFilterITO),
							adminFacadeTestParameter.getAdminExternalSystemLogTestParameter().getExpectedExternalSystemLogCount());

				},
				adminFacadeTestParameter.getAdminExternalSystemLogTestParameter().getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#getUserLoginStatisticsReport(BCiUserLoginStatisticsReportFilterITO)}
	 *
	 */
	@Test
	public void testGetUserLoginStatisticsReport() {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date dateFrom = new Date(currentDate.getTime() - BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30);

		final BCigdUserLoginStatisticsReportFilterITO userLoginStatisticsDataITO = new BCcgdUserLoginStatisticsReportFilterITO();
		userLoginStatisticsDataITO.setOnlyActiveUsers(true);
		userLoginStatisticsDataITO.setAtLeastOneAction(false);
		userLoginStatisticsDataITO.setDateFrom(dateFrom);
		userLoginStatisticsDataITO.setDateTo(currentDate);
		userLoginStatisticsDataITO.setUserRole(BCnUserRole.KEY_ACCOUNT_MANAGER);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> {

					BCcDataId reportDataId = adminFacade.getUserLoginStatisticsReport(userLoginStatisticsDataITO);
					return reportDataId;
				}),
				this.adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedAdminUserReportGenerationExceptionClass());
	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#getUserLoginStatisticsReportAsyncProcess(BCiUserLoginStatisticsReportFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetUserLoginStatisticsReportAsyncProcess() {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		Date dateFrom = new Date(currentDate.getTime() - BCsDateTimeUtils.MILLISECONDS_PER_DAY * 30);

		final BCigdUserLoginStatisticsReportFilterITO userLoginStatisticsDataITO = new BCcgdUserLoginStatisticsReportFilterITO();
		userLoginStatisticsDataITO.setOnlyActiveUsers(true);
		userLoginStatisticsDataITO.setAtLeastOneAction(false);
		userLoginStatisticsDataITO.setDateFrom(dateFrom);
		userLoginStatisticsDataITO.setDateTo(currentDate);
		userLoginStatisticsDataITO.setUserRole(BCnUserRole.KEY_ACCOUNT_MANAGER);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {

					String pId = adminFacade.getUserLoginStatisticsReportAsyncProcess(userLoginStatisticsDataITO);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedAdminUserReportGenerationExceptionClass());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerContractConditionBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerContractConditionBrowseView() {

		BCiAdminCustomerContractConditionTestParameter adminCustomerContractConditionTestParameter = adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter();

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

					assertDataBrowseViewMethodCall(
							() -> adminFacade.getCustomerContractConditionBrowseView(dataFilterITO),
							adminCustomerContractConditionTestParameter.getExpectedCustomerContractConditionCount());

				},
				adminCustomerContractConditionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerContractConditionBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerContractConditionBrowseExport() {

		final BCiExportDataFilterITO<Object> condition = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.ADMIN_CUSTOMER_CONTRACT_CONDITION_ITEM_OTO.CAR_MODEL_SET_NAME
		}, null);

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> adminFacade.getCustomerContractConditionBrowseExport(condition)),
				adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerContractConditionDataExport(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerContractConditionDataExport() {

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> adminFacade.getCustomerContractConditionDataExport(adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getCustomerContractConditionId())),
				adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getExpectedExceptions().getExpectedGetCustomerContractConditionDataExportException());

	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#getCustomerContractConditionImportValidationReport(com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionImportDataITO)}
	 *
	 * @throws Exception e
	 */
	@Test
	public void testGetCustomerContractConditionImportValidationReport() throws Exception {

		final BCiCustomerContractConditionImportDataITO conditionImportDataITO = resolveConditionImportData();

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> {

					BCcDataId reportDataId = adminFacade.getCustomerContractConditionImportValidationReport(conditionImportDataITO);
					return reportDataId;
				}),
				this.adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getExpectedExceptions().getExpectedCustomerContractConditionValidationException());
	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#getCustomerContractConditionImportValidationReportAsyncProcess(com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerContractConditionImportDataITO)}
	 *
	 * @throws Exception e
	 */
	@Test(enabled = false)
	public void testGetCustomerContractConditionImportValidationReportAsyncProcess() throws Exception {

		final BCiCustomerContractConditionImportDataITO conditionImportDataITO = resolveConditionImportData();

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {

					String pId = adminFacade.getCustomerContractConditionImportValidationReportAsyncProcess(conditionImportDataITO);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getExpectedExceptions().getExpectedCustomerContractConditionValidationException());
	}

	/**
	 * Tests
	 * {@link BCiAdminFacade#importCustomerContractConditions(BCiCustomerContractConditionImportDataITO)}
	 *
	 * @throws Exception e
	 */
	@Test
	public void testImportCustomerContractConditions() throws Exception {

		if (!adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().testImportConditions()) {
			return;
		}

		final BCiCustomerContractConditionImportDataITO conditionImportDataITO = resolveConditionImportData();

		BCsAssert.assertMethodCall(
				() -> adminFacade.importCustomerContractConditions(conditionImportDataITO),
				this.adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getExpectedExceptions().getExpectedCustomerContractConditionImportException());
	}

	private BCiCustomerContractConditionImportDataITO resolveConditionImportData() throws IOException {

		BCiSessionUser sessionUser = getSessionUser();

		InputStream is = BCsStreamUtils.loadStream(
				null,
				adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter().getImportConditionFileName(),
				true);
		byte[] data = BCsStreamUtils.streamToByteArray(is);

		BCigdDocumentITO documentITO = new BCcgdDocumentITO();
		documentITO.setCreateDate(new Date());
		documentITO.setDocumentData(data);
		documentITO.setDocumentExtension("xlsx");
		documentITO.setDocumentName("contractConditions");
		documentITO.setTemporary(true);

		BCcDataId documentId = documentFacade.uploadDocument(documentITO);

		Calendar calendar = Calendar.getInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.set(Calendar.MONTH, Calendar.FEBRUARY);

		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		BCigdCustomerContractConditionImportDataITO conditionImportDataITO = new BCcgdCustomerContractConditionImportDataITO();
		conditionImportDataITO.setConditionStartDate(startDate);
		conditionImportDataITO.setConditionEndDate(endDate);
		conditionImportDataITO.setDocumentId(documentId);

		return conditionImportDataITO;
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerContractPeriodsToSplitCount(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerContractPeriodsToSplitCount() {

		BCiAdminCustomerContractConditionTestParameter adminCustomerContractConditionTestParameter = adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter();
		Integer expectedResult = adminCustomerContractConditionTestParameter.getExpectedPeriodsToSplitCount();
		if (expectedResult == null) {
			return;
		}

		BCiMethodCallResult<Integer> methodCallResult = BCsAssert.assertMethodCall(() -> {
			int count = adminFacade.getCustomerContractPeriodsToSplitCount(null);
			return count;
		}, adminCustomerContractConditionTestParameter.getExpectedExceptions().getExpectedCustomerContractPeriodsSplittingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Integer result = methodCallResult.getResult();
		Assert.assertNotNull(result);
		Assert.assertEquals(result, expectedResult);
	}

	/**
	 * Tests {@link BCiAdminFacade#splitCustomerContractPeriods(BCcDataId, BCnCustomerContractPeriodSplitStrategyType, String)}
	 *
	 */
	@Test
	public void testSplitCustomerContractPeriods() {

		BCiAdminCustomerContractConditionTestParameter adminCustomerContractConditionTestParameter = adminFacadeTestParameter.getAdminCustomerContractConditionTestParameter();
		BCiMethodCallResult<Void> splittingCallResult = BCsAssert.assertMethodCall(() -> adminFacade.splitCustomerContractPeriods(
				null,
				BCnCustomerContractPeriodSplitStrategyType.COPY_PREVIOUS_BETTER_MANUALLY_CHANGED_CONTRACT_CONDITIONS,
				null), adminCustomerContractConditionTestParameter.getExpectedExceptions().getExpectedCustomerContractPeriodsSplittingException());

		if (splittingCallResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<Integer> countCallResult = BCsAssert.assertMethodCall(() -> {
			int count = adminFacade.getCustomerContractPeriodsToSplitCount(null);
			return count;
		}, (Class<?>) null);

		Integer result = countCallResult.getResult();
		Assert.assertNotNull(result);
		Assert.assertEquals(result.intValue(), 0);
	}

	/**
	 * Generates SSO Token
	 */
	@Test(enabled = false)
	public void testGenerateSSOToken() {
		BCiPsaSsoToken token = new BCcPsaSsoToken(String.valueOf(System.currentTimeMillis()), "14", "137703F");
		String tokenString = BCsPsaSsoCodecUtils.generateTokenString(token, "G87Pea2T");
		System.out.println(tokenString);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.adminFacadeTestParameter;
	}

}
