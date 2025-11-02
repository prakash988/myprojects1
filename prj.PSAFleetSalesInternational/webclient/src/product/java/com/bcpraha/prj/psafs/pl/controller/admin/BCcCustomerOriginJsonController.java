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
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerOriginGridViewType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiCustomerOriginFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCcgdChangedCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCcgdNewCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcCustomerOriginJsonController}
 * </p>
 * <p>
 * Description: Controller for Customer Origin
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 21.06.2021 11:53
 */
@Controller
@RequestMapping(value = "/customerOrigin")
public class BCcCustomerOriginJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiCustomerOriginFacade customerOriginFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCustomerOriginBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiCustomerOriginBrowseViewOTO customerBrowseViewOTO = customerOriginFacade.getCustomerOriginBrowseView(aDataFilter);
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
	@RequestMapping(value = "/readCustomerOriginBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readUserBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = true) String aConfigCode,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCustomerOriginGridViewType viewType = BCnCustomerOriginGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		customerOriginFacade.modifyCustomerOriginConfiguration(viewType, configuration);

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
	@RequestMapping(value = "/readCustomerOriginBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = customerOriginFacade.getCustomerOriginBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read customer origin detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCustomerOriginId customer origin ID
	 */
	@RequestMapping(value = "/readCustomerOriginDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readCustomerOriginDetail(
			ModelMap aModelMap,
			@RequestParam(value = "customerOriginId", required = true) final BCcDataId aCustomerOriginId) {

		BCiCustomerOriginDetailOTO customerDetailOTO = customerOriginFacade.getCustomerOriginDetail(aCustomerOriginId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, customerDetailOTO);
	}

	/**
	 * Gets customer origin as template for a creation.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readCustomerOriginDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCustomerOriginDetailForNew(ModelMap aModelMap) {
		BCiCustomerOriginDetailOTO customerDetailOTO = customerOriginFacade.getCustomerOriginDetailForNew();
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, customerDetailOTO);
	}

	/**
	 * Create customer origin.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCustomerOriginITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCustomerOrigin" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createCustomerOrigin(ModelMap aModelMap, @Valid BCcgdNewCustomerOriginITO aNewCustomerOriginITO, BindingResult aBindingResult) {

		BCcDataId dealerDocumentId = customerOriginFacade.createCustomerOrigin(aNewCustomerOriginITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, dealerDocumentId);
	}

	/**
	 * Update customer origin.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCustomerOriginITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateCustomerOrigin" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateCustomerOriginDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedCustomerOriginITO aChangedCustomerOriginITO,
			BindingResult aBindingResult) {

		customerOriginFacade.modifyCustomerOrigin(aChangedCustomerOriginITO);
	}

	/**
	 * Delete customer branch
	 *
	 * @param aModelMap map with output data
	 * @param aChangeTimestamp change timestamp
	 * @param aCustomerOriginId ID of customer origin to delete
	 */
	@RequestMapping(value = "/deleteCustomerOrigin" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteCustomerOrigin(ModelMap aModelMap,
			@RequestParam(value = "customerOriginId") final BCcDataId aCustomerOriginId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		customerOriginFacade.deleteCustomerOrigin(aCustomerOriginId, aChangeTimestamp);
	}

	/**
	 * Get list of available market names
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = customerOriginFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}

	/**
	 * Get list of market names for filter
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> marketList = customerOriginFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, marketList);
	}
}
