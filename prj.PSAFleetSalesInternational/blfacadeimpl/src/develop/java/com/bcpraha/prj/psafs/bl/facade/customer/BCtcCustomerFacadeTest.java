package com.bcpraha.prj.psafs.bl.facade.customer;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerLeaserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdConsentToPersonalDataProcessingITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerAreaAssigmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolProfileITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolProfileLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCarPoolSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCareTypeModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerDvlaITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSalesAreaItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerSubsidiaryItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdExternalCustomerIdentificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerRrdiNumberRelationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewSimplifiedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDvlaITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDvlaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestGroupOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInterestOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerIdentificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiExternalCustomerIdentificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerRrdiNumberRelationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewSimplifiedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerSubsidiaryDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdConsentToPersonalDataProcessingITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerAreaAssigmentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCarPoolProfileLeaserItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerCareTypeModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerDvlaITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSalesAreaItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdCustomerSubsidiaryItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCcgdCustomerReportITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;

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
	private BCiCustomerFacade customerFacade;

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

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();
		testBrowseViewMethod(
				e -> customerFacade.getCustomerBrowseView(e),
				e -> customerFacade.getCustomerBrowseTotalCount(e),
				customerTestParameter.getCustomerFilterCondition(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				customerTestParameter.getExpectedCustomerCount(),
				customerTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getCustomerBrowseExportAsyncProcess(com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerBrowseExportAsyncProcess() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> customerFacade.getCustomerBrowseExportAsyncProcess(e),
				customerTestParameter.getCustomerFilterCondition(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_ITEM_OTO.class,
				customerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getUserCustomerOverview(BCcDataId, boolean, boolean)}
	 */
	@Test
	public void testGetUserCustomerOverview() {

		if (BCnUserRoleGroup.DEALER.equals(getSessionUser().getCurrentUserRole().getUserRoleGroup())) {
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

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();
		testViewDetailMethod(
				customerTestParameter.getCustomerId(),
				customerFacade::getCustomerInfo,
				customerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerDetail() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();
		testViewDetailMethod(
				customerTestParameter.getCustomerId(),
				customerFacade::getCustomerDetail,
				customerTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#createCustomer(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerITO)}
	 */
	@Test()
	public void testCreateCustomer() {

		Class<?> expectedCreationException = customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCreationException();
		BCiMethodCallResult<BCiCustomerWizardOTO> customerWizardForNewCustomerResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerWizardOTO customerWizardOTO = customerFacade.getCustomerWizardForNewCustomer();
					return customerWizardOTO;
				},
				expectedCreationException);

		if (customerWizardForNewCustomerResult.isTestSkipped()) {
			return;
		}

		BCiCustomerWizardOTO customerWizardOTO = customerWizardForNewCustomerResult.getResult();
		BCiCustomerAddressDataOTO customerAddressOTO = customerWizardOTO.getCustomerAddress();

		Assert.assertFalse(customerAddressOTO.getAvailableCustomerCareTypeList().isEmpty());

		List<BCiKeyValueOTO<BCcDataId, String>> countryList = customerFacade.getAvailableCountryList();
		BCiKeyValueOTO<BCcDataId, String> countryOTO = countryList.get(0);

		BCnCustomerMarketDependentCareType customerCareType = customerAddressOTO.getAvailableCustomerCareTypeList().get(0);
		List<BCiCustomerBusinessTypeOTO> customerBusinessTypeList = customerFacade.getAvailableCustomerBusinessTypeList(
				null,
				customerCareType);
		BCiCustomerBusinessTypeOTO customerBusinessTypeOTO = customerBusinessTypeList.get(0);
		boolean isLeaser = Boolean.TRUE.equals(customerBusinessTypeOTO.getIsLeaser());

		// use the current list of customer DVLAs (empty) - no modification
		List<BCiCustomerDvlaITO> customerDvlaITOList = convertCustomerDvlaTOList(customerAddressOTO.getCustomerDvlaList());

		BCcDataId preferredKamDistrictId = null;
		List<BCiCustomerSalesAreaItemITO> customerSalesAreaITOList = Collections.emptyList();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType.getCustomerCareType())) {
			List<BCiKamDistrictAssigmentOTO> kamDistrictAssigmentList = customerFacade.getAvailableKamDistrictAssigmentList(null, null);
			preferredKamDistrictId = kamDistrictAssigmentList.stream()
					.filter(e -> e.getResponsibleUserId() != null)
					.map(BCiKeyValueOTO::getId)
					.findAny()
					.orElse(null);

			if (preferredKamDistrictId == null) {
				/* HPTASK simon.kohout 09.12.2020 2:16  */
				return;
			}
		}
		else {
			customerSalesAreaITOList = resolveCustomerSalesAreaList(null);

			/* HPTASK simon.kohout 09.12.2020 2:10  */
			if (customerSalesAreaITOList.isEmpty()) {
				return;
			}
		}

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(null, customerCareType);
		BCiKeyValueOTO<BCcDataId, String> customerOriginOTO = customerOriginList.get(0);

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList(null);
		Assert.assertFalse(customerBranchList.isEmpty());

		BCiCustomerCareDataOTO customerCareDataOTO = customerFacade.getCustomerCareDataForNewCustomer(customerCareType, null);

		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = customerFacade.getCustomerClassificationList(
				null,
				customerCareDataOTO.getCustomerCareType());

		BCigdNewCustomerAddressDataITO customerAddressDataITO = new BCcgdNewCustomerAddressDataITO();
		customerAddressDataITO.setCustomerNationalIdent("Test CustomerNationalIdent");
		customerAddressDataITO.setCustomerVatIdent("12358");
		customerAddressDataITO.setCustomerLegalName("Test company");
		customerAddressDataITO.setCustomerCommercialName("Test CustomerCommercialName");
		customerAddressDataITO.setDunsNumber("Test DUNS123");
		customerAddressDataITO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		customerAddressDataITO.setCustomerCareType(customerCareType);
		customerAddressDataITO.setCustomerBusinessTypeId(customerBusinessTypeOTO.getId());
		customerAddressDataITO.setLeaser(isLeaser);
		customerAddressDataITO.setLeaserType(isLeaser ? BCnCustomerLeaserType.EXTERNAL : null);
		customerAddressDataITO.setTcoCode(null);
		customerAddressDataITO.setCcbCode(null);
		customerAddressDataITO.setCustomerOriginId(customerOriginOTO.getId());
		customerAddressDataITO.setStreet("Jindřišská");
		customerAddressDataITO.setStreetNumber("1");
		customerAddressDataITO.setCity("Praha 1");
		customerAddressDataITO.setZip("111 50");
		customerAddressDataITO.setProvince("Test Province");
		customerAddressDataITO.setCountryId(countryOTO.getId());
		customerAddressDataITO.setCustomerAddress1("Test CustomerAddress1");
		customerAddressDataITO.setCustomerAddress2("Test CustomerAddress2");
		customerAddressDataITO.setPhone("123 456 788");
		customerAddressDataITO.setFax("122 654 987");
		customerAddressDataITO.setEmail("company@test.com");
		customerAddressDataITO.setWww("company.test.com");
		customerAddressDataITO.setLanguageId(null);
		customerAddressDataITO.setCustomerDvlaList(customerDvlaITOList);

		BCigdCustomerAreaAssigmentITO customerAreaAssigmentOTO = new BCcgdCustomerAreaAssigmentITO();
		customerAreaAssigmentOTO.setCustomerSalesAreaList(customerSalesAreaITOList);
		customerAreaAssigmentOTO.setPreferredKamDistrictId(preferredKamDistrictId);
		customerAreaAssigmentOTO.setCustomerClassificationId(customerClassificationList.isEmpty()
				? null
				: customerClassificationList.get(0).getId());

		BCigdNewCustomerCareDataITO customerCareDataITO = new BCcgdNewCustomerCareDataITO();
		customerCareDataITO.setCustomerBranchId(customerBranchList.get(0).getId());
		customerCareDataITO.setCustomerActivityCode(null);
		customerCareDataITO.setPublicCompany(false);
		customerCareDataITO.setCustomerBusinessClassificationId(null);
		customerCareDataITO.setCustomerCategoryId(null);
		customerCareDataITO.setCustomerBranchExperience(null);
		customerCareDataITO.setCustomerBranchExperienceComment(null);
		customerCareDataITO.setCustomerTrafficLightId(null);
		customerCareDataITO.setCustomerTrafficLightComment(null);
		customerCareDataITO.setCustomerAreaAssigment(customerAreaAssigmentOTO);
		customerCareDataITO.setExternalIfdbCustomerIdentificationList(Collections.emptyList());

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
		mainCustomerPersonITO.setSecretaryCustomerPersonId(null);
		mainCustomerPersonITO.setConsentToPersonalDataProcessing(newConsentToPersonalDataProcessingITO);
		mainCustomerPersonITO.setCustomerPersonInterestList(customerPersonInterestList);
		mainCustomerPersonITO.setCustomerPersonResponsiblePersonList(customerPersonResponsiblePersonList);

		final BCigdNewCustomerITO newCustomerITO = new BCcgdNewCustomerITO();
		newCustomerITO.setCustomerAddress(customerAddressDataITO);
		newCustomerITO.setCustomerCare(customerCareDataITO);
		newCustomerITO.setMainCustomerPerson(mainCustomerPersonITO);

		BCiMethodCallResult<BCiCustomerCreationResultOTO> createCustomerResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCreationResultOTO customerCreationResultOTO = customerFacade.createCustomer(newCustomerITO);
					return customerCreationResultOTO;
				},
				expectedCreationException);

		if (createCustomerResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCreationResultOTO customerCreationResultOTO = createCustomerResult.getResult();

		final BCcDataId customerId = customerCreationResultOTO.getCustomerId();

		BCiCustomerDetailOTO customerDetailOTO = customerFacade.getCustomerDetail(customerId);
		BCiCustomerAddressDataOTO customerAddressDataOTO = customerFacade.getCustomerAddressData(customerId);

		Assert.assertNotNull(customerAddressDataOTO);
		Assert.assertNotNull(customerAddressDataOTO.getCustomerAddressCreatedAt());
		Assert.assertEquals(customerAddressDataOTO.getCustomerDvlaList().size(), customerDvlaITOList.size());

		Assert.assertNotNull(customerDetailOTO);
		Assert.assertNotNull(customerDetailOTO.getCustomerId());

		Assert.assertEquals(customerDetailOTO.getCustomerLegalName(), customerAddressDataITO.getCustomerLegalName());
		Assert.assertEquals(customerDetailOTO.getStreet(), customerAddressDataITO.getStreet());
		Assert.assertEquals(customerDetailOTO.getStreetNumber(), customerAddressDataITO.getStreetNumber());
		Assert.assertEquals(customerDetailOTO.getCity(), customerAddressDataITO.getCity());
		Assert.assertEquals(customerDetailOTO.getZip(), customerAddressDataITO.getZip());
		Assert.assertEquals(customerDetailOTO.getPhone(), customerAddressDataITO.getPhone());
		Assert.assertEquals(customerDetailOTO.getFax(), customerAddressDataITO.getFax());
		Assert.assertEquals(customerDetailOTO.getEmail(), customerAddressDataITO.getEmail());
		Assert.assertEquals(customerDetailOTO.getWww(), customerAddressDataITO.getWww());
		Assert.assertNotNull(customerDetailOTO.getCustomerOrigin());
		Assert.assertNull(customerDetailOTO.getMasterCustomer());
		Assert.assertEquals(customerDetailOTO.getCustomerRelationType(), BCnCustomerRelationType.NONE);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#getSimplifiedCustomerCreationDataForNew()}}
	 */
	@Test()
	public void testGetSimplifiedCustomerCreationDataForNew() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();
		BCsAssert.assertMethodCall(
				() -> customerFacade.getSimplifiedCustomerCreationDataForNew(),
				customerTestParameter.getExpectedExceptions().getExpectedSimplifiedCustomerCreationException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#createSimplifiedCustomer(BCiNewSimplifiedCustomerITO)}
	 */
	@Test()
	public void testCreateSimplifiedCustomer() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		List<BCiKeyValueOTO<BCcDataId, String>> countryList = customerFacade.getAvailableCountryList();
		BCiKeyValueOTO<BCcDataId, String> countryOTO = countryList.get(0);

		BCcgdNewSimplifiedCustomerITO simplifiedCustomerITO = new BCcgdNewSimplifiedCustomerITO();
		simplifiedCustomerITO.setCustomerNationalIdent("Test CustomerNationalIdent");
		simplifiedCustomerITO.setCustomerLegalName("Test company");
		simplifiedCustomerITO.setStreet("Jindřišská");
		simplifiedCustomerITO.setStreetNumber("1");
		simplifiedCustomerITO.setCity("Praha 1");
		simplifiedCustomerITO.setZip("111 50");
		simplifiedCustomerITO.setCountryId(countryOTO.getId());
		simplifiedCustomerITO.setCustomerAddress1("Test CustomerAddress1");
		simplifiedCustomerITO.setCustomerAddress2("Test CustomerAddress2");
		simplifiedCustomerITO.setPhone("123 456 788");
		simplifiedCustomerITO.setPreferredKamDistrictId(null);

		BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCreationResultOTO customerCreationResultOTO = customerFacade.createSimplifiedCustomer(simplifiedCustomerITO);
					return customerCreationResultOTO;
				},
				customerTestParameter.getExpectedExceptions().getExpectedSimplifiedCustomerCreationException());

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
	 * Tests {@link BCiCustomerFacade#scheduleExternalSystemCustomerDataExport(BCcDataId)}
	 */
	@Test
	public void testScheduleExternalSystemCustomerDataExport() {

		final BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();

		BCsAssert.assertMethodCall(
				() -> customerFacade.scheduleExternalSystemCustomerDataExport(customerId),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedExternalSystemCustomerDataExportSchedulingException());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerReportDetail(BCcDataId, BCnCustomerReportType, BCcDataId)}
	 */
	@Test
	public void testGetCustomerReportDetail() {

		final BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();
		BCiCustomerReportTestParameter customerReportTestParameter = customerFacadeTestParameter.getCustomerReportTestParameter();

		BCsAssert.assertMethodCall(
				() -> customerFacade.getCustomerReportDetail(
						customerId,
						customerReportTestParameter.getCustomerReportType(),
						customerReportTestParameter.getLeaserCustomerId()),
				customerReportTestParameter.getExpectedExceptions().getExpectedCustomerReportDetailViewingException());

	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerReportLeaserList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCustomerReportLeaserList() {

		final BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();
		BCiMethodCallResult<List<BCiCustomerKeyValueOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerFacade.getAvailableCustomerReportLeaserList(customerId),
				customerFacadeTestParameter.getCustomerReportTestParameter().getExpectedExceptions().getExpectedCustomerReportDetailViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiCustomerKeyValueOTO> customerList = methodCallResult.getResult();
		Assert.assertNotNull(customerList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableProtocolReportInfoList(BCcDataId, BCnCustomerReportType, BCcDataId, BCcDataId, Date, Date, List)}
	 */
	@Test
	public void testGetAvailableProtocolReportInfoList() {

		final BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();
		BCiMethodCallResult<List<BCiProtocolReportInfoItemOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerFacade.getAvailableProtocolReportInfoList(customerId, BCnCustomerReportType.CUSTOMER, null, null, null, null, null),
				customerFacadeTestParameter.getCustomerReportTestParameter().getExpectedExceptions().getExpectedCustomerReportDetailViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiProtocolReportInfoItemOTO> protocolReportInfoList = methodCallResult.getResult();
		Assert.assertNotNull(protocolReportInfoList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerReportAsyncProcess(BCiCustomerReportITO)}
	 */
	@Test
	public void testGetCustomerReportAsyncProcess() {

		BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();
		BCiCustomerReportTestParameter customerReportTestParameter = customerFacadeTestParameter.getCustomerReportTestParameter();

		BCcgdCustomerReportITO customerReportITO = new BCcgdCustomerReportITO();
		customerReportITO.setCustomerId(customerId);
		customerReportITO.setCustomerReportType(customerReportTestParameter.getCustomerReportType());
		customerReportITO.setCustomerLeaserId(customerReportTestParameter.getLeaserCustomerId());
		customerReportITO.setCustomerReportPartList(customerReportTestParameter.getCustomerReportPartList());
		customerReportITO.setProtocolValidSince(null);
		customerReportITO.setProtocolValidUntil(null);
		customerReportITO.setProtocolValidityPeriodFilterUsedForCarModels(true);
		customerReportITO.setProtocolList(customerReportTestParameter.getProtocolIdList());
		customerReportITO.setBonusValidSince(null);
		customerReportITO.setBonusValidUntil(null);
		customerReportITO.setBonusList(customerReportTestParameter.getBonusIdList());
		customerReportITO.setComment("Test");
		customerReportITO.setLanguageId(customerReportTestParameter.getLanguageId());

		assertDataGenerationAsyncMethodCall(
				() -> customerFacade.getCustomerReportAsyncProcess(customerReportITO),
				customerReportTestParameter.getExpectedExceptions().getExpectedCustomerReportGenerationException());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerLeaserProtocolCarModelVersionReportAsyncProcess(BCiCustomerReportITO)}
	 */
	@Test
	public void testGetCustomerLeaserProtocolCarModelVersionReportAsyncProcess() {

		BCcDataId customerId = customerFacadeTestParameter.getCustomerTestParameter().getCustomerId();
		BCiCustomerReportTestParameter customerReportTestParameter = customerFacadeTestParameter.getCustomerReportTestParameter();

		BCcgdCustomerReportITO customerReportITO = new BCcgdCustomerReportITO();
		customerReportITO.setCustomerId(customerId);
		customerReportITO.setCustomerReportType(customerReportTestParameter.getCustomerReportType());
		customerReportITO.setCustomerLeaserId(customerReportTestParameter.getLeaserCustomerId());
		customerReportITO.setCustomerReportPartList(Collections.emptyList());
		customerReportITO.setProtocolValidSince(null);
		customerReportITO.setProtocolValidUntil(null);
		customerReportITO.setProtocolValidityPeriodFilterUsedForCarModels(true);
		customerReportITO.setBonusValidSince(null);
		customerReportITO.setBonusValidUntil(null);
		customerReportITO.setBonusList(Collections.emptyList());
		customerReportITO.setProtocolList(customerReportTestParameter.getProtocolIdList());
		customerReportITO.setComment("Test");
		customerReportITO.setLanguageId(customerReportTestParameter.getLanguageId());

		assertDataGenerationAsyncMethodCall(
				() -> customerFacade.getCustomerLeaserProtocolCarModelVersionReportAsyncProcess(customerReportITO),
				customerReportTestParameter.getExpectedExceptions().getExpectedCustomerLeaserProtocolCarModelVersionReportGenerationException());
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
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerAddressDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerAddressDataOTO customerAddressDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerAddressDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerAddressData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerAddressDataITO, List)}
	 */
	@Test
	public void testModifyCustomerAddressData() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<BCiCustomerAddressDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerAddressDataOTO customerAddressDataOTO = customerFacade.getCustomerAddressData(customerTestParameter.getCustomerId());
					return customerAddressDataOTO;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerAddressDataViewingException());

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

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(
				customerAddressDataOTO.getCustomerId(),
				customerAddressDataOTO.getCustomerCareType());
		BCiCustomerBusinessTypeOTO customerBusinessTypeOTO = customerFacade.getAvailableCustomerBusinessTypeList(
				customerTestParameter.getCustomerId(),
				customerAddressDataOTO.getCustomerCareType()).get(0);
		List<String> customerDvlaCodeList = customerTestParameter.getCustomerDvlaCodeList();
		List<BCiCustomerDvlaITO> customerDvlaITOList = customerDvlaCodeList.stream().map(e -> {
			BCcgdCustomerDvlaITO customerDvlaITO = new BCcgdCustomerDvlaITO();
			customerDvlaITO.setCustomerDvlaId(null);
			customerDvlaITO.setDvlaCode(e);
			return customerDvlaITO;
		}).collect(Collectors.toList());

		boolean isLeaser =
				customerBusinessTypeOTO.getIsLeaser() != null ? customerBusinessTypeOTO.getIsLeaser() : customerAddressDataOTO.isLeaser();

		final BCigdChangedCustomerAddressDataITO changedCustomerAddressDataITO = new BCcgdChangedCustomerAddressDataITO();
		changedCustomerAddressDataITO.setCustomerId(customerAddressDataOTO.getCustomerId());
		changedCustomerAddressDataITO.setCustomerLegalName(customerAddressDataOTO.getCustomerLegalName());
		changedCustomerAddressDataITO.setCustomerNationalIdent(StringUtils.isEmpty(customerAddressDataOTO.getCustomerNationalIdent())
				? "abc7853"
				: customerAddressDataOTO.getCustomerNationalIdent());
		changedCustomerAddressDataITO.setCustomerVatIdent("12358");
		changedCustomerAddressDataITO.setCustomerCommercialName(customerAddressDataOTO.getCustomerCommercialName());
		changedCustomerAddressDataITO.setDunsNumber(customerAddressDataOTO.getDunsNumber());
		changedCustomerAddressDataITO.setCustomerType(availableCustomerTypes[0]);
		changedCustomerAddressDataITO.setCustomerBusinessTypeId(customerBusinessTypeOTO.getId());
		changedCustomerAddressDataITO.setLeaser(isLeaser);
		changedCustomerAddressDataITO.setLeaserType(isLeaser ? BCnCustomerLeaserType.EXTERNAL : null);
		changedCustomerAddressDataITO.setTcoCode(isLeaser ? "TE" : null);
		changedCustomerAddressDataITO.setCcbCode(customerAddressDataOTO.getCcbCode());
		changedCustomerAddressDataITO.setCustomerOriginId(customerOriginList.get(0).getId());
		changedCustomerAddressDataITO.setStreet(customerAddressDataOTO.getStreet());
		changedCustomerAddressDataITO.setStreetNumber(customerAddressDataOTO.getStreetNumber());
		changedCustomerAddressDataITO.setCity(customerAddressDataOTO.getCity());
		changedCustomerAddressDataITO.setZip(customerAddressDataOTO.getZip());
		changedCustomerAddressDataITO.setProvince(customerAddressDataOTO.getProvince());
		changedCustomerAddressDataITO.setCountryId(
				customerAddressDataOTO.getCountry() == null ? null : customerAddressDataOTO.getCountry().getId());
		changedCustomerAddressDataITO.setCustomerAddress1(customerAddressDataOTO.getCustomerAddress1());
		changedCustomerAddressDataITO.setCustomerAddress2(customerAddressDataOTO.getCustomerAddress2());
		changedCustomerAddressDataITO.setPhone(testPhone);
		changedCustomerAddressDataITO.setFax(testFax);
		changedCustomerAddressDataITO.setEmail(testEmail);
		changedCustomerAddressDataITO.setWww(testWww);
		changedCustomerAddressDataITO.setLanguageId(null);
		changedCustomerAddressDataITO.setCustomerDvlaList(customerDvlaITOList);
		changedCustomerAddressDataITO.setChangeTimestamp(customerAddressDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiModificationResultOTO> modifyCustomerAddressDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerAddressData(changedCustomerAddressDataITO, List.of("CLMC")),
				customerTestParameter.getExpectedExceptions().getExpectedCustomerAddressDataModificationException());
		if (modifyCustomerAddressDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerAddressDataOTO modifiedCustomerAddressDataOTO = customerFacade.getCustomerAddressData(customerTestParameter.getCustomerId());
		Assert.assertNotNull(modifiedCustomerAddressDataOTO);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getCustomerType(), changedCustomerAddressDataITO.getCustomerType());
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getEmail(), testEmail);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getPhone(), testPhone);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getFax(), testFax);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getWww(), testWww);
		Assert.assertEquals(modifiedCustomerAddressDataOTO.getCustomerDvlaList().size(), customerDvlaITOList.size());

		// Checking the CustomerDvlaList - sort the lists, then compare their TO contents
		List<BCiCustomerDvlaOTO> modifiedCustomerDvlaOTOList = modifiedCustomerAddressDataOTO.getCustomerDvlaList();
		modifiedCustomerDvlaOTOList.sort(Comparator.comparing(BCiCustomerDvlaOTO::getDvlaCode));
		customerDvlaITOList = customerDvlaITOList.stream()  // the original list may be unmodifiable -> can't be sorted directly
				.sorted(Comparator.comparing(BCiCustomerDvlaITO::getDvlaCode))
				.collect(Collectors.toList());
		for (int i = 0; i < modifiedCustomerDvlaOTOList.size(); ++i) {
			BCiCustomerDvlaOTO customerDvlaOTO = modifiedCustomerDvlaOTOList.get(i);
			BCiCustomerDvlaITO customerDvlaITO = customerDvlaITOList.get(i);

			Assert.assertEquals(customerDvlaOTO.getDvlaCode(), customerDvlaITO.getDvlaCode());
			Assert.assertNotNull(customerDvlaOTO.getCustomerDvlaId());
		}
	}

	/**
	 * Converts list of OTOs to list of ITOs.
	 *
	 * @param aCustomerDvlaOTOList customer DVLA OTO list
	 * @return customer DVLA ITO list
	 */
	private List<BCiCustomerDvlaITO> convertCustomerDvlaTOList(List<BCiCustomerDvlaOTO> aCustomerDvlaOTOList) {
		return aCustomerDvlaOTOList.stream()
				.map(oto -> {
					BCigdCustomerDvlaITO customerDvlaITO = new BCcgdCustomerDvlaITO();
					customerDvlaITO.setCustomerDvlaId(oto.getCustomerDvlaId());
					customerDvlaITO.setDvlaCode(oto.getDvlaCode());
					return customerDvlaITO;
				})
				.collect(Collectors.toList());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerCareData(BCcDataId)}
	 */
	@Test()
	public void testGetCustomerCareData() {

		BCiMethodCallResult<BCiCustomerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCareDataOTO customerCareDataOTO = customerFacade.getCustomerCareData(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
					return customerCareDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerCareDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCareDataOTO customerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerCareDataOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerFacade#modifyCustomerCareData(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerCareDataITO, List)}
	 */
	@Test
	public void testModifyCustomerCareData() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<BCiCustomerCareDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCareDataOTO customerCareDataOTO = customerFacade.getCustomerCareData(customerTestParameter.getCustomerId());
					return customerCareDataOTO;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerCareDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCareDataOTO customerCareDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerCareDataOTO);

		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = customerCareDataOTO.getCustomerAreaAssigment();

		List<BCiCustomerSalesAreaItemITO> customerSalesAreaList = Collections.emptyList();
		if (BCnPermissionLevel.ENABLED.equals(customerAreaAssigmentOTO.getCustomerCareSalesAreaFieldsPermissionLevel())) {
			customerSalesAreaList = resolveCustomerSalesAreaList(customerCareDataOTO.getCustomerId());
		}

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList(customerTestParameter.getCustomerId());
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryList = customerFacade.getAvailableCustomerCategoryList();
		List<BCiCustomerTrafficLightOTO> customerTrafficLightList = customerFacade.getAvailableCustomerTrafficLightList(
				customerTestParameter.getCustomerId());

		BCigdCustomerAreaAssigmentITO customerAreaAssigmentITO = new BCcgdCustomerAreaAssigmentITO();
		customerAreaAssigmentITO.setPreferredKamDistrictId(customerAreaAssigmentOTO.getPreferredKamDistrict() == null ? null
				: customerAreaAssigmentOTO.getPreferredKamDistrict().getId());
		customerAreaAssigmentITO.setCustomerSalesAreaList(customerSalesAreaList);
		customerAreaAssigmentITO.setCustomerClassificationId(customerAreaAssigmentOTO.getCustomerClassification() == null ? null
				: customerAreaAssigmentOTO.getCustomerClassification().getId());

		boolean externalCustomerIdentificationListModified = customerTestParameter.isExternalCustomerIdentificationListModified();
		List<BCiExternalCustomerIdentificationITO> externalCustomerIdentificationList = customerCareDataOTO.getExternalIfdbCustomerIdentificationList().stream()
				.map((Function<BCiExternalCustomerIdentificationOTO, BCiExternalCustomerIdentificationITO>) aBCiExternalCustomerIdentificationOTO -> {
					BCcgdExternalCustomerIdentificationITO externalCustomerIdentificationITO = new BCcgdExternalCustomerIdentificationITO();
					externalCustomerIdentificationITO.setMandant(aBCiExternalCustomerIdentificationOTO.getMandant());
					externalCustomerIdentificationITO.setExternalCustomerIdent(externalCustomerIdentificationListModified
							? "newIdent"
							: aBCiExternalCustomerIdentificationOTO.getExternalCustomerIdent());
					return externalCustomerIdentificationITO;
				})
				.collect(Collectors.toList());

		final BCigdChangedCustomerCareDataITO changedCustomerCareDataITO = new BCcgdChangedCustomerCareDataITO();
		changedCustomerCareDataITO.setCustomerId(customerCareDataOTO.getCustomerId());
		changedCustomerCareDataITO.setCustomerBranchId(customerBranchList.get(0).getId());
		changedCustomerCareDataITO.setCustomerActivityCode(null);
		changedCustomerCareDataITO.setPublicCompany(false);
		changedCustomerCareDataITO.setCustomerBusinessClassificationId(null);
		changedCustomerCareDataITO.setCustomerCategoryId(customerCategoryList.get(0).getId());
		changedCustomerCareDataITO.setCustomerBranchExperience(null);
		changedCustomerCareDataITO.setCustomerBranchExperienceComment(null);
		changedCustomerCareDataITO.setCustomerTrafficLightId(customerTrafficLightList.get(0).getId());
		changedCustomerCareDataITO.setCustomerTrafficLightComment(null);
		changedCustomerCareDataITO.setCustomerAreaAssigment(customerAreaAssigmentITO);
		changedCustomerCareDataITO.setExternalIfdbCustomerIdentificationList(externalCustomerIdentificationList);
		changedCustomerCareDataITO.setChangeTimestamp(customerCareDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiProcessAwareModificationResultOTO> modifyCustomerCareDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerCareData(changedCustomerCareDataITO, Arrays.asList("SCMMC")),
				customerTestParameter.getExpectedExceptions().getExpectedCustomerCareDataModificationException());

		if (modifyCustomerCareDataResult.isTestSkipped()) {
			return;
		}

		BCiProcessAwareModificationResultOTO result = modifyCustomerCareDataResult.getResult();
		if (result.getProcessId() != null) {
			assertProcessIsFinished(result.getProcessId());
		}

		BCiCustomerCareDataOTO modifiedCustomerCareDataOTO = customerFacade.getCustomerCareData(customerTestParameter.getCustomerId());
		Assert.assertNotNull(modifiedCustomerCareDataOTO);
		Assert.assertEquals(modifiedCustomerCareDataOTO.getCustomerBranch() == null ? null
				: modifiedCustomerCareDataOTO.getCustomerBranch().getId(), changedCustomerCareDataITO.getCustomerBranchId());
		BCiCustomerAreaAssigmentOTO modifiedCustomerAreaAssigmentOTO = modifiedCustomerCareDataOTO.getCustomerAreaAssigment();
		Assert.assertNotNull(modifiedCustomerAreaAssigmentOTO);

		if (customerAreaAssigmentOTO.getPreferredKamDistrict() == null) {
			Assert.assertNull(modifiedCustomerAreaAssigmentOTO.getPreferredKamDistrict());
		}
		else {
			Assert.assertNotNull(modifiedCustomerAreaAssigmentOTO.getPreferredKamDistrict());
		}
		if (customerAreaAssigmentOTO.getCustomerClassification() == null) {
			Assert.assertNull(modifiedCustomerAreaAssigmentOTO.getCustomerClassification());
		}
		else {
			Assert.assertNotNull(modifiedCustomerAreaAssigmentOTO.getCustomerClassification());
		}
		Assert.assertEquals(customerSalesAreaList.size(), modifiedCustomerAreaAssigmentOTO.getCustomerSalesAreaList().size());
	}

	/**
	 * Tests {@link BCiCustomerFacade#modifyCustomerCareType(BCiCustomerCareTypeModificationDataITO)}
	 */
	@Test
	public void testModifyCustomerCareType() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<BCiCustomerCareTypeModificationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> customerFacade.getCustomerCareTypeModificationData(customerTestParameter.getCustomerId()),
				customerTestParameter.getExpectedExceptions().getExpectedCustomerCareTypeModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerCareTypeModificationDataOTO customerCareTypeModificationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerCareTypeModificationDataOTO);

		if (customerCareTypeModificationDataOTO.getCustomerBusinessType() == null) {
			return;
		}

		BCnCustomerCareType customerCareType = customerCareTypeModificationDataOTO.getCustomerCareType().getCustomerCareType();
		BCiCustomerAreaAssigmentOTO customerAreaAssigmentOTO = customerCareTypeModificationDataOTO.getCustomerAreaAssigment();

		BCcDataId preferredKamDistrictId;
		List<BCiCustomerSalesAreaItemITO> customerSalesAreaITOList = Collections.emptyList();
		if (BCnCustomerCareType.KEY_ACCOUNT_MANAGER.equals(customerCareType)) {
			List<BCiKamDistrictAssigmentOTO> kamDistrictAssigmentList = customerFacade.getAvailableKamDistrictAssigmentList(
					customerCareTypeModificationDataOTO.getCustomerId(), null);
			preferredKamDistrictId = kamDistrictAssigmentList.stream()
					.filter(e -> e.getResponsibleUserId() != null)
					.map(BCiKeyValueOTO::getId)
					.findAny()
					.orElse(null);

			if (preferredKamDistrictId == null) {
				return;
			}
		}
		else {
			customerSalesAreaITOList = resolveCustomerSalesAreaList(customerCareTypeModificationDataOTO.getCustomerId());

			if (customerSalesAreaITOList.isEmpty()) {
				return;
			}
		}

		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = customerFacade.getCustomerClassificationList(
				customerCareTypeModificationDataOTO.getCustomerId(),
				customerCareTypeModificationDataOTO.getCustomerCareType());
		BCiKeyValueOTO<BCcDataId, String> customerClassificationOTO = !customerClassificationList.isEmpty()
				? customerClassificationList.get(0)
				: null;

		BCigdCustomerAreaAssigmentITO customerAreaAssigmentITO = new BCcgdCustomerAreaAssigmentITO();

		customerAreaAssigmentITO.setPreferredKamDistrictId(customerAreaAssigmentOTO.getPreferredKamDistrict() == null ? null
				: customerAreaAssigmentOTO.getPreferredKamDistrict().getId());
		customerAreaAssigmentITO.setCustomerSalesAreaList(customerSalesAreaITOList);
		customerAreaAssigmentITO.setCustomerClassificationId(customerClassificationOTO != null ? customerClassificationOTO.getId() : null);

		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(
				customerCareTypeModificationDataOTO.getCustomerId(),
				customerCareTypeModificationDataOTO.getCustomerCareType());
		BCiKeyValueOTO<BCcDataId, String> customerOriginOTO = !customerOriginList.isEmpty() ? customerOriginList.get(0) : null;

		BCigdCustomerCareTypeModificationDataITO customerCareTypeModificationDataITO = new BCcgdCustomerCareTypeModificationDataITO();

		customerCareTypeModificationDataITO.setCustomerId(customerCareTypeModificationDataOTO.getCustomerId());
		customerCareTypeModificationDataITO.setChangeTimestamp(customerCareTypeModificationDataOTO.getChangeTimestamp());
		customerCareTypeModificationDataITO.setCustomerCareType(customerCareTypeModificationDataOTO.getCustomerCareType());
		customerCareTypeModificationDataITO.setProtocolValidUntil(customerCareTypeModificationDataOTO.getProtocolValidUntil());
		customerCareTypeModificationDataITO.setCustomerBusinessTypeId(customerCareTypeModificationDataOTO.getCustomerBusinessType().getId());
		customerCareTypeModificationDataITO.setCustomerOriginId(customerOriginOTO != null ? customerOriginOTO.getId() : null);
		customerCareTypeModificationDataITO.setCustomerAreaAssigment(customerAreaAssigmentITO);

		customerFacade.modifyCustomerCareType(customerCareTypeModificationDataITO);

	}

	private List<BCiCustomerSalesAreaItemITO> resolveCustomerSalesAreaList(
			BCcDataId aCustomerId) {

		List<BCiCustomerSalesAreaMandantOTO> customerSalesAreaMandantList = customerFacade.getAvailableCustomerSalesAreaMandantList(
				aCustomerId,
				null,
				false);

		List<BCiCustomerSalesAreaItemITO> customerSalesAreaITOList = customerSalesAreaMandantList.stream().map(e -> {
			BCiCustomerSalesAreaItemOTO customerSalesAreaItemOTO = e.getCustomerSalesAreaItem();

			List<BCiCustomerSalesAreaAssigmentOTO> customerSalesAreaAssigmentList = customerFacade.getAvailableCustomerSalesAreaAssigmentList(
					customerSalesAreaItemOTO.getMarketMandantId(), null);
			BCiCustomerSalesAreaAssigmentOTO customerSalesAreaAssigmentOTO = customerSalesAreaAssigmentList.stream().filter(
					aCustomerSalesAreaAssigmentOTO -> aCustomerSalesAreaAssigmentOTO.getResponsibleUserId() != null).findAny().orElse(null);
			if (customerSalesAreaAssigmentOTO == null) {
				return null;
			}
			return Pair.of(customerSalesAreaAssigmentOTO, customerSalesAreaItemOTO.getMarketMandantId());
		}).filter(Objects::nonNull).map(e -> {
			BCigdCustomerSalesAreaItemITO customerSalesAreaItemITO = new BCcgdCustomerSalesAreaItemITO();
			customerSalesAreaItemITO.setMarketMandantId(e.getValue());
			customerSalesAreaItemITO.setPreferredSalesAreaId(e.getKey().getId());

			return customerSalesAreaItemITO;
		}).collect(Collectors.toList());

		return customerSalesAreaITOList;
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerProfileData(BCcDataId, Integer)}
	 */
	@Test
	public void testGetCustomerProfileData() {

		BCiMethodCallResult<BCiCustomerProfileDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerProfileDataOTO customerProfileDataOTO = customerFacade.getCustomerProfileData(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
							null);
					return customerProfileDataOTO;
				},
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerProfileDataViewingException());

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

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<BCiCustomerProfileDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerProfileDataOTO customerProfileDataOTO = customerFacade.getCustomerProfileData(
							customerTestParameter.getCustomerId(),
							2020);
					return customerProfileDataOTO;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerProfileDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerProfileDataOTO customerProfileDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerProfileDataOTO);

		List<BCiCustomerCarPoolSegmentItemITO> customerCarPoolSegmentList = new ArrayList<>();
		for (Map.Entry<BCcDataId, Map<String, Integer>> entry : customerTestParameter.getCarSegmentIdCarCountMap().entrySet()) {
			BCcgdCustomerCarPoolSegmentItemITO customerCarPoolSegmentItemITO = new BCcgdCustomerCarPoolSegmentItemITO();
			customerCarPoolSegmentItemITO.setCarSegmentId(entry.getKey());
			customerCarPoolSegmentItemITO.setCarCountMap(entry.getValue());
			customerCarPoolSegmentList.add(customerCarPoolSegmentItemITO);
		}

		List<BCiCustomerCarPoolProfileLeaserItemITO> customerCarPoolProfileLeaserItemList = new ArrayList<>();
		if (customerTestParameter.getLeaserId() != null) {
			BCigdCustomerCarPoolProfileLeaserItemITO customerCarPoolProfileLeaserItemITO = new BCcgdCustomerCarPoolProfileLeaserItemITO();
			customerCarPoolProfileLeaserItemITO.setLeaserId(customerTestParameter.getLeaserId());
			customerCarPoolProfileLeaserItemITO.setLeaserPersonId(customerTestParameter.getLeaserPersonId());
			customerCarPoolProfileLeaserItemITO.setCarCount(20);

			customerCarPoolProfileLeaserItemList.add(customerCarPoolProfileLeaserItemITO);
		}

		Map<String, Integer> estimatedCarCountMap = customerTestParameter.getEstimatedCarCountMap();

		BCcgdCustomerCarPoolProfileITO customerCarPoolProfileITO = new BCcgdCustomerCarPoolProfileITO();
		customerCarPoolProfileITO.setYear(2020);
		customerCarPoolProfileITO.setPassengerCarLifetime(500);
		customerCarPoolProfileITO.setAnnualPassengerCarMileage(100);
		customerCarPoolProfileITO.setCommercialCarLifetime(1);
		customerCarPoolProfileITO.setAnnualCommercialCarMileage(5);
		customerCarPoolProfileITO.setTotalAnnualDemand(1000);
		customerCarPoolProfileITO.setPeugeotAnnualDemand(6050);
		customerCarPoolProfileITO.setCitroenAnnualDemand(100);
		customerCarPoolProfileITO.setDsAnnualDemand(800);
		customerCarPoolProfileITO.setOpelAnnualDemand(600);
		customerCarPoolProfileITO.setElectricThermicShare(BigDecimal.TEN);
		customerCarPoolProfileITO.setFinancingTypeId(null);
		customerCarPoolProfileITO.setLeaserPassengerCarLifetime(500);
		customerCarPoolProfileITO.setLeaserAnnualPassengerCarMileage(100);
		customerCarPoolProfileITO.setLeaserCommercialCarLifetime(1);
		customerCarPoolProfileITO.setLeaserAnnualCommercialCarMileage(5);
		customerCarPoolProfileITO.setLeaserTotalAnnualDemand(1000);
		customerCarPoolProfileITO.setLeaserPeugeotAnnualDemand(6050);
		customerCarPoolProfileITO.setLeaserCitroenAnnualDemand(100);
		customerCarPoolProfileITO.setLeaserDsAnnualDemand(800);
		customerCarPoolProfileITO.setLeaserOpelAnnualDemand(600);
		customerCarPoolProfileITO.setLeaserElectricThermicShare(BigDecimal.TEN);
		customerCarPoolProfileITO.setConverters("converters");
		customerCarPoolProfileITO.setCustomerCarPoolSegmentList(customerCarPoolSegmentList);
		customerCarPoolProfileITO.setCustomerCarPoolProfileLeaserList(customerCarPoolProfileLeaserItemList);
		customerCarPoolProfileITO.setEstimatedCarCountMap(estimatedCarCountMap);

		final BCigdChangedCustomerProfileDataITO changedCustomerProfileDataITO = new BCcgdChangedCustomerProfileDataITO();
		changedCustomerProfileDataITO.setCustomerId(customerProfileDataOTO.getCustomerId());
		changedCustomerProfileDataITO.setPsaSupplier(false);
		changedCustomerProfileDataITO.setNationalTurnover(null);
		changedCustomerProfileDataITO.setSupplierTurnover(null);
		changedCustomerProfileDataITO.setFirstContactDate(null);
		changedCustomerProfileDataITO.setCurrencyId(null);
		changedCustomerProfileDataITO.setEmployeeCount(10);
		changedCustomerProfileDataITO.setCustomerCarPoolProfile(customerCarPoolProfileITO);
		changedCustomerProfileDataITO.setChangeTimestamp(customerProfileDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerProfileDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerProfileData(changedCustomerProfileDataITO),
				customerTestParameter.getExpectedExceptions().getExpectedCustomerProfileDataModificationException());
		if (modifyCustomerProfileDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerProfileDataOTO modifiedCustomerProfileDataOTO = customerFacade.getCustomerProfileData(
				customerTestParameter.getCustomerId(),
				2020);
		Assert.assertNotNull(modifiedCustomerProfileDataOTO);
		Assert.assertEquals(modifiedCustomerProfileDataOTO.getEmployeeCount(), changedCustomerProfileDataITO.getEmployeeCount());

		BCiCustomerCarPoolProfileOTO customerCarPoolProfileOTO = modifiedCustomerProfileDataOTO.getCustomerCarPoolProfile();
		Assert.assertNotNull(customerCarPoolProfileOTO);

		Map<BCcDataId, Map<String, Integer>> map = customerCarPoolSegmentList.stream()
				.collect(Collectors.toMap(BCiCustomerCarPoolSegmentItemITO::getCarSegmentId, BCiCustomerCarPoolSegmentItemITO::getCarCountMap));

		List<BCiCustomerCarPoolSegmentItemOTO> customerCarPoolSegmentListOTO = customerCarPoolProfileOTO.getCustomerCarPoolSegmentList().stream()
				.filter(a -> a.getCarCountMap().values().stream().anyMatch(Objects::nonNull))
				.collect(Collectors.toList());

		Assert.assertEquals(customerCarPoolSegmentListOTO.size(), customerCarPoolSegmentList.size());

		for (BCiCustomerCarPoolSegmentItemOTO customerCarPoolSegmentItemOTO : customerCarPoolSegmentListOTO) {
			Map<String, Integer> carCountMap = map.get(customerCarPoolSegmentItemOTO.getCarSegmentId());
			for (Map.Entry<String, Integer> entry : customerCarPoolSegmentItemOTO.getCarCountMap().entrySet()) {
				Integer carCount = carCountMap.get(entry.getKey());
				Assert.assertEquals(entry.getValue(), carCount);
			}
		}

		for (Map.Entry<String, Integer> entry : customerCarPoolProfileOTO.getEstimatedCarCountMap().entrySet()) {
			Integer carCount = estimatedCarCountMap.get(entry.getKey());
			Assert.assertEquals(entry.getValue(), carCount);
		}

		Assert.assertEquals(customerCarPoolProfileOTO.getPassengerCarLifetime(), customerCarPoolProfileITO.getPassengerCarLifetime());
		Assert.assertEquals(customerCarPoolProfileOTO.getAnnualPassengerCarMileage(), customerCarPoolProfileITO.getAnnualPassengerCarMileage());
		Assert.assertEquals(customerCarPoolProfileOTO.getCommercialCarLifetime(), customerCarPoolProfileITO.getCommercialCarLifetime());
		Assert.assertEquals(
				customerCarPoolProfileOTO.getAnnualCommercialCarMileage(),
				customerCarPoolProfileITO.getAnnualCommercialCarMileage());
		Assert.assertEquals(customerCarPoolProfileOTO.getTotalAnnualDemand(), customerCarPoolProfileITO.getTotalAnnualDemand());
		Assert.assertEquals(customerCarPoolProfileOTO.getPeugeotAnnualDemand(), customerCarPoolProfileITO.getPeugeotAnnualDemand());
		Assert.assertEquals(customerCarPoolProfileOTO.getCitroenAnnualDemand(), customerCarPoolProfileITO.getCitroenAnnualDemand());
		Assert.assertEquals(customerCarPoolProfileOTO.getDsAnnualDemand(), customerCarPoolProfileITO.getDsAnnualDemand());
		Assert.assertEquals(customerCarPoolProfileOTO.getOpelAnnualDemand(), customerCarPoolProfileITO.getOpelAnnualDemand());
		Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
				customerCarPoolProfileOTO.getElectricThermicShare(),
				customerCarPoolProfileITO.getElectricThermicShare()));
	}

	/**
	 * Tests {@link BCiCustomerFacade#findLeasers(BCcDataId, String, List)}
	 */
	@Test
	public void testFindLeasers() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<List<BCiCustomerKeyValueOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiCustomerKeyValueOTO> leaserList = customerFacade.findLeasers(
							customerTestParameter.getCustomerId(),
							null,
							Collections.emptyList());
					return leaserList;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerProfileDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerCarPoolProfileItemForNewLeaser(BCcDataId, BCcDataId, BCcDataId, Integer)}
	 */
	@Test
	public void testGetCustomerCarPoolProfileItemForNewLeaser() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		if (customerTestParameter.getLeaserId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerCarPoolProfileLeaserItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerCarPoolProfileLeaserItemOTO customerCarPoolProfileItemForNewLeaser = customerFacade.getCustomerCarPoolProfileItemForNewLeaser(
							customerTestParameter.getCustomerId(),
							customerTestParameter.getLeaserId(),
							customerTestParameter.getLeaserPersonId(),
							10);
					return customerCarPoolProfileItemForNewLeaser;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerProfileDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiCustomerFacade#findLeaserPersons(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testFindLeaserPersons() {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> customerPersonList = customerFacade.findLeaserPersons(
							customerTestParameter.getCustomerId(),
							customerTestParameter.getCustomerId(),
							null);
					return customerPersonList;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerProfileDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiCustomerFacade#copyCustomerProfilesForNewYear()} ()}
	 */
	@Test
	public void testCopyCustomerProfilesForNewYear() {
		BCsAssert.assertMethodCall(
				() -> customerFacade.copyCustomerProfilesForNewYear(),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerProfilesCopyingForNewYearException());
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
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerInterestDataViewingException());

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
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerInterestDataViewingException());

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
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomerInterestDataModificationException());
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
	 * Tests {@link BCiCustomerFacade#getCustomerSubsidiaryData(BCcDataId)}
	 */
	@Test
	public void testGetCustomerSubsidiaryData() {

		BCiMethodCallResult<BCiCustomerSubsidiaryDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = customerFacade.getCustomerSubsidiaryData(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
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

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();

		BCiMethodCallResult<BCiCustomerSubsidiaryDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = customerFacade.getCustomerSubsidiaryData(
							customerTestParameter.getCustomerId());
					return customerSubsidiaryDataOTO;
				},
				customerTestParameter.getExpectedExceptions().getExpectedCustomerSubsidiaryDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerSubsidiaryDataOTO);

		List<BCiCustomerSubsidiaryItemITO> customerSubsidiaryItemList = customerSubsidiaryDataOTO.getCustomerSubsidiaryList().stream()
				.map(this::convertCustomerSubsidiaryItem).collect(Collectors.toList());

		Calendar calendar = BCsCalendarUtils.getCalendarInstance();
		calendar.add(Calendar.DATE, 1);

		Date startDate = calendar.getTime();
		calendar.set(2099, Calendar.DECEMBER, 31);
		Date endDate = calendar.getTime();

		List<BCiCustomerSubsidiaryKeyValueOTO> availableSubsidiaryList = customerFacade.getAvailableSubsidiaryList(
				customerTestParameter.getCustomerId(),
				startDate,
				endDate,
				"Accenture");

		availableSubsidiaryList.stream().filter(BCiCustomerSubsidiaryKeyValueOTO::isSelectable).forEach(e -> {
			BCiCustomerSubsidiaryItemOTO customerSubsidiaryItemOTO = customerFacade.getCustomerSubsidiaryItem(
					null,
					customerTestParameter.getCustomerId(),
					e.getId(),
					startDate,
					endDate);
			customerSubsidiaryItemList.add(convertCustomerSubsidiaryItem(customerSubsidiaryItemOTO));
		});

		BCcDataId externalCustomerSubsidiaryDocumentId = generateAndUploadDocument(100);

		final BCigdChangedCustomerSubsidiaryDataITO changedCustomerSubsidiaryDataITO = new BCcgdChangedCustomerSubsidiaryDataITO();
		changedCustomerSubsidiaryDataITO.setCustomerId(customerSubsidiaryDataOTO.getCustomerId());
		changedCustomerSubsidiaryDataITO.setCustomerSubsidiaryList(customerSubsidiaryItemList);
		changedCustomerSubsidiaryDataITO.setExternalCustomerSubsidiaryDocumentId(externalCustomerSubsidiaryDocumentId);
		changedCustomerSubsidiaryDataITO.setChangeTimestamp(customerSubsidiaryDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerSubsidiaryDataResult = BCsAssert.assertMethodCall(
				() -> customerFacade.modifyCustomerSubsidiaryData(changedCustomerSubsidiaryDataITO),
				customerTestParameter.getExpectedExceptions().getExpectedCustomerSubsidiaryDataModificationException());
		if (modifyCustomerSubsidiaryDataResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDataOTO modifiedCustomerSubsidiaryDataOTO = customerFacade.getCustomerSubsidiaryData(customerTestParameter.getCustomerId());
		Assert.assertNotNull(modifiedCustomerSubsidiaryDataOTO);
		Assert.assertEquals(modifiedCustomerSubsidiaryDataOTO.getCustomerSubsidiaryList().size(), customerSubsidiaryItemList.size());
		Assert.assertNotNull(modifiedCustomerSubsidiaryDataOTO.getExternalCustomerSubsidiaryDocument());
	}

	private BCigdCustomerSubsidiaryItemITO convertCustomerSubsidiaryItem(BCiCustomerSubsidiaryItemOTO aCustomerSubsidiaryItemOTO) {

		BCcgdCustomerSubsidiaryItemITO customerSubsidiaryItemITO = new BCcgdCustomerSubsidiaryItemITO();
		customerSubsidiaryItemITO.setCustomerRelationId(aCustomerSubsidiaryItemOTO.getCustomerRelationId());
		customerSubsidiaryItemITO.setCustomerId(aCustomerSubsidiaryItemOTO.getCustomerId());
		customerSubsidiaryItemITO.setValidSince(aCustomerSubsidiaryItemOTO.getValidSince());
		customerSubsidiaryItemITO.setValidUntil(aCustomerSubsidiaryItemOTO.getValidUntil());

		return customerSubsidiaryItemITO;
	}

	/**
	 * Tests {@link BCiCustomerFacade#getImportCustomerSubsidiaryGlobalDataAsyncProcess(BCcDataId)}
	 *
	 * @throws IOException exception if test import file is not found
	 */
	@Test
	public void testGetImportCustomerSubsidiaryGlobalDataAsyncProcess() throws IOException {

		BCiCustomerTestParameter customerTestParameter = customerFacadeTestParameter.getCustomerTestParameter();
		String importCustomerSubsidiaryFileName = customerTestParameter.getImportCustomerSubsidiaryGlobalDataFileName();

		if (importCustomerSubsidiaryFileName == null) {
			return;
		}
		BCcDataId documentId = uploadDocument(importCustomerSubsidiaryFileName);

		assertAsyncProcessMethodCall(
				() -> customerFacade.getImportCustomerSubsidiaryGlobalDataAsyncProcess(documentId),
				Void.class,
				customerTestParameter.getExpectedExceptions().getExpectedCustomerSubsidiaryGlobalDataImportException());
	}

	/**
	 * Tests {@link BCiCustomerFacade#updateCustomers()}
	 */
	@Test
	public void testUpdateCustomers() {
		BCsAssert.assertMethodCall(
				() -> customerFacade.updateCustomers(),
				customerFacadeTestParameter.getCustomerTestParameter().getExpectedExceptions().getExpectedCustomersUpdatingException());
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
	@Test
	public void testGetCustomerPersonBrowseExportAsyncProcess() {

		BCiCustomerPersonTestParameter customerPersonTestParameter = customerFacadeTestParameter.getCustomerPersonTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> customerFacade.getCustomerPersonBrowseExportAsyncProcess(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(), e),
				customerPersonTestParameter.getCustomerPersonFilterCondition(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PERSON_ITEM_OTO.class,
				customerPersonTestParameter.getExpectedExceptions());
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
	 * Tests {@link BCiCustomerFacade#getCustomerPersonDetailForNewCustomerPerson(BCcDataId, boolean)}
	 */
	@Test
	public void testGetCustomerPersonDetailForNewCustomerPerson() {

		BCiMethodCallResult<BCiCustomerPersonDetailOTO> getCustomerPersonDetailForNewCustomerPersonResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerPersonDetailOTO customerPersonDetail = customerFacade.getCustomerPersonDetailForNewCustomerPerson(
							customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(), false);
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
		newCustomerPersonITO.setSecretaryCustomerPersonId(null);
		newCustomerPersonITO.setConsentToPersonalDataProcessing(newConsentToPersonalDataProcessingITO);
		newCustomerPersonITO.setCustomerPersonInterestList(customerPersonInterestList);
		newCustomerPersonITO.setCustomerPersonResponsiblePersonList(customerPersonResponsiblePersonList);

		BCiMethodCallResult<BCcDataId> createCustomerPersonResult = BCsAssert.assertMethodCall(
				() -> {
					BCcDataId customerPersonId = customerFacade.createCustomerPerson(newCustomerPersonITO);
					return customerPersonId;
				},
				customerFacadeTestParameter.getCustomerPersonTestParameter().getExpectedExceptions().getExpectedCreationException());

		if (createCustomerPersonResult.isTestSkipped()) {
			return;
		}

		BCcDataId customerPersonId = createCustomerPersonResult.getResult();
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
		changedCustomerPersonITO.setSecretaryCustomerPersonId(
				customerPersonDetail.getSecretaryCustomerPerson() != null ? customerPersonDetail.getSecretaryCustomerPerson().getId() : null);
		changedCustomerPersonITO.setIsMain(customerPersonDetail.getIsMain());
		changedCustomerPersonITO.setIsDriver(customerPersonDetail.getIsDriver());
		changedCustomerPersonITO.setIsActive(customerPersonDetail.getIsActive());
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
	 * Tests {@link BCiCustomerFacade#findCustomerPersonResponsiblePersons(BCcDataId, String, BCcDataId...)}
	 */
	@Test
	public void testFindCustomerPersonResponsiblePerson() {

		List<BCiUserKeyValueOTO> responsiblePersonList = customerFacade.findCustomerPersonResponsiblePersons(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
				null,
				(BCcDataId[]) null);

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
	@Test
	public void testGetCustomerDocumentBrowseExportAsyncProcess() {

		BCiCustomerDocumentTestParameter customerDocumentTestParameter = customerFacadeTestParameter.getCustomerDocumentTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> customerFacade.getCustomerDocumentBrowseExportAsyncProcess(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
						e),
				customerDocumentTestParameter.getCustomerDocumentFilterCondition(),
				BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.class,
				customerDocumentTestParameter.getExpectedExceptions());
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
	 * Tests {@link BCiCustomerFacade#getCustomerRrdiNumberRelationBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerRrdiNumberRelationBrowseView() {

		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();

		testBrowseViewMethod(
				aFilter -> customerFacade.getCustomerRrdiNumberRelationBrowseView(customerRrdiNumberTestParameter.getCustomerId(), aFilter),
				null,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.RRDI_NUMBER,
				customerRrdiNumberTestParameter.getExpectedCustomerRrdiNumberRelationCount(),
				customerRrdiNumberTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerRrdiNumberRelationBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerRrdiNumberRelationBrowseExportAsyncProcess() {

		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();

		testBrowseExportAsyncMethod(
				aFilter -> customerFacade.getCustomerRrdiNumberRelationBrowseExportAsyncProcess(
						customerRrdiNumberTestParameter.getCustomerId(),
						aFilter),
				null,
				BCcgTOMetadata.CUSTOMER_CUSTOMER_RRDI_NUMBER_RELATION_ITEM_OTO.class,
				customerRrdiNumberTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerRrdiNumberRelationDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerRrdiNumberRelationDetail() {

		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();
		BCcDataId customerRrdiNumberId = customerRrdiNumberTestParameter.getCustomerRrdiNumberId();

		testViewDetailMethod(
				customerRrdiNumberId,
				customerFacade::getCustomerRrdiNumberRelationDetail,
				customerRrdiNumberTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerRrdiNumberRelationDetailForNewRelation(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetCustomerRrdiNumberRelationDetailForNewRelation() {

		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();
		BCcDataId customerId = customerRrdiNumberTestParameter.getCustomerId();
		BCcDataId mandantId = customerRrdiNumberTestParameter.getMandantId();
		String rrdiNumber = customerRrdiNumberTestParameter.getRrdiNumber();

		BCiMethodCallResult<BCiCustomerRrdiNumberRelationDetailOTO> result = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerRrdiNumberRelationDetailOTO customerRrdiNumberRelationDetailOTO = customerFacade.getCustomerRrdiNumberRelationDetailForNewRelation(
							customerId, mandantId, rrdiNumber);
					return customerRrdiNumberRelationDetailOTO;
				},
				customerRrdiNumberTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(result.getResult());
	}

	/**
	 * Tests {@link BCiCustomerFacade#createCustomerRrdiNumberRelation(BCiNewCustomerRrdiNumberRelationITO)}
	 */
	@Test
	public void testCreateCustomerRrdiNumberRelation() {

		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();
		BCcDataId customerId = customerRrdiNumberTestParameter.getCustomerId();
		BCcDataId mandantId = customerRrdiNumberTestParameter.getMandantId();
		String rrdiNumber = customerRrdiNumberTestParameter.getRrdiNumber();

		final BCcgdNewCustomerRrdiNumberRelationITO newCustomerRrdiNumberRelationITO = new BCcgdNewCustomerRrdiNumberRelationITO();
		newCustomerRrdiNumberRelationITO.setCustomerId(customerId);
		newCustomerRrdiNumberRelationITO.setMandantId(mandantId);
		newCustomerRrdiNumberRelationITO.setRrdiNumber(rrdiNumber);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(() -> {
			BCcDataId customerRrdiNumberRelationId = customerFacade.createCustomerRrdiNumberRelation(newCustomerRrdiNumberRelationITO);
			return customerRrdiNumberRelationId;
		}, customerRrdiNumberTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId customerRrdiNumberRelationId = result.getResult();

		BCiCustomerRrdiNumberRelationDetailOTO customerRrdiNumberRelationDetailOTO = customerFacade.getCustomerRrdiNumberRelationDetail(
				customerRrdiNumberRelationId);

		Assert.assertNotNull(customerRrdiNumberRelationDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerFacade#deactivateCustomerRrdiNumberRelation(BCcDataId, Long)}
	 */
	@Test
	public void testDeactivateCustomerRrdiNumberRelation() {
		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();
		BCcDataId customerRrdiNumberId = customerRrdiNumberTestParameter.getCustomerRrdiNumberId();

		if (customerRrdiNumberId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerRrdiNumberRelationDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerRrdiNumberRelationDetailOTO customerRrdiNumberRelationDetail = customerFacade.getCustomerRrdiNumberRelationDetail(
							customerRrdiNumberId);
					return customerRrdiNumberRelationDetail;
				}, customerRrdiNumberTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(detailResult.getResult());

		long changeTimestamp = detailResult.getResult().getChangeTimestamp();

		BCiMethodCallResult<Void> result = BCsAssert.assertMethodCall(() -> {
			customerFacade.deactivateCustomerRrdiNumberRelation(customerRrdiNumberId, changeTimestamp);
			return null;
		}, customerRrdiNumberTestParameter.getExpectedExceptions().getExpectedRrdiNumberDeactivationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiCustomerRrdiNumberRelationDetailOTO customerRrdiNumberRelationDetailOTO = customerFacade.getCustomerRrdiNumberRelationDetail(
				customerRrdiNumberId);

		Assert.assertNotNull(customerRrdiNumberRelationDetailOTO);
		Assert.assertFalse(customerRrdiNumberRelationDetailOTO.isActive());
	}

	/**
	 * Tests {@link BCiCustomerFacade#findRrdiNumbers(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testFindRrdiNumbers() {

		BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter = customerFacadeTestParameter.getCustomerRrdiNumberTestParameter();
		BCcDataId customerId = customerRrdiNumberTestParameter.getCustomerId();
		BCcDataId mandantId = customerRrdiNumberTestParameter.getMandantId();
		String searchPattern = customerRrdiNumberTestParameter.getSearchPattern();

		BCiMethodCallResult<List<BCiCustomerRrdiNumberKeyValueOTO>> result = BCsAssert.assertMethodCall(() -> {
			List<BCiCustomerRrdiNumberKeyValueOTO> rrdiNumberList = customerFacade.findRrdiNumbers(customerId, mandantId, searchPattern);
			return rrdiNumberList;
		}, customerRrdiNumberTestParameter.getExpectedExceptions().getExpectedFindRrdiNumbersException());

		if (result.isTestSkipped()) {
			return;
		}

		final List<BCiCustomerRrdiNumberKeyValueOTO> rrdiNumberList = result.getResult();

		Assert.assertNotNull(rrdiNumberList);
		Assert.assertEquals(rrdiNumberList.size(), customerRrdiNumberTestParameter.getExpectedSearchResultCount().intValue());
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerOriginList(BCcDataId, BCnCustomerMarketDependentCareType)}
	 */
	@Test
	public void testGetCustomerOriginList() {
		for (BCnCustomerMarketDependentCareType customerMarketDependentCareType : BCnCustomerMarketDependentCareType.values()) {
			List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = customerFacade.getCustomerOriginList(
					customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
					customerMarketDependentCareType);
			Assert.assertNotNull(customerOriginList);
		}

	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerClassificationList(BCcDataId, BCnCustomerMarketDependentCareType)}
	 */
	@Test
	public void testGetCustomerClassificationList() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = customerFacade.getCustomerClassificationList(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
				BCnCustomerMarketDependentCareType.NATIONAL_KAM);
		Assert.assertNotNull(customerClassificationList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getCustomerBranchList(BCcDataId)}
	 */
	@Test
	public void testGetCustomerBranchList() {
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerFacade.getCustomerBranchList(customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(customerBranchList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerBusinessTypeList(BCcDataId, BCnCustomerMarketDependentCareType)}
	 */
	@Test
	public void testGetAvailableCustomerBusinessTypeList() {
		List<BCiCustomerBusinessTypeOTO> customerClassificationList = customerFacade.getAvailableCustomerBusinessTypeList(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
				BCnCustomerMarketDependentCareType.NATIONAL_KAM);
		Assert.assertNotNull(customerClassificationList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerBusinessClassificationList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCustomerBusinessClassificationList() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = customerFacade.getAvailableCustomerBusinessClassificationList(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(customerClassificationList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerCategoryList()}
	 */
	@Test
	public void testGetAvailableCustomerCategoryList() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryList = customerFacade.getAvailableCustomerCategoryList();
		Assert.assertNotNull(customerCategoryList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerTrafficLightList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCustomerTrafficLightList() {
		List<BCiCustomerTrafficLightOTO> customerTrafficLightList = customerFacade.getAvailableCustomerTrafficLightList(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(customerTrafficLightList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerPersonSecretaryList(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetAvailableCustomerPersonSecretaryList() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonSecretaryList = customerFacade.getAvailableCustomerPersonSecretaryList(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(), null, null);
		Assert.assertNotNull(customerPersonSecretaryList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableMandantListForNewCustomerRrdiNumberRelation(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantListForNewCustomerRrdiNumberRelation() {
		List<BCiKeyValueOTO<BCcDataId, String>> mandantList = customerFacade.getAvailableMandantListForNewCustomerRrdiNumberRelation(
				customerFacadeTestParameter.getCustomerTestParameter().getCustomerId());
		Assert.assertNotNull(mandantList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableFilterCustomerBusinessTypeNameList()}
	 */
	@Test
	public void testGetAvailableFilterCustomerBusinessTypeNameList() {
		List<BCiKeyValueOTO<String, String>> customerBusinessTypeNameList = customerFacade.getAvailableFilterCustomerBusinessTypeNameList();
		Assert.assertNotNull(customerBusinessTypeNameList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableFilterPaymentTermLeadTimeTypeNameList()}
	 */
	@Test
	public void testGetAvailableFilterPaymentTermLeadTimeTypeNameList() {
		List<BCiKeyValueOTO<BCcDataId, String>> paymentTermLeadTimeTypeNameList = customerFacade.getAvailableFilterPaymentTermLeadTimeTypeNameList();
		Assert.assertNotNull(paymentTermLeadTimeTypeNameList);
	}

	/**
	 * Tests {@link BCiCustomerFacade#validateCustomerReport(BCcDataId, BCnCustomerReportType, List, BCcDataId)}
	 */
	@Test
	public void testValidateCustomerReport() {
		BCiCustomerReportTestParameter customerReportTestParameter = customerFacadeTestParameter.getCustomerReportTestParameter();

		BCsAssert.assertMethodCall(
				() -> customerFacade.validateCustomerReport(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
						customerReportTestParameter.getCustomerReportType(),
						customerReportTestParameter.getCustomerReportPartList(),
						null),
				customerFacadeTestParameter.getCustomerReportTestParameter().getExpectedExceptions().getExpectedCustomerReportDetailViewingException());

	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableCustomerReportLanguageList(BCcDataId, BCnCustomerReportType, List)}
	 */
	@Test
	public void testGetAvailableCustomerReportLanguageList() {
		BCiCustomerReportTestParameter customerReportTestParameter = customerFacadeTestParameter.getCustomerReportTestParameter();

		BCsAssert.assertMethodCall(
				() -> customerFacade.getAvailableCustomerReportLanguageList(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
						customerReportTestParameter.getCustomerReportType(),
						customerReportTestParameter.getCustomerReportPartList()),
				customerFacadeTestParameter.getCustomerReportTestParameter().getExpectedExceptions().getExpectedCustomerReportDetailViewingException());

	}

	/**
	 * Tests {@link BCiCustomerFacade#getAvailableProtocolTypeReportList(BCcDataId, BCnCustomerReportType, String)}
	 */
	@Test
	public void testGetAvailableProtocolTypeReportList() {
		BCiCustomerReportTestParameter customerReportTestParameter = customerFacadeTestParameter.getCustomerReportTestParameter();

		BCsAssert.assertMethodCall(
				() -> customerFacade.getAvailableProtocolTypeReportList(
						customerFacadeTestParameter.getCustomerTestParameter().getCustomerId(),
						customerReportTestParameter.getCustomerReportType(),
						null),
				customerFacadeTestParameter.getCustomerReportTestParameter().getExpectedExceptions().getExpectedCustomerReportDetailViewingException());

	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerFacadeTestParameter;
	}

}
