package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCarModelFacade;
import com.bcpraha.prj.psafs.bl.facade.admin.BCsCarModelTestUtils;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdNewCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractPeriodOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdNewCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractAdvertisingSubsidyAssignmentType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCtcCustomerContractFacadeTest}
 * </p>
 * <p>
 * Description: Customer contract facade test implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 15. 1. 2014 10:42:26
 */
public class BCtcCustomerContractFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerContractFacade customerContractFacade;

	@Autowired
	private BCiCarModelFacade carModelFacade;

	private final BCiCustomerContractTestParameter customerContractTestParameter;

	/**
	 * Constructs {@link BCtcCustomerContractFacadeTest}
	 *
	 * @param aCustomerContractTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerContractFacadeTestParameterProvider.class)
	public BCtcCustomerContractFacadeTest(BCiCustomerContractTestParameter aCustomerContractTestParameter) {
		super();
		this.customerContractTestParameter = aCustomerContractTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerContractBrowseView() {

		BCigdGridConfigSortITO customerNameSortITO = new BCcgdGridConfigSortITO();
		customerNameSortITO.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_NAME);
		customerNameSortITO.setType(BCnSortType.ASC);

		final List<BCiGridConfigSortITO> sortList = new ArrayList<>();
		sortList.add(customerNameSortITO);

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(
							customerContractTestParameter.getCustomerContractFilterCondition(),
							sortList);

					assertDataBrowseViewMethodCall(
							() -> customerContractFacade.getCustomerContractBrowseView(dataFilterITO),
							customerContractTestParameter.getExpectedCustomerContractCount());
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getCustomerContractBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test(enabled = false)
	public void testGetCustomerContractBrowseExportAsyncProcess() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_CONTRACT_ID
			}, null);

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = customerContractFacade.getCustomerContractBrowseExportAsyncProcess(filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, customerContractTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractBrowseExport(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerContractBrowseExport() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_CONTRACT_ITEM_OTO.CUSTOMER_CONTRACT_ID
			}, null);

			assertDataGenerationMethodCall(() -> customerContractFacade.getCustomerContractBrowseExport(filter));

		}, customerContractTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#findCustomerContractOverviewUsers(BCnUserRole, String)}
	 */
	@Test
	public void testFindCustomerContractOverviewUsers() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> customerContractOverviewUsers = customerContractFacade.findCustomerContractOverviewUsers(
							customerContractTestParameter.getCustomerContractOverviewResponsibleUserRole(),
							null);
					return customerContractOverviewUsers;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractOverviewViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = methodCallResult.getResult();
		Assert.assertNotNull(userList);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getUserCustomerContractOverview(BCnUserRole, BCcDataId, boolean)}
	 */
	@Test
	public void testGetUserCustomerContractOverviewDefaultView() {

		BCiMethodCallResult<BCiCustomerContractOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractOverviewOTO customerContractOverviewOTO = customerContractFacade.getUserCustomerContractOverview(
							null,
							null,
							true);
					return customerContractOverviewOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractOverviewViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractOverviewOTO customerContractOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerContractOverviewOTO);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getUserCustomerContractOverview(BCnUserRole, BCcDataId, boolean)}
	 */
	@Test
	public void testGetUserCustomerContractOverview() {

		BCiMethodCallResult<BCiCustomerContractOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractOverviewOTO customerContractOverviewOTO = customerContractFacade.getUserCustomerContractOverview(
							customerContractTestParameter.getCustomerContractOverviewResponsibleUserRole(),
							customerContractTestParameter.getCustomerContractOverviewSalesAreaResponsibleUserId(),
							false);
					return customerContractOverviewOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractOverviewViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractOverviewOTO customerContractOverviewOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerContractOverviewOTO);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractData(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractData() {

		final BCcDataId customerId = customerContractTestParameter.getCustomerId();
		final BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();

		BCiMethodCallResult<BCiCustomerContractDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDataOTO customerContractDataOTO = customerContractFacade.getCustomerContractData(
							customerId,
							customerContractId);
					return customerContractDataOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractDataOTO customerContractDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerContractDataOTO);

		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerContractList = customerContractDataOTO.getAvailableCustomerContractList();
		BCiKeyValueOTO<BCcDataId, String> customerContractOTO = customerContractDataOTO.getCustomerContract();
		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractDataOTO.getCustomerContractDetail();

		if (availableCustomerContractList.isEmpty()) {
			Assert.assertNull(customerContractOTO);
		}
		else {
			Assert.assertNotNull(customerContractOTO);
		}
		Assert.assertNotNull(customerContractDetailOTO);

		if (customerContractId != null) {
			Assert.assertNotNull(customerContractOTO);
			Assert.assertEquals(customerContractOTO.getId(), customerContractId);

			Assert.assertNotNull(customerContractDetailOTO);
			Assert.assertEquals(customerContractDetailOTO.getCustomerContractId(), customerContractId);
		}
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractDetail() {

		final BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(customerContractId);
					return customerContractDetailOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractDetailOTO customerContractDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerContractDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCurrentCustomerContractDetail()}
	 */
	@Test
	public void testGetCurrentCustomerContractDetail() {

		BCiMethodCallResult<BCiCurrentCustomerContractDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCurrentCustomerContractDetailOTO currentCustomerContractDetailOTO = customerContractFacade.getCurrentCustomerContractDetail();
					return currentCustomerContractDetailOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCurrentCustomerContractViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCurrentCustomerContractDetailOTO currentCustomerContractDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(currentCustomerContractDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getCustomerContractCarModelBonusForNewCarModel(BCcDataId, BCcDataId, BCcDataId, com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO, BCiCustomerContractAdvertisingSubsidyDataITO)}
	 */
	@Test
	public void testGetCustomerContractCarModelBonusForNewCarModel() {

		final BCcDataId customerContractPeriodId = customerContractTestParameter.getCustomerContractPeriodId();
		if (customerContractPeriodId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractBonusOTO> customerContractBonusResult = resolveCustomerContractBonusResult(
				customerContractPeriodId);

		if (customerContractBonusResult.isTestSkipped()) {
			return;
		}
		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractBonusResult.getResult();
		final BCcDataId customerContractConditionId = customerContractBonusOTO.getCustomerContractConditionId();

		final BCigdCustomerContractAdvertisingSubsidyDataITO customerContractAdvertisingSubsidyDataITO = new BCcgdCustomerContractAdvertisingSubsidyDataITO();
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidy(false);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyAssignmentType(null);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyType(null);
		customerContractAdvertisingSubsidyDataITO.setDealerNumberForCustomer(null);
		customerContractAdvertisingSubsidyDataITO.setGlobalAdvertisingSubsidy(null);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyList(null);

		BCiCarModelITO carModelITO = BCsCarModelTestUtils.fillCarModelITO(
				new BCcgdNewCarModelITO(),
				"test car model name",
				BCsFacadeTestUtils.createExternalCarLineId(1L),
				null,
				true,
				2019,
				null,
				carModelFacade);

		BCiMethodCallResult<BCiCustomerContractCarModelBonusOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = customerContractFacade.getCustomerContractCarModelBonusForNewCarModel(
							null,
							customerContractPeriodId,
							customerContractConditionId,
							carModelITO,
							customerContractAdvertisingSubsidyDataITO);
					return customerContractCarModelBonusOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractPeriodCarModelAddingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerContractCarModelBonusOTO);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractBonus(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractBonus() {

		final BCcDataId customerContractPeriodId = customerContractTestParameter.getCustomerContractPeriodId();
		if (customerContractPeriodId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractBonusOTO> customerContractBonusResult = resolveCustomerContractBonusResult(
				customerContractPeriodId);

		if (customerContractBonusResult.isTestSkipped()) {
			return;
		}
		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractBonusResult.getResult();
		Assert.assertNotNull(customerContractBonusOTO);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractBonusList(BCcDataId, BCcDataId...)}
	 */
	@Test
	public void testGetCustomerContractBonusList() {

		final BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCiMethodCallResult<List<BCiCustomerContractBonusOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiCustomerContractBonusOTO> customerContractBonusList = customerContractFacade.getCustomerContractBonusList(
							customerContractId);
					return customerContractBonusList;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		List<BCiCustomerContractBonusOTO> customerContractBonusList = methodCallResult.getResult();
		Assert.assertNotNull(customerContractBonusList);
	}

	/**
	 * Resolves the customer contract bonus result
	 *
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @return the customer contract bonus result
	 */
	private BCiMethodCallResult<BCiCustomerContractBonusOTO> resolveCustomerContractBonusResult(final BCcDataId aCustomerContractPeriodId) {

		BCiMethodCallResult<BCiCustomerContractBonusOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractFacade.getCustomerContractBonus(aCustomerContractPeriodId);
					return customerContractBonusOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractBonusVievingException());

		return methodCallResult;
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getCustomerContractDetailForNewCustomerContract(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractDetailForNewCustomerContract() {

		final BCcDataId customerId = customerContractTestParameter.getCustomerId();

		BCiMethodCallResult<BCiCustomerContractDetailOTO> customerContractDetailForCustomerContractResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDetailOTO newContactForModificationOTO = customerContractFacade.getCustomerContractDetailForNewCustomerContract(
							customerId);
					return newContactForModificationOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (customerContractDetailForCustomerContractResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractDetailOTO customerContactDetailOTO = customerContractDetailForCustomerContractResult.getResult();
		Assert.assertNotNull(customerContactDetailOTO);

		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContactDetailOTO.getContractBonus();
		Assert.assertNotNull(customerContractBonusOTO);

		BCnUserRole userRole = customerContractTestParameter.getUser().getUserRole();

		Assert.assertEquals(customerContactDetailOTO.getCustomerContractModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertNotEquals(customerContactDetailOTO.getCustomerContractDeletionPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getValidSinceModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getValidUntilModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getContractTypeModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getContractStateModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertNotEquals(customerContactDetailOTO.getContractExtensionTypeModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getResponsibleUserRoleModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getCommentModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		if (userRole.isDealerUserRole()) {
			Assert.assertEquals(customerContactDetailOTO.getInternalCommentModificationPermissionLevel(), BCnPermissionLevel.HIDDEN);
		}
		else {
			Assert.assertEquals(customerContactDetailOTO.getInternalCommentModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		}
		Assert.assertEquals(customerContactDetailOTO.getCertificateSubsidiariesFlagModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getCertificateEmployeeFlagModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		Assert.assertEquals(customerContactDetailOTO.getAppendixAFlagModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
		if (userRole.isDealerUserRole()) {
			Assert.assertEquals(customerContactDetailOTO.getAdvertisingSubsidyDataModificationPermissionLevel(), BCnPermissionLevel.HIDDEN);
		}
		else {
			if (BCnUserRole.B2B_SMALL_FLEET.equals(userRole)) {
				Assert.assertEquals(customerContactDetailOTO.getAdvertisingSubsidyDataModificationPermissionLevel(), BCnPermissionLevel.DISABLED);
			}
			else {
				Assert.assertEquals(customerContactDetailOTO.getAdvertisingSubsidyDataModificationPermissionLevel(), BCnPermissionLevel.ENABLED);
			}
		}

		Assert.assertNotNull(customerContractBonusOTO.getContractPeriod());
		Assert.assertNull(customerContractBonusOTO.getContractPeriod().getId());
		Assert.assertNull(customerContractBonusOTO.getCustomerContractConditionId());
		Assert.assertTrue(customerContractBonusOTO.getCarModelBonusList().isEmpty());
		Assert.assertEquals(customerContractBonusOTO.getAvailableContractPeriodList().size(), 1);
		Assert.assertFalse(customerContractBonusOTO.isAdvertisingSubsidySupported());
		Assert.assertFalse(customerContractBonusOTO.isActionCodeSupported());
		Assert.assertNull(customerContractBonusOTO.getMinimalNewContractPeriodDate());

	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getNewCustomerContractPeriodForModification(BCiCustomerContractBonusITO, BCiCustomerContractAdvertisingSubsidyDataITO)}
	 */
	@Test
	public void testGetNewCustomerContractPeriodForModification() {

		final BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractDetailOTO> customerContractDetailResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(customerContractId);
					return customerContractDetailOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerContractDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractDetailResult.getResult();
		Assert.assertNotNull(customerContractDetailOTO);

		/* Changed contract data */
		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractDetailOTO.getContractBonus();

		List<BCiCustomerContractBonusITO> contractBonusList = new ArrayList<>();

		List<BCiCustomerContractPeriodOTO> availableContractPeriodList = customerContractBonusOTO.getAvailableContractPeriodList();
		for (BCiCustomerContractPeriodOTO customerContractPeriodOTO : availableContractPeriodList) {

			if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodOTO.getCustomerContractPeriodModificationPermissionLevel())) {
				continue;
			}

			BCiCustomerContractBonusOTO modifiableCustomerContractBonusOTO = customerContractFacade.getCustomerContractBonus(
					customerContractPeriodOTO.getId());
			BCiCustomerContractBonusITO customerContractBonusITO = createCustomerContractBonus(modifiableCustomerContractBonusOTO);

			if (customerContractBonusITO.getNewContractPeriodStartDate() != null) {
				contractBonusList.add(customerContractBonusITO);
			}
		}

		for (BCiCustomerContractBonusITO customerContractBonusITO : contractBonusList) {

			System.out.println("newPeriod: " + customerContractBonusITO.getCustomerContractPeriodId());

			final BCiCustomerContractBonusITO newCustomerContractBonusITO = customerContractBonusITO;

			BCiMethodCallResult<BCiNewCustomerContractPeriodForModificationOTO> methodCallResult = BCsAssert.assertMethodCall(
					() -> {

						BCigdCustomerContractAdvertisingSubsidyDataITO customerContractAdvertisingSubsidyDataITO = new BCcgdCustomerContractAdvertisingSubsidyDataITO();
						customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidy(false);
						customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyAssignmentType(null);
						customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyType(null);
						customerContractAdvertisingSubsidyDataITO.setDealerNumberForCustomer(null);
						customerContractAdvertisingSubsidyDataITO.setGlobalAdvertisingSubsidy(null);
						customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyList(null);

						BCiNewCustomerContractPeriodForModificationOTO newCustomerContractPeriodForModificationOTO = customerContractFacade.getNewCustomerContractPeriodForModification(
								newCustomerContractBonusITO,
								customerContractAdvertisingSubsidyDataITO);
						return newCustomerContractPeriodForModificationOTO;
					},
					customerContractTestParameter.getExpectedExceptions().getExpectedModificationException());

			if (methodCallResult.isTestSkipped()) {
				return;
			}

			BCiNewCustomerContractPeriodForModificationOTO newCustomerContractPeriodForModificationOTO = methodCallResult.getResult();
			Assert.assertNotNull(newCustomerContractPeriodForModificationOTO);

			BCiCustomerContractBonusOTO newCustomerContractBonusOTO = newCustomerContractPeriodForModificationOTO.getCustomerContractBonus();
			Assert.assertNotNull(newCustomerContractBonusOTO);

			BCiCustomerContractBonusOTO affectedCustomerContractBonusOTO = newCustomerContractPeriodForModificationOTO.getAffectedCustomerContractBonus();
			Assert.assertNotNull(affectedCustomerContractBonusOTO);
		}

	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#createCustomerContract(com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractITO)}
	 */
	@Test
	public void testCreateCustomerContract() {

		final BCcDataId customerId = customerContractTestParameter.getCustomerId();

		BCiMethodCallResult<BCiCustomerContractDetailOTO> customerContractDetailForCustomerContractResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDetailOTO newContactForModificationOTO = customerContractFacade.getCustomerContractDetailForNewCustomerContract(
							customerId);
					return newContactForModificationOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (customerContractDetailForCustomerContractResult.isTestSkipped()) {
			return;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);

		int originalCustomerContractSize = customerEO.getCustomerContractCollection().size();

		BCiCustomerContractDetailOTO customerContractDetailForNewCustomerContractOTO = customerContractDetailForCustomerContractResult.getResult();

		Date validSince = customerContractTestParameter.getNewCustomerContractValidSince();
		Date validUntil = customerContractTestParameter.getNewCustomerContractValidUntil();
		BCcDataId contractTypeId = customerContractTestParameter.getCustomerContractTypeId();
		final boolean advertisingSubsidySupported = false;

		BCnUserRole userRole = customerContractTestParameter.getUser().getUserRole();

		List<BCiCustomerContractStateOTO> availableCustomerContractStateList = customerContractFacade.getAvailableCustomerContractStateList(
				null,
				null,
				null,
				customerId,
				null,
				validSince,
				validUntil,
				contractTypeId,
				advertisingSubsidySupported);
		BCiCustomerContractStateOTO customerContractStateOTO = availableCustomerContractStateList.get(0);
		for (BCiCustomerContractStateOTO customerContractState : availableCustomerContractStateList) {
			if (BCnCustomerContractState.APPLIED.equals(customerContractState.getContractState())) {
				customerContractStateOTO = customerContractState;
			}
		}
		List<BCnUserRole> availableResponsibleUserRoleList = customerContractStateOTO.getAvailableResponsibleUserRoleList();
		BCnUserRole responsibleUserRole = availableResponsibleUserRoleList.contains(userRole)
				? userRole
				: availableResponsibleUserRoleList.get(0);

		BCiCustomerContractBonusOTO contractBonusOTO = customerContractDetailForNewCustomerContractOTO.getContractBonus();
		List<BCiCustomerContractCarModelBonusOTO> originalCarModelBonusList = contractBonusOTO.getCarModelBonusList();
		List<BCiCustomerContractSpecialBonusOTO> originalCustomerContractSpecialBonusList = contractBonusOTO.getCustomerContractSpecialBonusList();

		/* New contract data */
		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = createCarModelBonusList(originalCarModelBonusList);
		List<BCcDataId> customerContractSpecialBonusList = createCustomerContractSpecialBonusList(originalCustomerContractSpecialBonusList);

		if (carModelBonusList.isEmpty()) {

			BCigdCustomerContractAdvertisingSubsidyDataITO customerContractAdvertisingSubsidyDataITO = new BCcgdCustomerContractAdvertisingSubsidyDataITO();
			customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidy(advertisingSubsidySupported);
			customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyAssignmentType(null);
			customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyType(null);
			customerContractAdvertisingSubsidyDataITO.setDealerNumberForCustomer(null);
			customerContractAdvertisingSubsidyDataITO.setGlobalAdvertisingSubsidy(null);
			customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyList(null);

			BCiCustomerContractValidationResultOTO contractAttributes = customerContractFacade.validateCustomerContractAttributes(
					null,
					customerId,
					null,
					validSince,
					validUntil,
					contractTypeId,
					null,
					customerContractStateOTO.getContractState(),
					customerContractAdvertisingSubsidyDataITO);

			if (!contractAttributes.isSuccess() && !contractAttributes.isCustomerContractBonusReloadNecessary()) {
				throw new IllegalStateException("The validation of customer contract attributes has failed: [" + contractAttributes.getMessage()
						+ "]!");
			}

			BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = contractAttributes.getCustomerContractBonus().getCarModelBonusList().get(
					0);
			BCcDataId customerContractConditionCarModelId = customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId();

			String actionCode;
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getActionCodeModificationPermissionLevel())) {
				actionCode = "TEST_ACTION_CODE";
			}
			else {
				actionCode = customerContractCarModelBonusOTO.getActionCode();
			}

			BigDecimal discount = new BigDecimal("10.0");
			BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
					customerContractConditionCarModelId,
					discount);

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCarCount(5);
			carModelBonusITO.setBonus(customerContractConditionBonusOTO.getBonus());
			carModelBonusITO.setVolumeBonus(null);
			carModelBonusITO.setActionBonus(null);
			carModelBonusITO.setAdvertisingSubsidy(null);
			carModelBonusITO.setAdvertisingSubsidyMap(null);
			carModelBonusITO.setBonusComment(null);
			carModelBonusITO.setCustomCarModel(null);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(null);
			carModelBonusITO.setCustomerContractConditionCarModelId(customerContractConditionCarModelId);
			carModelBonusITO.setDiscount(discount);
			carModelBonusITO.setActionCode(actionCode);

			carModelBonusList.add(carModelBonusITO);
		}

		BCigdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
		customerContractBonusITO.setCustomerContractPeriodId(null);
		customerContractBonusITO.setCustomerContractConditionId(null);
		customerContractBonusITO.setCarModelBonusList(carModelBonusList);
		customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
		customerContractBonusITO.setNewContractPeriodStartDate(null);

		List<BCiCustomerContractBonusITO> contractBonusList = Arrays.asList(new BCiCustomerContractBonusITO[] {
				customerContractBonusITO
		});

		final BCigdNewCustomerContractITO newCustomerContractITO = new BCcgdNewCustomerContractITO();
		newCustomerContractITO.setCustomerId(customerContractTestParameter.getCustomerId());
		newCustomerContractITO.setValidSince(validSince);
		newCustomerContractITO.setValidUntil(validUntil);
		newCustomerContractITO.setContractTypeId(contractTypeId);
		newCustomerContractITO.setContractState(customerContractStateOTO.getContractState());
		newCustomerContractITO.setContractExtensionType(null);
		newCustomerContractITO.setResponsibleUserRole(responsibleUserRole);
		newCustomerContractITO.setComment(null);
		newCustomerContractITO.setInternalComment(null);
		newCustomerContractITO.setCertificateSubsidiaries(false);
		newCustomerContractITO.setCertificateEmployee(false);
		newCustomerContractITO.setAppendixA(false);
		newCustomerContractITO.setMaximalEmployeeCertificateCount(null);
		newCustomerContractITO.setAdvertisingSubsidy(advertisingSubsidySupported);
		newCustomerContractITO.setAdvertisingSubsidyType(null);
		newCustomerContractITO.setDealerNumberForCustomer(null);
		newCustomerContractITO.setAdvertisingSubsidyAssignmentType(null);
		newCustomerContractITO.setGlobalAdvertisingSubsidy(null);
		newCustomerContractITO.setAdvertisingSubsidyList(null);
		newCustomerContractITO.setContractBonusList(contractBonusList);
		newCustomerContractITO.setNewBusinessCustomerNumber(null);

		BCiMethodCallResult<BCcDataId> createCustomerContractResult = BCsAssert.assertMethodCall(() -> {
			BCcDataId customerContractId = customerContractFacade.createCustomerContract(newCustomerContractITO);
			return customerContractId;
		}, customerContractTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createCustomerContractResult.isTestSkipped()) {
			return;
		}

		final BCcDataId customerContractId = createCustomerContractResult.getResult();

		BCiMethodCallResult<BCiCustomerContractDetailOTO> customerContractDetailResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(customerContractId);
					return customerContractDetailOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerContractDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractDetailResult.getResult();
		Assert.assertNotNull(customerContractDetailOTO);

		customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
		int customerContractSize = customerEO.getCustomerContractCollection().size();
		Assert.assertEquals(customerContractSize, originalCustomerContractSize + 1);

		BCcCustomerContractEO lastCustomerContractEO = customerEO.getLastCustomerContract();
		Assert.assertNotNull(lastCustomerContractEO);

		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractDetailOTO.getContractBonus();
		List<BCiCustomerContractPeriodOTO> availableContractPeriodList = customerContractBonusOTO.getAvailableContractPeriodList();
		if (availableContractPeriodList.size() > 1) {
			/* Test the modification of more periods */

			contractBonusList = new ArrayList<>();

			for (BCiCustomerContractPeriodOTO customerContractPeriodOTO : availableContractPeriodList) {

				if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodOTO.getCustomerContractPeriodModificationPermissionLevel())) {
					continue;
				}

				BCiCustomerContractBonusOTO modifiableCustomerContractBonusOTO = customerContractFacade.getCustomerContractBonus(
						customerContractPeriodOTO.getId());
				BCiCustomerContractBonusITO newCustomerContractBonusITO = createCustomerContractBonus(modifiableCustomerContractBonusOTO);

				contractBonusList.add(newCustomerContractBonusITO);
			}

			Assert.assertEquals(contractBonusList.size(), availableContractPeriodList.size());

			BCnPermissionLevel advertisingSubsidyDataModificationPermissionLevel = customerContractDetailOTO.getAdvertisingSubsidyDataModificationPermissionLevel();

			/* Changed contract data */

			final BCigdChangedCustomerContractITO changedCustomerContractITO = new BCcgdChangedCustomerContractITO();
			changedCustomerContractITO.setCustomerContractId(customerContractId);
			changedCustomerContractITO.setValidSince(customerContractDetailOTO.getValidSince());
			changedCustomerContractITO.setValidUntil(customerContractDetailOTO.getValidUntil());
			changedCustomerContractITO.setContractTypeId(customerContractDetailOTO.getContractType().getId());
			changedCustomerContractITO.setContractState(customerContractDetailOTO.getContractState());
			changedCustomerContractITO.setContractExtensionType(customerContractDetailOTO.getContractExtensionType());
			changedCustomerContractITO.setResponsibleUserRole(customerContractDetailOTO.getResponsibleUserRole());
			changedCustomerContractITO.setComment(null);
			changedCustomerContractITO.setInternalComment(null);
			changedCustomerContractITO.setCertificateSubsidiaries(false);
			changedCustomerContractITO.setCertificateEmployee(false);
			changedCustomerContractITO.setAppendixA(false);
			changedCustomerContractITO.setMaximalEmployeeCertificateCount(customerContractDetailOTO.getMaximalEmployeeCertificateCount());
			if (BCnPermissionLevel.ENABLED.equals(advertisingSubsidyDataModificationPermissionLevel)) {
				changedCustomerContractITO.setAdvertisingSubsidy(true);
				changedCustomerContractITO.setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType.PERCENTAGE);
				changedCustomerContractITO.setDealerNumberForCustomer("D12345");
				changedCustomerContractITO.setAdvertisingSubsidyAssignmentType(BCnCustomerContractAdvertisingSubsidyAssignmentType.SINGLE_CAR_MODEL);
				changedCustomerContractITO.setGlobalAdvertisingSubsidy(null);
				changedCustomerContractITO.setAdvertisingSubsidyList(null);
			}
			else {
				List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList = Collections.emptyList();
				if (!customerContractDetailOTO.isAdvertisingSubsidy()) {
					advertisingSubsidyList = null;
				}

				changedCustomerContractITO.setAdvertisingSubsidy(customerContractDetailOTO.isAdvertisingSubsidy());
				changedCustomerContractITO.setAdvertisingSubsidyType(customerContractDetailOTO.getAdvertisingSubsidyType());
				changedCustomerContractITO.setDealerNumberForCustomer(customerContractDetailOTO.getDealerNumberForCustomer());
				changedCustomerContractITO.setAdvertisingSubsidyAssignmentType(customerContractDetailOTO.getAdvertisingSubsidyAssignmentType());
				changedCustomerContractITO.setGlobalAdvertisingSubsidy(customerContractDetailOTO.getGlobalAdvertisingSubsidy());
				changedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
			}
			changedCustomerContractITO.setContractBonusList(contractBonusList);
			changedCustomerContractITO.setNewBusinessCustomerNumber(null);
			changedCustomerContractITO.setChangeTimestamp(customerContractDetailOTO.getChangeTimestamp());

			customerContractFacade.modifyCustomerContract(changedCustomerContractITO);
		}
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#modifyCustomerContract(com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiChangedCustomerContractITO)}
	 */
	@Test
	public void testModifyCustomerContract() {

		final BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractDetailOTO> customerContractDetailResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(customerContractId);
					return customerContractDetailOTO;
				},
				customerContractTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerContractDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractDetailResult.getResult();
		Assert.assertNotNull(customerContractDetailOTO);

		/* Changed contract data */
		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractDetailOTO.getContractBonus();

		List<BCiCustomerContractBonusITO> contractBonusList = new ArrayList<>();

		List<BCiCustomerContractPeriodOTO> availableContractPeriodList = customerContractBonusOTO.getAvailableContractPeriodList();
		for (BCiCustomerContractPeriodOTO customerContractPeriodOTO : availableContractPeriodList) {

			if (!BCnPermissionLevel.ENABLED.equals(customerContractPeriodOTO.getCustomerContractPeriodModificationPermissionLevel())) {
				continue;
			}

			BCiCustomerContractBonusOTO modifiableCustomerContractBonusOTO = customerContractFacade.getCustomerContractBonus(
					customerContractPeriodOTO.getId());
			BCiCustomerContractBonusITO customerContractBonusITO = createCustomerContractBonus(modifiableCustomerContractBonusOTO);

			if (BCnPermissionLevel.ENABLED.equals(customerContractPeriodOTO.getCustomerContractPeriodSplittingPermissionLevel())) {

				Assert.assertNotNull(modifiableCustomerContractBonusOTO.getMinimalNewContractPeriodDate());
				Assert.assertNotNull(modifiableCustomerContractBonusOTO.getMaximalNewContractPeriodDate());
				Assert.assertNotNull(modifiableCustomerContractBonusOTO.getRecommendedNewContractPeriodDate());

				((BCigdCustomerContractBonusITO) customerContractBonusITO).setNewContractPeriodStartDate(modifiableCustomerContractBonusOTO.getMinimalNewContractPeriodDate());

				BCigdCustomerContractAdvertisingSubsidyDataITO customerContractAdvertisingSubsidyDataITO = new BCcgdCustomerContractAdvertisingSubsidyDataITO();
				customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidy(customerContractDetailOTO.isAdvertisingSubsidy());
				customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyAssignmentType(customerContractDetailOTO.getAdvertisingSubsidyAssignmentType());
				customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyType(customerContractDetailOTO.getAdvertisingSubsidyType());
				customerContractAdvertisingSubsidyDataITO.setDealerNumberForCustomer(customerContractDetailOTO.getDealerNumberForCustomer());
				customerContractAdvertisingSubsidyDataITO.setGlobalAdvertisingSubsidy(customerContractDetailOTO.getGlobalAdvertisingSubsidy());
				customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyList(null);

				BCiNewCustomerContractPeriodForModificationOTO newCustomerContractPeriodForModificationOTO = customerContractFacade.getNewCustomerContractPeriodForModification(
						customerContractBonusITO,
						customerContractAdvertisingSubsidyDataITO);

				BCiCustomerContractBonusOTO affectedCustomerContractBonusOTO = newCustomerContractPeriodForModificationOTO.getAffectedCustomerContractBonus();
				BCiCustomerContractBonusITO affectedCustomerContractBonusITO = createCustomerContractBonus(affectedCustomerContractBonusOTO);

				BCiCustomerContractBonusOTO newCustomerContractBonusOTO = newCustomerContractPeriodForModificationOTO.getCustomerContractBonus();
				BCiCustomerContractBonusITO newCustomerContractBonusITO = createCustomerContractBonus(newCustomerContractBonusOTO);

				contractBonusList.add(affectedCustomerContractBonusITO);
				contractBonusList.add(newCustomerContractBonusITO);
			}
			else {
				contractBonusList.add(customerContractBonusITO);
			}
		}

		if (contractBonusList.isEmpty()) {

			BCiCustomerContractBonusITO customerContractBonusITO = createCustomerContractBonus(customerContractBonusOTO);
			contractBonusList.add(customerContractBonusITO);
		}

		BCnPermissionLevel advertisingSubsidyDataModificationPermissionLevel = customerContractDetailOTO.getAdvertisingSubsidyDataModificationPermissionLevel();

		Date validUntil = customerContractDetailOTO.getValidUntil();
		if (BCnPermissionLevel.ENABLED.equals(customerContractDetailOTO.getValidUntilModificationPermissionLevel())) {
			validUntil = BCsDateTimeUtils.add(validUntil, BCsDateTimeUtils.MILLISECONDS_PER_DAY * 2);
		}

		/* Changed contract data */

		final BCigdChangedCustomerContractITO changedCustomerContractITO = new BCcgdChangedCustomerContractITO();
		changedCustomerContractITO.setCustomerContractId(customerContractId);
		changedCustomerContractITO.setValidSince(customerContractDetailOTO.getValidSince());
		changedCustomerContractITO.setValidUntil(validUntil);
		changedCustomerContractITO.setContractTypeId(customerContractDetailOTO.getContractType().getId());
		changedCustomerContractITO.setContractState(customerContractDetailOTO.getContractState());
		changedCustomerContractITO.setContractExtensionType(customerContractDetailOTO.getContractExtensionType());
		changedCustomerContractITO.setResponsibleUserRole(customerContractDetailOTO.getResponsibleUserRole());
		changedCustomerContractITO.setComment(null);
		changedCustomerContractITO.setInternalComment(null);
		changedCustomerContractITO.setCertificateSubsidiaries(false);
		changedCustomerContractITO.setCertificateEmployee(false);
		changedCustomerContractITO.setAppendixA(false);
		changedCustomerContractITO.setMaximalEmployeeCertificateCount(customerContractDetailOTO.getMaximalEmployeeCertificateCount());
		if (BCnPermissionLevel.ENABLED.equals(advertisingSubsidyDataModificationPermissionLevel)) {
			changedCustomerContractITO.setAdvertisingSubsidy(true);
			changedCustomerContractITO.setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType.PERCENTAGE);
			changedCustomerContractITO.setDealerNumberForCustomer("D12345");
			changedCustomerContractITO.setAdvertisingSubsidyAssignmentType(BCnCustomerContractAdvertisingSubsidyAssignmentType.SINGLE_CAR_MODEL);
			changedCustomerContractITO.setGlobalAdvertisingSubsidy(null);
			changedCustomerContractITO.setAdvertisingSubsidyList(null);
		}
		else {
			List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList = Collections.emptyList();
			if (!customerContractDetailOTO.isAdvertisingSubsidy()) {
				advertisingSubsidyList = null;
			}

			changedCustomerContractITO.setAdvertisingSubsidy(customerContractDetailOTO.isAdvertisingSubsidy());
			changedCustomerContractITO.setAdvertisingSubsidyType(customerContractDetailOTO.getAdvertisingSubsidyType());
			changedCustomerContractITO.setDealerNumberForCustomer(customerContractDetailOTO.getDealerNumberForCustomer());
			changedCustomerContractITO.setAdvertisingSubsidyAssignmentType(customerContractDetailOTO.getAdvertisingSubsidyAssignmentType());
			changedCustomerContractITO.setGlobalAdvertisingSubsidy(customerContractDetailOTO.getGlobalAdvertisingSubsidy());
			changedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
		}
		changedCustomerContractITO.setContractBonusList(contractBonusList);
		changedCustomerContractITO.setNewBusinessCustomerNumber(null);
		changedCustomerContractITO.setChangeTimestamp(customerContractDetailOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(() -> {
			customerContractFacade.modifyCustomerContract(changedCustomerContractITO);
		}, customerContractTestParameter.getExpectedExceptions().getExpectedModificationException());

	}

	/**
	 * Creates customer contract bonus for modification
	 *
	 * @param aCustomerContractBonusOTO Customer contract bonus OTO
	 * @return customer contract bonus
	 */
	private BCiCustomerContractBonusITO createCustomerContractBonus(BCiCustomerContractBonusOTO aCustomerContractBonusOTO) {

		List<BCiCustomerContractCarModelBonusOTO> originalCarModelBonusList = aCustomerContractBonusOTO.getCarModelBonusList();
		List<BCiCustomerContractSpecialBonusOTO> originalCustomerContractSpecialBonusList = aCustomerContractBonusOTO.getCustomerContractSpecialBonusList();

		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = createCarModelBonusList(originalCarModelBonusList);
		List<BCcDataId> customerContractSpecialBonusList = createCustomerContractSpecialBonusList(originalCustomerContractSpecialBonusList);

		BCigdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
		customerContractBonusITO.setCustomerContractPeriodId(aCustomerContractBonusOTO.getContractPeriod().getId());
		customerContractBonusITO.setCustomerContractConditionId(aCustomerContractBonusOTO.getCustomerContractConditionId());
		customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
		customerContractBonusITO.setCarModelBonusList(carModelBonusList);

		customerContractBonusITO.setNewContractPeriodStartDate(aCustomerContractBonusOTO.getNewContractPeriodStartDate());

		return customerContractBonusITO;
	}

	/**
	 * Creates car model bonus list
	 *
	 * @param aCarModelBonusList The list of original car model configuration
	 * @return the car model bonus list
	 */
	private List<BCiCustomerContractCarModelBonusITO> createCarModelBonusList(List<BCiCustomerContractCarModelBonusOTO> aCarModelBonusList) {

		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = new ArrayList<>();
		int i = 1;
		for (BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO : aCarModelBonusList) {

			String carModelComment = customerContractCarModelBonusOTO.getCarModelComment();
			Integer carCount = customerContractCarModelBonusOTO.getCarCount();
			BigDecimal discount = customerContractCarModelBonusOTO.getDiscount();
			BigDecimal bonus = customerContractCarModelBonusOTO.getBonus();
			BigDecimal volumeBonus = customerContractCarModelBonusOTO.getVolumeBonus();
			BigDecimal actionBonus = customerContractCarModelBonusOTO.getActionBonus();
			String bonusComment = customerContractCarModelBonusOTO.getBonusComment();
			BigDecimal advertisingSubsidy = customerContractCarModelBonusOTO.getAdvertisingSubsidy();
			Map<String, BigDecimal> advertisingSubsidyMap = customerContractCarModelBonusOTO.getAdvertisingSubsidyMap();
			String actionCode = customerContractCarModelBonusOTO.getActionCode();

			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getCarModelCommentModificationPermissionLevel())) {
				carModelComment = "car model comment (" + i + ")";
			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getCarCountModificationPermissionLevel())) {
				carCount = i + 5;
			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getDiscountModificationPermissionLevel())) {
				discount = BigDecimal.valueOf(i + 4);

				BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
						customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId(),
						discount);

				if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getBonusModificationPermissionLevel())) {
					bonus = BigDecimal.valueOf(i + 4);
				}
				else {
					bonus = customerContractConditionBonusOTO.getBonus();
				}

				if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getActionBonusModificationPermissionLevel())) {
					actionBonus = BigDecimal.valueOf(i + 4);
				}
				else {
					actionBonus = customerContractConditionBonusOTO.getActionBonus();
				}

			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getBonusCommentModificationPermissionLevel())) {
				bonusComment = "bonus comment (" + i + ")";
			}
			if (BCnPermissionLevel.ENABLED.equals(customerContractCarModelBonusOTO.getActionCodeModificationPermissionLevel())) {
				actionCode = "TEST_ACTION_" + i;
			}

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setCustomerContractConditionCarModelId(customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId());
			carModelBonusITO.setCustomCarModel(null);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(carModelComment);
			carModelBonusITO.setCarCount(carCount);
			carModelBonusITO.setDiscount(discount);
			carModelBonusITO.setBonus(bonus);
			carModelBonusITO.setVolumeBonus(volumeBonus);
			carModelBonusITO.setActionBonus(actionBonus);
			carModelBonusITO.setBonusComment(bonusComment);
			carModelBonusITO.setAdvertisingSubsidy(advertisingSubsidy);
			carModelBonusITO.setAdvertisingSubsidyMap(advertisingSubsidyMap);
			carModelBonusITO.setActionCode(actionCode);

			carModelBonusList.add(carModelBonusITO);
			i++;
		}

		return carModelBonusList;
	}

	/**
	 * Creates customer contract special bonus list
	 *
	 * @param aCustomerContractSpecialBonusList The list of original customer contract special bonuses
	 * @return the customer contract special bonus list
	 */
	private List<BCcDataId> createCustomerContractSpecialBonusList(List<BCiCustomerContractSpecialBonusOTO> aCustomerContractSpecialBonusList) {

		if (aCustomerContractSpecialBonusList.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCcDataId> customerContractSpecialBonusList = new ArrayList<>();
		for (BCiCustomerContractSpecialBonusOTO customerContractSpecialBonusOTO : aCustomerContractSpecialBonusList) {
			if (customerContractSpecialBonusOTO.isUsed()) {
				customerContractSpecialBonusList.add(customerContractSpecialBonusOTO.getId());
			}
		}

		return customerContractSpecialBonusList;
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#deleteCustomerContract(BCcDataId)}
	 */
	@Test
	public void testDeleteCustomerContract() {

		final BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(() -> customerContractFacade.deleteCustomerContract(
				customerContractId), customerContractTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiCustomerContractDetailOTO customerContractDetailOTO = customerContractFacade.getCustomerContractDetail(customerContractId);
			return customerContractDetailOTO;
		}, BCxDataNotFoundException.class);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#validateCustomerContractAttributes(BCcDataId, BCcDataId, BCcDataId, Date, Date, BCcDataId, BCcDataId, BCnCustomerContractState, BCiCustomerContractAdvertisingSubsidyDataITO)}
	 */
	@Test
	public void testValidateCustomerContractAttributes() {

		if (customerContractTestParameter.getExpectedExceptions().getExpectedCreationException() != null) {
			return;
		}

		BCcDataId customerId = customerContractTestParameter.getCustomerId();
		Date validSince = customerContractTestParameter.getNewCustomerContractValidSince();
		Date validUntil = customerContractTestParameter.getNewCustomerContractValidUntil();
		BCcDataId customerContractTypeId = customerContractTestParameter.getCustomerContractTypeId();
		BCnCustomerContractState customerContractState = customerContractTestParameter.getCustomerContractState();

		BCigdCustomerContractAdvertisingSubsidyDataITO customerContractAdvertisingSubsidyDataITO = new BCcgdCustomerContractAdvertisingSubsidyDataITO();
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidy(true);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyAssignmentType(null);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyType(null);
		customerContractAdvertisingSubsidyDataITO.setDealerNumberForCustomer(null);
		customerContractAdvertisingSubsidyDataITO.setGlobalAdvertisingSubsidy(null);
		customerContractAdvertisingSubsidyDataITO.setAdvertisingSubsidyList(null);

		BCiCustomerContractValidationResultOTO customerContractValidationResultOTO = customerContractFacade.validateCustomerContractAttributes(
				null,
				customerId,
				null,
				validSince,
				validUntil,
				customerContractTypeId,
				null,
				customerContractState,
				customerContractAdvertisingSubsidyDataITO);
		Assert.assertNotNull(customerContractValidationResultOTO);

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
		BCcDealerEO dealerEO = customerEO.getDealer();

		customerContractValidationResultOTO = customerContractFacade.validateCustomerContractAttributes(
				dealerEO.getDealerId(),
				null,
				null,
				validSince,
				validUntil,
				customerContractTypeId,
				null,
				customerContractState,
				customerContractAdvertisingSubsidyDataITO);
		Assert.assertNotNull(customerContractValidationResultOTO);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#validateBusinessCustomerNumber(BCcDataId, String)}
	 */
	@Test
	public void testValidateBusinessCustomerNumber() {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcDataId customerId = customerContractTestParameter.getCustomerId();
		String businessCustomerNumber = "999999";

		String message = customerContractFacade.validateBusinessCustomerNumber(null, businessCustomerNumber);
		Assert.assertNull(message);

		BCcCustomerEO customerEO = customerDAO.getCustomer(customerId, LockMode.NONE);
		if (customerEO.getBusinessCustomerNumber() != null) {
			return;
		}

		message = customerContractFacade.validateBusinessCustomerNumber(customerId, businessCustomerNumber);
		Assert.assertNull(message);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#validateDealerNumberForCustomer(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testValidateDealerNumberForCustomer() {

		BCcDataId customerId = customerContractTestParameter.getCustomerId();
		BCcDataId customerContractTypeId = customerContractTestParameter.getCustomerContractTypeId();
		String dealerNumberForCustomer = "XXXXXX";

		String message = customerContractFacade.validateDealerNumberForCustomer(customerContractTypeId, null, dealerNumberForCustomer);
		Assert.assertNull(message);

		message = customerContractFacade.validateDealerNumberForCustomer(customerContractTypeId, customerId, dealerNumberForCustomer);
		Assert.assertNull(message);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getAvailableCustomerContractTypeFilterList(boolean)}
	 */
	@Test
	public void testGetAvailableCustomerContractTypeFilterList() {

		List<BCiCustomerContractTypeOTO> availableCustomerContractTypeList = customerContractFacade.getAvailableCustomerContractTypeFilterList(
				true);
		Assert.assertNotNull(availableCustomerContractTypeList);

		availableCustomerContractTypeList = customerContractFacade.getAvailableCustomerContractTypeFilterList(false);
		Assert.assertNotNull(availableCustomerContractTypeList);
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getAvailableCustomerContractStateList(BCcDataId, BCcDataId, BCnCustomerCareType, BCcDataId, BCcDataId, Date, Date, BCcDataId, boolean)}
	 */
	@Test
	public void testGetAvailableCustomerContractStateList() {

		BCcDataId customerId = customerContractTestParameter.getCustomerId();
		BCcDataId customerContractId = customerContractTestParameter.getCustomerContractId();
		BCcDataId customerContractTypeId = customerContractTestParameter.getCustomerContractTypeId();
		Date validSince = customerContractTestParameter.getNewCustomerContractValidSince();
		Date validUntil = customerContractTestParameter.getNewCustomerContractValidUntil();

		List<BCiCustomerContractStateOTO> availableCustomerContractStateList = customerContractFacade.getAvailableCustomerContractStateList(
				null,
				null,
				null,
				customerId,
				customerContractId,
				validSince,
				validUntil,
				customerContractTypeId,
				true);

		Assert.assertNotNull(availableCustomerContractStateList);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getAvailableCustomerContractStateFilterList()}
	 */
	@Test
	public void testGetAvailableCustomerContractStateFilterList() {

		List<BCnCustomerContractState> availableCustomerContractStateList = customerContractFacade.getAvailableCustomerContractStateFilterList();
		Assert.assertNotNull(availableCustomerContractStateList);
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#calculateCustomerContractBonus(BCcDataId, BigDecimal)}
	 */
	@Test
	public void testCalculateCustomerContractBonus() {

		final BCcDataId customerContractPeriodId = customerContractTestParameter.getCustomerContractPeriodId();
		if (customerContractPeriodId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractBonusOTO> customerContractBonusResult = resolveCustomerContractBonusResult(
				customerContractPeriodId);

		if (customerContractBonusResult.isTestSkipped()) {
			return;
		}
		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractBonusResult.getResult();

		List<BCiCustomerContractCarModelBonusOTO> carModelBonusList = customerContractBonusOTO.getCarModelBonusList();
		int i = 0;
		for (BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO : carModelBonusList) {
			BigDecimal discount = BigDecimal.valueOf(10 + i);
			BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
					customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId(),
					discount);

			BigDecimal bonus = customerContractConditionBonusOTO.getBonus();
			if (bonus != null) {
				Assert.assertNotNull(bonus);
			}
			i = i + 2;
		}
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#calculateDefaultCustomerContractBonus(BCcDataId)}
	 */
	@Test
	public void testCalculateDefaultCustomerContractBonus() {

		final BCcDataId customerContractPeriodId = customerContractTestParameter.getCustomerContractPeriodId();
		if (customerContractPeriodId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerContractBonusOTO> customerContractBonusResult = resolveCustomerContractBonusResult(
				customerContractPeriodId);

		if (customerContractBonusResult.isTestSkipped()) {
			return;
		}
		BCiCustomerContractBonusOTO customerContractBonusOTO = customerContractBonusResult.getResult();

		List<BCiCustomerContractCarModelBonusOTO> carModelBonusList = customerContractBonusOTO.getCarModelBonusList();
		for (BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO : carModelBonusList) {
			BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateDefaultCustomerContractBonus(
					customerContractCarModelBonusOTO.getCustomerContractConditionCarModelId());

			BigDecimal bonus = customerContractConditionBonusOTO.getBonus();
			if (bonus != null) {
				Assert.assertNotNull(bonus);
			}
		}
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractReport(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractReport() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = customerContractFacade.getCustomerContractReport(customerContractId);
			return reportDataId;
		}), this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractReportGenerationException());
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractReportAsyncProcess(BCcDataId)}
	 */
	@Test(enabled = false)
	public void testGetCustomerContractReportAsyncProcess() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {

					String pId = customerContractFacade.getCustomerContractReportAsyncProcess(customerContractId);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractReportGenerationException());
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractBonusReport(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractBonusReport() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = customerContractFacade.getCustomerContractBonusReport(customerContractId);
			return reportDataId;
		}), this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractBonusReportGenerationException());
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractAppendix1Report(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractAppendix1Report() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = customerContractFacade.getCustomerContractAppendix1Report(customerContractId);
			return reportDataId;
		}), this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractAppendix1ReportGenerationException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getCustomerContractAppendix1ReportAsyncProcess(BCcDataId)}
	 */
	@Test(enabled = false)
	public void testGetCustomerContractAppendix1ReportAsyncProcess() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {

					String pId = customerContractFacade.getCustomerContractAppendix1ReportAsyncProcess(customerContractId);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractAppendix1ReportGenerationException());
	}

	/**
	 * Tests {@link BCiCustomerContractFacade#getCustomerContractAppendixBReport(BCcDataId)}
	 */
	@Test
	public void testGetCustomerContractAppendixBReport() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> {

			BCcDataId reportDataId = customerContractFacade.getCustomerContractAppendixBReport(customerContractId);
			return reportDataId;
		}), this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractAppendixBReportGenerationException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerContractFacade#getCustomerContractAppendixBReportAsyncProcess(BCcDataId)}
	 */
	@Test(enabled = false)
	public void testGetCustomerContractAppendixBReportAsyncProcess() {

		final BCcDataId customerContractId = this.customerContractTestParameter.getCustomerContractId();
		if (customerContractId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(() -> {

					String pId = customerContractFacade.getCustomerContractAppendixBReportAsyncProcess(customerContractId);
					return pId;
				}, ASYNC_PROCESS_TIMEOUT_MILLIS),
				this.customerContractTestParameter.getExpectedExceptions().getExpectedCustomerContractAppendixBReportGenerationException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.customerContractTestParameter;
	}

}
