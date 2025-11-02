package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCustomerInterestDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserKamDistrictKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiUserRoleOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdChangedCustomerInterestITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdChangedUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdNewCustomerInterestITO;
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
	 * Tests {@link BCiAdminFacade#getUserBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetUserBrowseView() {

		BCiAdminUserTestParameter adminUserTestParameter = adminFacadeTestParameter.getAdminUserTestParameter();

		testBrowseViewMethod(
				adminFacade::getUserBrowseView,
				null,
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME,
				adminUserTestParameter.getExpectedUserCount(),
				adminUserTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiAdminFacade#getUserBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetUserBrowseExportAsyncProcess() {

		BCiAdminUserTestParameter adminUserTestParameter = adminFacadeTestParameter.getAdminUserTestParameter();

		testBrowseExportAsyncMethod(
				adminFacade::getUserBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_USER_ITEM_OTO.class,
				adminUserTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiAdminFacade#getUserDetail}
	 */
	@Test
	public void testGetUserDetail() {

		BCiAdminUserTestParameter adminUserTestParameter = adminFacadeTestParameter.getAdminUserTestParameter();

		testViewDetailMethod(adminUserTestParameter.getUserId(), adminFacade::getUserDetail, adminUserTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiAdminFacade#modifyUser(BCiChangedUserITO)}
	 */
	@Test
	public void testModifyUser() {

		BCiUserDetailOTO userDetail;

		BCiMethodCallResult<BCiUserDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiUserDetailOTO userDetailOTO =
							adminFacade.getUserDetail(adminFacadeTestParameter.getAdminUserTestParameter().getUserId());
					return userDetailOTO;
				},
				adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		userDetail = methodCallResult.getResult();
		Assert.assertNotNull(userDetail);

		List<BCiUserRoleITO> userRoleList =
				adminFacadeTestParameter.getAdminUserTestParameter().getUserRoleListForModification();

		final BCigdChangedUserITO changedUser = new BCcgdChangedUserITO();

		changedUser.setChangeTimestamp(userDetail.getChangeTimestamp());
		changedUser.setUserId(userDetail.getUserId());
		changedUser.setUserRoleList(userRoleList);
		changedUser.setEmail(null);
		changedUser.setPhone(null);

		BCsAssert.assertMethodCall(
				(BCiMethodCall<Void>) () -> {
					adminFacade.modifyUser(changedUser);
					return null;
				},
				adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedModificationException());

		BCiUserDetailOTO modifiedUserDetail = adminFacade.getUserDetail(userDetail.getUserId());

		Assert.assertNotNull(modifiedUserDetail);

		List<BCiUserRoleOTO> modifiedUserRoleList = modifiedUserDetail.getUserRoleList();

		if (userRoleList != null) {
			Assert.assertNotNull(modifiedUserRoleList);
			Assert.assertEquals(modifiedUserRoleList.size(), userRoleList.size());
		}

	}

	/**
	 * Tests {@link BCiAdminFacade#getAvailableKamDistrictList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableKamDistrictList() {
		BCiAdminUserTestParameter adminUserTestParameter = adminFacadeTestParameter.getAdminUserTestParameter();
		if (adminUserTestParameter.getUserRoleId() == null) {
			return;
		}

		List<BCiUserKamDistrictKeyValueOTO> availableKamDistrictList = adminFacade.getAvailableKamDistrictList(
				adminUserTestParameter.getUserRoleId());

		Assert.assertNotNull(availableKamDistrictList);
		Assert.assertFalse(availableKamDistrictList.isEmpty());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerInterestBrowseView(BCiDataFilterITO)}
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
	 * Tests
	 * {@link BCiAdminFacade#getCustomerInterestBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerInterestBrowseExportAsyncProcess() {

		testBrowseExportAsyncMethod(
				(e) -> adminFacade.getCustomerInterestBrowseExportAsyncProcess(e),
				null,
				BCcgTOMetadata.ADMIN_CUSTOMER_INTEREST_ITEM_OTO.class,
				adminFacadeTestParameter.getAdminCustomerInterestTestParameter().getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiAdminFacade#getCustomerInterestDetail}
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
	 * Tests
	 * {@link BCiAdminFacade#getUserLoginStatisticsReportAsyncProcess(BCiUserLoginStatisticsReportFilterITO)}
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
		userLoginStatisticsDataITO.setUserRole(BCnUserRole.NATIONAL_KEY_ACCOUNT_MANAGER);

		assertDataGenerationAsyncMethodCall(
				() -> adminFacade.getUserLoginStatisticsReportAsyncProcess(userLoginStatisticsDataITO),
				this.adminFacadeTestParameter.getAdminUserTestParameter().getExpectedExceptions().getExpectedAdminUserReportGenerationExceptionClass());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.adminFacadeTestParameter;
	}

}
