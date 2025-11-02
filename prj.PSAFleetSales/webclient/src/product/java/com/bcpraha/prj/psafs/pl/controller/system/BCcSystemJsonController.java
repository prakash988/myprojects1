package com.bcpraha.prj.psafs.pl.controller.system;

import java.util.List;
import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.system.BCnExternalBankProductGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiEnumFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiExternalBankProductBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemContactPersonOTO;
import com.bcpraha.prj.psafs.pl.session.BCiClientSession;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcSystemJsonController}
 * </p>
 * <p>
 * Description: System-specific controller handlers.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev: $
 * @date 3.9.2010 15:06:10
 */
@Controller
@RequestMapping("system")
public class BCcSystemJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiEnumFacade enumFacade;

	@Autowired
	private BCiSystemFacade systemFacade;

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Load data for combobox type of enum.
	 *
	 * @param aModelMap map with output data
	 * @param aEnumName name of the enum
	 */
	@RequestMapping(value = "/readEnumDataList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void loadEnumCombo(ModelMap aModelMap, @RequestParam(value = "enumName", required = true) String aEnumName) {
		List<BCiLocalizedEnumOTO> resultDataList = enumFacade.getEnumPropertiesList(aEnumName);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Gets list with salutations.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readSalutationList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalutationList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> salutationList = this.systemFacade.getSalutationList();
		getJsonSerializer().fillConvertedList(aModelMap, salutationList);
	}

	/**
	 * Gets list contains jobs.
	 *
	 * @param aModelMap map with output data
	 * @param aOnlyDealerJobs indicates whether the result list will be contain only dealer jobs
	 */
	@RequestMapping(value = "/readJobList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readJobList(ModelMap aModelMap, @RequestParam(value = "onlyDealerJobs") boolean aOnlyDealerJobs) {
		List<BCiKeyValueOTO<BCcDataId, String>> dealerJobList = this.systemFacade.getJobList(aOnlyDealerJobs);
		getJsonSerializer().fillConvertedList(aModelMap, dealerJobList);
	}

	/**
	 * Gets responsible user for required sales area.
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaId identifier of the sales area
	 * @param aIncludeSalesAreaResponsibleKamUsers include sales area responsible KAM users?
	 * @param aIncludeSalesAreaResponsibleB2bUsers include sales area responsible B2B users?
	 */
	@RequestMapping(value = "/readResponsibleUsersForSalesArea" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readResponsibleUsersForSalesArea(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaId", required = true) final BCcDataId aSalesAreaId,
			@RequestParam(value = "includeSalesAreaResponsibleKamUsers", required = false) final boolean aIncludeSalesAreaResponsibleKamUsers,
			@RequestParam(value = "includeSalesAreaResponsibleB2bUsers", required = false) final boolean aIncludeSalesAreaResponsibleB2bUsers) {
		BCiSalesAreaOTO responsibleUsersForSalesArea = this.systemFacade.getSalesArea(
				aSalesAreaId,
				aIncludeSalesAreaResponsibleKamUsers,
				aIncludeSalesAreaResponsibleB2bUsers);
		getJsonSerializer().fillConvertedBasicData(aModelMap, responsibleUsersForSalesArea);
	}

	/**
	 * Gets list with sales area.
	 *
	 * @param aModelMap map with output data
	 * @param aIncludeSalesAreaResponsibleKamUsers indicates whether list of the values will be
	 * 		contained information about KAM responsible user
	 * @param aIncludeSalesAreaResponsibleB2bUsers indicates whether list of the values will be
	 * 		contained information about B2B responsible user
	 * @param aKamSalesArea kam sales area
	 */
	@RequestMapping(value = "/readSalesAreaList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAreaList(
			ModelMap aModelMap,
			@RequestParam(value = "includeSalesAreaResponsibleKamUsers", required = false) final boolean aIncludeSalesAreaResponsibleKamUsers,
			@RequestParam(value = "includeSalesAreaResponsibleB2bUsers", required = false) final boolean aIncludeSalesAreaResponsibleB2bUsers,
			@RequestParam(value = "kamSalesArea", required = false) final Boolean aKamSalesArea) {
		List<BCiSalesAreaOTO> salesAreaList = this.systemFacade.getSalesAreaList(
				aIncludeSalesAreaResponsibleKamUsers,
				aIncludeSalesAreaResponsibleB2bUsers,
				aKamSalesArea);
		getJsonSerializer().fillConvertedList(aModelMap, salesAreaList);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aZipCode the zip code
	 * @param aIncludeSalesAreaResponsibleKamUsers Indicates whether sales area responsible "KAM"
	 * 		users are included
	 */
	@RequestMapping(value = "/readKamSalesAreaZip" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readKamSalesArea(
			ModelMap aModelMap,
			@RequestParam(value = "zipCode") String aZipCode,
			@RequestParam(value = "includeSalesAreaResponsibleKamUsers") boolean aIncludeSalesAreaResponsibleKamUsers) {

		BCiSalesAreaOTO salesAreaOTO = this.systemFacade.findKamSalesArea(aZipCode, aIncludeSalesAreaResponsibleKamUsers);
		getJsonSerializer().fillConvertedBasicData(aModelMap, salesAreaOTO);

	}

	/**
	 * Find users by search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUsers(ModelMap aModelMap, @RequestParam(value = "query", required = true) String aSearchPattern) {
		// TODO methods returns all user for this moment. It should be applied some restriction on this
		// fce.
		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemFacade.findUsers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, userList);
	}

	/**
	 * Finds regions.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRegions" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readRegions(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> regionList = systemFacade.getRegionList();
		getJsonSerializer().fillConvertedList(aModelMap, regionList);
	}

	/**
	 * Modify user password.
	 *
	 * @param aModelMap map with output data
	 * @param aOriginalPassword original user password
	 * @param aNewPassword a new password
	 */
	@RequestMapping(value = "/updatePassword" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updatePassword(
			ModelMap aModelMap,
			@RequestParam(value = "originalPassword") String aOriginalPassword,
			@RequestParam(value = "newPassword") String aNewPassword) {
		this.systemFacade.changeUserPassword(aOriginalPassword, aNewPassword);
	}

	/**
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/giveConsentToPersonalDataProcessing" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void giveConsentToPersonalDataProcessing(
			ModelMap aModelMap) {
		systemFacade.giveConsentToPersonalDataProcessing();
		sessionFacade.reloadLoggedUser();
	}

	/**
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/withdrawConsentToPersonalDataProcessing" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void withdrawConsentToPersonalDataProcessing(
			ModelMap aModelMap) {
		systemFacade.withdrawConsentToPersonalDataProcessing();
		sessionFacade.logout();
	}

	/**
	 * Gets list with financing types.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readFinancingTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancingTypeList(ModelMap aModelMap) {

		List<BCiFinancingTypeOTO> financingTypeList = systemFacade.getFinancingTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, financingTypeList);
	}

	/**
	 * Gets list with financing providers for specific financing types.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancingTypeId Identifier of the financing type
	 */
	@RequestMapping(value = "/readFinancingProviderList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancingProviderList(ModelMap aModelMap, @RequestParam(value = "financingTypeId") BCcDataId aFinancingTypeId) {

		List<BCiKeyValueOTO<BCcDataId, String>> financingProviderList = systemFacade.getFinancingProviderList(aFinancingTypeId);
		getJsonSerializer().fillConvertedList(aModelMap, financingProviderList);
	}

	/**
	 * Gets list with financing providers for specific financing provider context.
	 *
	 * @param aModelMap map with output data
	 * @param aFinancingProviderContext the financing provider context
	 */
	@RequestMapping(value = "/readFinancingProviders" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readFinancingProviders(
			ModelMap aModelMap,
			@RequestParam(value = "financingProviderContext") BCnFinancingProviderContext aFinancingProviderContext) {

		List<BCiKeyValueOTO<BCcDataId, String>> financingProviderList = systemFacade.getFinancingProviderList(aFinancingProviderContext);
		getJsonSerializer().fillConvertedList(aModelMap, financingProviderList);
	}

	/**
	 * Gets list with financing providers for specific financing types.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readExternalData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExternalData(ModelMap aModelMap) {

		Map<String, Object> flashMap = this.clientSession.getFlashMapAttributes();

		if (flashMap != null && flashMap.containsKey("EXTERNALDATA")) {

			aModelMap.put("externalData", flashMap.get("EXTERNALDATA"));
			this.clientSession.removeAttributeFromFlashMap("EXTERNALDATA");
		}

	}

	/**
	 * Link opv customer
	 *
	 * @param aModelMap map with output data
	 * @param aCustomerId Identifier of the customer
	 * @param aOpvCustomerIdent The identification of the OPV customer
	 */
	@RequestMapping(value = "/linkOpvCustomer" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void linkOpvCustomer(
			ModelMap aModelMap,
			@RequestParam(value = "customerId") final BCcDataId aCustomerId,
			@RequestParam(value = "opvCustomerIdent") final String aOpvCustomerIdent) {
		this.externalSystemFacade.linkOpvCustomer(aCustomerId, aOpvCustomerIdent);
	}

	/**
	 * Confirms the system message for logged user
	 *
	 * @param aModelMap map with output data
	 * @param aSystemMessageId Identifier of the system message
	 */
	@RequestMapping(value = "/confirmSystemMessage" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void confirmSystemMessage(ModelMap aModelMap, @RequestParam(value = "systemMessageId") final BCcDataId aSystemMessageId) {
		this.systemFacade.confirmSystemMessage(aSystemMessageId);
	}

	/**
	 * Gets contact persons
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readContactPersons" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readContactPersons(ModelMap aModelMap) {

		List<BCiSystemContactPersonOTO> systemContactPersonList = systemFacade.getSystemContactPersonList();
		getJsonSerializer().fillConvertedList(aModelMap, systemContactPersonList);

	}

	/**
	 * Generate KAM sales area report
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/generateKamSalesAreaReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractAppendixBReport(ModelMap aModelMap) {

		String processId = systemFacade.getKamSalesAreaReportAsyncProcess();
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode the config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalBankProductBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalBankProductBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnExternalBankProductGridViewType viewType = BCnExternalBankProductGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		systemFacade.modifyExternalBankProductGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalBankProductBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalBankProductBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiExternalBankProductBrowseViewOTO externalBankProductBrowseView = this.systemFacade.getExternalBankProductBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, externalBankProductBrowseView);
	}

	/**
	 * Find users by search pattern for customers performance overview.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter the data filter
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/readExternalBankProductBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalBankProductBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = systemFacade.getExternalBankProductBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}
