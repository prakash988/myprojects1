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
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalEmailNotificationGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiFinancialApprovalEmailNotificationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCcgdChangedFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCcgdNewFinancialApprovalEmailNotificationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.notification.BCiFinancialApprovalEmailNotificationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalEmailNotificationJsonController}
 * </p>
 * <p>
 * Description: Financial Approval Email Notification - JsonController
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
@RequestMapping(value = "/admin/financialApproval/emailNotification")
public class BCcFinancialApprovalEmailNotificationJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFinancialApprovalEmailNotificationFacade emailNotificationFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* BROWSE ==================================================================================*/

	/**
	 * Gets financial approval document type browse view
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readEmailNotificationBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readEmailNotificationBrowseView(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiFinancialApprovalEmailNotificationBrowseViewOTO browseView = emailNotificationFacade.getFinancialApprovalEmailNotificationBrowseView(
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
	@RequestMapping(value = "/readEmailNotificationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readEmailNotificationBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnFinancialApprovalEmailNotificationGridViewType viewType = BCnFinancialApprovalEmailNotificationGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		// the order is important: first call "merge" then "modify" otherwise the "merge" filters out properties added by the "modify" method
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		BCiGridConfigurationOTO modifiedConfiguration = emailNotificationFacade.modifyFinancialApprovalEmailNotificationGridConfiguration(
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
	@RequestMapping(value = "/readEmailNotificationBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readEmailNotificationBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = emailNotificationFacade.getFinancialApprovalEmailNotificationBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailNotificationFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Filter Mandant List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailNotificationFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Filter Financial Approval Authorization Group List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterFinancialApprovalAuthorizationGroupList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterFinancialApprovalAuthorizationGroupList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailNotificationFacade.getAvailableFilterFinancialApprovalAuthorizationGroupList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Filter Financial Approval Customer Category Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterFinancialApprovalCustomerCategoryNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterFinancialApprovalCustomerCategoryNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailNotificationFacade.getAvailableFilterFinancialApprovalCustomerCategoryNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Financial Approval Car Segment Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterFinancialApprovalCarSegmentNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFilterFinancialApprovalCarSegmentNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.emailNotificationFacade.getAvailableFilterFinancialApprovalCarSegmentList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}


	/* DETAIL ==================================================================================*/

	/**
	 * Gets financial approval document type detail
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalEmailNotificationId the identifier of the financial approval type
	 */
	@RequestMapping(value = "/readEmailNotificationDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readEmailNotificationDetail(
			ModelMap aModelMap,
			@RequestParam(value = "emailNotificationId", required = true) BCcDataId aFinancialApprovalEmailNotificationId) {

		BCiFinancialApprovalEmailNotificationDetailOTO detail = emailNotificationFacade.getFinancialApprovalEmailNotificationDetail(
				aFinancialApprovalEmailNotificationId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets financial approval document type detail for new
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readEmailNotificationDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readEmailNotificationDetailForNew(ModelMap aModelMap) {

		BCiFinancialApprovalEmailNotificationDetailOTO detail = emailNotificationFacade.getFinancialApprovalEmailNotificationDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Creates financial approval document type
	 *
	 * @param aModelMap map with output data
	 * @param aNewFinancialApprovalEmailNotificationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createEmailNotification" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createEmailNotification(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdNewFinancialApprovalEmailNotificationITO aNewFinancialApprovalEmailNotificationITO,
			BindingResult aBindingResult) {

		BCcDataId dataId = emailNotificationFacade.createFinancialApprovalEmailNotification(
				aNewFinancialApprovalEmailNotificationITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, dataId);
	}

	/**
	 * Modifies financial approval document type
	 *
	 * @param aModelMap map with output data
	 * @param aChangedFinancialApprovalEmailNotificationITO data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyEmailNotification" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyEmailNotification(
			ModelMap aModelMap,
			@Valid @ValidTO BCcgdChangedFinancialApprovalEmailNotificationITO aChangedFinancialApprovalEmailNotificationITO,
			BindingResult aBindingResult) {

		emailNotificationFacade.modifyFinancialApprovalEmailNotification(aChangedFinancialApprovalEmailNotificationITO);
	}

	/**
	 * Deletes financial approval authorization rule
	 *
	 * @param aModelMap map with output data
	 * @param aFinancialApprovalEmailNotificationId the identifier of the financial approval authorization rule
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteEmailNotification" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteEmailNotification(
			ModelMap aModelMap,
			@RequestParam(value = "emailNotificationId", required = true) BCcDataId aFinancialApprovalEmailNotificationId,
			@RequestParam(value = "changeTimestamp", required = true) Long aChangeTimestamp) {
		{

			emailNotificationFacade.deleteFinancialApprovalEmailNotification(
					aFinancialApprovalEmailNotificationId, aChangeTimestamp);
		}
	}

	/**
	 * Read available Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailNotificationFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Mandant List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = false) BCcDataId aMarketId) {
		List<BCiMandantKeyValueOTO> list = this.emailNotificationFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Financial Approval Authorization Group List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalAuthorizationGroupList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalAuthorizationGroupList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailNotificationFacade.getAvailableFinancialApprovalAuthorizationGroupList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Filter Financial Approval Customer Category Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCustomerCategoryList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailNotificationFacade.getAvailableFinancialApprovalCustomerCategoryList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Financial Approval Car Segment Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFinancialApprovalCarSegmentList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableFinancialApprovalCarSegmentList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = this.emailNotificationFacade.getAvailableFinancialApprovalCarSegmentList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

}
