package com.bcpraha.prj.psafs.pl.controller.admin;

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
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnEmailTemplateConfigurationGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiEmailTemplateConfigurationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdChangedEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdNewEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcEmailTemplateConfigurationJsonController}
 * </p>
 * <p>
 * Description: Financial Approval Email Configuration - JsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 17.08.2022 16:14
 */
@Controller
@RequestMapping(value = "/admin/email/emailTemplateConfiguration")
public class BCcEmailTemplateConfigurationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiEmailTemplateConfigurationFacade emailTemplateConfigurationFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* BROWSE ==================================================================================*/

	/**
	 * Gets browse view
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readEmailTemplateConfigurationBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readEmailTemplateConfigurationBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiEmailTemplateConfigurationBrowseViewOTO browseView = emailTemplateConfigurationFacade.getEmailTemplateConfigurationBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readEmailTemplateConfigurationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readEmailTemplateConfigurationBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnEmailTemplateConfigurationGridViewType viewType = BCnEmailTemplateConfigurationGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiGridConfigurationOTO modifiedConfiguration = emailTemplateConfigurationFacade.modifyEmailTemplateConfigurationGridConfiguration(
				viewType,
				mergedConfiguration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, modifiedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readEmailTemplateConfigurationBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readEmailTemplateConfigurationBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = emailTemplateConfigurationFacade.getEmailTemplateConfigurationBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailTemplateConfigurationFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Filter Language List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterLanguageNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterLanguageNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailTemplateConfigurationFacade.getAvailableFilterLanguageNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}


	/* DETAIL ==================================================================================*/

	/**
	 * Gets detail
	 *
	 * @param aModelMap map with output data
	 * @param aEmailTemplateConfigurationId the identifier
	 */
	@RequestMapping(value = "/readEmailTemplateConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readEmailTemplateConfigurationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "emailTemplateConfigurationId", required = true) BCcDataId aEmailTemplateConfigurationId) {

		BCiEmailTemplateConfigurationDetailOTO detail = emailTemplateConfigurationFacade.getEmailTemplateConfigurationDetail(
				aEmailTemplateConfigurationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readEmailTemplateConfigurationDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readEmailTemplateConfigurationDetailForNew(ModelMap aModelMap) {

		BCiEmailTemplateConfigurationDetailOTO detail = emailTemplateConfigurationFacade.getEmailTemplateConfigurationDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates financial approval
	 *
	 * @param aModelMap map with output data
	 * @param aNewEmailTemplateConfigurationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createEmailTemplateConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createEmailTemplateConfiguration(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdNewEmailTemplateConfigurationITO aNewEmailTemplateConfigurationITO,
			BindingResult aBindingResult) {

		BCcDataId dataId = emailTemplateConfigurationFacade.createEmailTemplateConfiguration(
				aNewEmailTemplateConfigurationITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
	}

	/**
	 * Modifies financial approval document type
	 *
	 * @param aModelMap map with output data
	 * @param aChangedEmailTemplateConfigurationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyEmailTemplateConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyEmailTemplateConfiguration(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdChangedEmailTemplateConfigurationITO aChangedEmailTemplateConfigurationITO,
			BindingResult aBindingResult) {

		emailTemplateConfigurationFacade.modifyEmailTemplateConfiguration(aChangedEmailTemplateConfigurationITO);
	}

	/**
	 * Deletes financial approval authorization rule
	 *
	 * @param aModelMap map with output data
	 * @param aEmailTemplateConfigurationId the identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteEmailTemplateConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteEmailTemplateConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "emailTemplateConfigurationId", required = true) BCcDataId aEmailTemplateConfigurationId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		{
			emailTemplateConfigurationFacade.deleteEmailTemplateConfiguration(
					aEmailTemplateConfigurationId, aChangeTimestamp);
		}
	}

	/**
	 * Read available Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailTemplateConfigurationFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Mandant List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableLanguageList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableLanguageList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailTemplateConfigurationFacade.getAvailableLanguageList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableEmailTemplateContextList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableEmailTemplateContextList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId) {
		List<BCnEmailTemplateContext> availableEmailTemplateContextList = this.emailTemplateConfigurationFacade.getAvailableEmailTemplateContextList(
				aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, availableEmailTemplateContextList);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableEmailTemplateTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableEmailTemplateTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId,
			@RequestParam(value = "emailTemplateContext", required = true) BCnEmailTemplateContext aEmailTemplateContext) {
		List<BCnEmailTemplateType> availableEmailTemplateTypeList = this.emailTemplateConfigurationFacade.getAvailableEmailTemplateTypeList(
				aMarketId,
				aEmailTemplateContext);
		getJsonSerializer().fillConvertedList(aModelMap, availableEmailTemplateTypeList);
	}
}
