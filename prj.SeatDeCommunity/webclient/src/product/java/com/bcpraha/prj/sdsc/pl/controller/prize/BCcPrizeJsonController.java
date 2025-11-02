package com.bcpraha.prj.sdsc.pl.controller.prize;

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
import com.bcpraha.prj.sdsc.bl.common.grid.BCnAcceptedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnNewPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRefusedPrizeGridViewType;
import com.bcpraha.prj.sdsc.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.prize.BCiPrizeFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeAcceptanceITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCcgdPrizeITO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiAcceptedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiNewPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeAcceptanceDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiPrizeModificationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.prize.BCiRefusedPrizeBrowseViewOTO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescExportDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcPrizeJsonController}
 * </p>
 * <p>
 * Description: Prize JSON controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.05.2019 13:39
 */
@Controller
@RequestMapping(value = "/prize")
public class BCcPrizeJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCiPrizeFacade prizeFacade;

	/**
	 * Reads the the view configuration for the salesman prize view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readSalesmanPrizeView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanPrizeView(
			ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.SALESMAN_PRIZE);
		prizeFacade.modifySalesmanPrizeViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the the refused prize browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRefusedPrizeBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRefusedPrizeBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = false) Integer aYear,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiRefusedPrizeBrowseViewOTO refusedPrizeBrowseViewOTO = prizeFacade.getRefusedPrizeBrowseView(aYear, aDataFilter);
		getJsonSerializer().fillConvertedObject(aModelMap, refusedPrizeBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aGridConfigCode grid config mode
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRefusedPrizeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRefusedPrizeBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnRefusedPrizeGridViewType viewType = BCnRefusedPrizeGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		prizeFacade.modifyRefusedPrizeGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the the view configuration for the refused prize browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRefusedPrizeBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRefusedPrizeBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "year") Integer aYear,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = prizeFacade.getRefusedPrizeBrowseExportAsyncProcess(aYear, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aGridConfigCode grid config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readNewPrizeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readNewPrizeBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnNewPrizeGridViewType viewType = BCnNewPrizeGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		prizeFacade.modifyNewPrizeGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the the new prize browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readNewPrizeBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readNewPrizeBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = false) Integer aYear,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiNewPrizeBrowseViewOTO newPrizeBrowseViewOTO = prizeFacade.getNewPrizeBrowseView(aYear, aDataFilter);
		getJsonSerializer().fillConvertedObject(aModelMap, newPrizeBrowseViewOTO);
	}

	/**
	 * Reads the the view configuration for the new prize browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readNewPrizeBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readNewPrizeBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "year") Integer aYear,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = prizeFacade.getNewPrizeBrowseExportAsyncProcess(aYear, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Reads the the view configuration for the prize list view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readPrizeListView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readPrizeListView(
			ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.PRIZE_LIST);
		prizeFacade.modifyPrizeListViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the the accepted prize browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAcceptedPrizeBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAcceptedPrizeBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = false) Integer aYear,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiAcceptedPrizeBrowseViewOTO acceptedPrizeBrowseViewOTO = prizeFacade.getAcceptedPrizeBrowseView(aYear, aDataFilter);
		getJsonSerializer().fillConvertedObject(aModelMap, acceptedPrizeBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aGridConfigCode grid config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAcceptedPrizeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAcceptedPrizeBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnAcceptedPrizeGridViewType viewType = BCnAcceptedPrizeGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		prizeFacade.modifyAcceptedPrizeGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the the view configuration for the accepted prize browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAcceptedPrizeBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAcceptedPrizeBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "year") Integer aYear,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = prizeFacade.getAcceptedPrizeBrowseExportAsyncProcess(aYear, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate profit taxation report
	 *
	 * @param aModelMap map with output data
	 * @param aYear year
	 */
	@RequestMapping(value = "/generateProfitTaxationReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateProfitTaxationReport(
			ModelMap aModelMap,
			@RequestParam("year") Integer aYear) {

		String processId = prizeFacade.getProfitTaxationReportAsyncProcess(aYear);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate profit taxation report
	 *
	 * @param aModelMap model map
	 */

	@RequestMapping(value = "/readAvailableProfitTaxationYearList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableProfitTaxationYearList(ModelMap aModelMap) {
		List<Integer> resultData = prizeFacade.getAvailableProfitTaxationYearList();
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads the prize acceptance data
	 *
	 * @param aModelMap model map
	 * @param aPrizeId prize id
	 */
	@RequestMapping(value = "/readPrizeAcceptanceData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readPrizeAcceptanceData(
			ModelMap aModelMap,
			@RequestParam(value = "prizeId") BCcDataId aPrizeId) {

		BCiPrizeAcceptanceDataOTO prizeAcceptanceDataOTOData = prizeFacade.getPrizeAcceptanceData(aPrizeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, prizeAcceptanceDataOTOData);
	}

	/**
	 * Decide prize Acceptance
	 *
	 * @param aModelMap model map with data
	 * @param aPrizeAcceptanceITO modified prize acceptance data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/decidePrizeAcceptance" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void decidePrizeAcceptance(ModelMap aModelMap, @Valid BCcgdPrizeAcceptanceITO aPrizeAcceptanceITO, BindingResult aBindingResult) {
		prizeFacade.decidePrizeAcceptance(aPrizeAcceptanceITO);
	}

	/**
	 * Reads the prize modification data
	 *
	 * @param aModelMap model map
	 * @param aPrizeId prize id
	 */
	@RequestMapping(value = "/readPrizeModificationData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readPrizeModificationData(
			ModelMap aModelMap,
			@RequestParam(value = "prizeId") BCcDataId aPrizeId) {

		BCiPrizeModificationDataOTO prizeModificationDataOTOData = prizeFacade.getPrizeModificationData(aPrizeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, prizeModificationDataOTOData);
	}

	/**
	 * Modify prize
	 *
	 * @param aModelMap model map with data
	 * @param aSalesmanId the identifier of the salesman
	 * @param aPrizeITO modified data
	 * @param aBindingResult result of the validation process
	 * @param aDataFilter data filter
	 * @param aBindingResult2 binding result
	 */
	@RequestMapping(value = "/modifyPrize" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyPrize(
			ModelMap aModelMap,
			@Valid BCcgdPrizeITO aPrizeITO,
			BindingResult aBindingResult,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult2,
			@RequestParam(value = "filterSalesmanId", required = false) BCcDataId aSalesmanId) {
		BCiPrizeModificationResultOTO resultOTO = prizeFacade.modifyPrize(aPrizeITO, aSalesmanId, aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Reads the the prize browse view
	 *
	 * @param aModelMap model map
	 * @param aSalesmanId the identifier of the salesman
	 * @param aYear year
	 * @param aActive active
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPrizeBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readPrizeBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "salesmanId", required = false) BCcDataId aSalesmanId,
			@RequestParam(value = "year", required = false) Integer aYear,
			@RequestParam(value = "active", required = false) Boolean aActive,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiPrizeBrowseViewOTO prizeBrowseViewOTO = prizeFacade.getPrizeBrowseView(aSalesmanId, aYear, aActive, aDataFilter);
		getJsonSerializer().fillConvertedObject(aModelMap, prizeBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aGridConfigCode grid config code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPrizeBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readPrizeBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPrizeGridViewType viewType = BCnPrizeGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		prizeFacade.modifyPrizeGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the the view configuration for the prize browse view
	 *
	 * @param aModelMap model map
	 * @param aSalesmanId the identifier of the salesman
	 * @param aYear year
	 * @param aActive active flag
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPrizeBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readPrizeBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "salesmanId", required = false) BCcDataId aSalesmanId,
			@RequestParam(value = "year", required = false) Integer aYear,
			@RequestParam(value = "active", required = false) Boolean aActive,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = prizeFacade.getPrizeBrowseExportAsyncProcess(aSalesmanId, aYear, aActive, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Reads available prize document List
	 *
	 * @param aModelMap model map
	 * @param aPrizeId - aPrizeId
	 */
	@RequestMapping(value = "/readAvailablePrizeDocumentList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailablePrizeDocumentList(
			ModelMap aModelMap,
			@RequestParam(value = "prizeId") BCcDataId aPrizeId) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = prizeFacade.getAvailablePrizeDocumentList(aPrizeId);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Imports prizes
	 *
	 * @param aModelMap model map
	 * @param aDocumentId document id
	 */
	@RequestMapping(value = "/importPrizes" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void importPrizes(
			ModelMap aModelMap,
			@RequestParam(value = "documentId") BCcDataId aDocumentId) {

		String processId = prizeFacade.getImportPrizesAsyncProcess(aDocumentId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available year list
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readAvailableYearList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableYearList(ModelMap aModelMap) {
		List<Integer> resultData = prizeFacade.getAvailableYearList();
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

}
