package com.bcpraha.prj.psafs.pl.controller.dealer;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerDocumentGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnDealerPersonGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerFacade;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerCareDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCcgdChangedDealerPersonITO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerCareDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerDocumentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerPersonDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCcgdChangedDataDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCcgdNewDataDocumentITO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcDealerJsonController}
 * </p>
 * <p>
 * Description: Json controller for dealer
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
@RequestMapping(value = "/dealer")
public class BCcDealerJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiDealerFacade dealerFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* DEALER BROWSE */

	/**
	 * Read dealers.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiDealerBrowseViewOTO dealerBrowseView = this.dealerFacade.getDealerBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aConfigCode grid configuration code
	 */
	@RequestMapping(value = "/readDealerBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult,
			@RequestParam(value = "gridConfigCode") String aConfigCode) {

		BCnDealerGridViewType viewType = BCnDealerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		dealerFacade.modifyDealerGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read dealer data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerBrowseExport(ModelMap aModelMap, @Valid BCcgdPsafsExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.dealerFacade.getDealerBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read dealers by a given search pattern.
	 *
	 * @param aModelMap map with output data
	 * @param aSearchPattern search pattern for matching dealers
	 */
	@RequestMapping(value = "/readDealers" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealers(ModelMap aModelMap, @RequestParam(value = "query", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> dealers = this.dealerFacade.findDealers(aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, dealers);
	}

	/**
	 * Get dealer person list.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer
	 * @param aSearchPattern search pattern for matching dealer persons
	 */
	@RequestMapping(value = "/readDealerPersonList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerPersonList(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = false) BCcDataId aDealerId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> dealerPersonList = dealerFacade.findDealerPersons(aDealerId, aSearchPattern, true);
		getJsonSerializer().fillConvertedList(aModelMap, dealerPersonList);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.dealerFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.dealerFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Get dealer detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId data ID identifying a required dealer
	 */
	@RequestMapping(value = "/readDealerDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerDetail(ModelMap aModelMap, @RequestParam("dataId") BCcDataId aDataId) {
		BCiDealerDetailOTO dealerDetail = this.dealerFacade.getDealerDetail(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerDetail);
	}

	/**
	 * Get dealer detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId data ID identifying a required dealer
	 */
	@RequestMapping(value = "/readDealerInfo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerInfo(ModelMap aModelMap, @RequestParam("dealerId") BCcDataId aDataId) {
		BCiDealerInfoOTO dealerInfo = this.dealerFacade.getDealerInfo(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerInfo);
	}

	/**
	 * Get dealer care data for given dealer ID
	 *
	 * @param aModelMap map with output data
	 * @param aDataId data ID identifying a required dealer
	 */
	@RequestMapping(value = "/readDealerCareData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerCareData(ModelMap aModelMap, @RequestParam("dealerId") BCcDataId aDataId) {
		BCiDealerCareDataOTO dealerCareDataOTO = this.dealerFacade.getDealerCareData(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerCareDataOTO);
	}

	/**
	 * Get dealer detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aDataId data ID identifying a required dealer
	 */
	@RequestMapping(value = "/readDealerItem" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerItem(ModelMap aModelMap, @RequestParam("dealerId") BCcDataId aDataId) {
		BCiDealerItemOTO dealerBrowseItem = this.dealerFacade.getDealerBrowseItem(aDataId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerBrowseItem);
	}

	/**
	 * Update dealer's care data.
	 *
	 * @param aModelMap model map to fill in
	 * @param aChangedDealerCareData data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateDealerCareData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateDealerCareData(
			ModelMap aModelMap,
			@Valid BCcgdChangedDealerCareDataITO aChangedDealerCareData,
			BindingResult aBindingResult) {

		this.dealerFacade.modifyDealerCareData(aChangedDealerCareData);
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
		List<BCiKeyValueOTO<String, String>> salesAreaList = dealerFacade.getAvailableFilterSalesAreaNameList();
		getJsonSerializer().fillConvertedList(aModelMap, salesAreaList);
	}

	// /**
	// * Generate dealer contact report.
	// *
	// * @param aModelMap model map to fill in
	// * @param aDealerId dealer ID
	// * @throws Exception exception
	// */
	// @RequestMapping(value = "/generateDealerContactReport" + EXTENSION_TYPE, method =
	// { RequestMethod.GET, RequestMethod.POST })
	// public void generateDealerContactReport(ModelMap aModelMap, @RequestParam(value = "dealerId",
	// required = true) final BCcDataId aDealerId)
	// throws Exception {
	// String processId = this.dealerFacade.getDealerContactReportAsyncProcess(aDealerId);
	// getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	// };
	//

	/**
	 * Read dealer's person detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aDealerPersonId dealer'person ID
	 */
	@RequestMapping(value = "/readDealerPersonDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerPersonDetail(
			ModelMap aModelMap,
			@RequestParam(value = "dealerPersonId", required = true) final BCcDataId aDealerPersonId) {
		BCiDealerPersonDetailOTO dealerPersonDetailOTO = this.dealerFacade.getDealerPersonDetail(aDealerPersonId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerPersonDetailOTO);
	}

	/**
	 * Update dealer person by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedDealerPerson data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateDealerPerson" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateDealerPersonDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedDealerPersonITO aChangedDealerPerson,
			BindingResult aBindingResult) {
		this.dealerFacade.modifyDealerPerson(aChangedDealerPerson);
	}

	/* DEALER PERSON BROWSE */

	/**
	 * Read dealers person.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId data ID identifying a required dealer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerPersonBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerPersonBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiDealerPersonBrowseViewOTO dealerPersonBrowseView = dealerFacade.getDealerPersonBrowseView(aDealerId, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerPersonBrowseView);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aDealerId identifier of the dealer
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerPersonBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDealerPersonBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnDealerPersonGridViewType.DEFAULT.getProgramCode();
		}

		BCnDealerPersonGridViewType viewType = BCnDealerPersonGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		dealerFacade.modifyDealerPersonConfiguration(aDealerId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read dealers' person data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the dealer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerPersonBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerPersonBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.dealerFacade.getDealerPersonBrowseExportAsyncProcess(aDealerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/* DEALER DOCUMENT */

	/**
	 * Read dealer document detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aDealerDocumentId dealer'person ID
	 */
	@RequestMapping(value = "/readDealerDocumentDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerDocumentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "dealerDocumentId", required = true) final BCcDataId aDealerDocumentId) {

		BCiDataDocumentDetailOTO dealerDocumentDetailOTO = this.dealerFacade.getDealerDocumentDetail(aDealerDocumentId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerDocumentDetailOTO);
	}

	/**
	 * Gets dealer document as template for a creation.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the customer
	 */
	@RequestMapping(value = "/readDealerDocumentDetailForNewDealerDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDealerDocumentForNewDealerDocument(ModelMap aModelMap, @RequestParam(value = "dealerId") BCcDataId aDealerId) {

		BCiDataDocumentDetailOTO dealerDocumentTemplate = this.dealerFacade.getDealerDocumentDetailForNewDealerDocument(aDealerId);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, dealerDocumentTemplate);
	}

	/**
	 * Update dealer document by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedDataDocument data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateDealerDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateDealerDocumentDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedDataDocumentITO aChangedDataDocument,
			BindingResult aBindingResult) {

		this.dealerFacade.modifyDealerDocument(aChangedDataDocument);
	}

	/**
	 * Create dealer document.
	 *
	 * @param aModelMap map with output data
	 * @param aNewDataDocument data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createDealerDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createDealerDocument(ModelMap aModelMap, @Valid BCcgdNewDataDocumentITO aNewDataDocument, BindingResult aBindingResult) {

		BCcDataId dealerDocumentId = this.dealerFacade.createDealerDocument(aNewDataDocument);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, dealerDocumentId);
	}

	/**
	 * Delete dealer document
	 *
	 * @param aModelMap map with output data
	 * @param aDataDocumentId identifier of the person
	 */
	@RequestMapping(value = "/deleteDealerDocument" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteDealerDocument(ModelMap aModelMap, @RequestParam(value = "dealerDocumentId") final BCcDataId aDataDocumentId) {

		this.dealerFacade.deleteDealerDocument(aDataDocumentId);
	}

	/**
	 * Read dealer documents
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId data ID identifying a required dealer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerDocumentBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerDocumentBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiDealerDocumentBrowseViewOTO dealerDocumentBrowseViewOTO = dealerFacade.getDealerDocumentBrowseView(
				aDealerId,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, dealerDocumentBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aDealerId identifier of the customer
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerDocumentBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readDealerDocumentBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();
		if (gridConfigCode == null) {
			gridConfigCode = BCnDealerDocumentGridViewType.DEFAULT.getProgramCode();
		}

		BCnDealerDocumentGridViewType viewType = BCnDealerDocumentGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		dealerFacade.modifyDealerDocumentConfiguration(aDealerId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read dealer document data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the customer
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDealerDocumentBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDealerDocumentBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = dealerFacade.getDealerDocumentBrowseExportAsyncProcess(aDealerId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//DEALER CARE SUB TAB

	/**
	 * Gets list with sales area.
	 *
	 * @param aModelMap map with output data
	 * @param aDealerId identifier of the customer
	 * @param aSearchPattern search pattern
	 */
	@RequestMapping(value = "/readAvailableSalesAreaAssigmentList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableSalesAreaAssigmentList(
			ModelMap aModelMap,
			@RequestParam(value = "dealerId", required = true) final BCcDataId aDealerId,
			@RequestParam(value = "query", required = false) String aSearchPattern) {
		List<BCiSalesAreaAssigmentOTO> salesAreaAssigmentList = this.dealerFacade.getAvailableSalesAreaAssigmentList(aDealerId, aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, salesAreaAssigmentList);
	}

}
