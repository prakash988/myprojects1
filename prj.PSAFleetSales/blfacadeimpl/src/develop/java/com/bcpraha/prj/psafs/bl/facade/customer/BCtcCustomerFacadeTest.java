package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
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
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinkOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiOtherMandantDataLinksOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerUserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdConsentToPersonalDataProcessingITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerWizardDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerWizardDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerDealerAccessDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerUserDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdConsentToPersonalDataProcessingITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerWizardDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnConsentToPersonalDataProcessingType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCcgdChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCcgdChangedVehicleSegmentValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCigdChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCigdChangedVehicleSegmentValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerMandantGroupEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCtcCustomerFacadeTest}
 * </p>
 * <p>
 * Description: Customer facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 17.9.2013 9:03:24
 */
public class BCtcCustomerFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDealerFacade dealerFacade;

	@Autowired
	private BCiCustomerFacade customerFacade;

	@Autowired
	private BCiCustomerContractFacade customerContractFacade;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiSystemFacade systemFacade;

	private final BCiCustomerFacadeTestParameter customerFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCustomerFacadeTest}
	 *
	 * @param aCustomerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerFacadeTestParameterProvider.class)
	public BCtcCustomerFacadeTest(BCiCustomerFacadeTestParameter aCustomerFacadeTestParameter) {
		super();
		customerFacadeTestParameter = aCustomerFacadeTestParameter;
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#findCustomers(com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType[], String, BCcDataId...)}
	 */
	@Test
	public void testFindCustomers() {

		List<BCiCustomerKeyValueOTO> customerList = customerFacade.findCustomers(new BCnCustomerRelationType[] {
				BCnCustomerRelationType.NONE, BCnCustomerRelationType.MASTER
		}, null);
		Assert.assertNotNull(customerList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#findCustomerOverviewUsers(String)}
	 */
	@Test
	public void testFindCustomerOverviewUsers() {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> userList = customerFacade.findCustomerOverviewUsers(null);
					return userList;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerOtherUserCustomersOverviewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> userList = methodCallResult.getResult();

		Assert.assertNotNull(userList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerBrowseView() {

		BCigdGridConfigSortITO customerNameSortITO = new BCcgdGridConfigSortITO();
		customerNameSortITO.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_NAME);
		customerNameSortITO.setType(BCnSortType.ASC);

		final List<BCiGridConfigSortITO> sortList = new ArrayList<>();
		sortList.add(customerNameSortITO);

		BCsAssert.assertMethodCall(() -> {

			final BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(null, sortList);

			assertDataBrowseViewMethodCall(() -> {
				BCiCustomerBrowseViewOTO customerBrowseViewOTO = customerFacade.getCustomerBrowseView(dataFilterITO);
				Assert.assertNotNull(customerBrowseViewOTO);

				return customerBrowseViewOTO;
			}, customerFacadeTestParameter.getCustomerTestParameter().getExpectedCustomerCount());

		}, customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerBrowseExportAsyncProcess(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 */
	@Test(enabled = false)
	public void testGetCustomerBrowseExportAsyncProcess() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY, BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_ID
			}, customerFacadeTestParameter.getCustomerTestParameter().getCustomerFilterCondition());

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = customerFacade.getCustomerBrowseExportAsyncProcess(filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerBrowseExport(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerBrowseExport() {

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CITY, BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_ID
			}, customerFacadeTestParameter.getCustomerTestParameter().getCustomerFilterCondition());

			assertDataGenerationMethodCall(() -> customerFacade.getCustomerBrowseExport(filter));

		}, customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getUserCustomerOverview(BCcDataId, boolean, boolean)}
	 */
	@Test
	public void testGetUserCustomerOverview() {

		if (getSessionUser().getCurrentUserRole().isDealerUserRole()) {
			return;
		}

		BCiMethodCallResult<BCiCustomerOverviewOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {

			BCiCustomerOverviewOTO userCustomerOverviewOTO = customerFacade.getUserCustomerOverview(null, false, true);

			List<BCiKeyValueOTO<BCcDataId, String>> customerOverviewUserList = customerFacade.findCustomerOverviewUsers(null);

			if (customerOverviewUserList.isEmpty()) {
				return userCustomerOverviewOTO;
			}

			BCiKeyValueOTO<BCcDataId, String> salesAreaResponsibleUserOTO = customerOverviewUserList.get(0);

			userCustomerOverviewOTO = customerFacade.getUserCustomerOverview(salesAreaResponsibleUserOTO.getId(), false, false);

			return userCustomerOverviewOTO;
		}, customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerViewPortletException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerOverviewOTO userCustomerOverviewOTO = methodCallResult.getResult();

		Assert.assertNotNull(userCustomerOverviewOTO);

	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerInfo(BCcDataId)}
	 */
	@Test
	public void testGetCustomerInfo() {

		BCiMethodCallResult<BCiCustomerInfoOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerInfoOTO customerInfoOTO = customerFacade.getCustomerInfo(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerInfoOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInfoOTO customerInfoOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerInfoOTO);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerDetail() {

		BCiMethodCallResult<BCiCustomerDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerDetailOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDetailOTO customerDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDetailOTO);

		final BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerDetailOTO.getOtherMandantCustomerLinks();
		Assert.assertNotNull(otherMandantCustomerLinksOTO);

		List<BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO>> otherMandantCustomerLinkList = otherMandantCustomerLinksOTO.getOtherMandantDataLinkList();

		if (!otherMandantCustomerLinkList.isEmpty()) {

			Set<BCcDataId> expectedLinkedCustomerSet = Stream.of(customerFacadeTestParameter.getCustomerTestParameter().getExpectedLinkedCustomerIds())
					.collect(Collectors.toSet());

			for (BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO> otherMandantCustomerLinkOTO : otherMandantCustomerLinkList) {

				Assert.assertTrue(expectedLinkedCustomerSet.remove(otherMandantCustomerLinkOTO.getLinkedDataId()));

				BCsAssert.assertMethodCall(
						() -> customerFacade.getCustomerDetail(otherMandantCustomerLinkOTO.getLinkedDataId()),
						AccessDeniedException.class);

				BCiSessionUser sessionUser = getSessionUser();

				sessionFacade.login(
						sessionUser.getUserId(),
						sessionUser.getCurrentUserRole(),
						otherMandantCustomerLinkOTO.getMandant(),
						sessionUser.getCurrentLocale(),
						sessionUser.getCurrentTimeZone(),
						false);

				sessionFacade.changeUserContext(otherMandantCustomerLinkOTO.getUserContextCode());

				BCiCustomerDetailOTO linkedCustomerDetailOTO = customerFacade.getCustomerDetail(otherMandantCustomerLinkOTO.getLinkedDataId());
				Assert.assertNotNull(linkedCustomerDetailOTO);

				BCsAssert.assertMethodCall(
						() -> customerFacade.getCustomerDetail(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId()),
						AccessDeniedException.class);
			}

			Assert.assertTrue(expectedLinkedCustomerSet.isEmpty());
		}

	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerWizard(BCcDataId)}
	 */
	@Test
	public void testGetCustomerWizard() {

		BCiMethodCallResult<BCiCustomerWizardOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerWizardOTO customerWizardOTO = customerFacade.getCustomerWizard(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerWizardOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerWizardOTO customerWizardOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerWizardOTO);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerWizardForNewCustomer(BCiNewCustomerWizardDataITO)}
	 */
	@Test
	public void testGetCustomerWizardForNewCustomer() {

		final BCigdNewCustomerWizardDataITO newCustomerWizardDataITO = new BCcgdNewCustomerWizardDataITO();
		newCustomerWizardDataITO.setExternalSystemId(null);
		newCustomerWizardDataITO.setExternalCustomerIdent(null);
		newCustomerWizardDataITO.setDealerId(customerFacadeTestParameter.getCustomerTestParameter().getNewDealerId());
		newCustomerWizardDataITO.setCustomerName(null);
		newCustomerWizardDataITO.setStreet(null);
		newCustomerWizardDataITO.setStreetNumber(null);
		newCustomerWizardDataITO.setCity(null);
		newCustomerWizardDataITO.setZip(null);
		newCustomerWizardDataITO.setCustomerContractIncluded(customerFacadeTestParameter.getCustomerTestParameter().isNewCustomerContractIncluded());

		BCiMethodCallResult<BCiCustomerWizardOTO> getCustomerWizardForNewCustomerResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerWizardOTO customerWizard = customerFacade.getCustomerWizardForNewCustomer(newCustomerWizardDataITO);
					return customerWizard;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (getCustomerWizardForNewCustomerResult.isTestSkipped()) {
			return;
		}

		BCiCustomerWizardOTO customerWizard = getCustomerWizardForNewCustomerResult.getResult();
		Assert.assertNotNull(customerWizard);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#createCustomer(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testCreateCustomer() throws Exception {

		BCcDataId dealerId = customerFacadeTestParameter.getCustomerTestParameter().getNewDealerId();
		if (dealerId == null) {
			return;
		}

		final BCigdNewCustomerWizardDataITO newCustomerWizardDataITO = new BCcgdNewCustomerWizardDataITO();
		newCustomerWizardDataITO.setExternalSystemId(null);
		newCustomerWizardDataITO.setExternalCustomerIdent(null);
		newCustomerWizardDataITO.setDealerId(dealerId);
		newCustomerWizardDataITO.setCustomerName(null);
		newCustomerWizardDataITO.setStreet(null);
		newCustomerWizardDataITO.setStreetNumber(null);
		newCustomerWizardDataITO.setCity(null);
		newCustomerWizardDataITO.setZip(null);
		newCustomerWizardDataITO.setCustomerContractIncluded(customerFacadeTestParameter.getCustomerTestParameter().isNewCustomerContractIncluded());

		BCiMethodCallResult<BCiCustomerWizardOTO> customerWizardForNewCustomerResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerWizardOTO customerWizardOTO = customerFacade.getCustomerWizardForNewCustomer(newCustomerWizardDataITO);
					return customerWizardOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (customerWizardForNewCustomerResult.isTestSkipped()) {
			return;
		}

		BCiCustomerWizardOTO customerWizardOTO = customerWizardForNewCustomerResult.getResult();
		BCiCustomerProfileDataOTO customerProfileDataOTO = customerWizardOTO.getCustomerProfile();

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginGroupList = customerFacade.getCustomerOriginGroupList();
		BCiKeyValueOTO<BCcDataId, String> customerOriginGroupOTO = customerOriginGroupList.get(0);

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(customerOriginGroupOTO.getId());
		BCiKeyValueOTO<BCcDataId, String> customerOriginOTO = customerOriginList.get(0);

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList();
		BCiGroupedKeyValueOTO<BCcDataId, String> customerBranchOTO = customerBranchList.get(0);

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCcDealerEO dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);

		List<BCiKeyValueOTO<BCcDataId, String>> dealerPersonList = dealerFacade.findDealerPersons(dealerId, null, true);

		List<BCiSalesAreaOTO> salesAreaList = systemFacade.getSalesAreaList(true, false, true);
		BCcDataId preferredKamSalesAreaId = salesAreaList.isEmpty() ? null : salesAreaList.get(0).getId();

		BCnCustomerCareType customerCareType = dealerEO.isMandantDealer() ? BCnCustomerCareType.KEY_ACCOUNT_MANAGER
				: BCnCustomerCareType.DEALER;

		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = customerFacade.getCustomerClassificationList(customerCareType);

		BCigdNewCustomerAddressDataITO customerAddressDataITO = new BCcgdNewCustomerAddressDataITO();
		customerAddressDataITO.setCustomerName("Test company");
		customerAddressDataITO.setCustomerNationalIdent("customer national ident");
		customerAddressDataITO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		customerAddressDataITO.setCustomerOriginId(customerOriginOTO.getId());
		customerAddressDataITO.setStreet("Jindřišská");
		customerAddressDataITO.setStreetNumber("1");
		customerAddressDataITO.setCity("Praha 1");
		customerAddressDataITO.setZip("111 50");
		customerAddressDataITO.setPhone("123 456 788");
		customerAddressDataITO.setFax("122 654 987");
		customerAddressDataITO.setEmail("company@test.com");
		customerAddressDataITO.setNoEmailReason(null);
		customerAddressDataITO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		customerAddressDataITO.setWww("company.test.com");

		BCcDataId responsibleDealerPersonId = dealerPersonList.isEmpty() ? null : dealerPersonList.get(0).getId();

		BCigdNewCustomerCareDataITO customerCareDataITO = new BCcgdNewCustomerCareDataITO();
		customerCareDataITO.setDealerId(dealerId);
		customerCareDataITO.setResponsibleDealerPersonId(responsibleDealerPersonId);
		customerCareDataITO.setPreferredKamSalesAreaId(preferredKamSalesAreaId);
		customerCareDataITO.setCustomerCareType(customerCareType);
		customerCareDataITO.setCustomerClassificationId(customerClassificationList.isEmpty()
				? null
				: customerClassificationList.get(0).getId());

		BCigdNewCustomerProfileDataITO customerProfileDataITO = new BCcgdNewCustomerProfileDataITO();

		List<BCiVehicleSegmentItemOTO> vehicleSegmentList = customerProfileDataOTO.getVehicleSegmentList();

		List<BCiChangedVehicleSegmentItemITO> changedVehicleSegmentList = new ArrayList<>();
		for (BCiVehicleSegmentItemOTO vehicleSegmentItemOTO : vehicleSegmentList) {
			BCigdChangedVehicleSegmentItemITO changedVehicleSegmentItemITO = new BCcgdChangedVehicleSegmentItemITO();
			changedVehicleSegmentItemITO.setVehicleSegmentId(vehicleSegmentItemOTO.getVehicleSegmentId());
			changedVehicleSegmentItemITO.setTotalVehicleCount(10);
			changedVehicleSegmentItemITO.setMandantVehicleCount(5);

			changedVehicleSegmentList.add(changedVehicleSegmentItemITO);
		}

		BCigdChangedVehicleSegmentValueITO estimatedVehicleCountITO = new BCcgdChangedVehicleSegmentValueITO();
		estimatedVehicleCountITO.setTotalVehicleCount(changedVehicleSegmentList.size() < 1 ? 10 : null);
		estimatedVehicleCountITO.setMandantVehicleCount(null);

		customerProfileDataITO.setCustomerBranchId(customerBranchOTO.getId());
		customerProfileDataITO.setEmployeeCount(10);
		customerProfileDataITO.setPrivateVehicleLifetime(2);
		customerProfileDataITO.setAnnualPrivateVehicleMileage(15000);
		customerProfileDataITO.setCommercialVehicleLifetime(1);
		customerProfileDataITO.setAnnualCommercialVehicleMileage(25000);
		customerProfileDataITO.setVehicleAnnualDemand(5);
		customerProfileDataITO.setVehicleAnnualDemandForMandant(3);
		customerProfileDataITO.setFinancingTypeId(null);
		customerProfileDataITO.setFinancingProviderId(null);
		customerProfileDataITO.setVehicleSegmentList(changedVehicleSegmentList);
		customerProfileDataITO.setEstimatedVehicleCount(estimatedVehicleCountITO);

		List<BCcDataId> customerPersonInterestList = Collections.emptyList();
		List<BCcDataId> customerPersonResponsiblePersonList = Collections.emptyList();

		BCigdConsentToPersonalDataProcessingITO newConsentToPersonalDataProcessingITO = new BCcgdConsentToPersonalDataProcessingITO();
		newConsentToPersonalDataProcessingITO.setIsPhoneNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsMobileNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsPostNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsEmailNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsUndeliverableAddress(false);
		newConsentToPersonalDataProcessingITO.setIsMarketResearchNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsIncorrectAddress(false);
		newConsentToPersonalDataProcessingITO.setIsCustomerPersonDeceased(false);

		final BCigdCustomerPersonITO mainCustomerPersonITO = new BCcgdCustomerPersonITO();
		mainCustomerPersonITO.setSalutationId(BCsFacadeTestUtils.createSalutationId(1L));
		mainCustomerPersonITO.setTitle(null);
		mainCustomerPersonITO.setFirstName("Petr");
		mainCustomerPersonITO.setLastName("Novák");
		mainCustomerPersonITO.setStreet("Unter den Linden");
		mainCustomerPersonITO.setStreetNumber("1");
		mainCustomerPersonITO.setCity("Berlin");
		mainCustomerPersonITO.setZip("12345");
		mainCustomerPersonITO.setBusinessPhone("123 456 789");
		mainCustomerPersonITO.setPrivatePhone("123 456 788");
		mainCustomerPersonITO.setMobile("605 203 487");
		mainCustomerPersonITO.setFax("123 456 789");
		mainCustomerPersonITO.setEmail("petr.novak@test.com");
		mainCustomerPersonITO.setNoEmailReason(null);
		mainCustomerPersonITO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		mainCustomerPersonITO.setBirthday(null);
		mainCustomerPersonITO.setJobName("salesman");
		mainCustomerPersonITO.setIsMain(true);
		mainCustomerPersonITO.setIsDriver(true);
		mainCustomerPersonITO.setIsActive(true);
		mainCustomerPersonITO.setComment("a comment");
		mainCustomerPersonITO.setConsentToPersonalDataProcessingType(BCnConsentToPersonalDataProcessingType.GIVEN);
		mainCustomerPersonITO.setConsentToPersonalDataProcessing(newConsentToPersonalDataProcessingITO);
		mainCustomerPersonITO.setCustomerPersonInterestList(customerPersonInterestList);
		mainCustomerPersonITO.setCustomerPersonResponsiblePersonList(customerPersonResponsiblePersonList);

		BCnCustomerContractState contractState = null;

		/* New contract data */
		BCnPermissionLevel customerContractCreationPermissionLevel = customerWizardOTO.getCustomerContractCreationPermissionLevel();
		final BCigdCustomerContractITO newCustomerContractITO;

		if (BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {

			BCnMandant mandant = customerFacadeTestParameter.getUser().getMandant();
			Date validSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-07-01");
			Date validUntil = BCsDateTimeUtils.add(validSince, BCsDateTimeUtils.MILLISECONDS_PER_DAY * 60);
			BCcDataId contractTypeId = resolveAvailableContractTypeId(mandant, dealerId, null);
			boolean advertisingSubsidySupported = false;

			List<BCiCustomerContractStateOTO> availableCustomerContractStateList = customerContractFacade.getAvailableCustomerContractStateList(
					dealerId,
					null,
					BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
					null,
					null,
					validSince,
					validUntil,
					contractTypeId,
					false);
			BCiCustomerContractStateOTO customerContractStateOTO = availableCustomerContractStateList.get(0);
			contractState = customerContractStateOTO.getContractState();

			BCnUserRole responsibleUserRole = customerContractStateOTO.getAvailableResponsibleUserRoleList().get(0);

			List<BCiCustomerContractCarModelBonusITO> carModelBonusList = Collections.emptyList();
			List<BCcDataId> customerContractSpecialBonusList = Collections.emptyList();

			BCigdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
			customerContractBonusITO.setCustomerContractPeriodId(null);
			customerContractBonusITO.setCustomerContractConditionId(null);
			customerContractBonusITO.setCarModelBonusList(carModelBonusList);
			customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
			customerContractBonusITO.setNewContractPeriodStartDate(null);

			List<BCiCustomerContractBonusITO> contractBonusList = Arrays.asList(new BCiCustomerContractBonusITO[] {
					customerContractBonusITO
			});

			newCustomerContractITO = new BCcgdCustomerContractITO();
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
			newCustomerContractITO.setAdvertisingSubsidy(false);
			newCustomerContractITO.setAdvertisingSubsidyType(null);
			newCustomerContractITO.setDealerNumberForCustomer(null);
			newCustomerContractITO.setAdvertisingSubsidyAssignmentType(null);
			newCustomerContractITO.setGlobalAdvertisingSubsidy(null);
			newCustomerContractITO.setAdvertisingSubsidyList(null);
			newCustomerContractITO.setAdvertisingSubsidyList(null);
			newCustomerContractITO.setContractBonusList(contractBonusList);
			newCustomerContractITO.setNewBusinessCustomerNumber(null);
		}
		else {
			newCustomerContractITO = null;
		}

		final BCigdNewCustomerITO newCustomerITO = new BCcgdNewCustomerITO();
		newCustomerITO.setCustomerAddress(customerAddressDataITO);
		newCustomerITO.setCustomerCare(customerCareDataITO);
		newCustomerITO.setCustomerProfile(customerProfileDataITO);
		newCustomerITO.setMainCustomerPerson(mainCustomerPersonITO);
		newCustomerITO.setCustomerContract(newCustomerContractITO);
		newCustomerITO.setExternalCustomerInfo(null);

		BCiMethodCallResult<BCiCustomerCreationResultOTO> createCustomerResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCreationResultOTO customerCreationResultOTO = customerFacade.createCustomer(newCustomerITO);
					return customerCreationResultOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (createCustomerResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCreationResultOTO customerCreationResultOTO = createCustomerResult.getResult();

		final BCcDataId customerId = customerCreationResultOTO.getCustomerId();

		BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerId);
		BCiCustomerAddressDataOTO customerAddressDataOTO = customerFacade.getCustomerAddressData(customerId);

		Assert.assertNotNull(customerAddressDataOTO);
		Assert.assertNotNull(customerAddressDataOTO.getCustomerAddressCreatedAt());

		Assert.assertNotNull(customerDetailOTO);
		Assert.assertNotNull(customerDetailOTO.getCustomerId());
		Assert.assertEquals(customerDetailOTO.getDealer().getId(), customerCareDataITO.getDealerId());
		if (responsibleDealerPersonId == null) {
			String responsibleSalesAreaKamUserName = customerDetailOTO.getResponsibleSalesAreaKamUserName();
			if (responsibleSalesAreaKamUserName != null) {
				Assert.assertNotNull(customerDetailOTO.getResponsibleDealerPerson());
			}
			else {
				Assert.assertNull(customerDetailOTO.getResponsibleDealerPerson());
			}
		}
		else {
			Assert.assertNotNull(customerDetailOTO.getResponsibleDealerPerson());
		}
		if (BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)
				&& (BCnCustomerContractState.BACK_OFFICE_PROCESSING.equals(contractState)
				|| BCnCustomerContractState.SENT_TO_KAM.equals(contractState)
				|| BCnCustomerContractState.SENT_TO_CUSTOMER.equals(contractState) || BCnCustomerContractState.RELEASED.equals(contractState)
				|| BCnCustomerContractState.ACTIVE.equals(contractState))) {

			Assert.assertNotNull(customerDetailOTO.getBusinessCustomerNumber());
			Assert.assertEquals(customerDetailOTO.getCustomerType(), BCnCustomerType.CUSTOMER);
		}
		else {
			Assert.assertNull(customerDetailOTO.getBusinessCustomerNumber());
			Assert.assertEquals(customerDetailOTO.getCustomerType(), customerAddressDataITO.getCustomerType());
			Assert.assertEquals(customerDetailOTO.getCustomerDeletionPermissionLevel(), BCnPermissionLevel.ENABLED);
		}
		Assert.assertEquals(customerDetailOTO.getCustomerName(), customerAddressDataITO.getCustomerName());
		Assert.assertEquals(customerDetailOTO.getStreet(), customerAddressDataITO.getStreet());
		Assert.assertEquals(customerDetailOTO.getStreetNumber(), customerAddressDataITO.getStreetNumber());
		Assert.assertEquals(customerDetailOTO.getCity(), customerAddressDataITO.getCity());
		Assert.assertEquals(customerDetailOTO.getZip(), customerAddressDataITO.getZip());
		Assert.assertEquals(customerDetailOTO.getPhone(), customerAddressDataITO.getPhone());
		Assert.assertEquals(customerDetailOTO.getFax(), customerAddressDataITO.getFax());
		Assert.assertEquals(customerDetailOTO.getEmail(), customerAddressDataITO.getEmail());
		Assert.assertEquals(customerDetailOTO.getWww(), customerAddressDataITO.getWww());
		Assert.assertEquals(customerDetailOTO.getCustomerCareType(), customerCareDataITO.getCustomerCareType());
		Assert.assertNotNull(customerDetailOTO.getCustomerOrigin());
		Assert.assertNull(customerDetailOTO.getMasterCustomer());
		Assert.assertEquals(customerDetailOTO.getCustomerRelationType(), BCnCustomerRelationType.NONE);

		if (BCnPermissionLevel.ENABLED.equals(customerCreationResultOTO.getCopyAndLinkCustomerWithOtherMandantPermissionLevel())) {

			BCiCustomerCopyingAndLinkingResultOTO customerCopyingAndLinkingResultOTO = customerFacade.copyAndLinkCustomerWithOtherMandant(
					customerId);

			BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerCopyingAndLinkingResultOTO.getOtherMandantCustomerLinks();
			Assert.assertNotNull(otherMandantCustomerLinksOTO);

			Set<BCcDataId> newLinkedCustomerIdSet = otherMandantCustomerLinksOTO.getOtherMandantDataLinkList().stream()
					.map(BCiOtherMandantDataLinkOTO::getLinkedDataId)
					.collect(Collectors.toSet());

			customerDetailOTO = customerFacade.getCustomerDetail(customerId);
			Assert.assertNotNull(customerDetailOTO);

			otherMandantCustomerLinksOTO = customerDetailOTO.getOtherMandantCustomerLinks();
			Assert.assertNotNull(otherMandantCustomerLinksOTO);

			List<BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO>> otherMandantCustomerLinkList = otherMandantCustomerLinksOTO.getOtherMandantDataLinkList();
			for (BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO> otherMandantCustomerLinkOTO : otherMandantCustomerLinkList) {
				Assert.assertTrue(newLinkedCustomerIdSet.remove(otherMandantCustomerLinkOTO.getLinkedDataId()));
			}

			Assert.assertTrue(newLinkedCustomerIdSet.isEmpty());
		}
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomer(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testModifyCustomer() throws Exception {

		final BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<BCiCustomerWizardOTO> customerWizardResult = BCsAssert.assertMethodCall(() -> {
			BCiCustomerWizardOTO customerWizardOTO = customerFacade.getCustomerWizard(customerTestParameter.getCustomerId());
			return customerWizardOTO;
		}, customerTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (customerWizardResult.isTestSkipped()) {
			return;
		}

		BCiCustomerWizardOTO customerWizardOTO = customerWizardResult.getResult();
		BCiCustomerAddressDataOTO customerAddressOTO = customerWizardOTO.getCustomerAddress();
		BCiCustomerCareDataOTO customerCareOTO = customerWizardOTO.getCustomerCare();
		BCiCustomerProfileDataOTO customerProfileDataOTO = customerWizardOTO.getCustomerProfile();
		BCiCustomerPersonDetailOTO mainCustomerPersonOTO = customerWizardOTO.getMainCustomerPerson();

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginGroupList = customerFacade.getCustomerOriginGroupList();
		BCiKeyValueOTO<BCcDataId, String> customerOriginGroupOTO = customerOriginGroupList.get(0);

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(customerOriginGroupOTO.getId());
		BCiKeyValueOTO<BCcDataId, String> customerOriginOTO = customerOriginList.get(0);

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList();
		BCiGroupedKeyValueOTO<BCcDataId, String> customerBranchOTO = customerBranchList.get(0);

		List<BCiKeyValueOTO<BCcDataId, String>> dealerPersonList = dealerFacade.findDealerPersons(
				customerCareOTO.getDealer().getId(),
				null,
				true);

		BCigdChangedCustomerAddressDataITO changedCustomerAddressDataITO = new BCcgdChangedCustomerAddressDataITO();
		changedCustomerAddressDataITO.setCustomerId(customerAddressOTO.getCustomerId());
		changedCustomerAddressDataITO.setCustomerName("Test company");
		changedCustomerAddressDataITO.setCustomerNationalIdent("customer national ident");
		changedCustomerAddressDataITO.setCustomerType(customerAddressOTO.getCustomerType());
		changedCustomerAddressDataITO.setCustomerOriginId(customerOriginOTO.getId());
		changedCustomerAddressDataITO.setStreet("Jindřišská");
		changedCustomerAddressDataITO.setStreetNumber("1");
		changedCustomerAddressDataITO.setCity("Praha 1");
		changedCustomerAddressDataITO.setZip("111 50");
		changedCustomerAddressDataITO.setPhone("123 456 788");
		changedCustomerAddressDataITO.setFax("122 654 987");
		changedCustomerAddressDataITO.setEmail("company@test.com");
		changedCustomerAddressDataITO.setNoEmailReason(null);
		changedCustomerAddressDataITO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		changedCustomerAddressDataITO.setWww("company.test.com");
		changedCustomerAddressDataITO.setChangeTimestamp(customerAddressOTO.getChangeTimestamp());

		BCigdChangedCustomerCareDataITO changedCustomerCareDataITO = new BCcgdChangedCustomerCareDataITO();
		changedCustomerCareDataITO.setCustomerId(customerCareOTO.getCustomerId());
		changedCustomerCareDataITO.setDealerId(customerCareOTO.getDealer().getId());
		changedCustomerCareDataITO.setResponsibleDealerPersonId(dealerPersonList.isEmpty() ? null : dealerPersonList.get(0).getId());
		changedCustomerCareDataITO.setPreferredKamSalesAreaId(customerCareOTO.getPreferredKamSalesArea() == null ? null
				: customerCareOTO.getPreferredKamSalesArea().getId());
		changedCustomerCareDataITO.setCustomerCareType(customerCareOTO.getCustomerCareType());
		changedCustomerCareDataITO.setCustomerClassificationId(customerCareOTO.getCustomerClassification() == null ? null
				: customerCareOTO.getCustomerClassification().getId());
		changedCustomerCareDataITO.setChangeTimestamp(customerCareOTO.getChangeTimestamp());

		BCigdChangedCustomerProfileDataITO changedCustomerProfileDataITO = new BCcgdChangedCustomerProfileDataITO();

		List<BCiVehicleSegmentItemOTO> vehicleSegmentList = customerProfileDataOTO.getVehicleSegmentList();

		List<BCiChangedVehicleSegmentItemITO> changedVehicleSegmentList = new ArrayList<>();
		for (BCiVehicleSegmentItemOTO vehicleSegmentItemOTO : vehicleSegmentList) {
			BCigdChangedVehicleSegmentItemITO changedVehicleSegmentItemITO = new BCcgdChangedVehicleSegmentItemITO();
			changedVehicleSegmentItemITO.setVehicleSegmentId(vehicleSegmentItemOTO.getVehicleSegmentId());
			changedVehicleSegmentItemITO.setTotalVehicleCount(10);
			changedVehicleSegmentItemITO.setMandantVehicleCount(5);

			changedVehicleSegmentList.add(changedVehicleSegmentItemITO);
		}

		BCigdChangedVehicleSegmentValueITO estimatedVehicleCountITO = new BCcgdChangedVehicleSegmentValueITO();
		estimatedVehicleCountITO.setTotalVehicleCount(changedVehicleSegmentList.size() < 1 ? 10 : null);
		estimatedVehicleCountITO.setMandantVehicleCount(null);

		changedCustomerProfileDataITO.setCustomerId(customerProfileDataOTO.getCustomerId());
		changedCustomerProfileDataITO.setCustomerBranchId(customerBranchOTO.getId());
		changedCustomerProfileDataITO.setEmployeeCount(10);
		changedCustomerProfileDataITO.setPrivateVehicleLifetime(2);
		changedCustomerProfileDataITO.setAnnualPrivateVehicleMileage(15000);
		changedCustomerProfileDataITO.setCommercialVehicleLifetime(1);
		changedCustomerProfileDataITO.setAnnualCommercialVehicleMileage(25000);
		changedCustomerProfileDataITO.setVehicleAnnualDemand(5);
		changedCustomerProfileDataITO.setVehicleAnnualDemandForMandant(3);
		changedCustomerProfileDataITO.setFinancingTypeId(null);
		changedCustomerProfileDataITO.setFinancingProviderId(null);
		changedCustomerProfileDataITO.setVehicleSegmentList(changedVehicleSegmentList);
		changedCustomerProfileDataITO.setEstimatedVehicleCount(estimatedVehicleCountITO);
		changedCustomerProfileDataITO.setChangeTimestamp(customerProfileDataOTO.getChangeTimestamp());

		List<BCcDataId> customerPersonInterestList = Collections.emptyList();
		List<BCcDataId> customerPersonResponsiblePersonList = Collections.emptyList();

		BCigdConsentToPersonalDataProcessingITO newConsentToPersonalDataProcessingITO = new BCcgdConsentToPersonalDataProcessingITO();
		newConsentToPersonalDataProcessingITO.setIsPhoneNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsMobileNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsPostNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsEmailNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsUndeliverableAddress(false);
		newConsentToPersonalDataProcessingITO.setIsMarketResearchNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsIncorrectAddress(false);
		newConsentToPersonalDataProcessingITO.setIsCustomerPersonDeceased(false);

		BCigdCustomerPersonITO mainCustomerPersonITO;
		BCigdCustomerPersonITO newMainCustomerPersonITO;
		BCigdChangedCustomerPersonITO changedMainCustomerPersonITO;

		if (mainCustomerPersonOTO.isNewCustomerPerson()) {
			newMainCustomerPersonITO = new BCcgdCustomerPersonITO();
			changedMainCustomerPersonITO = null;

			mainCustomerPersonITO = newMainCustomerPersonITO;
		}
		else {
			newMainCustomerPersonITO = null;
			changedMainCustomerPersonITO = new BCcgdChangedCustomerPersonITO();
			changedMainCustomerPersonITO.setCustomerPersonId(mainCustomerPersonOTO.getCustomerPersonId());
			changedMainCustomerPersonITO.setChangeTimestamp(mainCustomerPersonOTO.getChangeTimestamp());

			mainCustomerPersonITO = changedMainCustomerPersonITO;
		}

		mainCustomerPersonITO.setSalutationId(BCsFacadeTestUtils.createSalutationId(1L));
		mainCustomerPersonITO.setTitle(null);
		mainCustomerPersonITO.setFirstName("Petr");
		mainCustomerPersonITO.setLastName("Novák");
		mainCustomerPersonITO.setStreet("Unter den Linden");
		mainCustomerPersonITO.setStreetNumber("1");
		mainCustomerPersonITO.setCity("Berlin");
		mainCustomerPersonITO.setZip("12345");
		mainCustomerPersonITO.setBusinessPhone("123 456 789");
		mainCustomerPersonITO.setPrivatePhone("123 456 788");
		mainCustomerPersonITO.setMobile("605 203 487");
		mainCustomerPersonITO.setFax("123 456 789");
		mainCustomerPersonITO.setEmail(null);
		mainCustomerPersonITO.setNoEmailReason(BCnNoEmailReason.NO_EMAIL_EXISTS);
		mainCustomerPersonITO.setEmailSupportType(null);
		mainCustomerPersonITO.setBirthday(null);
		mainCustomerPersonITO.setJobName("salesman");
		mainCustomerPersonITO.setIsMain(true);
		mainCustomerPersonITO.setIsDriver(true);
		mainCustomerPersonITO.setIsActive(true);
		mainCustomerPersonITO.setComment("a comment");
		mainCustomerPersonITO.setConsentToPersonalDataProcessingType(BCnConsentToPersonalDataProcessingType.GIVEN);
		mainCustomerPersonITO.setConsentToPersonalDataProcessing(newConsentToPersonalDataProcessingITO);
		mainCustomerPersonITO.setCustomerPersonInterestList(customerPersonInterestList);
		mainCustomerPersonITO.setCustomerPersonResponsiblePersonList(customerPersonResponsiblePersonList);

		/* New contract data */
		BCnPermissionLevel customerContractCreationPermissionLevel = customerWizardOTO.getCustomerContractCreationPermissionLevel();
		final BCigdCustomerContractITO newCustomerContractITO;

		if (BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {

			BCnMandant mandant = customerFacadeTestParameter.getUser().getMandant();
			Date validSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2014-07-01");
			Date validUntil = BCsDateTimeUtils.add(validSince, BCsDateTimeUtils.MILLISECONDS_PER_DAY * 60);
			BCcDataId contractTypeId = resolveAvailableContractTypeId(mandant, null, customerTestParameter.getCustomerId());
			boolean advertisingSubsidySupported = false;

			List<BCiCustomerContractStateOTO> availableCustomerContractStateList = customerContractFacade.getAvailableCustomerContractStateList(
					customerCareOTO.getDealer().getId(),
					null,
					BCnCustomerCareType.KEY_ACCOUNT_MANAGER,
					null,
					null,
					validSince,
					validUntil,
					contractTypeId,
					false);
			BCiCustomerContractStateOTO customerContractStateOTO = availableCustomerContractStateList.get(0);
			BCnUserRole responsibleUserRole = customerContractStateOTO.getAvailableResponsibleUserRoleList().get(0);

			List<BCiCustomerContractCarModelBonusITO> carModelBonusList = Collections.emptyList();
			List<BCcDataId> customerContractSpecialBonusList = Collections.emptyList();

			BCigdCustomerContractBonusITO customerContractBonusITO = new BCcgdCustomerContractBonusITO();
			customerContractBonusITO.setCustomerContractPeriodId(null);
			customerContractBonusITO.setCustomerContractConditionId(null);
			customerContractBonusITO.setCarModelBonusList(carModelBonusList);
			customerContractBonusITO.setCustomerContractSpecialBonusList(customerContractSpecialBonusList);
			customerContractBonusITO.setNewContractPeriodStartDate(null);

			List<BCiCustomerContractBonusITO> contractBonusList = Arrays.asList(new BCiCustomerContractBonusITO[] {
					customerContractBonusITO
			});

			newCustomerContractITO = new BCcgdCustomerContractITO();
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
			newCustomerContractITO.setAdvertisingSubsidy(false);
			newCustomerContractITO.setAdvertisingSubsidyType(null);
			newCustomerContractITO.setDealerNumberForCustomer(null);
			newCustomerContractITO.setAdvertisingSubsidyAssignmentType(null);
			newCustomerContractITO.setGlobalAdvertisingSubsidy(null);
			newCustomerContractITO.setAdvertisingSubsidyList(null);
			newCustomerContractITO.setContractBonusList(contractBonusList);
			newCustomerContractITO.setNewBusinessCustomerNumber(BCnMandant.CITROEN.equals(customerFacadeTestParameter.getUser().getMandant())
					? "CIT111"
					: null);
		}
		else {
			newCustomerContractITO = null;
		}

		final BCigdChangedCustomerITO changedCustomerITO = new BCcgdChangedCustomerITO();
		changedCustomerITO.setCustomerAddress(changedCustomerAddressDataITO);
		changedCustomerITO.setCustomerCare(changedCustomerCareDataITO);
		changedCustomerITO.setCustomerProfile(changedCustomerProfileDataITO);
		changedCustomerITO.setNewMainCustomerPerson(newMainCustomerPersonITO);
		changedCustomerITO.setChangedMainCustomerPerson(changedMainCustomerPersonITO);
		changedCustomerITO.setCustomerContract(newCustomerContractITO);

		BCiMethodCallResult<Void> modifyCustomerResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomer(changedCustomerITO),
				customerTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiCustomerDetailOTO> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerTestParameter.getCustomerId());
			return customerDetailOTO;
		}, customerTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDetailOTO customerDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDetailOTO);
		Assert.assertNotNull(customerDetailOTO.getCustomerId());
		Assert.assertEquals(customerDetailOTO.getDealer().getId(), changedCustomerCareDataITO.getDealerId());
		if (dealerPersonList.isEmpty()) {
			String responsibleSalesAreaKamUserName = customerDetailOTO.getResponsibleSalesAreaKamUserName();
			if (responsibleSalesAreaKamUserName != null) {
				Assert.assertNotNull(customerDetailOTO.getResponsibleDealerPerson());
			}
			else {
				Assert.assertNull(customerDetailOTO.getResponsibleDealerPerson());
			}
		}
		else {
			Assert.assertNotNull(customerDetailOTO.getResponsibleDealerPerson());
		}
		if (BCnPermissionLevel.ENABLED.equals(customerContractCreationPermissionLevel)) {
			Assert.assertNotNull(customerDetailOTO.getBusinessCustomerNumber());
			Assert.assertEquals(customerDetailOTO.getCustomerType(), BCnCustomerType.CUSTOMER);
		}
		Assert.assertEquals(customerDetailOTO.getCustomerName(), changedCustomerAddressDataITO.getCustomerName());
		Assert.assertEquals(customerDetailOTO.getStreet(), changedCustomerAddressDataITO.getStreet());
		Assert.assertEquals(customerDetailOTO.getStreetNumber(), changedCustomerAddressDataITO.getStreetNumber());
		Assert.assertEquals(customerDetailOTO.getCity(), changedCustomerAddressDataITO.getCity());
		Assert.assertEquals(customerDetailOTO.getZip(), changedCustomerAddressDataITO.getZip());
		Assert.assertEquals(customerDetailOTO.getPhone(), changedCustomerAddressDataITO.getPhone());
		Assert.assertEquals(customerDetailOTO.getFax(), changedCustomerAddressDataITO.getFax());
		Assert.assertEquals(customerDetailOTO.getEmail(), changedCustomerAddressDataITO.getEmail());
		Assert.assertEquals(customerDetailOTO.getWww(), changedCustomerAddressDataITO.getWww());
		Assert.assertEquals(customerDetailOTO.getCustomerCareType(), changedCustomerCareDataITO.getCustomerCareType());
		Assert.assertNotNull(customerDetailOTO.getCustomerOrigin());
		Assert.assertNull(customerDetailOTO.getMasterCustomer());
		Assert.assertEquals(customerDetailOTO.getCustomerRelationType(), BCnCustomerRelationType.NONE);
	}

	/**
	 * Tests {@link BCiCustomerFacade#deleteCustomer(BCcDataId)}
	 */
	@Test
	public void testDeleteCustomer() {

		final BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();

		BCiMethodCallResult<Void> deleteCustomerResult = BCsAssert.assertMethodCall(
				() -> customerFacade.deleteCustomer(customerId),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedDeletionException());

		if (deleteCustomerResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerId);
			return customerDetailOTO;
		}, BCxDataNotFoundException.class);

	}

	/**
	 * Tests {@link BCiCustomerFacade#linkCustomerWithOtherMandant(BCcDataId, BCcDataId[])}
	 */
	@Test
	public void testLinkCustomerWithOtherMandant() {

		BCcDataId[] linkCustomerIds;
		if (customerFacadeTestParameter.getCustomerTestParameter().getLinkCustomerIds() == null) {
			BCiSessionUser sessionUser = getSessionUser();
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			List<BCnMandant> mandantList = BCsCommonUtils.resolveOtherMandantList(sessionUser.getCurrentMandant());
			Set<BCcDataId> linkCustomerSet = new HashSet<>();
			for (BCnMandant mandant : mandantList) {

				BCcDataId foundCustomerId = null;

				List<BCiCustomerKeyValueOTO> customerList = customerFacade.findCustomers(mandant, null, null);
				for (BCiKeyValueOTO<BCcDataId, String> customerOTO : customerList) {
					BCcDataId customerId = customerOTO.getId();
					BCcCustomerMandantGroupEO customerMandantGroupEO = customerDAO.findCustomerMandantGroup(customerId);
					if (customerMandantGroupEO == null) {
						foundCustomerId = customerId;
						break;
					}

				}

				if (foundCustomerId == null) {
					return;
				}
				else {
					linkCustomerSet.add(foundCustomerId);
				}
			}
			linkCustomerIds = linkCustomerSet.toArray(new BCcDataId[0]);
		}
		else {
			linkCustomerIds = customerFacadeTestParameter.getCustomerTestParameter().getLinkCustomerIds();
		}

		BCiMethodCallResult<Void> linkCustomerWithOtherMandantResult = BCsAssert.assertMethodCall(
				() -> customerFacade.linkCustomerWithOtherMandant(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
						linkCustomerIds),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerOtherMandantLinkingException());

		if (linkCustomerWithOtherMandantResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiCustomerDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerDetailOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDetailOTO customerDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDetailOTO);

		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerDetailOTO.getOtherMandantCustomerLinks();
		Assert.assertNotNull(otherMandantCustomerLinksOTO);

		Set<BCcDataId> expectedLinkedCustomerSet = Stream.of(linkCustomerIds).collect(Collectors.toSet());

		List<BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO>> otherMandantCustomerLinkList = otherMandantCustomerLinksOTO.getOtherMandantDataLinkList();
		for (BCiOtherMandantDataLinkOTO<BCiCustomerInfoOTO> otherMandantCustomerLinkOTO : otherMandantCustomerLinkList) {
			Assert.assertTrue(expectedLinkedCustomerSet.remove(otherMandantCustomerLinkOTO.getLinkedDataId()));
		}

		Assert.assertTrue(expectedLinkedCustomerSet.isEmpty());
	}

	/**
	 * Tests {@link BCiCustomerFacade#unlinkCustomerFromOtherMandant(BCcDataId)}
	 */
	@Test
	public void testUnlinkCustomerWithOtherMandant() {

		BCiMethodCallResult<Void> unlinkCustomerWithOtherMandantResult = BCsAssert.assertMethodCall(
				() -> customerFacade.unlinkCustomerFromOtherMandant(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId()),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerOtherMandantUnlinkingException());

		if (unlinkCustomerWithOtherMandantResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiCustomerDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerDetailOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDetailOTO customerDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDetailOTO);

		BCiOtherMandantDataLinksOTO<BCiCustomerInfoOTO> otherMandantCustomerLinksOTO = customerDetailOTO.getOtherMandantCustomerLinks();
		Assert.assertNotNull(otherMandantCustomerLinksOTO);

		Assert.assertTrue(otherMandantCustomerLinksOTO.getOtherMandantDataLinkList().isEmpty());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableOtherMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableOtherMandantList() {

		BCiMethodCallResult<List<BCnMandant>> availableOtherMandantListResult = BCsAssert.assertMethodCall(
				() -> customerFacade.getAvailableOtherMandantList(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId()),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerOtherMandantLinkingException());

		if (availableOtherMandantListResult.isTestSkipped()) {
			return;
		}

		List<BCnMandant> otherMandantList = availableOtherMandantListResult.getResult();
		Assert.assertNotNull(otherMandantList);

		Assert.assertFalse(otherMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerAddressData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerAddressData() {

		BCiMethodCallResult<BCiCustomerAddressDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerAddressDataOTO customerAddressDataOTO = customerFacade.getCustomerAddressData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerAddressDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerAddressDataOTO customerAddressDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerAddressDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerAddressData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerAddressDataITO)}
	 */
	@Test
	public void testModifyCustomerAddressData() {

		BCiMethodCallResult<BCiCustomerAddressDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerAddressDataOTO customerAddressDataOTO = customerFacade.getCustomerAddressData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerAddressDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerAddressDataOTO customerAddressDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerAddressDataOTO);

		final String testPhone = "123 456 789";
		final String testFax = "123 456 788";
		final String testEmail = "test@test.com";
		final String testWww = "test.test.com";

		BCnCustomerType[] availableCustomerTypes = customerAddressDataOTO.getAvailableCustomerTypes();

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginGroupList = customerFacade.getCustomerOriginGroupList();
		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(customerOriginGroupList.get(0).getId());

		final BCigdChangedCustomerAddressDataITO changedCustomerAddressDataITO = new BCcgdChangedCustomerAddressDataITO();
		changedCustomerAddressDataITO.setCustomerId(customerAddressDataOTO.getCustomerId());
		changedCustomerAddressDataITO.setCustomerName(customerAddressDataOTO.getCustomerName());
		changedCustomerAddressDataITO.setCustomerNationalIdent("customer natio nal ident");
		changedCustomerAddressDataITO.setCustomerType(availableCustomerTypes[0]);
		changedCustomerAddressDataITO.setCustomerOriginId(customerOriginList.get(0).getId());
		changedCustomerAddressDataITO.setStreet(customerAddressDataOTO.getStreet());
		changedCustomerAddressDataITO.setStreetNumber(customerAddressDataOTO.getStreetNumber());
		changedCustomerAddressDataITO.setCity(customerAddressDataOTO.getCity());
		changedCustomerAddressDataITO.setZip(customerAddressDataOTO.getZip());
		changedCustomerAddressDataITO.setPhone(testPhone);
		changedCustomerAddressDataITO.setFax(testFax);
		changedCustomerAddressDataITO.setEmail(testEmail);
		changedCustomerAddressDataITO.setNoEmailReason(null);
		changedCustomerAddressDataITO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		changedCustomerAddressDataITO.setWww(testWww);
		changedCustomerAddressDataITO.setChangeTimestamp(customerAddressDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerAddressDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerAddressData(changedCustomerAddressDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyCustomerAddressDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerAddressDataOTO modifiedCustomerAddressDataOTO = customerFacade.getCustomerAddressData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerAddressDataOTO);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getCustomerType(), changedCustomerAddressDataITO.getCustomerType());
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getEmail(), testEmail);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getPhone(), testPhone);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getFax(), testFax);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getWww(), testWww);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerCareData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerCareData() {

		BCiMethodCallResult<BCiCustomerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCareDataOTO customerCareDataOTO = customerFacade.getCustomerCareData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerCareDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCareDataOTO customerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerCareDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerCareData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerCareDataITO)}
	 */
	@Test
	public void testModifyCustomerCareData() {

		BCiMethodCallResult<BCiCustomerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCareDataOTO customerCareDataOTO = customerFacade.getCustomerCareData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerCareDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCareDataOTO customerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerCareDataOTO);

		final BCigdChangedCustomerCareDataITO changedCustomerCareDataITO = new BCcgdChangedCustomerCareDataITO();
		changedCustomerCareDataITO.setCustomerId(customerCareDataOTO.getCustomerId());
		changedCustomerCareDataITO.setDealerId(customerCareDataOTO.getDealer().getId());
		changedCustomerCareDataITO.setResponsibleDealerPersonId(null);
		changedCustomerCareDataITO.setPreferredKamSalesAreaId(customerCareDataOTO.getPreferredKamSalesArea() == null ? null
				: customerCareDataOTO.getPreferredKamSalesArea().getId());
		changedCustomerCareDataITO.setCustomerCareType(customerCareDataOTO.getCustomerCareType());
		changedCustomerCareDataITO.setCustomerClassificationId(customerCareDataOTO.getCustomerClassification() == null ? null
				: customerCareDataOTO.getCustomerClassification().getId());
		changedCustomerCareDataITO.setChangeTimestamp(customerCareDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerCareDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerCareData(changedCustomerCareDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyCustomerCareDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCareDataOTO modifiedCustomerCareDataOTO = customerFacade.getCustomerCareData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerCareDataOTO);
		if (customerCareDataOTO.getPreferredKamSalesArea() == null) {
			Assert.assertNull(modifiedCustomerCareDataOTO.getPreferredKamSalesArea());
		}
		else {
			Assert.assertNotNull(modifiedCustomerCareDataOTO.getPreferredKamSalesArea());
		}
		Assert.assertEquals(modifiedCustomerCareDataOTO.getCustomerCareType(), customerCareDataOTO.getCustomerCareType());
		if (customerCareDataOTO.getCustomerClassification() == null) {
			Assert.assertNull(modifiedCustomerCareDataOTO.getCustomerClassification());
		}
		else {
			Assert.assertNotNull(modifiedCustomerCareDataOTO.getCustomerClassification());
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#findCustomerDealers(BCcDataId, Boolean, Boolean, String)}
	 */
	@Test
	public void testFindCustomerDealers() {

		List<BCiKeyValueOTO<BCcDataId, String>> customerDealerList = customerFacade.findCustomerDealers(null, null, true, null);
		Assert.assertNotNull(customerDealerList);

		BCcDataId dealerId = customerFacadeTestParameter.getCustomerTestParameter().getNewDealerId();
		if (dealerId != null) {
			customerDealerList = customerFacade.findCustomerDealers(dealerId, true, null, null);
			Assert.assertNotNull(customerDealerList);
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerProfileData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerProfileData() {

		BCiMethodCallResult<BCiCustomerProfileDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerProfileDataOTO customerProfileDataOTO = customerFacade.getCustomerProfileData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerProfileDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerProfileDataOTO customerProfileDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerProfileDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerProfileData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerProfileDataITO)}
	 */
	@Test
	public void testModifyCustomerProfileData() {

		BCiMethodCallResult<BCiCustomerProfileDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerProfileDataOTO customerProfileDataOTO = customerFacade.getCustomerProfileData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerProfileDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerProfileDataOTO customerProfileDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerProfileDataOTO);

		List<BCiVehicleSegmentItemOTO> vehicleSegmentList = customerProfileDataOTO.getVehicleSegmentList();

		List<BCiChangedVehicleSegmentItemITO> changedVehicleSegmentList = new ArrayList<>();
		for (BCiVehicleSegmentItemOTO vehicleSegmentItemOTO : vehicleSegmentList) {
			BCigdChangedVehicleSegmentItemITO changedVehicleSegmentItemITO = new BCcgdChangedVehicleSegmentItemITO();
			changedVehicleSegmentItemITO.setVehicleSegmentId(vehicleSegmentItemOTO.getVehicleSegmentId());
			changedVehicleSegmentItemITO.setTotalVehicleCount(2);
			changedVehicleSegmentItemITO.setMandantVehicleCount(1);

			changedVehicleSegmentList.add(changedVehicleSegmentItemITO);
		}

		BCigdChangedVehicleSegmentValueITO estimatedVehicleCountITO = new BCcgdChangedVehicleSegmentValueITO();
		estimatedVehicleCountITO.setTotalVehicleCount(null);
		estimatedVehicleCountITO.setMandantVehicleCount(null);

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList();

		final BCigdChangedCustomerProfileDataITO changedCustomerProfileDataITO = new BCcgdChangedCustomerProfileDataITO();
		changedCustomerProfileDataITO.setCustomerId(customerProfileDataOTO.getCustomerId());
		changedCustomerProfileDataITO.setCustomerBranchId(customerBranchList.get(0).getId());
		changedCustomerProfileDataITO.setEmployeeCount(10);
		changedCustomerProfileDataITO.setPrivateVehicleLifetime(2);
		changedCustomerProfileDataITO.setAnnualPrivateVehicleMileage(15000);
		changedCustomerProfileDataITO.setCommercialVehicleLifetime(1);
		changedCustomerProfileDataITO.setAnnualCommercialVehicleMileage(25000);
		changedCustomerProfileDataITO.setVehicleAnnualDemand(5);
		changedCustomerProfileDataITO.setVehicleAnnualDemandForMandant(3);
		changedCustomerProfileDataITO.setFinancingTypeId(null);
		changedCustomerProfileDataITO.setFinancingProviderId(null);
		changedCustomerProfileDataITO.setVehicleSegmentList(changedVehicleSegmentList);
		changedCustomerProfileDataITO.setEstimatedVehicleCount(estimatedVehicleCountITO);
		changedCustomerProfileDataITO.setChangeTimestamp(customerProfileDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerProfileDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerProfileData(changedCustomerProfileDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyCustomerProfileDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerProfileDataOTO modifiedCustomerProfileDataOTO = customerFacade.getCustomerProfileData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerProfileDataOTO);
		Assert.assertEquals(modifiedCustomerProfileDataOTO.getCustomerBranch() == null ? null
				: modifiedCustomerProfileDataOTO.getCustomerBranch().getId(), changedCustomerProfileDataITO.getCustomerBranchId());
		Assert.assertEquals(modifiedCustomerProfileDataOTO.getEmployeeCount(), changedCustomerProfileDataITO.getEmployeeCount());
		Assert.assertEquals(
				modifiedCustomerProfileDataOTO.getPrivateVehicleLifetime(),
				changedCustomerProfileDataITO.getPrivateVehicleLifetime());
		Assert.assertEquals(
				modifiedCustomerProfileDataOTO.getAnnualPrivateVehicleMileage(),
				changedCustomerProfileDataITO.getAnnualPrivateVehicleMileage());
		Assert.assertEquals(
				modifiedCustomerProfileDataOTO.getCommercialVehicleLifetime(),
				changedCustomerProfileDataITO.getCommercialVehicleLifetime());
		Assert.assertEquals(
				modifiedCustomerProfileDataOTO.getAnnualCommercialVehicleMileage(),
				changedCustomerProfileDataITO.getAnnualCommercialVehicleMileage());
		Assert.assertEquals(modifiedCustomerProfileDataOTO.getVehicleAnnualDemand(), changedCustomerProfileDataITO.getVehicleAnnualDemand());
		Assert.assertEquals(
				modifiedCustomerProfileDataOTO.getVehicleAnnualDemandForMandant(),
				changedCustomerProfileDataITO.getVehicleAnnualDemandForMandant());
		Assert.assertEquals(modifiedCustomerProfileDataOTO.getFinancingType() == null ? null
				: modifiedCustomerProfileDataOTO.getFinancingType().getId(), changedCustomerProfileDataITO.getFinancingTypeId());
		Assert.assertEquals(modifiedCustomerProfileDataOTO.getFinancingProvider() == null ? null
				: modifiedCustomerProfileDataOTO.getFinancingProvider().getId(), changedCustomerProfileDataITO.getFinancingProviderId());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerInterestData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerInterestData() {

		BCiMethodCallResult<BCiCustomerInterestDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerInterestDataOTO customerInterestDataOTO = customerFacade.getCustomerInterestData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerInterestDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInterestDataOTO customerInterestDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerInterestDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerInterestData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerInterestDataITO)}
	 */
	@Test
	public void testModifyCustomerInterestData() {

		BCiMethodCallResult<BCiCustomerInterestDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerInterestDataOTO customerInterestDataOTO = customerFacade.getCustomerInterestData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerInterestDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInterestDataOTO customerInterestDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerInterestDataOTO);

		List<BCcDataId> customerInterestList = Collections.emptyList();

		final BCigdChangedCustomerInterestDataITO changedCustomerInterestDataITO = new BCcgdChangedCustomerInterestDataITO();
		changedCustomerInterestDataITO.setCustomerId(customerInterestDataOTO.getCustomerId());
		changedCustomerInterestDataITO.setCustomerInterestList(customerInterestList);
		changedCustomerInterestDataITO.setChangeTimestamp(customerInterestDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerInterestDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerInterestData(changedCustomerInterestDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedModificationException());
		if (modifyCustomerInterestDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerInterestDataOTO modifiedCustomerInterestDataOTO = customerFacade.getCustomerInterestData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerInterestDataOTO);

		List<BCiCustomerInterestGroupOTO> customerInterestGroupList = modifiedCustomerInterestDataOTO.getCustomerInterestGroupList();
		for (BCiCustomerInterestGroupOTO customerInterestGroupOTO : customerInterestGroupList) {
			List<BCiCustomerInterestOTO> customerInterestOTOList = customerInterestGroupOTO.getCustomerInterestList();
			for (BCiCustomerInterestOTO customerInterestOTO : customerInterestOTOList) {
				Assert.assertFalse(customerInterestOTO.isSelected());
			}
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerDealerAccessData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerDealerAccessData() {

		BCiMethodCallResult<BCiCustomerDealerAccessDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = customerFacade.getCustomerDealerAccessData(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerDealerAccessDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerDealerAccessDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDealerAccessDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerDealerAccessData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDealerAccessDataITO)}
	 */
	@Test
	public void testModifyCustomerDealerAccessData() {

		BCiMethodCallResult<BCiCustomerDealerAccessDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = customerFacade.getCustomerDealerAccessData(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerDealerAccessDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerDealerAccessDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDealerAccessDataOTO);

		List<BCcDataId> dealerList = Collections.emptyList();

		final BCigdChangedCustomerDealerAccessDataITO changedCustomerDealerAccessDataITO = new BCcgdChangedCustomerDealerAccessDataITO();
		changedCustomerDealerAccessDataITO.setCustomerId(customerDealerAccessDataOTO.getCustomerId());
		changedCustomerDealerAccessDataITO.setCustomerDealerAccessType(BCnCustomerDealerAccessType.ACCESSIBLE_FOR_ALL_DEALERS);
		changedCustomerDealerAccessDataITO.setDealerList(dealerList);
		changedCustomerDealerAccessDataITO.setChangeTimestamp(customerDealerAccessDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerDealerAccessDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerDealerAccessData(changedCustomerDealerAccessDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerDealerAccessDataModificationException());
		if (modifyCustomerDealerAccessDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDealerAccessDataOTO modifiedCustomerDealerAccessDataOTO = customerFacade.getCustomerDealerAccessData(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerDealerAccessDataOTO);
		Assert.assertEquals(
				modifiedCustomerDealerAccessDataOTO.getCustomerDealerAccessType(),
				changedCustomerDealerAccessDataITO.getCustomerDealerAccessType());
		Assert.assertEquals(modifiedCustomerDealerAccessDataOTO.getDealerList(), changedCustomerDealerAccessDataITO.getDealerList());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerSubsidiaryData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerSubsidiaryData() {

		BCiMethodCallResult<BCiCustomerSubsidiaryDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = customerFacade.getCustomerSubsidiaryData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerSubsidiaryDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerSubsidiaryDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerSubsidiaryDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerSubsidiaryData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerSubsidiaryDataITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testModifyCustomerSubsidiaryData() throws Exception {

		BCiMethodCallResult<BCiCustomerSubsidiaryDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = customerFacade.getCustomerSubsidiaryData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerSubsidiaryDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerSubsidiaryDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerSubsidiaryDataOTO);

		List<BCiCustomerKeyValueOTO> customerList = customerFacade.findCustomers(new BCnCustomerRelationType[] {
				BCnCustomerRelationType.NONE
		}, null, customerSubsidiaryDataOTO.getCustomerId());

		List<BCcDataId> customerSubsidiaryList = new ArrayList<>();
		if (!customerList.isEmpty()) {
			customerSubsidiaryList.add(customerList.get(0).getId());
		}

		BCcDataId externalCustomerSubsidiaryDocumentId = generateAndUploadDocument(100);

		final BCigdChangedCustomerSubsidiaryDataITO changedCustomerSubsidiaryDataITO = new BCcgdChangedCustomerSubsidiaryDataITO();
		changedCustomerSubsidiaryDataITO.setCustomerId(customerSubsidiaryDataOTO.getCustomerId());
		changedCustomerSubsidiaryDataITO.setCustomerSubsidiaryList(customerSubsidiaryList);
		changedCustomerSubsidiaryDataITO.setExternalCustomerSubsidiaryDocumentId(externalCustomerSubsidiaryDocumentId);
		changedCustomerSubsidiaryDataITO.setChangeTimestamp(customerSubsidiaryDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerSubsidiaryDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerSubsidiaryData(changedCustomerSubsidiaryDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerSubsidiaryDataModificationException());
		if (modifyCustomerSubsidiaryDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDataOTO modifiedCustomerSubsidiaryDataOTO = customerFacade.getCustomerSubsidiaryData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerSubsidiaryDataOTO);
		Assert.assertEquals(modifiedCustomerSubsidiaryDataOTO.getCustomerSubsidiaryList().size(), customerSubsidiaryList.size());
		Assert.assertNotNull(modifiedCustomerSubsidiaryDataOTO.getExternalCustomerSubsidiaryDocument());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerUserManagementData(BCcDataId)} (BCcDataId)}
	 */
	@Test
	public void testGetCustomerUserManagementData() {

		BCiMethodCallResult<BCiCustomerUserManagementDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerUserManagementDataOTO customerUserManagementDataOTO = customerFacade.getCustomerUserManagementData(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerUserManagementDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerUserDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserManagementDataOTO customerUserManagementDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerUserManagementDataOTO);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerUserData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerUserData() {

		BCiMethodCallResult<BCiCustomerUserDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerUserDataOTO customerUserDataOTO = customerFacade.getCustomerUserData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerUserDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerUserDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserDataOTO customerUserDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerUserDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerUserData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerUserDataITO)}
	 */
	@Test
	public void testModifyCustomerUserData() {

		BCiMethodCallResult<BCiCustomerUserDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerUserDataOTO customerUserDataOTO = customerFacade.getCustomerUserData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerUserDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerUserDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserDataOTO customerUserDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerUserDataOTO);

		int currentCustomerUserCount = customerUserDataOTO.getCurrentCustomerUserCount() == null ? 0
				: customerUserDataOTO.getCurrentCustomerUserCount();

		final BCigdChangedCustomerUserDataITO changedCustomerUserDataITO = new BCcgdChangedCustomerUserDataITO();
		changedCustomerUserDataITO.setCustomerId(customerUserDataOTO.getCustomerId());
		changedCustomerUserDataITO.setMaximalCustomerUserCount(currentCustomerUserCount + 1);
		changedCustomerUserDataITO.setChangeTimestamp(customerUserDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerUserDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerUserData(changedCustomerUserDataITO),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerUserDataModificationException());
		if (modifyCustomerUserDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserDataOTO modifiedCustomerUserDataOTO = customerFacade.getCustomerUserData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(modifiedCustomerUserDataOTO);
		Assert.assertEquals(modifiedCustomerUserDataOTO.getMaximalCustomerUserCount().intValue(), currentCustomerUserCount + 1);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerPersonBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerPersonBrowseView() {

		BCsAssert.assertMethodCall(
				() -> {

					BCigdGridConfigSortITO customerNameSortITO = new BCcgdGridConfigSortITO();
					customerNameSortITO.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.SALUTATION);
					customerNameSortITO.setType(BCnSortType.ASC);

					List<BCiGridConfigSortITO> sortList = new ArrayList<>();
					sortList.add(customerNameSortITO);

					final BCiDataFilterITO<Object> dataFilterITO = BCsFilterUtils.createFilter(
							customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonFilterCondition(),
							sortList);

					assertDataBrowseViewMethodCall(
							() -> customerFacade.getCustomerPersonBrowseView(
									customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
									dataFilterITO),
							customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedCustomerPersonCount());

				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerPersonBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test(enabled = false)
	public void testGetCustomerPersonBrowseExportAsyncProcess() {

		final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CUSTOMER_PERSON_ID, BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.FIRST_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.LAST_NAME
		}, customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonFilterCondition());

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(
						() -> {
							String pId = customerFacade.getCustomerPersonBrowseExportAsyncProcess(
									customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
									filter);
							return pId;
						},
						ASYNC_PROCESS_TIMEOUT_MILLIS),
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerBrowseExport(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerPersonBrowseExport() {

		final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.CUSTOMER_PERSON_ID, BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.FIRST_NAME,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.LAST_NAME
		}, customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonFilterCondition());

		BCsAssert.assertMethodCall(() -> assertDataGenerationMethodCall(() -> customerFacade.getCustomerPersonBrowseExport(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
				filter)), customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerPersonDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerPersonDetail() {

		if (customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPersonDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerPersonDetailOTO customerPersonDetail = customerFacade.getCustomerPersonDetail(customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId());
					return customerPersonDetail;
				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerPersonDetailOTO customerPersonDetail = methodCallResult.getResult();
		Assert.assertNotNull(customerPersonDetail);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getIsCustomerPersonReferenced(BCcDataId)}
	 */
	@Test
	public void testGetIsCustomerPersonReferenced() {

		if (customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId() == null) {
			return;
		}

		BCiMethodCallResult<Boolean> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					boolean customerPersonReferenced = customerFacade.getIsCustomerPersonReferenced(customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId());
					return customerPersonReferenced;
				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Boolean customerPersonReferenced = methodCallResult.getResult();
		Assert.assertNotNull(customerPersonReferenced);
		Assert.assertEquals(
				customerPersonReferenced.booleanValue(),
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedIsCustomerPersonReferenced());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerPersonDetailForNewCustomerPerson(BCcDataId)}
	 */
	@Test
	public void testGetCustomerPersonDetailForNewCustomerPerson() {

		BCiMethodCallResult<BCiCustomerPersonDetailOTO> getCustomerPersonDetailForNewCustomerPersonResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerPersonDetailOTO customerPersonDetail = customerFacade.getCustomerPersonDetailForNewCustomerPerson(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerPersonDetail;
				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (getCustomerPersonDetailForNewCustomerPersonResult.isTestSkipped()) {
			return;
		}

		BCiCustomerPersonDetailOTO customerPersonDetail = getCustomerPersonDetailForNewCustomerPersonResult.getResult();
		Assert.assertNotNull(customerPersonDetail);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#createCustomerPerson(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerPersonITO)}
	 */
	@Test
	public void testCreateCustomerPerson() {

		List<BCcDataId> customerPersonInterestList = Collections.emptyList();
		List<BCcDataId> customerPersonResponsiblePersonList = Collections.emptyList();

		BCigdConsentToPersonalDataProcessingITO newConsentToPersonalDataProcessingITO = new BCcgdConsentToPersonalDataProcessingITO();
		newConsentToPersonalDataProcessingITO.setIsPhoneNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsMobileNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsPostNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsEmailNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsUndeliverableAddress(false);
		newConsentToPersonalDataProcessingITO.setIsMarketResearchNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsIncorrectAddress(false);
		newConsentToPersonalDataProcessingITO.setIsCustomerPersonDeceased(false);

		final BCigdNewCustomerPersonITO newCustomerPersonITO = new BCcgdNewCustomerPersonITO();
		newCustomerPersonITO.setCustomerId(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		newCustomerPersonITO.setSalutationId(BCsFacadeTestUtils.createSalutationId(1L));
		newCustomerPersonITO.setTitle(null);
		newCustomerPersonITO.setFirstName("Petr");
		newCustomerPersonITO.setLastName("Novák");
		newCustomerPersonITO.setStreet("Unter den Linden");
		newCustomerPersonITO.setStreetNumber("1");
		newCustomerPersonITO.setCity("Berlin");
		newCustomerPersonITO.setZip("12345");
		newCustomerPersonITO.setBusinessPhone("123 456 789");
		newCustomerPersonITO.setPrivatePhone("123 456 788");
		newCustomerPersonITO.setMobile("605 203 487");
		newCustomerPersonITO.setFax("123 456 789");
		newCustomerPersonITO.setEmail("petr.novak@test.com");
		newCustomerPersonITO.setNoEmailReason(null);
		newCustomerPersonITO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		newCustomerPersonITO.setBirthday(null);
		newCustomerPersonITO.setJobName("salesman");
		newCustomerPersonITO.setIsMain(true);
		newCustomerPersonITO.setIsDriver(true);
		newCustomerPersonITO.setIsActive(true);
		newCustomerPersonITO.setComment("a comment");
		newCustomerPersonITO.setConsentToPersonalDataProcessingType(BCnConsentToPersonalDataProcessingType.GIVEN);
		newCustomerPersonITO.setConsentToPersonalDataProcessing(newConsentToPersonalDataProcessingITO);
		newCustomerPersonITO.setCustomerPersonInterestList(customerPersonInterestList);
		newCustomerPersonITO.setCustomerPersonResponsiblePersonList(customerPersonResponsiblePersonList);

		BCiMethodCallResult<BCiCustomerPersonCreationResultOTO> createCustomerPersonResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerPersonCreationResultOTO customerPersonCreationResultOTO = customerFacade.createCustomerPerson(newCustomerPersonITO);
					return customerPersonCreationResultOTO;
				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (createCustomerPersonResult.isTestSkipped()) {
			return;
		}

		BCiCustomerPersonCreationResultOTO customerPersonCreationResultOTO = createCustomerPersonResult.getResult();
		final BCcDataId customerPersonId = customerPersonCreationResultOTO.getCustomerPersonId();
		BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerFacade.getCustomerPersonDetail(customerPersonId);

		Assert.assertNotNull(customerPersonDetailOTO);
		Assert.assertNotNull(customerPersonDetailOTO.getCustomerPersonId());
		Assert.assertNotNull(customerPersonDetailOTO.getSalutation());
		Assert.assertEquals(customerPersonDetailOTO.getTitle(), newCustomerPersonITO.getTitle());
		Assert.assertEquals(customerPersonDetailOTO.getFirstName(), newCustomerPersonITO.getFirstName());
		Assert.assertEquals(customerPersonDetailOTO.getLastName(), newCustomerPersonITO.getLastName());
		Assert.assertEquals(customerPersonDetailOTO.getStreet(), newCustomerPersonITO.getStreet());
		Assert.assertEquals(customerPersonDetailOTO.getStreetNumber(), newCustomerPersonITO.getStreetNumber());
		Assert.assertEquals(customerPersonDetailOTO.getCity(), newCustomerPersonITO.getCity());
		Assert.assertEquals(customerPersonDetailOTO.getZip(), newCustomerPersonITO.getZip());
		Assert.assertEquals(customerPersonDetailOTO.getBusinessPhone(), newCustomerPersonITO.getBusinessPhone());
		Assert.assertEquals(customerPersonDetailOTO.getPrivatePhone(), newCustomerPersonITO.getPrivatePhone());
		Assert.assertEquals(customerPersonDetailOTO.getMobile(), newCustomerPersonITO.getMobile());
		Assert.assertEquals(customerPersonDetailOTO.getFax(), newCustomerPersonITO.getFax());
		Assert.assertEquals(customerPersonDetailOTO.getEmail(), newCustomerPersonITO.getEmail());
		Assert.assertEquals(customerPersonDetailOTO.getBirthday(), newCustomerPersonITO.getBirthday());
		Assert.assertEquals(customerPersonDetailOTO.getComment(), newCustomerPersonITO.getComment());
		Assert.assertEquals(customerPersonDetailOTO.getIsMain(), newCustomerPersonITO.getIsMain());
		Assert.assertEquals(customerPersonDetailOTO.getIsDriver(), newCustomerPersonITO.getIsDriver());
		Assert.assertEquals(customerPersonDetailOTO.getIsActive(), newCustomerPersonITO.getIsActive());

		Class<?> expectedCustomerPersonCopyException = AccessDeniedException.class;

		if (BCnPermissionLevel.ENABLED.equals(customerPersonCreationResultOTO.getCopyAndLinkCustomerPersonWithOtherMandantPermissionLevel())) {
			expectedCustomerPersonCopyException = null;
		}

		BCiMethodCallResult<BCiCustomerPersonCopyingAndLinkingResultOTO> copyCustomerPersonResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerPersonCopyingAndLinkingResultOTO customerPersonCopyingAndLinkingResultOTO = customerFacade.copyAndLinkCustomerPersonWithOtherMandant(
							customerPersonId);
					return customerPersonCopyingAndLinkingResultOTO;
				},
				expectedCustomerPersonCopyException);

		if (copyCustomerPersonResult.isTestSkipped()) {
			return;
		}

		BCiCustomerPersonCopyingAndLinkingResultOTO customerPersonCopyingAndLinkingResultOTO = copyCustomerPersonResult.getResult();
		Assert.assertNotNull(customerPersonCopyingAndLinkingResultOTO);

	}

	/**
	 * Tests {@link BCiCustomerFacade#modifyCustomerPerson(BCiChangedCustomerPersonITO)}
	 */
	@Test
	public void testModifyCustomerPerson() {

		final BCcDataId customerPersonId = customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId();

		if (customerPersonId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPersonDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerFacade.getCustomerPersonDetail(customerPersonId);
					return customerPersonDetailOTO;
				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerPersonDetailOTO customerPersonDetail = methodCallResult.getResult();
		Assert.assertNotNull(customerPersonDetail);

		final String testEmail = "test@test.com";
		final String testBusinessPhone = "123 456 789";
		final String testPrivatePhone = "123 456 788";
		final String testMobile = "987 654 321";
		final String testFax = "123 654 321";

		BCiKeyValueOTO<BCcDataId, String> salutation = customerPersonDetail.getSalutation();

		BCigdConsentToPersonalDataProcessingITO newConsentToPersonalDataProcessingITO = new BCcgdConsentToPersonalDataProcessingITO();
		newConsentToPersonalDataProcessingITO.setIsPhoneNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsMobileNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsPostNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsEmailNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsUndeliverableAddress(false);
		newConsentToPersonalDataProcessingITO.setIsMarketResearchNotAllowed(false);
		newConsentToPersonalDataProcessingITO.setIsIncorrectAddress(false);
		newConsentToPersonalDataProcessingITO.setIsCustomerPersonDeceased(false);

		List<BCcDataId> customerPersonInterestIdList = new ArrayList<>();
		List<BCcDataId> customerPersonResponsiblePersonList = Collections.emptyList();

		List<BCiCustomerPersonInterestGroupOTO> customerPersonInterestGroupList = customerPersonDetail.getCustomerPersonInterestGroupList();
		for (BCiCustomerPersonInterestGroupOTO customerPersonInterestGroupOTO : customerPersonInterestGroupList) {
			List<BCiCustomerPersonInterestOTO> customerPersonInterestList = customerPersonInterestGroupOTO.getCustomerPersonInterestList();
			for (BCiCustomerPersonInterestOTO customerPersonInterestOTO : customerPersonInterestList) {
				if (!customerPersonInterestOTO.isSelected()) {
					customerPersonInterestIdList.add(customerPersonInterestOTO.getCustomerPersonInterestId());
				}
			}
		}

		final BCigdChangedCustomerPersonITO changedCustomerPersonITO = new BCcgdChangedCustomerPersonITO();
		changedCustomerPersonITO.setCustomerPersonId(customerPersonDetail.getCustomerPersonId());
		changedCustomerPersonITO.setSalutationId(salutation == null ? null : salutation.getId());
		changedCustomerPersonITO.setTitle(customerPersonDetail.getTitle());
		changedCustomerPersonITO.setFirstName(customerPersonDetail.getFirstName());
		changedCustomerPersonITO.setLastName(customerPersonDetail.getLastName());
		changedCustomerPersonITO.setStreet(customerPersonDetail.getStreet());
		changedCustomerPersonITO.setStreetNumber(customerPersonDetail.getStreetNumber());
		changedCustomerPersonITO.setCity(customerPersonDetail.getCity());
		changedCustomerPersonITO.setZip(customerPersonDetail.getZip());
		changedCustomerPersonITO.setBusinessPhone(testBusinessPhone);
		changedCustomerPersonITO.setPrivatePhone(testPrivatePhone);
		changedCustomerPersonITO.setMobile(testMobile);
		changedCustomerPersonITO.setFax(testFax);
		changedCustomerPersonITO.setEmail(testEmail);
		changedCustomerPersonITO.setNoEmailReason(null);
		changedCustomerPersonITO.setEmailSupportType(BCnEmailSupportType.REQUEST_FOR_SUPPORT_VIA_EMAIL);
		changedCustomerPersonITO.setBirthday(customerPersonDetail.getBirthday());
		changedCustomerPersonITO.setJobName(customerPersonDetail.getJobName());
		changedCustomerPersonITO.setComment(customerPersonDetail.getComment());
		changedCustomerPersonITO.setIsMain(customerPersonDetail.getIsMain());
		changedCustomerPersonITO.setIsDriver(customerPersonDetail.getIsDriver());
		changedCustomerPersonITO.setIsActive(customerPersonDetail.getIsActive());
		changedCustomerPersonITO.setConsentToPersonalDataProcessingType(BCnConsentToPersonalDataProcessingType.GIVEN);
		changedCustomerPersonITO.setConsentToPersonalDataProcessing(newConsentToPersonalDataProcessingITO);
		changedCustomerPersonITO.setCustomerPersonInterestList(customerPersonInterestIdList);
		changedCustomerPersonITO.setCustomerPersonResponsiblePersonList(customerPersonResponsiblePersonList);
		changedCustomerPersonITO.setChangeTimestamp(customerPersonDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerPersonResult = BCsAssert.assertMethodCall(() -> {
			customerFacade.modifyCustomerPerson(changedCustomerPersonITO);
		}, customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerPersonResult.isTestSkipped()) {
			return;
		}

		BCiCustomerPersonDetailOTO customerPersonModifiedDetail = customerFacade.getCustomerPersonDetail(customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId());
		Assert.assertNotNull(customerPersonModifiedDetail);
		Assert.assertEquals(customerPersonModifiedDetail.getEmail(), testEmail);
		Assert.assertEquals(customerPersonModifiedDetail.getBusinessPhone(), testBusinessPhone);
		Assert.assertEquals(customerPersonModifiedDetail.getPrivatePhone(), testPrivatePhone);
		Assert.assertEquals(customerPersonModifiedDetail.getMobile(), testMobile);
		Assert.assertEquals(customerPersonModifiedDetail.getFax(), testFax);

		customerPersonInterestGroupList = customerPersonModifiedDetail.getCustomerPersonInterestGroupList();
		for (BCiCustomerPersonInterestGroupOTO customerPersonInterestGroupOTO : customerPersonInterestGroupList) {
			List<BCiCustomerPersonInterestOTO> customerPersonInterestList = customerPersonInterestGroupOTO.getCustomerPersonInterestList();
			for (BCiCustomerPersonInterestOTO customerPersonInterestOTO : customerPersonInterestList) {
				Assert.assertEquals(
						customerPersonInterestIdList.contains(customerPersonInterestOTO.getCustomerPersonInterestId()),
						customerPersonInterestOTO.isSelected());
			}
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#deleteCustomerPerson(BCcDataId, boolean)}
	 */
	@Test
	public void testDeleteCustomerPerson() {

		final BCcDataId customerPersonId = customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId();
		if (customerPersonId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteCustomerPersonResult = BCsAssert.assertMethodCall(() -> {
			customerFacade.deleteCustomerPerson(
					customerPersonId,
					customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedIsCustomerPersonReferenced());
		}, customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedDeletionException());

		if (deleteCustomerPersonResult.isTestSkipped()) {
			return;
		}

		if (Boolean.TRUE.equals(customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedIsCustomerPersonReferenced())) {

			BCiMethodCallResult<BCiCustomerPersonDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
					() -> {
						BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerFacade.getCustomerPersonDetail(customerPersonId);
						return customerPersonDetailOTO;
					},
					customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

			if (methodCallResult.isTestSkipped()) {
				return;
			}

			BCiCustomerPersonDetailOTO customerPersonDetailOTO = methodCallResult.getResult();
			Assert.assertNotNull(customerPersonDetailOTO);
			Assert.assertFalse(customerPersonDetailOTO.getIsActive());
		}
		else {
			BCsAssert.assertMethodCall(() -> {
				BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerFacade.getCustomerPersonDetail(customerPersonId);
				return customerPersonDetailOTO;
			}, BCxDataNotFoundException.class);
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#invalidateCustomerPerson(BCcDataId)}
	 */
	@Test
	public void testInvalidateCustomerPerson() {

		final BCcDataId customerPersonId = customerFacadeTestParameter.getCustomerPersonTestParameter().getCustomerPersonId();
		if (customerPersonId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPersonInvalidationOTO> invalidateCustomerPersonResult = BCsAssert.assertMethodCall(
				() -> customerFacade.invalidateCustomerPerson(customerPersonId),
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (invalidateCustomerPersonResult.isTestSkipped()) {
			return;
		}

		if (Boolean.FALSE.equals(invalidateCustomerPersonResult.getResult().isDeleted())) {

			BCiMethodCallResult<BCiCustomerPersonDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
					() -> {
						BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerFacade.getCustomerPersonDetail(customerPersonId);
						return customerPersonDetailOTO;
					},
					customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedViewDetailException());

			if (methodCallResult.isTestSkipped()) {
				return;
			}

			BCiCustomerPersonDetailOTO customerPersonDetailOTO = methodCallResult.getResult();
			Assert.assertNotNull(customerPersonDetailOTO);
			Assert.assertFalse(customerPersonDetailOTO.getIsActive());
		}
		else {
			BCsAssert.assertMethodCall(() -> {
				BCiCustomerPersonDetailOTO customerPersonDetailOTO = customerFacade.getCustomerPersonDetail(customerPersonId);
				return customerPersonDetailOTO;
			}, BCxDataNotFoundException.class);
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#findCustomerPersonResponsiblePersons(String, BCcDataId...)}
	 */
	@Test
	public void testFindCustomerPersonResponsiblePerson() {

		List<BCiUserKeyValueOTO> responsiblePersonList = customerFacade.findCustomerPersonResponsiblePersons(null, (BCcDataId[]) null);

		Assert.assertNotNull(responsiblePersonList);
		Assert.assertTrue(responsiblePersonList.size() > 0);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerDocumentBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerDocumentBrowseView() {

		BCigdGridConfigSortITO customerNameSortITO = new BCcgdGridConfigSortITO();
		customerNameSortITO.setName(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD);
		customerNameSortITO.setType(BCnSortType.ASC);

		List<BCiGridConfigSortITO> sortList = new ArrayList<>();
		sortList.add(customerNameSortITO);

		final BCiDataFilterITO<Object> dataFilterITO = BCsFilterUtils.createFilter(
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentFilterCondition(),
				sortList);

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> customerFacade.getCustomerDocumentBrowseView(
								customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
								dataFilterITO),
						customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedCustomerDocumentCount()),
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerDocumentBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test(enabled = false)
	public void testGetCustomerDocumentBrowseExportAsyncProcess() {

		final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID, BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD,
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DESCRIPTION
		}, customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentFilterCondition());

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationAsyncProcessMethodCall(
						() -> {
							String pId = customerFacade.getCustomerDocumentBrowseExportAsyncProcess(
									customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
									filter);
							return pId;
						},
						ASYNC_PROCESS_TIMEOUT_MILLIS),
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerBrowseExport(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerDocumentBrowseExport() {

		final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID, BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD,
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DESCRIPTION
		}, customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentFilterCondition());

		BCsAssert.assertMethodCall(
				() -> assertDataGenerationMethodCall(() -> customerFacade.getCustomerDocumentBrowseExport(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
						filter)),
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerDocumentDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerDocumentDetail() {

		if (customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentId() == null) {
			return;
		}

		BCiMethodCallResult<BCiDataDocumentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDataDocumentDetailOTO customerDocumentDetail = customerFacade.getCustomerDocumentDetail(customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentId());
					return customerDocumentDetail;
				},
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiDataDocumentDetailOTO customerDocumentDetail = methodCallResult.getResult();
		Assert.assertNotNull(customerDocumentDetail);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerDocumentDetailForNewCustomerDocument(BCcDataId)}
	 */
	@Test
	public void testGetCustomerDocumentDetailForNewCustomerDocument() {

		BCiMethodCallResult<BCiDataDocumentDetailOTO> getCustomerDocumentDetailForNewCustomerDocumentResult = BCsAssert.assertMethodCall(
				() -> {
					BCiDataDocumentDetailOTO customerDocumentDetail = customerFacade.getCustomerDocumentDetailForNewCustomerDocument(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerDocumentDetail;
				},
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (getCustomerDocumentDetailForNewCustomerDocumentResult.isTestSkipped()) {
			return;
		}

		BCiDataDocumentDetailOTO customerDocumentDetail = getCustomerDocumentDetailForNewCustomerDocumentResult.getResult();
		Assert.assertNotNull(customerDocumentDetail);
	}

	/**
	 * Tests {@link BCiCustomerFacade#createCustomerDocument(BCiNewCustomerDocumentITO)}
	 *
	 * @throws Exception Exception
	 */
	@Test
	public void testCreateCustomerDocument() throws Exception {

		BCcDataId documentId = generateAndUploadDocument(100);

		final BCigdNewCustomerDocumentITO newCustomerDocumentITO = new BCcgdNewCustomerDocumentITO();
		newCustomerDocumentITO.setDataId(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		newCustomerDocumentITO.setKeyword("Test");
		newCustomerDocumentITO.setDescription("Test description");
		newCustomerDocumentITO.setDocumentId(documentId);
		newCustomerDocumentITO.setIsInternal(false);

		BCiMethodCallResult<BCcDataId> createCustomerDocumentResult = BCsAssert.assertMethodCall(() -> {
			BCcDataId customerDocumentId = customerFacade.createCustomerDocument(newCustomerDocumentITO);
			return customerDocumentId;
		}, customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedCreationException());
		if (createCustomerDocumentResult.isTestSkipped()) {
			return;
		}

		final BCcDataId customerDocumentId = createCustomerDocumentResult.getResult();

		BCiMethodCallResult<BCiCustomerDocumentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDocumentDetailOTO customerDocumentDetailOTO = customerFacade.getCustomerDocumentDetail(customerDocumentId);
					return customerDocumentDetailOTO;
				},
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDocumentDetailOTO customerDocumentDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerDocumentDetailOTO);
		Assert.assertNotNull(customerDocumentDetailOTO.getDataDocumentId());
		Assert.assertEquals(customerDocumentDetailOTO.getKeyword(), newCustomerDocumentITO.getKeyword());
		Assert.assertEquals(customerDocumentDetailOTO.getDescription(), newCustomerDocumentITO.getDescription());
		Assert.assertNotNull(customerDocumentDetailOTO.getDocument());
		Assert.assertEquals(customerDocumentDetailOTO.getIsInternal(), newCustomerDocumentITO.getIsInternal());
	}

	/**
	 * Tests {@link BCiCustomerFacade#modifyCustomerDocument(BCiChangedCustomerDocumentITO)}
	 */
	@Test
	public void testModifyCustomerDocument() {

		final BCcDataId customerDocumentId = customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentId();

		if (customerDocumentId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerDocumentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerDocumentDetailOTO customerDocumentDetailOTO = customerFacade.getCustomerDocumentDetail(customerDocumentId);
					return customerDocumentDetailOTO;
				},
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDocumentDetailOTO customerDocumentDetail = methodCallResult.getResult();

		Assert.assertNotNull(customerDocumentDetail);

		final String testKeyword = "Modified keyword";
		final String testDescription = "Modified description";
		final Boolean testInternal = false;

		final BCigdChangedCustomerDocumentITO changedCustomerDocumentITO = new BCcgdChangedCustomerDocumentITO();
		changedCustomerDocumentITO.setDataDocumentId(customerDocumentDetail.getDataDocumentId());
		changedCustomerDocumentITO.setKeyword(testKeyword);
		changedCustomerDocumentITO.setDescription(testDescription);
		changedCustomerDocumentITO.setDocumentId(null);
		changedCustomerDocumentITO.setIsInternal(false);
		changedCustomerDocumentITO.setChangeTimestamp(customerDocumentDetail.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerDocumentResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerDocument(changedCustomerDocumentITO),
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerDocumentResult.isTestSkipped()) {
			return;
		}

		BCiCustomerDocumentDetailOTO customerDocumentModifiedDetail = customerFacade.getCustomerDocumentDetail(customerDocumentId);
		Assert.assertNotNull(customerDocumentModifiedDetail);
		Assert.assertEquals(customerDocumentModifiedDetail.getKeyword(), testKeyword);
		Assert.assertEquals(customerDocumentModifiedDetail.getDescription(), testDescription);
		Assert.assertNull(customerDocumentModifiedDetail.getDocument());
		Assert.assertFalse(customerDocumentModifiedDetail.getIsInternal());
	}

	/**
	 * Tests {@link BCiCustomerFacade#deleteCustomerDocument(BCcDataId)}
	 */
	@Test
	public void testDeleteCustomerDocument() {

		final BCcDataId customerDocumentId = customerFacadeTestParameter.getCustomerDocumentTestParameter().getCustomerDocumentId();

		if (customerDocumentId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteCustomerDocumentResult = BCsAssert.assertMethodCall(
				() -> customerFacade.deleteCustomerDocument(customerDocumentId),
				customerFacadeTestParameter.getCustomerDocumentTestParameter().getExpectedExceptions().getExpectedDeletionException());

		if (deleteCustomerDocumentResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiDataDocumentDetailOTO customerDocumentDetailOTO = customerFacade.getCustomerDocumentDetail(customerDocumentId);
			return customerDocumentDetailOTO;
		}, BCxDataNotFoundException.class);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerOriginList(BCcDataId)}
	 */
	@Test
	public void testGetCustomerOriginList() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginGroupList = customerFacade.getCustomerOriginGroupList();
		Assert.assertNotNull(customerOriginGroupList);

		for (BCiKeyValueOTO<BCcDataId, String> customerOriginGroupOTO : customerOriginGroupList) {
			List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(customerOriginGroupOTO.getId());
			Assert.assertNotNull(customerOriginList);
		}
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerClassificationList(BCnCustomerCareType)}
	 */
	@Test
	public void testGetCustomerClassificationList() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = customerFacade.getCustomerClassificationList(BCnCustomerCareType.KEY_ACCOUNT_MANAGER);
		Assert.assertNotNull(customerClassificationList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerBranchList()}
	 */
	@Test
	public void testGetCustomerBranchList() {
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList();
		Assert.assertNotNull(customerBranchList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#updateCustomers(BCnMandant)}
	 */
	@Test
	public void testUpdateCustomers() {
		BCsAssert.assertMethodCall(
				() -> customerFacade.updateCustomers(customerFacadeTestParameter.getUser().getMandant()),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomersUpdatingException());
	}

	/**
	 * Resolves the first available contract type
	 *
	 * @param aMandant the mandant
	 * @param aDealerId the identifier of the dealer
	 * @param aCustomerId the identifier of the customer
	 * @return the identifier of the contract type
	 */
	private BCcDataId resolveAvailableContractTypeId(BCnMandant aMandant, BCcDataId aDealerId, BCcDataId aCustomerId) {

		List<BCiCustomerContractTypeOTO> availableContractTypeList = customerContractFacade.getAvailableCustomerContractTypeList(
				aDealerId,
				aCustomerId,
				null);

		for (BCiCustomerContractTypeOTO customerContractTypeOTO : availableContractTypeList) {

			if (BCnMandant.PEUGEOT.equals(aMandant)) {
				if (!("Aufbauhersteller").equals(customerContractTypeOTO.getText())
						&& !("Aufbauhersteller TYP2").equals(customerContractTypeOTO.getText())) {
					return customerContractTypeOTO.getId();
				}
			}
			else if (BCnMandant.CITROEN.equals(aMandant)) {
				if (("Kundengruppe \"M\"").equals(customerContractTypeOTO.getText())) {
					return customerContractTypeOTO.getId();
				}
			}
			else if (BCnMandant.DS.equals(aMandant)) {
				if (("Kundengruppe \"M\"").equals(customerContractTypeOTO.getText())) {
					return customerContractTypeOTO.getId();
				}
			}
		}

		return null;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerFacadeTestParameter;
	}

}
