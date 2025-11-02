package com.bcpraha.prj.psafs.pl.controller.customer;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractEmployeeCertificateGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPerformanceGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerSelectionMemberGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractEmployeeCertificateFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerPerformanceFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerSelectionFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerUserFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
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
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerWizardDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerContractDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDealerAccessDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCopyingAndLinkingResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSubsidiaryInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserManagementDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdChangedCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractAdvertisingSubsidyDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractEmployeeCertificateITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdNewCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCurrentCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractEmployeeCertificateDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractEmployeeCertificateForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractPeriodForModificationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCcgdCustomerSalesTargetITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerPerformanceOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCiCustomerSalesTargetItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformaceRelevantDataType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceCustomerType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.performance.BCnCustomerPerformanceOverviewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdChangedCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerInterestModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerSelectionFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdNewCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionMemberBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnCustomerSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiUserKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCustomerJsonController}
 * </p>
 * <p>
 * Description: Json controller for customer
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
 * @date 11.9.2013 9:48:57
 */

@Controller
@RequestMapping(value = "/customer")
public class BCcCustomerJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerFacade customerFacade;

	@Autowired
	private BCiCustomerSelectionFacade customerSelectionFacade;

	@Autowired
	private BCiCustomerContractFacade customerContractFacade;

	@Autowired
	private BCiCustomerContractEmployeeCertificateFacade customerContractEmployeeCertificateFacade;

	@Autowired
	private BCiCustomerUserFacade customerUserFacade;

	@Autowired
	private BCiCustomerPerformanceFacade customerPerformanceFacade;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Information for customer portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaResponsibleUserId identifier of the sales area responsible user
	 * @param aOnlyDirectCustomerCare indicates whether view contains only direct customer care
	 * @param aUseDefault indicates whether view is read in the default view
	 */
	@RequestMapping(value = "/readCustomerPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomertPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaResponsibleUserId", required = false) final BCcDataId aSalesAreaResponsibleUserId,
			@RequestParam(value = "onlyDirectCustomerCare", required = false) final boolean aOnlyDirectCustomerCare,
			@RequestParam(value = "useDefault", required = false) final boolean aUseDefault) {
		BCiCustomerOverviewOTO userCustomerOverview = this.customerFacade.getUserCustomerOverview(
				aSalesAreaResponsibleUserId,
				aOnlyDirectCustomerCare,
				aUseDefault);
		getJsonSerializer().fillConvertedBasicData(aModelMap, userCustomerOverview);

	}

	/**
	 * Information for customer contract portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaResponsibleUserRole responsible user role
	 * @param aSalesAreaResponsibleUserId identifier of the sales area responsible user
	 * @param aUseDefault indicates whether view is read in the default view
	 */
	@RequestMapping(value = "/readCustomerContractPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaResponsibleUserRole", required = false) final BCnUserRole aSalesAreaResponsibleUserRole,
			@RequestParam(value = "salesAreaResponsibleUserId", required = false) final BCcDataId aSalesAreaResponsibleUserId,
			@RequestParam(value = "useDefault", required = false) final boolean aUseDefault) {
		BCiCustomerContractOverviewOTO userCustomerContractOverview = this.customerContractFacade.getUserCustomerContractOverview(
				aSalesAreaResponsibleUserRole,
				aSalesAreaResponsibleUserId,
				aUseDefault);
		getJsonSerializer().fillConvertedBasicData(aModelMap, userCustomerContractOverview);

	}

	/* Customer BROWSE */

	/**
	 * Read customers.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiCustomerBrowseViewOTO customerBrowseViewOTO = this.customerFacade.getCustomerBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerBrowseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaResponsibleUserName name of the sales area responsible user
	 * @param aCustomerClassificationName name of the customer classification
	 * @param aOnlyDirectCustomerCare indicates whether customer has direct care or no
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readCustomerBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaResponsibleUserName", required = false) final String aSalesAreaResponsibleUserName,
			@RequestParam(value = "customerClassificationName", required = false) final String aCustomerClassificationName,
			@RequestParam(value = "onlyDirectCustomerCare", required = false) final Boolean aOnlyDirectCustomerCare,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerGridViewType viewType = BCnCustomerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		customerFacade.modifyCustomerGridConfiguration(
				viewType,
				configuration,
				aSalesAreaResponsibleUserName,
				aCustomerClassificationName,
				aOnlyDirectCustomerCare);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.customerFacade.getCustomerBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readCustomers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomers(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {

		BCnCustomerRelationType[] customerRelationTypeFields = BCnCustomerRelationType.values();

		List<BCiCustomerKeyValueOTO> customers = this.customerFacade.findCustomers(
				customerRelationTypeFields,
				aSearchPattern,
				(BCcDataId[]) null);
		getJsonSerializer().fillConvertedList(aModelMap, customers);
	}

	/**
	 * Read customers by a given search pattern and mandants.
	 *
	 * @param aModelMap map with output data
	 * @param aMandant context of the mandant
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readCustomersByMandant" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomersByMandant(
			ModelMap aModelMap,
			@RequestParam(value = "mandant") BCnMandant aMandant,
			@RequestParam(value = "query") String aSearchPattern) {

		BCnCustomerRelationType[] customerRelationTypeFields = BCnCustomerRelationType.values();

		List<BCiCustomerKeyValueOTO> customers = this.customerFacade.findCustomers(
				aMandant,
				customerRelationTypeFields,
				aSearchPattern,
				(BCcDataId[]) null);
		getJsonSerializer().fillConvertedList(aModelMap, customers);
	}

	/**
	 * Get customer detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDetail(ModelMap aModelMap, @RequestParam("dataId") BCcDataId aDataId) {
		BCiCustomerInfoOTO customerDetail = this.customerFacade.getCustomerDetail(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerDetail);
	}

	/**
	 * Gets data for the custmer wizard by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCutomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerWizard" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerWizard(ModelMap aModelMap, @RequestParam("customerId") final BCcDataId aCutomerId) {

		BCiCustomerWizardOTO customerWizard = this.customerFacade.getCustomerWizard(aCutomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerWizard);
	}

	/**
	 * Link customer with other mandant
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aLinkedCustomerIds identifiers of the linked customers (one per mandant)
	 */
	@RequestMapping(value = "/linkCustomerWithOtherMandant" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void linkCustomerWithOtherMandant(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") final BCcDataId aCustomerId,
			@RequestParam(value = "linkedCustomerIds") final BCcDataId[] aLinkedCustomerIds) {
		this.customerFacade.linkCustomerWithOtherMandant(aCustomerId, aLinkedCustomerIds);
	}

	/**
	 * Unlink customer with other mandant
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/unlinkCustomerWithOtherMandant" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void unlinkCustomerWithOtherMandant(ModelMap aModelMap, @RequestParam(value = "customerId") final BCcDataId aCustomerId) {
		this.customerFacade.unlinkCustomerFromOtherMandant(aCustomerId);
	}

	/**
	 * Gets the list of available mandants for linking customers
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/getAvailableOtherMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getAvailableOtherMandantList(ModelMap aModelMap, @RequestParam(value = "customerId") final BCcDataId aCustomerId) {
		List<BCnMandant> availableOtherMandantList = this.customerFacade.getAvailableOtherMandantList(aCustomerId);

		this.getJsonSerializer().fillConvertedList(aModelMap, availableOtherMandantList);
	}

	/**
	 * Read customer template for a new customer.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerWizardDataITO input data for the customer template
	 * @param aResult the binding result
	 */
	@RequestMapping(value = "/readCustomerForTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForTemplate(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerWizardDataITO aNewCustomerWizardDataITO,
			BindingResult aResult) {

		BCiCustomerWizardOTO customerWizard = this.customerFacade.getCustomerWizardForNewCustomer(aNewCustomerWizardDataITO);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerWizard);
	}

	/**
	 * Create customer.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomer data for modification
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomer" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void modifyCustomer(ModelMap aModelMap, @Valid BCcgdChangedCustomerITO aChangedCustomer, BindingResult aBindingResult) {
		this.customerFacade.modifyCustomer(aChangedCustomer);
	}

	/**
	 * Create customer.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomer data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomer" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createCustomer(ModelMap aModelMap, @Valid BCcgdNewCustomerITO aNewCustomer, BindingResult aBindingResult) {
		BCiCustomerCreationResultOTO customerCreationResultOTO = this.customerFacade.createCustomer(aNewCustomer);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerCreationResultOTO);
	}

	/**
	 * Delete customer.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/deleteCustomer" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomer(ModelMap aModelMap, @RequestParam(value = "customerId") final BCcDataId aCustomerId) {
		this.customerFacade.deleteCustomer(aCustomerId);
	}

	/**
	 * Copy and link customer.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/copyAndLinkCustomer" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void copyAndLinkCustomerWithOtherMandant(ModelMap aModelMap, @RequestParam(value = "customerId") final BCcDataId aCustomerId) {
		BCiCustomerCopyingAndLinkingResultOTO copyingAndLinkingResultOTO = customerFacade.copyAndLinkCustomerWithOtherMandant(aCustomerId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, copyingAndLinkingResultOTO);
	}

	/**
	 * Read customer info
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerInfo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerInfo(ModelMap aModelMap, @RequestParam(value = "customerId") final BCcDataId aCustomerId) {
		BCiCustomerInfoOTO customerInfo = this.customerFacade.getCustomerInfo(aCustomerId);

		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerInfo);
	}

	/**
	 * Read customers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readMasterCustomerList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readMasterCustomerList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "query") String aSearchPattern) {

		BCnCustomerRelationType[] customerRelationTypes = new BCnCustomerRelationType[] {
				BCnCustomerRelationType.NONE, BCnCustomerRelationType.MASTER
		};

		BCcDataId[] excludedCustomers;

		if (aCustomerId == null) {
			excludedCustomers = null;
		}
		else {
			excludedCustomers = new BCcDataId[] {
					aCustomerId
			};
		}

		List<BCiCustomerKeyValueOTO> customerList = this.customerFacade.findCustomers(customerRelationTypes, aSearchPattern, excludedCustomers);
		getJsonSerializer().fillConvertedList(aModelMap, customerList);
	}

	/**
	 * Read standalone customers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readStandaloneCustomerList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readStandaloneCustomerList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "query") String aSearchPattern) {

		BCnCustomerRelationType[] customerRelationTypes = new BCnCustomerRelationType[] {
				BCnCustomerRelationType.NONE
		};

		BCcDataId[] excludedCustomers = new BCcDataId[] {
				aCustomerId
		};

		List<BCiCustomerKeyValueOTO> customerList = this.customerFacade.findCustomers(customerRelationTypes, aSearchPattern, excludedCustomers);
		getJsonSerializer().fillConvertedList(aModelMap, customerList);
	}

	/**
	 * Read customer origin group.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerOriginGroupList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerOriginGroupList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginGroupList = this.customerFacade.getCustomerOriginGroupList();
		getJsonSerializer().fillConvertedList(aModelMap, customerOriginGroupList);
	}

	/**
	 * Read customer origins.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerOriginGroupId identifier of the customer origion group
	 */
	@RequestMapping(value = "/readCustomerOriginList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerOriginList(ModelMap aModelMap, @RequestParam(value = "customerOriginGroupId") BCcDataId aCustomerOriginGroupId) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = this.customerFacade.getCustomerOriginList(aCustomerOriginGroupId);
		getJsonSerializer().fillConvertedList(aModelMap, customerOriginList);
	}

	/**
	 * Read customer classification.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerClassificationList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerClassificationList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = this.customerFacade.getCustomerClassificationList(
				BCnCustomerCareType.KEY_ACCOUNT_MANAGER);
		getJsonSerializer().fillConvertedList(aModelMap, customerClassificationList);
	}

	/**
	 * Read customer branch list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerBranchList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBranchList(ModelMap aModelMap) {
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBrancheList = this.customerFacade.getCustomerBranchList();
		getJsonSerializer().fillConvertedList(aModelMap, customerBrancheList);
	}

	/**
	 * Read customer's document detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerDocumentId dealer'person ID
	 */
	@RequestMapping(value = "/readCustomerDocumentDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDocumentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerDocumentId", required = true) final BCcDataId aCustomerDocumentId) {
		BCiCustomerDocumentDetailOTO customerDocumentDetailOTO = this.customerFacade.getCustomerDocumentDetail(aCustomerDocumentId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerDocumentDetailOTO);
	}

	/**
	 * Gets customer document as template for a creation.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerDocumentDetailForNewCustomerDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerDocumentForTemplate(ModelMap aModelMap, @RequestParam(value = "customerId") BCcDataId aCustomerId) {
		BCiCustomerDocumentDetailOTO customerDocumentTemplate = this.customerFacade.getCustomerDocumentDetailForNewCustomerDocument(aCustomerId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerDocumentTemplate);
	}

	/**
	 * Update customer document by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerDocument data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerDocumentDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerDocumentITO aChangedCustomerDocument,
			BindingResult aBindingResult) {
		this.customerFacade.modifyCustomerDocument(aChangedCustomerDocument);
	}

	/**
	 * Create customer document.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerDocument data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerDocument(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerDocumentITO aNewCustomerDocument,
			BindingResult aBindingResult) {
		BCcDataId customerDocumentId = this.customerFacade.createCustomerDocument(aNewCustomerDocument);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, customerDocumentId);
	}

	/**
	 * Delete customer document
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerDocumentId identifier of the person
	 */
	@RequestMapping(value = "/deleteCustomerDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerDocument(ModelMap aModelMap, @RequestParam(value = "customerDocumentId") final BCcDataId aCustomerDocumentId) {
		this.customerFacade.deleteCustomerDocument(aCustomerDocumentId);
	}

	/* DEALER PERSON BROWSE */

	/**
	 * Read customers person.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId data ID identifying a required customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerDocumentBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDocumentBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerDocumentBrowseViewOTO customerDocumentBrowseViewOTO = customerFacade.getCustomerDocumentBrowseView(aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerDocumentBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aCustomerId identifier of the customer
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerDocumentBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerDocumentBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnCustomerDocumentGridViewType.DEFAULT.getProgramCode();
		}

		BCnCustomerDocumentGridViewType viewType = BCnCustomerDocumentGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerFacade.modifyCustomerDocumentGridConfiguration(aCustomerId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customers' person data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerDocumentBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDocumentBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerFacade.getCustomerDocumentBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customer's person detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerPersonId dealer'person ID
	 */
	@RequestMapping(value = "/readCustomerPersonDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersonDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerPersonId", required = true) final BCcDataId aCustomerPersonId) {
		BCiCustomerPersonDetailOTO customerPersonDetailOTO = this.customerFacade.getCustomerPersonDetail(aCustomerPersonId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerPersonDetailOTO);
	}

	/**
	 * Read responsible person list
	 *
	 * @param aModelMap model map to fill in
	 * @param aExcludedResponsiblePersonIds ecluded persons ids
	 * @param aSearchPattern searchPattern
	 */
	@RequestMapping(value = "/readResponsiblePersonsList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readnResponsiblePersons(
			ModelMap aModelMap,
			@RequestParam(value = "excludedIds", required = false) BCcDataId[] aExcludedResponsiblePersonIds,
			@RequestParam(value = "query") String aSearchPattern) {

		List<BCiUserKeyValueOTO> responsiblePersons = customerFacade.findCustomerPersonResponsiblePersons(
				aSearchPattern,
				aExcludedResponsiblePersonIds);
		getJsonSerializer().fillConvertedList(aModelMap, responsiblePersons);

	}

	/**
	 * Read customer person template for a new customer person.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerPersonForTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersonForTemplate(ModelMap aModelMap, @RequestParam(value = "customerId") BCcDataId aCustomerId) {
		BCiCustomerPersonDetailOTO customerPersonTemplate = this.customerFacade.getCustomerPersonDetailForNewCustomerPerson(aCustomerId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerPersonTemplate);
	}

	/**
	 * Update customer person by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerPerson data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerPersonDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerPersonITO aChangedCustomerPerson,
			BindingResult aBindingResult) {

		BCiMessageOTO messageOTO = this.customerFacade.modifyCustomerPerson(aChangedCustomerPerson);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, messageOTO);
	}

	/**
	 * Invalidate customer person by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPersonId customer'person ID
	 */
	@RequestMapping(value = "/invalidateCustomerPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void invalidateCustomerPersonDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerPersonId", required = true) final BCcDataId aCustomerPersonId) {

		BCiCustomerPersonInvalidationOTO customerPersonInvalidationOTO = this.customerFacade.invalidateCustomerPerson(aCustomerPersonId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerPersonInvalidationOTO);

	}

	/**
	 * Create customer person.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerPerson data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerPerson" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createCustomerPerson(ModelMap aModelMap, @Valid BCcgdNewCustomerPersonITO aNewCustomerPerson, BindingResult aBindingResult) {
		BCiCustomerPersonCreationResultOTO customerPersonCreationResultOTO = this.customerFacade.createCustomerPerson(aNewCustomerPerson);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerPersonCreationResultOTO);

	}

	/**
	 * Delete customer person.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPersonId identifier of the person
	 * @param aDeactivateOnly decides whether the customer person is to be only deactivated instead of deleted
	 */
	@RequestMapping(value = "/deleteCustomerPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerPerson(
			ModelMap aModelMap,
			@RequestParam(value = "customerPersonId") final BCcDataId aCustomerPersonId,
			@RequestParam(value = "deactivateOnly") final boolean aDeactivateOnly) {

		BCiMessageOTO messageOTO = this.customerFacade.deleteCustomerPerson(aCustomerPersonId, aDeactivateOnly);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, messageOTO);
	}

	/**
	 * Copy and link customer person.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPersonId identifier of the customer person
	 */
	@RequestMapping(value = "/copyAndLinkCustomerPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void copyAndLinkCustomerPersonWithOtherMandant(
			ModelMap aModelMap,
			@RequestParam(value = "customerPersonId") final BCcDataId aCustomerPersonId) {
		BCiCustomerPersonCopyingAndLinkingResultOTO copyingAndLinkingResultOTO = customerFacade.copyAndLinkCustomerPersonWithOtherMandant(
				aCustomerPersonId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, copyingAndLinkingResultOTO);
	}

	/* DEALER PERSON BROWSE */

	/**
	 * Read customers person.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId data ID identifying a required customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPersonBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersonBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerPersonBrowseViewOTO customerPersonBrowseView = customerFacade.getCustomerPersonBrowseView(aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerPersonBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aCustomerId identifier of the customer
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPersonBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerPersonBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnCustomerPersonGridViewType.DEFAULT.getProgramCode();
		}

		BCnCustomerPersonGridViewType viewType = BCnCustomerPersonGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerFacade.modifyCustomerPersonGridConfiguration(aCustomerId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customers' person data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPersonBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersonBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerFacade.getCustomerPersonBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Find users by search pattern for customers overview.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readCustomerOverviewUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerOverviewUsers(ModelMap aModelMap, @RequestParam(value = "query", required = false) final String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.customerFacade.findCustomerOverviewUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Find users by search pattern for customer contract overview.
	 *
	 * @param aModelMap map with output data
	 * @param aResponsibleUserRole responsible user role
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readCustomerContractOverviewUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractOverviewUsers(
			ModelMap aModelMap,
			@RequestParam(value = "responsibleUserRole", required = false) final BCnUserRole aResponsibleUserRole,
			@RequestParam(value = "query", required = true) final String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.customerContractFacade.findCustomerContractOverviewUsers(
				aResponsibleUserRole,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Read customer's address data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerAddressData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerAddressData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {
		BCiCustomerAddressDataOTO customerAddressData = this.customerFacade.getCustomerAddressData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerAddressData);
	}

	/**
	 * Update customer's address data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerAddressData data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerAddressData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerAddressData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerAddressDataITO aChangedCustomerAddressData,
			BindingResult aBindingResult) {
		this.customerFacade.modifyCustomerAddressData(aChangedCustomerAddressData);
	}

	/**
	 * Read customer's care data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerCareData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerCareData(ModelMap aModelMap, @RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {
		BCiCustomerCareDataOTO customerCareData = this.customerFacade.getCustomerCareData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerCareData);
	}

	/**
	 * Update customer's care data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerCareData data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerCareData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerCareData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerCareDataITO aChangedCustomerCareData,
			BindingResult aBindingResult) {
		this.customerFacade.modifyCustomerCareData(aChangedCustomerCareData);
	}

	/**
	 * Read available customer care type list.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer
	 */
	@RequestMapping(value = "/readAvailableCustomerCareTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerCareTypeList(ModelMap aModelMap, @RequestParam(value = "dealerId") BCcDataId aDealerId) {

		List<BCnCustomerCareType> availableCustomerCareTypeList = this.customerFacade.getAvailableCustomerCareTypeList(aDealerId);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerCareTypeList);
	}

	/**
	 * Read customer's dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aMainDealerId identifier of the main dealer
	 * @param aIncludeMainDealer indicates whether main dealers are included
	 * @param aOnlyMainDealer indicates whether others dealers except main dealers are included
	 * @param aSearchPattern search pattern for matching dealers
	 */
	@RequestMapping(value = "/readCustomerDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDealers(
			ModelMap aModelMap,
			@RequestParam(value = "mainDealerId", required = false) final BCcDataId aMainDealerId,
			@RequestParam(value = "includeMainDealer", required = false) final boolean aIncludeMainDealer,
			@RequestParam(value = "onlyMainDealer", required = false) final boolean aOnlyMainDealer,
			@RequestParam(value = "query") String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> dealers = this.customerFacade.findCustomerDealers(
				aMainDealerId,
				aIncludeMainDealer,
				aOnlyMainDealer,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, dealers);
	}

	/**
	 * Read customer's profile data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerProfileData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerProfileData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {
		BCiCustomerProfileDataOTO customerProfileData = this.customerFacade.getCustomerProfileData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerProfileData);
	}

	/**
	 * Update customer's profile data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerProfileData data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerProfileData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerProfileData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerProfileDataITO aChangedCustomerProfileData,
			BindingResult aBindingResult) {
		this.customerFacade.modifyCustomerProfileData(aChangedCustomerProfileData);
	}

	/**
	 * Read customer contracts.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerContractBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCustomerContractBrowseViewOTO browseViewOTO = this.customerContractFacade.getCustomerContractBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);
	}

	/**
	 * Information for setting the customer contract browse grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaUserRoleName responsible user role or <code>null</code>
	 * @param aSalesAreaResponsibleUserName responsible user name or <code>null</code>
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readCustomerContractBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaResponsibleUserRole", required = false) final BCnUserRole aSalesAreaUserRoleName,
			@RequestParam(value = "salesAreaResponsibleUserName", required = false) final String aSalesAreaResponsibleUserName,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult,
			@RequestParam(value = "gridConfigCode") String aConfigCode) {

		BCnCustomerContractGridViewType viewType = BCnCustomerContractGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerContractFacade.modifyCustomerContractGridConfiguration(
				viewType,
				configuration,
				aSalesAreaUserRoleName,
				aSalesAreaResponsibleUserName);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer contract data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerContractBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerContractFacade.getCustomerContractBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customer's contract data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 * @param aCustomerContractId identifier o the customer contract
	 */
	@RequestMapping(value = "/readCustomerContractData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "customerContractId", required = true) final BCcDataId aCustomerContractId) {
		BCiCustomerContractDataOTO customerContractDataOTO = this.customerContractFacade.getCustomerContractData(
				aCustomerId,
				aCustomerContractId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractDataOTO);
	}

	/**
	 * Read customer's contract detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerContractId identifier of the customer contract
	 */
	@RequestMapping(value = "/readCustomerContractDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) final BCcDataId aCustomerContractId) {
		BCiCustomerContractDetailOTO customerContractDetailOTO = this.customerContractFacade.getCustomerContractDetail(aCustomerContractId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractDetailOTO);
	}

	/**
	 * Update customer's contract.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerContractITO data for modification
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerContract" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void updateCustomerContract(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerContractITO aChangedCustomerContractITO,
			BindingResult aBindingResult) {
		BCiMessageOTO message = this.customerContractFacade.modifyCustomerContract(aChangedCustomerContractITO);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, message);
	}

	/**
	 * Read customer contract template for a new contract.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerContractForTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractForTemplate(ModelMap aModelMap, @RequestParam(value = "customerId") BCcDataId aCustomerId) {
		BCiCustomerContractDetailOTO customerContractDetailOTO = this.customerContractFacade.getCustomerContractDetailForNewCustomerContract(
				aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractDetailOTO);
	}

	/**
	 * Read a new customer contract period.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractAdvertisingSubsidyDataITO customer contract advertise subsidy data
	 * @param aCustomerContractAdvertisingSubsidyDataITOBindingResult result of the validation process
	 * @param aCustomerContractBonusITO original customer contract bonus
	 * @param aCustomerContractBonusITOBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readNewCustomerContractPeriodForModification" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void readNewCustomerContractPeriodForModification(
			ModelMap aModelMap,
			@Valid BCcgdCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO,
			BindingResult aCustomerContractAdvertisingSubsidyDataITOBindingResult,
			@Valid BCcgdCustomerContractBonusITO aCustomerContractBonusITO,
			BindingResult aCustomerContractBonusITOBindingResult) {

		BCiNewCustomerContractPeriodForModificationOTO newCustomerContractPeriodForModification = this.customerContractFacade.getNewCustomerContractPeriodForModification(
				aCustomerContractBonusITO,
				aCustomerContractAdvertisingSubsidyDataITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, newCustomerContractPeriodForModification);
	}

	/**
	 * Creates customer contract.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerContract data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerContract" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createCustomerContract(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerContractITO aNewCustomerContract,
			BindingResult aBindingResult) {
		BCcDataId contractId = this.customerContractFacade.createCustomerContract(aNewCustomerContract);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, contractId);
	}

	/**
	 * Delete customer contract.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractId identifier of the customer contract
	 */
	@RequestMapping(value = "/deleteCustomerContract" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerContract(ModelMap aModelMap, @RequestParam(value = "customerContractId") final BCcDataId aCustomerContractId) {
		this.customerContractFacade.deleteCustomerContract(aCustomerContractId);
	}

	/**
	 * Read customer contract bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractPeriodId identifier of the customer contract period
	 */
	@RequestMapping(value = "/readCustomerContractBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractBonus(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractPeriodId") BCcDataId aCustomerContractPeriodId) {

		BCiCustomerContractBonusOTO customerContractBonusOTO = this.customerContractFacade.getCustomerContractBonus(aCustomerContractPeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractBonusOTO);
	}

	/**
	 * Read customer contract bonus list by required contract periods.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractId identifier of the customer contract
	 * @param aCustomerContractPeriodIdList contains identifiers of the customer contract period
	 */
	@RequestMapping(value = "/readCustomerContractBonusList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractBonusList(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId") BCcDataId aCustomerContractId,
			@RequestParam(value = "customerContractPeriodIds") List<BCcDataId> aCustomerContractPeriodIdList) {

		BCcDataId[] customerContractPeriodIds;
		if (aCustomerContractPeriodIdList != null) {
			customerContractPeriodIds = aCustomerContractPeriodIdList.toArray(new BCcDataId[0]);
		}
		else {
			customerContractPeriodIds = new BCcDataId[0];
		}

		List<BCiCustomerContractBonusOTO> customerContractBonusOTOList = this.customerContractFacade.getCustomerContractBonusList(
				aCustomerContractId,
				customerContractPeriodIds);
		getJsonSerializer().fillConvertedList(aModelMap, customerContractBonusOTOList);
	}

	/**
	 * Read available customer contract type list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDealerId identifier of the dealer
	 * @param aValidSince date when is contract valid
	 */
	@RequestMapping(value = "/readAvailableCustomerContractTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerContractTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId") BCcDataId aDealerId,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "validSince", required = false) Date aValidSince) {

		List<BCiCustomerContractTypeOTO> availableCustomerContractTypeList = this.customerContractFacade.getAvailableCustomerContractTypeList(
				aDealerId,
				aCustomerId,
				aValidSince);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractTypeList);
	}

	/**
	 * Read available customer contract state list.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer
	 * @param aCustomerId identifier of the customer
	 * @param aCustomerContractTypeId identifier of the customer contract type * @param
	 * @param aCustomerContractId identifier of the contract
	 * @param aValidSince date when is contract valid
	 * @param aValidUntil date until is contract valid
	 * @param aCustomerCareType type of the customer care
	 * @param aCustomerKamSalesAreaId identifier of the sales area
	 * @param aAdvertisingSubsidySupported is advertising subsidy supported?
	 */
	@RequestMapping(value = "/readAvailableCustomerContractStateList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerContractStateList(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId") final BCcDataId aDealerId,
			@RequestParam(value = "customerId") final BCcDataId aCustomerId,
			@RequestParam(value = "customerContractId") final BCcDataId aCustomerContractId,
			@RequestParam(value = "validSince") final Date aValidSince,
			@RequestParam(value = "validUntil") final Date aValidUntil,
			@RequestParam(value = "customerKamSalesAreaId") final BCcDataId aCustomerKamSalesAreaId,
			@RequestParam(value = "customerCareType") final BCnCustomerCareType aCustomerCareType,
			@RequestParam(value = "customerContractTypeId") final BCcDataId aCustomerContractTypeId,
			@RequestParam(value = "advertisingSubsidySupported") final boolean aAdvertisingSubsidySupported) {

		List<BCiCustomerContractStateOTO> availableCustomerContractStateList = this.customerContractFacade.getAvailableCustomerContractStateList(
				aDealerId,
				aCustomerKamSalesAreaId,
				aCustomerCareType,
				aCustomerId,
				aCustomerContractId,
				aValidSince,
				aValidUntil,
				aCustomerContractTypeId,
				aAdvertisingSubsidySupported);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractStateList);
	}

	/**
	 * Read available customer contract state list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerContractStateFilterList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerContractStateFilterList(ModelMap aModelMap) {
		List<BCnCustomerContractState> availableCustomerContractStateList = this.customerContractFacade.getAvailableCustomerContractStateFilterList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractStateList);
	}

	/**
	 * Calculates customer contract bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractCarModelBonusId identifier of the customer car model bonus
	 * @param aDiscount discount
	 */
	@RequestMapping(value = "/calculateCustomerContractBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void calculateCustomerContractBonus(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractCarModelBonusId", required = false) BCcDataId aCustomerContractCarModelBonusId,
			@RequestParam(value = "discount") BigDecimal aDiscount) {

		BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = this.customerContractFacade.calculateCustomerContractBonus(
				aCustomerContractCarModelBonusId,
				aDiscount);
		aModelMap.put("customerContractBonus", customerContractConditionBonusOTO.getBonus());
		aModelMap.put("customerContractActionBonus", customerContractConditionBonusOTO.getActionBonus());
	}

	/**
	 * Calculates default customer contract bonus.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractCarModelBonusId identifier of the customer car model bonus
	 */
	@RequestMapping(value = "/calculateDefaultCustomerContractBonus" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void calculateDefaultCustomerContractBonus(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractCarModelBonusId", required = false) BCcDataId aCustomerContractCarModelBonusId) {

		BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = this.customerContractFacade.calculateDefaultCustomerContractBonus(
				aCustomerContractCarModelBonusId);
		aModelMap.put("customerContractDiscount", customerContractConditionBonusOTO.getDiscount());
		aModelMap.put("customerContractBonus", customerContractConditionBonusOTO.getBonus());
		aModelMap.put("customerContractActionBonus", customerContractConditionBonusOTO.getActionBonus());
	}

	/**
	 * Validate contract attributes.
	 *
	 * @param aModelMap the model map
	 * @param aDealerId identifier of the dealer
	 * @param aCustomerId identifier of the customer
	 * @param aCustomerContractId identifier of the contract
	 * @param aValidSince date when is contract valid
	 * @param aValidUntil date until is contract valid
	 * @param aCustomerContractTypeId identifier of the contract type
	 * @param aCustomerContractConditionId identifier of the contract condition
	 * @param aCustomerContractState the state of the contract
	 * @param aCustomerContractAdvertisingSubsidyDataITO customer contract advertise subsidy data
	 */
	@RequestMapping(value = "/validateCustomerContractAttributes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateCustomerContractAttributes(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId") BCcDataId aDealerId,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "customerContractId") BCcDataId aCustomerContractId,
			@RequestParam(value = "validSince") Date aValidSince,
			@RequestParam(value = "validUntil") Date aValidUntil,
			@RequestParam(value = "customerContractTypeId") BCcDataId aCustomerContractTypeId,
			@RequestParam(value = "customerContractConditionId") BCcDataId aCustomerContractConditionId,
			@RequestParam(value = "customerContractState") BCnCustomerContractState aCustomerContractState,
			@Valid BCcgdCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiCustomerContractValidationResultOTO customerContractValidationResultOTO = this.customerContractFacade.validateCustomerContractAttributes(
				aDealerId,
				aCustomerId,
				aCustomerContractId,
				aValidSince,
				aValidUntil,
				aCustomerContractTypeId,
				aCustomerContractConditionId,
				aCustomerContractState,
				aCustomerContractAdvertisingSubsidyDataITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractValidationResultOTO);
	}

	/**
	 * Validate dealer number for customer.
	 *
	 * @param aModelMap the model map
	 * @param aCustomerId identifier of the customer
	 * @param aDealerNumberForCustomer tested dealer number for customer
	 * @param aCustomerContractTypeId identifier of contract type
	 */
	@RequestMapping(value = "/validateDealerNumberForCustomer" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateDealerNumberForCustomer(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "dealerNumberForCustomer") String aDealerNumberForCustomer,
			@RequestParam(value = "customerContractTypeId") BCcDataId aCustomerContractTypeId) {
		String message = this.customerContractFacade.validateDealerNumberForCustomer(
				aCustomerContractTypeId,
				aCustomerId,
				aDealerNumberForCustomer);
		aModelMap.put("resultMessage", message);
	}

	/**
	 * Validate business customer number.
	 *
	 * @param aModelMap the model map
	 * @param aCustomerId identifier of the customer
	 * @param aBusinessCustomerNumber tested business customer number
	 */
	@RequestMapping(value = "/validateBusinessCustomerNumber" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateBusinessCustomerNumber(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "businessCustomerNumber") String aBusinessCustomerNumber) {
		String message = this.customerContractFacade.validateBusinessCustomerNumber(aCustomerId, aBusinessCustomerNumber);
		aModelMap.put("resultMessage", message);
	}

	/**
	 * Gets car model detail for creation of a new car model in the context of the customer contract (period)
	 *
	 * @param aModelMap the model map
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionId Identifier of the customer contract condition
	 */
	@RequestMapping(value = "/readCarModelDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCarModelDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = false) BCcDataId aCustomerContractId,
			@RequestParam(value = "customerContractPeriodId", required = false) BCcDataId aCustomerContractPeriodId,
			@RequestParam(value = "customerContractConditionId", required = false) BCcDataId aCustomerContractConditionId) {

		BCiCarModelDetailOTO carModelDetailOTO = customerContractFacade.getCustomerContractCarModelDetailForNew(
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Gets car model detail for creation of a new car model in the context of the customer contract (period)
	 *
	 * @param aModelMap the model map
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionCarModelId customer contract condition car model id
	 */
	@RequestMapping(value = "/readCustomerContractCarModelDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractCarModelDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = false) BCcDataId aCustomerContractId,
			@RequestParam(value = "customerContractPeriodId", required = false) BCcDataId aCustomerContractPeriodId,
			@RequestParam(value = "customerContractConditionCarModelId", required = false) BCcDataId aCustomerContractConditionCarModelId) {

		BCiCarModelDetailOTO carModelDetailOTO = customerContractFacade.getCustomerContractCarModelDetail(
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionCarModelId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, carModelDetailOTO);
	}

	/**
	 * Export affected lcdv codes as excel-file (asynch. process)
	 *
	 * @param aModelMap the model map
	 * @param aCustomerContractId Identifier of the customer contract
	 * @param aCustomerContractPeriodId Identifier of the customer contract period
	 * @param aCustomerContractConditionCarModelId customer contract condition car model id
	 */
	@RequestMapping(value = "/readCustomerContractCarModelAffectedLcdvCodesReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractCarModelAffectedLcdvCodesReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId") BCcDataId aCustomerContractId,
			@RequestParam(value = "customerContractPeriodId") BCcDataId aCustomerContractPeriodId,
			@RequestParam(value = "customerContractConditionCarModelId", required = false) BCcDataId aCustomerContractConditionCarModelId) {

		String processId = customerContractFacade.getCustomerContractCarModelAffectedLcdvCodesReportAsyncProcess(
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionCarModelId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets customer contract car model bonus for new car model
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractId customer contract id
	 * @param aCustomerContractPeriodId customer contract period id
	 * @param aCustomerContractConditionId customer contract condition id
	 * @param aCarModelITO the car mode data
	 * @param aBindingResult the binding result for the car model data
	 * @param aCustomerContractAdvertisingSubsidyDataITO customer contract advertising subsidy data TO
	 * @param aBindingResult2 the binding result for the advertising subsidy data
	 */
	@RequestMapping(value = "/createNewCarModelRecord" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractCarModelBonusForNewCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = false) BCcDataId aCustomerContractId,
			@RequestParam(value = "customerContractPeriodId", required = false) BCcDataId aCustomerContractPeriodId,
			@RequestParam(value = "customerContractConditionId", required = true) BCcDataId aCustomerContractConditionId,
			@Valid BCcgdCarModelITO aCarModelITO, BindingResult aBindingResult,
			@Valid BCcgdCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO, BindingResult aBindingResult2) {

		BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = this.customerContractFacade.getCustomerContractCarModelBonusForNewCarModel(
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId,
				aCarModelITO,
				aCustomerContractAdvertisingSubsidyDataITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractCarModelBonusOTO);

	}

	/**
	 * Gets available customer contract car model  for new car model
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractConditionId customer contract condition id
	 * @param aCustomerContractPeriodId period id
	 * @param aExcludedCustomerContractCarModelConditionIdList excluded ids
	 * @param aOnlyOpenCarModels only open car models
	 * @param aOnlySignificantCarModels only significant car models
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractConditionId", required = true) BCcDataId aCustomerContractConditionId,
			@RequestParam(value = "customerContractPeriodId", required = true) BCcDataId aCustomerContractPeriodId,
			@RequestParam(value = "excludedCustomerContractCarModelConditionIdList", required = false) List<BCcDataId> aExcludedCustomerContractCarModelConditionIdList,
			@RequestParam(value = "onlyOpenCarModels", required = false) Boolean aOnlyOpenCarModels,
			@RequestParam(value = "onlySignificantCarModels", required = false) Boolean aOnlySignificantCarModels,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelList = customerContractFacade.getAvailableCarModelList(
				aCustomerContractConditionId,
				aCustomerContractPeriodId,
				aOnlyOpenCarModels,
				aOnlySignificantCarModels,
				aExcludedCustomerContractCarModelConditionIdList,
				aSearchPattern);

		getJsonSerializer().fillConvertedList(aModelMap, availableCarModelList);

	}

	/**
	 * Gets customer contract car model bonus for new car model
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerContractId customer contract id
	 * @param aCustomerContractPeriodId customer contract period id
	 * @param aCustomerContractConditionId customer contract condition id
	 * @param aCarModelId car model id
	 * @param aCustomerContractAdvertisingSubsidyDataITO customer contract advertising subsidy data TO
	 */

	@RequestMapping(value = "/createAssignedCarModelRecord" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractCarModelBonusForAssignedCarModel(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = false) BCcDataId aCustomerContractId,
			@RequestParam(value = "customerContractPeriodId", required = false) BCcDataId aCustomerContractPeriodId,
			@RequestParam(value = "customerContractConditionId", required = true) BCcDataId aCustomerContractConditionId,
			@RequestParam(value = "carModelId", required = true) BCcDataId aCarModelId,
			@Valid BCcgdCustomerContractAdvertisingSubsidyDataITO aCustomerContractAdvertisingSubsidyDataITO) {

		BCiCustomerContractCarModelBonusOTO customerContractCarModelBonusOTO = customerContractFacade.getCustomerContractCarModelBonusForAssignedCarModel(
				aCustomerContractId,
				aCustomerContractPeriodId,
				aCustomerContractConditionId,
				aCarModelId,
				aCustomerContractAdvertisingSubsidyDataITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractCarModelBonusOTO);

	}

	/**
	 * Read customer's dealer access data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerDealerAccessData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDealerAccessData(ModelMap aModelMap, @RequestParam(value = "customerId") BCcDataId aCustomerId) {

		BCiCustomerDealerAccessDataOTO customerDealerAccessDataOTO = this.customerFacade.getCustomerDealerAccessData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerDealerAccessDataOTO);
	}

	/**
	 * Update customer's dealer access data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerDealerAccessData data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerDealerAccessData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerDealerAccessData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerDealerAccessDataITO aChangedCustomerDealerAccessData,
			BindingResult aBindingResult) {

		this.customerFacade.modifyCustomerDealerAccessData(aChangedCustomerDealerAccessData);
	}

	/**
	 * Generate customer contract report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractId customer contract ID
	 */
	@RequestMapping(value = "/generateCustomerContractReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) BCcDataId aCustomerContractId) {

		String processId = customerContractFacade.getCustomerContractReportAsyncProcess(aCustomerContractId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate customer contract bonus report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractId customer contract ID
	 */
	@RequestMapping(value = "/generateCustomerContractBonusReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractBonusReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) BCcDataId aCustomerContractId) {

		String processId = customerContractFacade.getCustomerContractBonusReportAsyncProcess(aCustomerContractId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate customer contract appendix 1 report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractId customer contract ID
	 */
	@RequestMapping(value = "/generateCustomerContractAppendix1Report" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractAppendix1Report(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) BCcDataId aCustomerContractId) {

		String processId = customerContractFacade.getCustomerContractAppendix1ReportAsyncProcess(aCustomerContractId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate customer contract appendix B report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractId customer contract ID
	 */
	@RequestMapping(value = "/generateCustomerContractAppendixBReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractAppendixBReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) BCcDataId aCustomerContractId) {

		String processId = customerContractFacade.getCustomerContractAppendixBReportAsyncProcess(aCustomerContractId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate customer contract report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractId customer contract ID
	 */

	@RequestMapping(value = "/generateCustomerContractFleetCertificateReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateCustomerContractFleetCertificateReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) BCcDataId aCustomerContractId) {

		String processId = customerContractFacade.getCustomerContractFleetCertificateReportAsyncProcess(aCustomerContractId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets available contract types
	 *
	 * @param aModelMap map with output data
	 * @param aOnlyActive indicates whether list will bee contains only active or all types.
	 */
	@RequestMapping(value = "/readAvailableCustomerContractTypeListForFilter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerContractTypeListForFilter(
			ModelMap aModelMap,
			@RequestParam(value = "onlyActive", required = false) final boolean aOnlyActive) {

		List<BCiCustomerContractTypeOTO> availableCustomerContractTypeList = this.customerContractFacade.getAvailableCustomerContractTypeFilterList(
				aOnlyActive);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractTypeList);
	}

	/**
	 * Gets available contract types
	 *
	 * @param aModelMap map with output data
	 * @param aOnlyActive indicates whether list will bee contains only active or all types.
	 */
	@RequestMapping(value = "readAvailableCustomerContractUsageType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerContractUsageTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "onlyActive", required = false) final boolean aOnlyActive) {

		List<BCiKeyValueOTO<String, String>> availableContractUsageTypeList = this.customerContractFacade.getAvailableContractUsageTypeList(
				aOnlyActive);
		getJsonSerializer().fillConvertedList(aModelMap, availableContractUsageTypeList);
	}

	/**
	 * Gets available customer contract states
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerContractStateListForFilter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerContractStateListForFilter(ModelMap aModelMap) {

		List<BCnCustomerContractState> availableCustomerContractStateList = this.customerContractFacade.getAvailableCustomerContractStateFilterList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractStateList);
	}

	/**
	 * Read customer subsidiary data.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId data ID identifying a required customer
	 */
	@RequestMapping(value = "/readCustomerSubsidiaryData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidiaryData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {

		BCiCustomerSubsidiaryDataOTO customerSubsidiaryData = customerFacade.getCustomerSubsidiaryData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSubsidiaryData);
	}

	/**
	 * Read customer subsidy info.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId data ID identifying a required customer
	 */
	@RequestMapping(value = "/readCustomerSubsidyInfo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSubsidyInfo(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {

		BCiCustomerSubsidiaryInfoOTO customerSubsidyInfo = customerFacade.getCustomerSubsidyInfo(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSubsidyInfo);
	}

	/**
	 * Update customer subsidiary data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerSubsidiaryDataITO changed data ITO
	 */
	@RequestMapping(value = "/updateCustomerSubsidiaryData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerSubsidiaryData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerSubsidiaryDataITO aChangedCustomerSubsidiaryDataITO) {

		customerFacade.modifyCustomerSubsidiaryData(aChangedCustomerSubsidiaryDataITO);
	}

	/**
	 * Read customer interest data.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 */
	@RequestMapping(value = "/readCustomerInterestData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerInterestData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {

		BCiCustomerInterestDataOTO customerInterestData = customerFacade.getCustomerInterestData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerInterestData);
	}

	/**
	 * Update customer interest data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerInterestDataITO changed data ITO
	 */
	@RequestMapping(value = "/updateCustomerInterestData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerInterestData(ModelMap aModelMap, @Valid BCcgdChangedCustomerInterestDataITO aChangedCustomerInterestDataITO) {

		customerFacade.modifyCustomerInterestData(aChangedCustomerInterestDataITO);
	}

	/**
	 * Read customer selection browse.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSelectionBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelectionBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiCustomerSelectionBrowseViewOTO customerSelectionBrowseViewOTO = this.customerSelectionFacade.getCustomerSelectionBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSelectionBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSelectionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerSelectionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnCustomerSelectionGridViewType.DEFAULT.getProgramCode();
		}

		BCnCustomerSelectionGridViewType viewType = BCnCustomerSelectionGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerSelectionFacade.modifyCustomerSelectionGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer selection data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSelectionBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelectionBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerSelectionFacade.getCustomerSelectionBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customer selection detail.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 */
	@RequestMapping(value = "/readCustomerSelectionDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelectionDetail(ModelMap aModelMap, @RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId) {

		BCiCustomerSelectionDetailOTO customerSelectionDetail = this.customerSelectionFacade.getCustomerSelectionDetail(aCustomerSelectionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSelectionDetail);
	}

	/**
	 * Creates customer selection
	 *
	 * @param aModelMap model map
	 * @param aNewCustomerSelectionITO new customer selection ITO
	 */
	@RequestMapping(value = "/createCustomerSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerSelection(ModelMap aModelMap, BCcgdNewCustomerSelectionITO aNewCustomerSelectionITO) {
		BCcDataId customerSelectionId = customerSelectionFacade.createCustomerSelection(aNewCustomerSelectionITO);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "id", customerSelectionId.getValue());
	}

	/**
	 * Creates customer selection
	 *
	 * @param aModelMap model map
	 * @param aChangedCustomerSelectionITO changed customer selection ITO
	 */
	@RequestMapping(value = "/updateCustomerSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerSelection(ModelMap aModelMap, BCcgdChangedCustomerSelectionITO aChangedCustomerSelectionITO) {
		customerSelectionFacade.modifyCustomerSelection(aChangedCustomerSelectionITO);
	}

	/**
	 * Creates customer selection
	 *
	 * @param aModelMap model map
	 * @param aCustomerSelectionId customer selection ID
	 */
	@RequestMapping(value = "/deleteCustomerSelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerSelection(ModelMap aModelMap, @RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId) {
		customerSelectionFacade.deleteCustomerSelection(aCustomerSelectionId);
	}

	/**
	 * Read customer selection browse.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSelectionMemberBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelectionMemberBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerSelectionMemberBrowseViewOTO customerSelectionMemberBrowseViewOTO = customerSelectionFacade.getCustomerSelectionMemberBrowseView(
				aCustomerSelectionId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSelectionMemberBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSelectionMemberBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerSelectionMemberBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId", required = true) final BCcDataId aCustomerSelectionId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnCustomerSelectionMemberGridViewType.DEFAULT.getProgramCode();
		}

		BCnCustomerSelectionMemberGridViewType viewType = BCnCustomerSelectionMemberGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerSelectionFacade.modifyCustomerSelectionMemberGridConfiguration(aCustomerSelectionId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer selection data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerSelectionMemberBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelectionMemberBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId", required = true) final BCcDataId aCustomerSelectionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerSelectionFacade.getCustomerSelectionMemberBrowseExportAsyncProcess(aCustomerSelectionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Adds customer selection member.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aCustomerPersonId customer person ID
	 */
	@RequestMapping(value = "/addCustomerSelectionMember" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void addCustomerSelectionMember(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId,
			@RequestParam(value = "customerPersonId") BCcDataId aCustomerPersonId) {
		customerSelectionFacade.addCustomerSelectionMember(aCustomerSelectionId, aCustomerPersonId);
	}

	/**
	 * Removes customer selection member.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionMemberId customer selection ID
	 */
	@RequestMapping(value = "/removeCustomerSelectionMember" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCustomerSelectionMember(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionMemberId") BCcDataId aCustomerSelectionMemberId) {
		customerSelectionFacade.removeCustomerSelectionMember(aCustomerSelectionMemberId);
	}

	/**
	 * Test adding customer selection members.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aCustomerSelectionFilterITO customer selection filter ITO
	 */
	@RequestMapping(value = "/testAddingCustomerSelectionMembers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void testAddingCustomerSelectionMembers(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId,
			BCcgdCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCiCustomerSelectionFilterStatisticOTO testAddingCustomerSelectionMembers = customerSelectionFacade.testAddingCustomerSelectionMembers(
				aCustomerSelectionId,
				aCustomerSelectionFilterITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, testAddingCustomerSelectionMembers);
	}

	/**
	 * Test removing customer selection members.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aCustomerSelectionFilterITO customer selection filter ITO
	 */
	@RequestMapping(value = "/testRemovingCustomerSelectionMembers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void testRemovingCustomerSelectionMembers(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId,
			BCcgdCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		BCiCustomerSelectionFilterStatisticOTO testRemovingCustomerSelectionMembers = customerSelectionFacade.testRemovingCustomerSelectionMembers(
				aCustomerSelectionId,
				aCustomerSelectionFilterITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, testRemovingCustomerSelectionMembers);
	}

	/**
	 * Add customer selection members.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aCustomerSelectionFilterITO customer selection filter ITO
	 */
	@RequestMapping(value = "/addCustomerSelectionMembers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void addCustomerSelectionMembers(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId,
			BCcgdCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		customerSelectionFacade.addCustomerSelectionMembers(aCustomerSelectionId, aCustomerSelectionFilterITO);
	}

	/**
	 * Remove customer selection members.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 * @param aCustomerSelectionFilterITO customer selection filter ITO
	 */
	@RequestMapping(value = "/removeCustomerSelectionMembers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCustomerSelectionMembers(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId,
			BCcgdCustomerSelectionFilterITO aCustomerSelectionFilterITO) {

		customerSelectionFacade.removeCustomerSelectionMembers(aCustomerSelectionId, aCustomerSelectionFilterITO);
	}

	/**
	 * Remove customer selection members.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSelectionId customer selection ID
	 */
	@RequestMapping(value = "/removeAllCustomerSelectionMembers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeAllCustomerSelectionMembers(
			ModelMap aModelMap,
			@RequestParam(value = "customerSelectionId") BCcDataId aCustomerSelectionId) {

		customerSelectionFacade.removeAllCustomerSelectionMembers(aCustomerSelectionId);
	}

	/**
	 * Find customer persons by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readCustomerPersons" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersons(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerPersons = customerSelectionFacade.findCustomerPersons(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, customerPersons);
	}

	/**
	 * Read available customers branches.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerBranches" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerBranches(ModelMap aModelMap) {
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> availableCustomerBranchList = customerSelectionFacade.getAvailableCustomerBranchList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerBranchList);
	}

	/**
	 * Read available customers interests.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerInterestType customer interest type
	 */
	@RequestMapping(value = "/readAvailableCustomerInterests" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerInterests(
			ModelMap aModelMap,
			@RequestParam(value = "customerInterestType") BCnCustomerInterestType aCustomerInterestType) {
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> availableCustomerInterestList = customerSelectionFacade.getAvailableCustomerInterestList(
				aCustomerInterestType);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerInterestList);
	}

	/**
	 * Read available responsible sales area users.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableResponsibleSalesAreaUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableResponsibleSalesAreaUsers(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableResponsibleSalesAreaUserList = customerSelectionFacade.getAvailableResponsibleSalesAreaUserList();
		getJsonSerializer().fillConvertedList(aModelMap, availableResponsibleSalesAreaUserList);
	}

	/**
	 * Read available ZIP codes.
	 *
	 * @param aModelMap map with output data
	 * @param aZipCodeEquals ZIP code equals
	 * @param aZipCodeBeginsWith ZIP code begins with
	 * @param aStartZipCode ZIP code start
	 * @param aEndZipCode ZIP code end
	 */
	@RequestMapping(value = "/readAvailableZipCodes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableZipCodes(
			ModelMap aModelMap,
			@RequestParam(value = "zipCodeEquals", required = false) String aZipCodeEquals,
			@RequestParam(value = "zipCodeBeginsWith", required = false) String aZipCodeBeginsWith,
			@RequestParam(value = "zipCodeStart", required = false) String aStartZipCode,
			@RequestParam(value = "zipCodeEnd", required = false) String aEndZipCode) {

		List<String> availableZipCodeList = customerSelectionFacade.getAvailableZipCodeList(
				aZipCodeEquals,
				aZipCodeBeginsWith,
				aStartZipCode,
				aEndZipCode);
		getJsonSerializer().fillConvertedList(aModelMap, availableZipCodeList);
	}

	/**
	 * Read customer selection types.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerSelectionTypes" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelectionTypes(ModelMap aModelMap) {

		List<BCnCustomerSelectionType> customerSelectionTypeList = customerSelectionFacade.getCustomerSelectionTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, customerSelectionTypeList);
	}

	/**
	 * Read customer selections by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readCustomerSelections" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSelections(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> customerSelections = this.customerSelectionFacade.findCustomerSelections(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, customerSelections);
	}

	/**
	 * Modify customer interest data by selection.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerInterestModificationDataITO data for modification
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerInterestDataBySelection" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCustomerInterestDataBySelection(
			ModelMap aModelMap,
			@Valid BCcgdCustomerInterestModificationDataITO aCustomerInterestModificationDataITO,
			BindingResult aBindingResult) {
		this.customerSelectionFacade.modifyCustomerInterests(aCustomerInterestModificationDataITO);
	}

	/* CUSTOMER PORTAL */

	// Contract

	/**
	 * Get current customer contract detail.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCurrentCustomerContractDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCurrentCustomerContractDetail(ModelMap aModelMap) {

		BCiCurrentCustomerContractDetailOTO currentCustomerContractDetail = customerContractFacade.getCurrentCustomerContractDetail();
		getJsonSerializer().fillConvertedBasicData(aModelMap, currentCustomerContractDetail);
	}

	/**
	 * Generate customer contract report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractId customer contract ID
	 */

	@RequestMapping(value = "/generateCustomerContractAppendixAReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractAppendixAReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractId", required = true) BCcDataId aCustomerContractId) {

		String processId = customerContractFacade.getCustomerContractAppendixAReportAsyncProcess(aCustomerContractId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate current customer contract report
	 *
	 * @param aModelMap model map
	 */

	@RequestMapping(value = "/generateCurrentCustomerContractAppendixAReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateCustomerContractAppendixAReport(ModelMap aModelMap) {

		String processId = customerContractFacade.getCurrentCustomerContractAppendixAReportAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// Customer contract employee certificate

	/**
	 * Read customer contract employee certificate .
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerContractEmployeeCertificateBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractEmployeeCertificateBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerContractEmployeeCertificateBrowseViewOTO customerContractEmployeeCertificateBrowseViewOTO = this.customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractEmployeeCertificateBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readCustomerContractEmployeeCertificateBrowseDefaultGridConfiguration"
			+ EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerContractEmployeeCertificateBroweDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerContractEmployeeCertificateGridViewType viewType = BCnCustomerContractEmployeeCertificateGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerContractEmployeeCertificateFacade.modifyCustomerContractEmployeeCertificateGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer contract employee certificate data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerContractEmployeeCertificateBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractEmployeeCertificateBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateBrowseExportAsyncProcess(
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerContractEmployeeCertificateId customer contract employee certificate id
	 */
	@RequestMapping(value = "/readCustomerContractEmployeeCertificateDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerContractEmployeeCertificateDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractEmployeeCertificateId", required = true) BCcDataId aCustomerContractEmployeeCertificateId) {

		BCiCustomerContractEmployeeCertificateDetailOTO customerContractEmployeeCertificateDetailOTO = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateDetail(
				aCustomerContractEmployeeCertificateId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractEmployeeCertificateDetailOTO);

	}

	/**
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readNewCustomerContractEmployeeCertificate" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readNewCustomerContractEmployeeCertificate(ModelMap aModelMap) {

		BCiNewCustomerContractEmployeeCertificateForModificationOTO customerContractEmployeeCertificateForModificationOTO = customerContractEmployeeCertificateFacade.getNewCustomerContractEmployeeCertificateForModification();

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerContractEmployeeCertificateForModificationOTO);

	}

	/**
	 * Create customer contract employee certificate.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerContractEmployeeCertificateITO New Customer contract employee certificate
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerContractEmployeeCertificate" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createCustomerContractEmployeeCertificate(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerContractEmployeeCertificateITO aNewCustomerContractEmployeeCertificateITO,
			BindingResult aBindingResult) {
		BCcDataId newCustomerContractEmployeeCertificateId = customerContractEmployeeCertificateFacade.createCustomerContractEmployeeCertificate(
				aNewCustomerContractEmployeeCertificateITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, newCustomerContractEmployeeCertificateId);
	}

	/**
	 * Modify customer contract employee certificate.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerContractEmployeeCertificateITO Customer contract employee certificate
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerContractEmployeeCertificate" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void modifyCustomerContractEmployeeCertificate(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerContractEmployeeCertificateITO aChangedCustomerContractEmployeeCertificateITO,
			BindingResult aBindingResult) {

		customerContractEmployeeCertificateFacade.modifyCustomerContractEmployeeCertificate(aChangedCustomerContractEmployeeCertificateITO);

	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerContractEmployeeCertificateId customer contract employee certificate id
	 * @param aUsed is used flag
	 */
	@RequestMapping(value = "/modifycustomerContractEmployeeCertificateIsUsed" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCustomerContractEmployeeCertificateIsUsedFlag(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractEmployeeCertificateId", required = true) BCcDataId aCustomerContractEmployeeCertificateId,
			@RequestParam(value = "isUsed", required = true) Boolean aUsed) {

		customerContractEmployeeCertificateFacade.modifyCustomerContractEmployeeCertificateIsUsedFlag(
				aCustomerContractEmployeeCertificateId,
				aUsed);

	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerContractEmployeeCertificateId customer contract employee certificate id
	 */
	@RequestMapping(value = "/deleteCustomerContractEmployeeCertificate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCustomerContractEmployeeCertificate(
			ModelMap aModelMap,
			@RequestParam(value = "customerContractEmployeeCertificateId", required = true) BCcDataId aCustomerContractEmployeeCertificateId) {

		customerContractEmployeeCertificateFacade.deleteCustomerContractEmployeeCertificate(aCustomerContractEmployeeCertificateId);

	}

	/**
	 * Generate customer contract employee certificate report
	 *
	 * @param aModelMap model map
	 * @param aCustomerContractEmployeeCertificateId customer contract employee certificate ID
	 */
	@RequestMapping(value = "/readCustomerContractEmployeeCertificateReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateCustomerContractEmployeeCertificateReport(
			ModelMap aModelMap,
			@RequestParam(value = "docId", required = true) BCcDataId aCustomerContractEmployeeCertificateId) {

		String processId = customerContractEmployeeCertificateFacade.getCustomerContractEmployeeCertificateReportAsyncProcess(
				aCustomerContractEmployeeCertificateId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// Customer user

	/**
	 * Read customer user browse .
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerUserBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerUserBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerUserBrowseViewOTO customerUserBrowseView = customerUserFacade.getCustomerUserBrowseView(aCustomerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerUserBrowseView);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readCustomerUserBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerUserBroweDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerUserGridViewType viewType = BCnCustomerUserGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerUserFacade.modifyCustomerUserGridConfiguration(aCustomerId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer user data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerUserBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerUserBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerUserFacade.getCustomerUserBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerUserId customer user id
	 */
	@RequestMapping(value = "/readCustomerUserDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerUserDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerUserId", required = true) BCcDataId aCustomerUserId) {

		BCiCustomerUserDetailOTO customrUserDetailOTO = customerUserFacade.getCustomerUserDetail(aCustomerUserId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customrUserDetailOTO);

	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerId Customer Id
	 */
	@RequestMapping(value = "/readNewCustomerUserDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readNewCustomerUser(ModelMap aModelMap, @RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {

		BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserFacade.getCustomerUserDetailForNewCustomerUser(aCustomerId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerUserDetailOTO);

	}

	/**
	 * Create customer user.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerUserITO New customer user
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerUser(ModelMap aModelMap, @Valid BCcgdNewCustomerUserITO aNewCustomerUserITO, BindingResult aBindingResult) {
		BCcDataId newCustomerUserId = customerUserFacade.createCustomerUser(aNewCustomerUserITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, newCustomerUserId);
	}

	/**
	 * Modify customer user.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerUserITO Customer user
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCustomerUser(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerUserITO aChangedCustomerUserITO,
			BindingResult aBindingResult) {

		customerUserFacade.modifyCustomerUser(aChangedCustomerUserITO);

	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerUserId Customer user id
	 */
	@RequestMapping(value = "/deleteCustomerUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCustomerUser(ModelMap aModelMap, @RequestParam(value = "customerUserId", required = true) BCcDataId aCustomerUserId) {

		customerUserFacade.deleteCustomerUser(aCustomerUserId);

	}

	/**
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/deleteCurrentCustomerUser" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void removeCurrentCustomerUser(
			ModelMap aModelMap) {
		customerUserFacade.deleteCurrentCustomerUser();
		sessionFacade.logout();
	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerUserId Customer user id
	 */
	@RequestMapping(value = "/sendCustomerUserPassword" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void sendCustomerUserPassword(
			ModelMap aModelMap,
			@RequestParam(value = "customerUserId", required = true) BCcDataId aCustomerUserId) {

		customerUserFacade.sendCustomerUserPassword(aCustomerUserId);

	}

	/**
	 * Gets all visible user roles
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerUserRoles" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerUserRoles(ModelMap aModelMap) {

		List<BCnUserRole> availableUserRoleList = this.customerUserFacade.getAvailableCustomerUserRoleList();

		getJsonSerializer().fillConvertedList(aModelMap, availableUserRoleList);

	}

	/**
	 * Read customer's user management data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerUserManagementData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerUserManagementData(ModelMap aModelMap, @RequestParam(value = "customerId") BCcDataId aCustomerId) {

		BCiCustomerUserManagementDataOTO data = this.customerFacade.getCustomerUserManagementData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read customer's user data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerUserData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerUserData(ModelMap aModelMap, @RequestParam(value = "customerId") BCcDataId aCustomerId) {

		BCiCustomerUserDataOTO customerUserData = this.customerFacade.getCustomerUserData(aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerUserData);
	}

	/**
	 * Update customer's user data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedCustomerDealerAccessData data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerUserData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerUserData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerUserDataITO aChangedCustomerDealerAccessData,
			BindingResult aBindingResult) {

		this.customerFacade.modifyCustomerUserData(aChangedCustomerDealerAccessData);

	}

	/* Customer performance */

	/**
	 * Reads customer performance portlet data
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerPerformanceRelevantDataType customer performance relevant data type
	 * @param aCustomerPerformanceCustomerType customer performance customer type
	 * @param aCustomerPerformanceOverviewType overview type
	 * @param aSalesAreaResponsibleUserId Identifier of the sales area responsible user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 */
	@RequestMapping(value = "/readCustomerPerformanceOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPerformancePortletData(
			ModelMap aModelMap,
			@RequestParam(value = "relevantDataType") BCnCustomerPerformaceRelevantDataType aCustomerPerformanceRelevantDataType,
			@RequestParam(value = "customerType") BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			@RequestParam(value = "overviewType") BCnCustomerPerformanceOverviewType aCustomerPerformanceOverviewType,
			@RequestParam(value = "userId") BCcDataId aSalesAreaResponsibleUserId,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "customerContractTypeId") BCcDataId aCustomerContractTypeId) {

		BCiCustomerPerformanceOverviewOTO customerPerformanceOverviewOTO = customerPerformanceFacade.getCustomerPerformanceOverview(
				aCustomerPerformanceRelevantDataType,
				aCustomerPerformanceCustomerType,
				aCustomerPerformanceOverviewType,
				aSalesAreaResponsibleUserId,
				aCustomerId,
				aCustomerContractTypeId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerPerformanceOverviewOTO);
	}

	/**
	 * Read customer performance browse .
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPerformanceBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPerformaceBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCustomerPerformanceBrowseViewOTO customerPerformanceBrowseViewOTO = customerPerformanceFacade.getCustomerPerformanceBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, customerPerformanceBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 * @param aSalesAreaResponsibleKamUserId Identifier of the sales area responsible user
	 * @param aCustomerId Identifier of the customer
	 * @param aCustomerContractTypeId Identifier of the customer contract type
	 * @param aCustomerPerformanceCustomerType customer performance customer type
	 */
	@RequestMapping(value = "/readCustomerPerformanceBrowseDefaultGridConfiguration" + EXTENSION_TYPE,
			method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPerformanceBroweDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@RequestParam(value = "userId", required = false) BCcDataId aSalesAreaResponsibleKamUserId,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "customerContractTypeId", required = false) BCcDataId aCustomerContractTypeId,
			@RequestParam(value = "customerType", required = false) BCnCustomerPerformanceCustomerType aCustomerPerformanceCustomerType,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerPerformanceGridViewType viewType = BCnCustomerPerformanceGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerPerformanceFacade.modifyCustomerPerformanceGridConfiguration(
				viewType,
				configuration,
				aSalesAreaResponsibleKamUserId,
				aCustomerId,
				aCustomerContractTypeId,
				aCustomerPerformanceCustomerType);

		BCiGridConfigurationOTO mergedConfiguration =
				BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read customer performance data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerPerformanceBrowseExport" + EXTENSION_TYPE, method =
			{ RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPerformanceBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.customerPerformanceFacade.getCustomerPerformanceBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate customer performance report
	 *
	 * @param aModelMap model map
	 * @param aYear report year
	 */
	@RequestMapping(value = "/generateCustomerPerformanceReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerPerformanceReport(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = true) Integer aYear) {

		String processId = customerPerformanceFacade.getCustomerPerformanceReportAsyncProcess(aYear);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get customer sales target detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aSelectedYear selected year
	 */
	@RequestMapping(value = "/readCustomerSalesTargetDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerSalesTargetDetail(
			ModelMap aModelMap,
			@RequestParam("customerId") BCcDataId aCustomerId,
			@RequestParam("selectedYear") Integer aSelectedYear) {
		BCiCustomerSalesTargetDetailOTO customerSalesTargetDetailOTO = this.customerPerformanceFacade.getCustomerSalesTargetDetail(
				aCustomerId,
				aSelectedYear);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSalesTargetDetailOTO);
	}

	/**
	 * Update customer sales target
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerSalesTargetITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerSalesTarget" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerSalesTarget(
			ModelMap aModelMap,
			@Valid BCcgdCustomerSalesTargetITO aCustomerSalesTargetITO,
			BindingResult aBindingResult) {
		this.customerPerformanceFacade.modifyCustomerSalesTarget(aCustomerSalesTargetITO);
	}

	/**
	 * Calculate customer sales target
	 *
	 * @param aModelMap map with output data
	 * @param aYearTarget target
	 * @param aCustomerSalesTargetITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/calculateCustomerSalesTarget" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void calculateCustomerSalesTarget(
			ModelMap aModelMap,
			@RequestParam(value = "yearTarget") final Integer aYearTarget,
			@Valid BCcgdCustomerSalesTargetITO aCustomerSalesTargetITO,
			BindingResult aBindingResult) {
		List<BCiCustomerSalesTargetItemOTO> defaultCustomerSalesTargets = this.customerPerformanceFacade.calculateMonthlyCustomerSalesTargets(
				aYearTarget,
				aCustomerSalesTargetITO);
		getJsonSerializer().fillConvertedList(aModelMap, defaultCustomerSalesTargets);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readCustomerPerformanceOverviewUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPerformanceOverviewUsers(
			ModelMap aModelMap,
			@RequestParam(value = "query", required = true) final String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = this.customerPerformanceFacade.findCustomerPerformanceOverviewUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Find customers by a given search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readCustomerPerformanceOverviewCustomers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPerformanceCustomersOverview(ModelMap aModelMap, @RequestParam(value = "query") String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> customers = this.customerPerformanceFacade.findCustomerPerformanceOverviewCustomers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, customers);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerContractTypesPerformanceOverview" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerContractTypesPerformanceOverview(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerContractTypeList = this.customerPerformanceFacade.getAvailablePerformanceOverviewCustomerContractTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, customerContractTypeList);
	}

}