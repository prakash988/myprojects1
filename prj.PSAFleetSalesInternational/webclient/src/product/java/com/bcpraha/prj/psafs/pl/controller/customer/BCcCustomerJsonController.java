package com.bcpraha.prj.psafs.pl.controller.customer;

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
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerRrdiNumberRelationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerFacade;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.report.BCiBonusReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiProcessAwareModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerAddressDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerInterestDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdCustomerCareTypeModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerRrdiNumberRelationITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewSimplifiedCustomerITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerAddressDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerBusinessTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCarPoolProfileLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCareTypeModificationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerInterestDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerPersonInvalidationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerReportValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerRrdiNumberRelationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerSalesAreaMandantOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerTrafficLightOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerWizardOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiSimplifiedCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCnCustomerMarketDependentCareType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.report.BCiCustomerReportITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.report.BCiProtocolReportInfoItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiCurrencyKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiKamDistrictAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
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
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCiDealerFacade dealerFacade;
	/* HPTASK bretislav.kindl 09.11.2020 15:41 remove when readAvailableFilterSalesAreaNameList will be implemented with customerFacade */

	/**
	 * Information for customer portlet.
	 *
	 * @param aModelMap map with output data
	 * @param aResponsibleKamUserId identifier of the kam responsible user
	 * @param aOnlyDirectCustomerCare indicates whether view contains only direct customer care
	 * @param aUseDefault indicates whether view is read in the default view
	 */
	@RequestMapping(value = "/readCustomerPortletData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "responsibleKamUserId", required = false) final BCcDataId aResponsibleKamUserId,
			@RequestParam(value = "onlyDirectCustomerCare", required = true) final boolean aOnlyDirectCustomerCare,
			@RequestParam(value = "useDefault", required = true) final boolean aUseDefault) {
		BCiCustomerOverviewOTO userCustomerOverview = this.customerFacade.getUserCustomerOverview(
				aResponsibleKamUserId,
				aOnlyDirectCustomerCare,
				aUseDefault);
		getJsonSerializer().fillConvertedBasicData(aModelMap, userCustomerOverview);

	}


	/* ARCAD BROWSE */

	/**
	 * Read RRDI browse.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRrdiBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRrdiBrowse(
			ModelMap aModelMap,
				@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@Valid @ValidTO BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiCustomerRrdiNumberRelationBrowseViewOTO rrdiBrowseViewOTO = this.customerFacade.getCustomerRrdiNumberRelationBrowseView(
				aCustomerId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, rrdiBrowseViewOTO);
	}

	/**
	 * Information for setting RRDI browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRrdiBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readRrdiBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerRrdiNumberRelationGridViewType rrdiGridViewType = BCnCustomerRrdiNumberRelationGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(rrdiGridViewType);
		configuration = customerFacade.modifyCustomerRrdiNumberRelationGridConfiguration(aCustomerId, rrdiGridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read RRDI data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readRrdiBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRrdiBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String rrdiId = customerFacade.getCustomerRrdiNumberRelationBrowseExportAsyncProcess(aCustomerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, rrdiId);
	}

	/**
	 * Read AvailableRrdiMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableRrdiMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableRrdiMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableMandantList = this.customerFacade.getAvailableFilterMandantListForCustomerRrdiNumberRelation();
		getJsonSerializer().fillConvertedList(aModelMap, availableMandantList);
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
	 * Read customer count.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerBrowseTotalCount" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowseTotalCount(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		Long customerBrowseTotalCount = this.customerFacade.getCustomerBrowseTotalCount(aDataFilter);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "totalCount", customerBrowseTotalCount);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aResponsibleKamUserName name of the responsible user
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
			@RequestParam(value = "responsibleKamUserName", required = false) final String aResponsibleKamUserName,
			@RequestParam(value = "customerClassificationName", required = false) final String aCustomerClassificationName,
			@RequestParam(value = "onlyDirectCustomerCare", required = false) final Boolean aOnlyDirectCustomerCare,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerGridViewType viewType = BCnCustomerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		customerFacade.modifyCustomerGridConfiguration(
				viewType,
				configuration,
				aResponsibleKamUserName,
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
	public void readCustomers(ModelMap aModelMap, @RequestParam(value = "query", required = false) String aSearchPattern) {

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

//			BCnCustomerRelationType[] customerRelationTypeFields = BCnCustomerRelationType.values();
//		 		List<BCiCustomerKeyValueOTO> customers = this.customerFacade.findCustomers(
//				aMandant,
//				customerRelationTypeFields,
//				aSearchPattern,
//				(BCcDataId[]) null);
//		getJsonSerializer().fillConvertedList(aModelMap, customers);
		/* HPTASK simon.kohout 04.09.2020 12:47 this method does not make sense - but it is used in selection... do we need it? */
		throw new UnsupportedOperationException();

	}

	/**
	 * Get customer detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerDetail(ModelMap aModelMap, @RequestParam("dataId") BCcDataId aDataId) {
		BCiCustomerDetailOTO customerDetail = this.customerFacade.getCustomerDetail(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerDetail);
	}

	/**
	 * Read customer template for a new customer.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerForTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerForTemplate(ModelMap aModelMap) {

		BCiCustomerWizardOTO customerWizard = this.customerFacade.getCustomerWizardForNewCustomer();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerWizard);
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
	 * Create Simplified customer.
	 *
	 * @param aModelMap map with output data
	 * @param aNewSimplifiedCustomerITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createSimplifiedCustomer" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createSimplifiedCustomer(
			ModelMap aModelMap,
			@Valid BCcgdNewSimplifiedCustomerITO aNewSimplifiedCustomerITO,
			BindingResult aBindingResult) {
		BCiCustomerCreationResultOTO customerCreationResultOTO = this.customerFacade.createSimplifiedCustomer(aNewSimplifiedCustomerITO);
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
			@RequestParam(value = "query", required = false) String aSearchPattern) {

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

	//validateCustomerReport

	/**
	 * Read validation result
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aCustomerReportType customer report type
	 * @param aCustomerReportPartList customer report part list
	 * @param aLanguageId identifier if the language
	 */
	@RequestMapping(value = "/validateCustomerReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void validateCustomerReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "customerReportType") BCnCustomerReportType aCustomerReportType,
			@RequestParam(value = "customerReportPartList", required = false) List<BCnCustomerReportPart> aCustomerReportPartList,
			@RequestParam(value = "languageId", required = false) BCcDataId aLanguageId) {

		BCiCustomerReportValidationResultOTO result = this.customerFacade.validateCustomerReport(
				aCustomerId,
				aCustomerReportType,
				aCustomerReportPartList,
				aLanguageId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Read standalone customers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aValidSince a valid since
	 * @param aValidUntil a valid until
	 * @param aSearchPattern search pattern for matching customers
	 */
	@RequestMapping(value = "/readStandaloneCustomerList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readStandaloneCustomerList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "validSince") Date aValidSince,
			@RequestParam(value = "validUntil") Date aValidUntil,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerSubsidiaryKeyValueOTO> customerList = this.customerFacade.getAvailableSubsidiaryList(
				aCustomerId,
				aValidSince,
				aValidUntil,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, customerList);
	}

	/**
	 * Read available country list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCountryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCountryList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableCountryList = this.customerFacade.getAvailableCountryList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCountryList);
	}

	/**
	 * Reads available language list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableLanguageList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableLanguageList(ModelMap aModelMap) {
		List<BCiLanguageKeyValueOTO> list = this.customerFacade.getAvailableLanguageList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read customer origins.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer id
	 * @param aCustomerCareType care type
	 */
	@RequestMapping(value = "/readCustomerOriginList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerOriginList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "customerCareType") BCnCustomerMarketDependentCareType aCustomerCareType) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerOriginList = this.customerFacade.getCustomerOriginList(aCustomerId, aCustomerCareType);
		getJsonSerializer().fillConvertedList(aModelMap, customerOriginList);
	}

	/**
	 * Read customer classification.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer id
	 * @param aCustomerCareType care type
	 */
	@RequestMapping(value = "/readCustomerClassificationList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerClassificationList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "customerCareType") BCnCustomerMarketDependentCareType aCustomerCareType) {
		List<BCiKeyValueOTO<BCcDataId, String>> customerClassificationList = this.customerFacade.getCustomerClassificationList(
				aCustomerId,
				aCustomerCareType);
		getJsonSerializer().fillConvertedList(aModelMap, customerClassificationList);
	}

	/**
	 * Read customer branch list.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer id
	 */
	@RequestMapping(value = "/readCustomerBranchList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBranchList(ModelMap aModelMap, @RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {
		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = this.customerFacade.getCustomerBranchList(aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, customerBranchList);
	}

	/**
	 * Read available currency list.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCurrencyList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCurrencyList(ModelMap aModelMap) {
		List<BCiCurrencyKeyValueOTO> availableCurrencyList = this.customerFacade.getAvailableCurrencyList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCurrencyList);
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
	public void readCustomerDocumentForTemplate(ModelMap aModelMap, @RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {
		BCiCustomerDocumentDetailOTO customerDocumentTemplate = this.customerFacade.getCustomerDocumentDetailForNewCustomerDocument(aCustomerId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerDocumentTemplate);
	}

	/**
	 * Gets customer document as template for a creation.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readSimplifiedCustomerCreationDataForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSimplifiedCustomerCreationDataForNew(ModelMap aModelMap) {
		BCiSimplifiedCustomerCreationDataOTO data = this.customerFacade.getSimplifiedCustomerCreationDataForNew();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, data);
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
	 * @param aCustomerId customer id
	 * @param aModelMap model map to fill in
	 * @param aExcludedResponsiblePersonIds excluded persons ids
	 * @param aSearchPattern searchPattern
	 */
	@RequestMapping(value = "/readResponsiblePersonsList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readResponsiblePersons(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "excludedIds", required = false) BCcDataId[] aExcludedResponsiblePersonIds,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiUserKeyValueOTO> responsiblePersons = customerFacade.findCustomerPersonResponsiblePersons(
				aCustomerId,
				aSearchPattern,
				aExcludedResponsiblePersonIds);
		getJsonSerializer().fillConvertedList(aModelMap, responsiblePersons);

	}

	/**
	 * Read customer person template for a new customer person.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aIsCustomerPersonSecretary boolean value, true if Customer Person is Secretary
	 */
	@RequestMapping(value = "/readCustomerPersonForTemplate" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerPersonForTemplate(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "isCustomerPersonSecretary", required = false) boolean aIsCustomerPersonSecretary) {
		BCiCustomerPersonDetailOTO customerPersonTemplate = this.customerFacade.getCustomerPersonDetailForNewCustomerPerson(
				aCustomerId,
				aIsCustomerPersonSecretary);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerPersonTemplate);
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
		BCcDataId customerPersonId = this.customerFacade.createCustomerPerson(aNewCustomerPerson);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, customerPersonId);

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
	 * @param aConfirmedMessageCodeList list of confirmed codes
	 */
	@RequestMapping(value = "/updateCustomerAddressData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerAddressData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerAddressDataITO aChangedCustomerAddressData,
			BindingResult aBindingResult,
				@RequestParam(value = "confirmedMessageCodeList", required = false) List<String> aConfirmedMessageCodeList) {
		BCiModificationResultOTO modificationResultOTO = this.customerFacade.modifyCustomerAddressData(
				aChangedCustomerAddressData,
				aConfirmedMessageCodeList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modificationResultOTO);
	}

	/**
	 * Read customer's care data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCareType care type
	 * @param aZip zip
	 */
	@RequestMapping(value = "/readCustomerCareDataForWizard" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerCareDataForNewCustomer(
			ModelMap aModelMap,
			@RequestParam(value = "customerCareType") BCnCustomerMarketDependentCareType aCustomerCareType,
			@RequestParam(value = "zip", required = false) String aZip) {

		BCiCustomerCareDataOTO customerCareData = this.customerFacade.getCustomerCareDataForNewCustomer(aCustomerCareType, aZip);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerCareData);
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
	 * @param aConfirmedMessageCodeList list of confirmed codes
	 */
	@RequestMapping(value = "/updateCustomerCareData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerCareData(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerCareDataITO aChangedCustomerCareData,
			BindingResult aBindingResult,
			@RequestParam(value = "confirmedMessageCodeList", required = false) List<String> aConfirmedMessageCodeList) {

		BCiProcessAwareModificationResultOTO modificationResultOTO = this.customerFacade.modifyCustomerCareData(
				aChangedCustomerCareData,
				aConfirmedMessageCodeList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modificationResultOTO);
	}

	/**
	 * Read customer's care type modification data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerCareTypeModificationData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerCareTypeModificationData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {
		BCiCustomerCareTypeModificationDataOTO customerCareTypeModificationDataOTO = this.customerFacade.getCustomerCareTypeModificationData(
				aCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerCareTypeModificationDataOTO);
	}

	/**
	 * Update customer's care type data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerCareTypeModificationDataITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCustomerCareType" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyCustomerCareType(
			ModelMap aModelMap,
			@Valid BCcgdCustomerCareTypeModificationDataITO aCustomerCareTypeModificationDataITO,
			BindingResult aBindingResult) {
		this.customerFacade.modifyCustomerCareType(aCustomerCareTypeModificationDataITO);
	}

	/**
	 * Gets list with kam district.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the market
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableKamDistrictAssigmentList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableKamDistrictAssigmentList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiKamDistrictAssigmentOTO> kamDistrictAssigmentList = this.customerFacade.getAvailableKamDistrictAssigmentList(
				aCustomerId, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, kamDistrictAssigmentList);
	}

	/**
	 * Gets list with customer sales areas
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the market
	 * @param aExcludedMarketMandantIdList excluded market mandant id list
	 */
	@RequestMapping(value = "/readAvailableCustomerSalesAreaMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerSalesAreaMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) final BCcDataId aCustomerId,
			@RequestParam(value = "excludedCarModelIdList", required = false) List<BCcDataId> aExcludedMarketMandantIdList,
			@RequestParam(value = "generateDefaultSalesArea", required = false) boolean aGenerateDefaultSalesArea) {
		List<BCiCustomerSalesAreaMandantOTO> customerSalesAreaMandantList = this.customerFacade.getAvailableCustomerSalesAreaMandantList(
				aCustomerId,
				aExcludedMarketMandantIdList,
				aGenerateDefaultSalesArea);
		getJsonSerializer().fillConvertedList(aModelMap, customerSalesAreaMandantList);
	}

	/**
	 * Gets list with available kam districts for filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterKamDistrictNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterKamDistrictNameList(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> kamDistrictAssigmentList = this.customerFacade.getAvailableFilterKamDistrictNameList();
		getJsonSerializer().fillConvertedList(aModelMap, kamDistrictAssigmentList);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.customerFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read available customer business type list for filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterCustomerBusinessTypeNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterCustomerBusinessTypeNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.customerFacade.getAvailableFilterCustomerBusinessTypeNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read available customer business type list for filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterPaymentTermLeadTimeTypeNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterPaymentTermLeadTimeTypeNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.customerFacade.getAvailableFilterPaymentTermLeadTimeTypeNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read availableFilterSalesAreaNameList.
	 *
	 * @param aModelMap map with output data
	 * @param aKamSalesArea KAM sales area flag
	 */
	@RequestMapping(value = "/readAvailableFilterSalesAreaNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterSalesAreaNameList(
			ModelMap aModelMap,
			@RequestParam(value = "kamSalesArea", required = false) Boolean aKamSalesArea) {
		List<BCiKeyValueOTO<String, String>> salesAreaList = this.dealerFacade.getAvailableFilterSalesAreaNameList();
		/* HPTASK bretislav.kindl 09.11.2020 15:41 implement with customerFacade instead of dealerFacade */
		getJsonSerializer().fillConvertedList(aModelMap, salesAreaList);
	}

	/**
	 * Gets list with available customer business types.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId id of a customer
	 * @param aCustomerCareType care type of a customer
	 */
	@RequestMapping(value = "/readAvailableCustomerBusinessTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerBusinessTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId,
			@RequestParam(value = "customerCareType", required = true) BCnCustomerMarketDependentCareType aCustomerCareType) {
		List<BCiCustomerBusinessTypeOTO> availableCustomerBusinessTypeList = this.customerFacade.getAvailableCustomerBusinessTypeList(
				aCustomerId,
				aCustomerCareType);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerBusinessTypeList);
	}

	/**
	 * Gets list with available customer business classifications.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId id of a customer
	 */
	@RequestMapping(value = "/readAvailableCustomerBusinessClassificationList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableCustomerBusinessClassificationList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerBusinessClassificationList = this.customerFacade.getAvailableCustomerBusinessClassificationList(
				aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerBusinessClassificationList);
	}

	/**
	 * Gets list with available customer traffic lights.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId id of a customer
	 */
	@RequestMapping(value = "/readAvailableCustomerTrafficLightList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerTrafficLightList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = false) BCcDataId aCustomerId) {
		List<BCiCustomerTrafficLightOTO> availableCustomerTrafficLightList = this.customerFacade.getAvailableCustomerTrafficLightList(
				aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerTrafficLightList);
	}

	/**
	 * Gets list with available customer categories.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerCategoryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerCategoryList(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableCustomerCategoryList = this.customerFacade.getAvailableCustomerCategoryList();
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerCategoryList);
	}

	/**
	 * Gets list with sales area.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketMandantId identifier of the market mandant
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableSalesAreaAssigmentList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableSalesAreaAssigmentList(
			ModelMap aModelMap,
			@RequestParam(value = "marketMandantId", required = true) final BCcDataId aMarketMandantId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiCustomerSalesAreaAssigmentOTO> salesAreaAssigmentList = this.customerFacade.getAvailableCustomerSalesAreaAssigmentList(
				aMarketMandantId, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, salesAreaAssigmentList);
	}

	/**
	 * Read customer's profile data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerId identifier of the customer
	 * @param aYear optional parameter to specify year, for that carPoolData should be queried for
	 */
	@RequestMapping(value = "/readCustomerProfileData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerProfileData(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
			@RequestParam(value = "year", required = false) final Integer aYear) {
		BCiCustomerProfileDataOTO customerProfileData = this.customerFacade.getCustomerProfileData(aCustomerId, aYear);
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

	//TODO PDA je použité v PSAFS.view.admin.common.ContractConditionGenerationDialog

//	/**
//	 * Read available customer contract type list.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aCustomerId identifier of the customer
//	 * @param aDealerId identifier of the dealer
//	 * @param aValidSince date when is contract valid
//	 */
//	@RequestMapping(value = "/readAvailableCustomerContractTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readAvailableCustomerContractTypeList(
//			ModelMap aModelMap,
//			@RequestParam(value = "dealerId") BCcDataId aDealerId,
//			@RequestParam(value = "customerId") BCcDataId aCustomerId,
//			@RequestParam(value = "validSince", required = false) Date aValidSince) {
//
//		List<BCiCustomerContractTypeOTO> availableCustomerContractTypeList = this.customerContractFacade.getAvailableCustomerContractTypeList(
//				aDealerId,
//				aCustomerId,
//				aValidSince);
//		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerContractTypeList);
//	}
	/* LPTASK ilja.meleskevic 04/10/2023 10:05  Unused method to delete */
//	/**
//	 * Read customer subsidiary data.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aCustomerId data ID identifying a required customer
//	 */
//	@RequestMapping(value = "/readCustomerSubsidiaryData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readCustomerSubsidiaryData(
//			ModelMap aModelMap,
//			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {
//
//		BCiCustomerSubsidiaryDataOTO customerSubsidiaryData = customerFacade.getCustomerSubsidiaryData(aCustomerId);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSubsidiaryData);
//	}

	/* LPTASK ilja.meleskevic 04/10/2023 11:52 unused method to delete  */
//	/**
//	 * Read customer subsidy item.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aCustomerRelationId customer relation id
//	 * @param aCustomerId data ID identifying a required customer
//	 * @param aSubsidiary slave customer ID
//	 * @param aValidSince valid since
//	 * @param aValidUntil valid until
//	 */
//	@RequestMapping(value = "/readCustomerSubsidiaryItem" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readCustomerSubsidiaryItem(
//			ModelMap aModelMap,
//			@RequestParam(value = "customerRelationId", required = false) final BCcDataId aCustomerRelationId,
//			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId,
//			@RequestParam(value = "subsidiaryId", required = true) final BCcDataId aSubsidiary,
//			@RequestParam(value = "validSince", required = true) Date aValidSince,
//			@RequestParam(value = "validUntil", required = true) Date aValidUntil) {
//		BCiCustomerSubsidiaryItemOTO customerSubsidyItem = customerFacade.getCustomerSubsidiaryItem(
//				aCustomerRelationId,
//				aCustomerId,
//				aSubsidiary,
//				aValidSince,
//				aValidUntil);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, customerSubsidyItem);
//	}

	/* LPTASK ilja.meleskevic 04/10/2023 10:05 Unused method to delete  */
//	/**
//	 * Update customer subsidiary data.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aChangedCustomerSubsidiaryDataITO changed data ITO
//	 */
//	@RequestMapping(value = "/updateCustomerSubsidiaryData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void updateCustomerSubsidiaryData(
//			ModelMap aModelMap,
//			@Valid BCcgdChangedCustomerSubsidiaryDataITO aChangedCustomerSubsidiaryDataITO) {
//
//		customerFacade.modifyCustomerSubsidiaryData(aChangedCustomerSubsidiaryDataITO);
//	}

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

	// RRDINUMBER RELATION DETAIL ------------------------------------------------------------

	/**
	 * Get Rrdi Number Relation Detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerRrdiNumberId identifier of the customer
	 */
	@RequestMapping(value = "/readCustomerRrdiNumberRelationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerRrdiNumberRelationDetail(
			ModelMap aModelMap,
			@RequestParam("customerRrdiNumberId") BCcDataId aCustomerRrdiNumberId) {

		BCiCustomerRrdiNumberRelationDetailOTO rrdiNumberRelationDetail = this.customerFacade.getCustomerRrdiNumberRelationDetail(
				aCustomerRrdiNumberId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, rrdiNumberRelationDetail);
	}

	/**
	 * Get Rrdi Number for New Relation Detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aMandantId identifier of the mandant
	 * @param aRrdiNumber identifier of the rrdi Number
	 */
	@RequestMapping(value = "/readCustomerRrdiNumberRelationDetailForNewRelation" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerRrdiNumberRelationDetailForNewRelation(
			ModelMap aModelMap,
			@RequestParam("customerId") BCcDataId aCustomerId,
			@RequestParam(value = "mandantId", required = false) BCcDataId aMandantId,
			@RequestParam(value = "rrdiNumber", required = false) String aRrdiNumber) {
		BCiCustomerRrdiNumberRelationDetailOTO rrdiNumberRelationDetail = this.customerFacade.getCustomerRrdiNumberRelationDetailForNewRelation(
				aCustomerId,
				aMandantId,
				aRrdiNumber);
		getJsonSerializer().fillConvertedBasicData(aModelMap, rrdiNumberRelationDetail);
	}

	/**
	 * Gets Available New Mandant List
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 */
	@RequestMapping(value = "/readAvailableMandantListForNewCustomerRrdiNumberRelation" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableMandantListForNewCustomerRrdiNumberRelation(
			ModelMap aModelMap, @RequestParam(value = "customerId", required = true) BCcDataId aCustomerId) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableMandantListForNewCustomerRrdiNumberRelation = customerFacade.getAvailableMandantListForNewCustomerRrdiNumberRelation(
				aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, availableMandantListForNewCustomerRrdiNumberRelation);
	}

	/**
	 * Gets Available Filter Mandant List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantListForCustomerRrdiNumberRelation" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterMandantListForCustomerRrdiNumberRelation(
			ModelMap aModelMap) {
		List<BCnMandant> availableMandantListForNewCustomerRrdiNumberRelation = customerFacade.getAvailableFilterMandantListForCustomerRrdiNumberRelation();
		getJsonSerializer().fillConvertedList(aModelMap, availableMandantListForNewCustomerRrdiNumberRelation);
	}

	/**
	 * Creates the customer RRDI number relation
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerRrdiNumberRelationITO the source data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerRrdiNumberRelation" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerRrdiNumberRelation(
			ModelMap aModelMap,
			@Valid BCcgdNewCustomerRrdiNumberRelationITO aNewCustomerRrdiNumberRelationITO,
			BindingResult aBindingResult) {
		BCcDataId id = customerFacade.createCustomerRrdiNumberRelation(aNewCustomerRrdiNumberRelationITO);

		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * deactivateCustomerRrdiNumberRelation.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerRrdiNumberId identifier of the customer rrdi
	 * @param aChangeTimestamp changeTimestamp
	 */
	@RequestMapping(value = "/deactivateCustomerRrdiNumberRelation" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deactivateCustomerRrdiNumberRelation(
			ModelMap aModelMap,
			@RequestParam("customerRrdiNumberId") BCcDataId aCustomerRrdiNumberId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {
		this.customerFacade.deactivateCustomerRrdiNumberRelation(aCustomerRrdiNumberId, aChangeTimestamp);
	}

	/**
	 * Get Rrdi Number for New Relation Detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aMandantId identifier of the mandant
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readRrdiNumbers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRrdiNumbers(
			ModelMap aModelMap,
			@RequestParam("customerId") BCcDataId aCustomerId,
			@RequestParam("mandantId") BCcDataId aMandantId,
			@RequestParam(value = "searchPattern", required = false) String aSearchPattern) {
		List<BCiCustomerRrdiNumberKeyValueOTO> rrdiNumbers = this.customerFacade.findRrdiNumbers(aCustomerId, aMandantId, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, rrdiNumbers);
	}

	// CUSTOMER REPORT DETAIL ------------------------------------------------------------------------------------------

	/**
	 * Get Report Detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId identifier of the customer
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerId leaser customer id
	 */
	@RequestMapping(value = "/readReportDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readReportDetail(
			ModelMap aModelMap,
			@RequestParam("customerId") BCcDataId aCustomerId,
			@RequestParam("customerReportType") BCnCustomerReportType aCustomerReportType,
			@RequestParam(value = "leaserCustomerId", required = false) BCcDataId aLeaserCustomerId) {
		BCiCustomerReportDetailOTO reportDetail = this.customerFacade.getCustomerReportDetail(
				aCustomerId,
				aCustomerReportType,
				aLeaserCustomerId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, reportDetail);
	}

	/**
	 * Read Report data export.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerReportITO customer report ITO object
	 */

	@RequestMapping(value = "/readReportExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readReportExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerReportITO") BCiCustomerReportITO aCustomerReportITO) {

		String rrdiId = customerFacade.getCustomerReportAsyncProcess(aCustomerReportITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, rrdiId);
	}

	/**
	 * Read Customer Leaser Protocol Car Model Version Report.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerReportITO customer report ITO object
	 */

	@RequestMapping(value = "/readCustomerLeaserProtocolCarModelVersionReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerLeaserProtocolCarModelVersionReport(
			ModelMap aModelMap,
			@RequestParam(value = "customerReportITO") BCiCustomerReportITO aCustomerReportITO) {

		String rrdiId = customerFacade.getCustomerLeaserProtocolCarModelVersionReportAsyncProcess(aCustomerReportITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, rrdiId);
	}

	/**
	 * Read available customer person secretary list
	 *
	 * @param aCustomerId customer id
	 * @param aModelMap model map to fill in
	 * @param aExcludedCustomerPersonId excluded person id
	 * @param aSearchPattern searchPattern
	 */
	@RequestMapping(value = "/readAvailableCustomerPersonSecretaryList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerPersonSecretaryList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "excludedId", required = false) BCcDataId aExcludedCustomerPersonId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> secretaryList = customerFacade.getAvailableCustomerPersonSecretaryList(
				aCustomerId,
				aExcludedCustomerPersonId,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, secretaryList);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aCustomerId customer id
	 * @param aCustomerReportType customer report type
	 * @param aCustomerReportPartList customer report part list
	 */
	@RequestMapping(value = "/readAvailableCustomerReportLanguageList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCustomerReportLanguageList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "customerReportType", required = true) BCnCustomerReportType aCustomerReportType,
			@RequestParam(value = "customerReportPartList", required = false) List<BCnCustomerReportPart> aCustomerReportPartList) {

		List<BCiKeyValueOTO<BCcDataId, String>> secretaryList = customerFacade.getAvailableCustomerReportLanguageList(
				aCustomerId,
				aCustomerReportType,
				aCustomerReportPartList);
		getJsonSerializer().fillConvertedList(aModelMap, secretaryList);
	}

	/**
	 * Read AvailableProtocolReportInfoList.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerId leaser customer id
	 * @param aProtocolTypeId protocol type id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSelectedProtocolIdList selected protocol id list
	 */
	@RequestMapping(value = "/readAvailableProtocolReportInfoList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolReportInfoList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "customerReportType") BCnCustomerReportType aCustomerReportType,
			@RequestParam(value = "leaserCustomerId", required = false) BCcDataId aLeaserCustomerId,
			@RequestParam(value = "protocolTypeId", required = false) BCcDataId aProtocolTypeId,
			@RequestParam(value = "validSince", required = false) Date aValidSince,
			@RequestParam(value = "validUntil", required = false) Date aValidUntil,
			@RequestParam(value = "selectedProtocolIdList", required = false) List<BCcDataId> aSelectedProtocolIdList) {
		List<BCiProtocolReportInfoItemOTO> availableReportInfoList = customerFacade.getAvailableProtocolReportInfoList(
				aCustomerId,
				aCustomerReportType,
				aLeaserCustomerId,
				aProtocolTypeId,
				aValidSince,
				aValidUntil,
				aSelectedProtocolIdList);
		getJsonSerializer().fillConvertedList(aModelMap, availableReportInfoList);
	}

	/**
	 * Gets available protocol types for report
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 * @param aCustomerReportType customer report type
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeReportList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolTypeReportList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "customerReportType") BCnCustomerReportType aCustomerReportType,
			@RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = customerFacade.getAvailableProtocolTypeReportList(
				aCustomerId,
				aCustomerReportType,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read AvailableBonusReportInfoList.
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId customer ID
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aSelectedBonusIdList selected bonus id list
	 */
	@RequestMapping(value = "/readAvailableBonusReportInfoList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableBonusReportInfoList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "validSince", required = false) Date aValidSince,
			@RequestParam(value = "validUntil", required = false) Date aValidUntil,
			@RequestParam(value = "selectedBonusIdList", required = false) List<BCcDataId> aSelectedBonusIdList) {
		List<BCiBonusReportInfoItemOTO> availableReportInfoList = customerFacade.getAvailableBonusReportInfoList(
				aCustomerId,
				aValidSince,
				aValidUntil,
				aSelectedBonusIdList);
		getJsonSerializer().fillConvertedList(aModelMap, availableReportInfoList);
	}

	/**
	 * Read available customer report leaser list
	 *
	 * @param aCustomerId customer id
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readAvailableCustomerReportLeaserList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getAvailableCustomerReportLeaserList(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId) {

		List<BCiCustomerKeyValueOTO> leaserList = customerFacade.getAvailableCustomerReportLeaserList(aCustomerId);
		getJsonSerializer().fillConvertedList(aModelMap, leaserList);
	}

	/**
	 * Read available customer person secretary list
	 *
	 * @param aCustomerId customer id
	 * @param aModelMap model map to fill in
	 * @param aExcludedCustomerIdList excluded customer id list
	 * @param aSearchPattern searchPattern
	 */
	@RequestMapping(value = "/findLeasers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findLeasers(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "excludedCustomerIdList", required = false) List<BCcDataId> aExcludedCustomerIdList,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiCustomerKeyValueOTO> leaserList = customerFacade.findLeasers(aCustomerId, aSearchPattern, aExcludedCustomerIdList);
		getJsonSerializer().fillConvertedList(aModelMap, leaserList);
	}

	/**
	 * Read available customer person secretary list
	 *
	 * @param aCustomerId customer id
	 * @param aModelMap model map to fill in
	 * @param aLeaserId leaser id
	 * @param aSearchPattern searchPattern
	 */
	@RequestMapping(value = "/findLeaserPersons" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void findLeaserPersons(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) BCcDataId aCustomerId,
			@RequestParam(value = "leaserId", required = false) BCcDataId aLeaserId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> leaserPersonsList = customerFacade.findLeaserPersons(aCustomerId, aLeaserId, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, leaserPersonsList);
	}

	/**
	 * Create Customer Car Pool Profile Item
	 *
	 * @param aCustomerId customer id
	 * @param aModelMap model map to fill in
	 * @param aLeaserId leaser id
	 * @param aLeaserPersonId Leaser Person Id
	 * @param aCarCount Car Count
	 */
	@RequestMapping(value = "/createCustomerCarPoolProfileItem" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerCarPoolProfileItem(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") BCcDataId aCustomerId,
			@RequestParam(value = "leaserId") BCcDataId aLeaserId,
			@RequestParam(value = "leaserPersonId", required = false) BCcDataId aLeaserPersonId,
			@RequestParam(value = "carCount") Integer aCarCount) {

		BCiCustomerCarPoolProfileLeaserItemOTO newCustomerCarPoolProfile = customerFacade.getCustomerCarPoolProfileItemForNewLeaser(
				aCustomerId,
				aLeaserId,
				aLeaserPersonId,
				aCarCount);
		getJsonSerializer().fillConvertedBasicData(aModelMap, newCustomerCarPoolProfile);
	}

	/**
	 * @param aModelMap model map
	 * @param aDocumentId the document id
	 */
	@RequestMapping(value = "/readImportCustomerSubsidiaryGlobalDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getImportCustomerSubsidiaryGlobalDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "documentId", required = true) final BCcDataId aDocumentId) {

		String processId = customerFacade.getImportCustomerSubsidiaryGlobalDataAsyncProcess(aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * @param aModelMap model map
	 * @param aCustomerId customer id
	 */
	@RequestMapping(value = "/scheduleExternalSystemCustomerDataExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void scheduleExternalSystemCustomerDataExport(
			ModelMap aModelMap,
			@RequestParam(value = "customerId", required = true) final BCcDataId aCustomerId) {

		customerFacade.scheduleExternalSystemCustomerDataExport(aCustomerId);
	}
}