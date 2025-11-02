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
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerBranchGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCustomerBranchFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCcgdChangedCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCcgdNewCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCustomerBranchJsonController}
 * </p>
 * <p>
 * Description: Controller for Customer Branch
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 06.05.2021 13:09
 */
@Controller
@RequestMapping(value = "/customerBranch")
public class BCcCustomerBranchJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerBranchFacade customerBranchFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerBranchBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiCustomerBranchBrowseViewOTO customerBrowseViewOTO = customerBranchFacade.getCustomerBranchBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerBranchBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerBranchGridViewType viewType = BCnCustomerBranchGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerBranchFacade.modifyCustomerBranchConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerBranchBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = customerBranchFacade.getCustomerBranchBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customer branch detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerBranchId customer branch ID
	 */
	@RequestMapping(value = "/readCustomerBranchDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBranchDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerBranchId", required = true) final BCcDataId aCustomerBranchId) {

		BCiCustomerBranchDetailOTO customerBranchDetailOTO = customerBranchFacade.getCustomerBranchDetail(aCustomerBranchId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerBranchDetailOTO);
	}

	/**
	 * Gets customer branch as template for a creation.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerBranchDetailForNewDealerDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDealerDocumentForNewDealerDocument(ModelMap aModelMap) {

		BCiCustomerBranchDetailOTO customerBranchDetailOTO = customerBranchFacade.getCustomerBranchDetailForNew();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerBranchDetailOTO);
	}

	/**
	 * Create customer branch.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerBranchITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerBranch" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerBranch(ModelMap aModelMap, @Valid BCcgdNewCustomerBranchITO aNewCustomerBranchITO, BindingResult aBindingResult) {

		BCcDataId dealerDocumentId = customerBranchFacade.createCustomerBranch(aNewCustomerBranchITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, dealerDocumentId);
	}

	/**
	 * Update customer branch by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerBranchITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerBranch" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerBranchDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerBranchITO aChangedCustomerBranchITO,
			BindingResult aBindingResult) {

		customerBranchFacade.modifyCustomerBranch(aChangedCustomerBranchITO);
	}

	/**
	 * Delete customer branch
	 *
	 * @param aModelMap map with output data
	 * @param aChangeTimestamp change timestamp
	 * @param aCustomerBranchId ID of customer branch to delete
	 */
	@RequestMapping(value = "/deleteCustomerBranch" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerBranch(ModelMap aModelMap,
			@RequestParam(value = "customerBranchId") final BCcDataId aCustomerBranchId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		customerBranchFacade.deleteCustomerBranch(aCustomerBranchId,aChangeTimestamp);
	}

	/**
	 * Get list of market names for filter
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> marketList = customerBranchFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}

	/**
	 * Get list of available market names
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = customerBranchFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}
}
