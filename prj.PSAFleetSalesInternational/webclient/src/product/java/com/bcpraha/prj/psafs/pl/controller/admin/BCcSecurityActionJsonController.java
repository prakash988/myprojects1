package com.bcpraha.prj.psafs.pl.controller.admin;


import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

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
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;

import com.bcpraha.prj.psafs.bl.common.grid.BCnSecurityActionGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;

import com.bcpraha.prj.psafs.bl.facade.system.BCiSecurityActionFacade;

import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSecurityActionBrowseViewOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcSecurityActionJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ilja.meleskevic
 * @date 20/07/2023 20:04
 */

@Controller
@RequestMapping(value = "/admin/securityAction")
public class BCcSecurityActionJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSecurityActionFacade securityActionFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	// Browse view
	/**
	 * TODO: add description
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSecurityActionBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSecurityActionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "applicationVersionId", required = false) BCcDataId aApplicationVersionId,
//			@Valid BCiDataFilterITO aDataFilter,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiSecurityActionBrowseViewOTO browseView = securityActionFacade.getSecurityActionBrowseView(
				aApplicationVersionId, aDataFilter );

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSecurityActionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSecurityActionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnSecurityActionGridViewType viewType = BCnSecurityActionGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiGridConfigurationOTO modifiedConfiguration = securityActionFacade.modifySecurityActionGridConfiguration(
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
	@RequestMapping(value = "/readSecurityActionBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSecurityActionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "applicationVersionId", required = false) BCcDataId	 aApplicationVersionId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = securityActionFacade.getSecurityActionBrowseExportAsyncProcess(aApplicationVersionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}


	/**
	 * Read Available Application Version List
	 *
	 * @param aModelMap map with output data
	 */

	@RequestMapping(value = "/readAvailableApplicationVersionList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableApplicationVersionList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.securityActionFacade.getAvailableApplicationVersionList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}
//
//	/**
//	 * Read available Filter Market Name List.
//	 *
//	 * @param aModelMap map with output data
//	 */
//
//	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
//		List<BCiKeyValueOTO<String, String>> list = this.emailNotificationConfigurationFacade.getAvailableFilterMarketNameList();
//		getJsonSerializer().fillConvertedList(aModelMap, list);
//	}

//	//Detail
//	/**
//	 * Read available Market Name List.
//	 *
//	 * @param aModelMap map with output data
//	 */
//	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readAvailableMarketList(ModelMap aModelMap) {
//		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailNotificationConfigurationFacade.getAvailableMarketList();
//		getJsonSerializer().fillConvertedList(aModelMap, list);
//	}
//
//	/**
//	 * Read available Market Name List.
//	 *
//	 * @param aModelMap map with output data
//	 * @param aMarketId the identifier
//	 * @param aSearchPattern the Search Pattern
//	 */
//
//	@RequestMapping(value = "/readAvailableUserList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readAvailableUserList(ModelMap aModelMap,
//			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
//			@RequestParam(value = "searchPattern", required = false) String aSearchPattern) {
//		@NotNull @Valid List<BCiEmailNotificationUserOTO> list = this.emailNotificationConfigurationFacade.getAvailableUserList(aMarketId, aSearchPattern);
//		getJsonSerializer().fillConvertedList(aModelMap, list);
//	}
//
//	/**
//	 * Gets detail
//	 *
//	 * @param aModelMap map with output data
//	 * @param aEmailNotificationConfigurationId the identifier
//	 */
//	@RequestMapping(value = "/readEmailNotificationConfigurationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void readEmailNotificationConfigurationDetail(
//			ModelMap aModelMap,
//			@RequestParam(value = "emailNotificationConfigurationId", required = true) BCcDataId aEmailNotificationConfigurationId) {
//
//		BCiEmailNotificationConfigurationDetailOTO detail = emailNotificationConfigurationFacade.getEmailNotificationConfigurationDetail(
//				aEmailNotificationConfigurationId);
//		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
//	}
//
//	/**
//	 * Gets detail for new
//	 *
//	 * @param aModelMap map with output data
//	 */
//	@RequestMapping(value = "/readEmailNotificationConfigurationDetailForNew" + EXTENSION_TYPE, method = {RequestMethod.GET, RequestMethod.POST})
//	public void readEmailNotificationConfigurationDetailForNew(ModelMap aModelMap) {
//
//		BCiEmailNotificationConfigurationDetailOTO detail = emailNotificationConfigurationFacade.getEmailNotificationConfigurationDetailForNew();
//		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
//	}
//
//	/**
//	 * Creates New Email Notification Configuration
//	 *
//	 * @param aModelMap map with output data
//	 * @param aNewEmailNotificationConfigurationITO data
//	 * @param aBindingResult result of the validation process
//	 */
//
//	@RequestMapping(value = "/createEmailNotificationConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void createEmailNotificationConfiguration(
//			ModelMap aModelMap,
//			@Valid @ValidTO BCcgdNewEmailNotificationConfigurationITO aNewEmailNotificationConfigurationITO,
//			BindingResult aBindingResult) {
//
//		BCcDataId dataId = emailNotificationConfigurationFacade.createEmailNotificationConfiguration(
//				aNewEmailNotificationConfigurationITO);
//		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
//	}
//
//
//	/**
//	 * Modifies Email Notification Configuration
//	 *
//	 * @param aModelMap map with output data
//	 * @param aChangedEmailNotificationConfigurationITO data
//	 * @param aBindingResult result of the validation process
//	 */
//	@RequestMapping(value = "/modifyEmailNotificationConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void modifyEmailNotificationConfiguration(
//			ModelMap aModelMap,
//			@Valid @ValidTO BCcgdChangedEmailNotificationConfigurationITO aChangedEmailNotificationConfigurationITO,
//			BindingResult aBindingResult) {
//
//		emailNotificationConfigurationFacade.modifyEmailNotificationConfiguration(aChangedEmailNotificationConfigurationITO);
//	}
//
//	/**
//	 * Deletes Email Notification Configuration
//	 *
//	 * @param aModelMap map with output data
//	 * @param aEmailNotificationConfigurationId the identifier
//	 * @param aChangeTimestamp change time stamp
//	 */
//	@RequestMapping(value = "/deleteEmailNotificationConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
//	public void deleteEmailNotificationConfiguration(
//			ModelMap aModelMap,
//			@RequestParam(value = "emailNotificationConfigurationId", required = true) BCcDataId aEmailNotificationConfigurationId,
//			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
//		{
//			emailNotificationConfigurationFacade.deleteEmailNotificationConfiguration(
//					aEmailNotificationConfigurationId, aChangeTimestamp);
//		}
//	}

}
