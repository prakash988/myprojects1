package com.bcpraha.prj.psafs.pl.controller.system;

import java.util.List;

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
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiEnumFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemFacade;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stRequestDataTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiC1stWorkflowDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.pl.common.BCsWebclientConsts;
import com.bcpraha.common.spring.web.session.BCiClientSession;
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
			@RequestParam(value = "includeSalesAreaResponsibleKamUsers", required = true) final boolean aIncludeSalesAreaResponsibleKamUsers,
			@RequestParam(value = "includeSalesAreaResponsibleB2bUsers", required = true) final boolean aIncludeSalesAreaResponsibleB2bUsers) {

		throw new UnsupportedOperationException("The method is no longer supported!");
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
			@RequestParam(value = "includeSalesAreaResponsibleKamUsers", required = true) final boolean aIncludeSalesAreaResponsibleKamUsers,
			@RequestParam(value = "includeSalesAreaResponsibleB2bUsers", required = true) final boolean aIncludeSalesAreaResponsibleB2bUsers,
			@RequestParam(value = "kamSalesArea", required = false) final Boolean aKamSalesArea) {

		throw new UnsupportedOperationException("The method is no longer supported!");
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

		throw new UnsupportedOperationException("The method is no longer supported!");
	}

	/**
	 * Find users by search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern the pattern for searching
	 */
	@RequestMapping(value = "/readUsers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUsers(ModelMap aModelMap, @RequestParam(value = "query", required = false) String aSearchPattern) {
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

		throw new UnsupportedOperationException("The method is no longer supported!");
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
	 */
	@RequestMapping(value = "/readExternalData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readExternalData(ModelMap aModelMap) {

		BCiC1stRequestDataTO ciC1stRequestDataTO = (BCiC1stRequestDataTO) this.clientSession.removeAttributeFromFlashMap(BCsWebclientConsts.C1ST_EXTERNAL_REQUEST_DATA_SESSION_KEY);
		if (ciC1stRequestDataTO != null) {
			BCiC1stWorkflowDataOTO c1stWorkflowDataOTO = externalSystemFacade.getC1stWorkflowData(ciC1stRequestDataTO);

			getJsonSerializer().fillConvertedBasicData(aModelMap, c1stWorkflowDataOTO);
		}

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
	 * Generate KAM sales area report
	 *
	 * @param aModelMap model map
	 * @param aMarketId the market id
	 */
	@RequestMapping(value = "/generateKamSalesAreaReport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void generateCustomerContractAppendixBReport(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) final BCcDataId aMarketId) {

		String processId = systemFacade.getKamSalesAreaReportAsyncProcess(aMarketId);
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

		throw new UnsupportedOperationException("External bank product is no longer supported!");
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

		throw new UnsupportedOperationException("External bank product is no longer supported!");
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

		throw new UnsupportedOperationException("External bank product is no longer supported!");
	}

	/**
	 * Gets list of available languages.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableLanguageList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableLanguageList(
			ModelMap aModelMap) {

		List<BCiLanguageKeyValueOTO> availableLanguageList = systemFacade.getAvailableLanguageList();
		getJsonSerializer().fillConvertedList(aModelMap, availableLanguageList);
	}

	/**
	 * Change user language.
	 *
	 * @param aModelMap map with output data
	 * @param aLanguageId Identifier of the language
	 */
	@RequestMapping(value = "/changeUserLanguage" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void changeUserLanguage(
			ModelMap aModelMap,
			@RequestParam(value = "languageId",required = false) BCcDataId aLanguageId) {

		systemFacade.changeUserLanguage(aLanguageId);
		sessionFacade.reloadLoggedUser();
	}
}
