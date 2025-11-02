package com.bcpraha.prj.sdbp.pl.controller.admin;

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
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCorrectionPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnStockPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTransportPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.admin.BCiPlanningParameterFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdChangedTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNewCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNewStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNewTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNadinActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterManagementOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParametersStatisticsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPlanningParameterJsonController}
 * </p>
 * <p>
 * Description: Planning Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 17.05.2021 8:12
 */
@Controller
@RequestMapping("admin/planning")
public class BCcPlanningParameterJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPlanningParameterFacade planningParameterFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Gets permission levels for transport planning parameter's views.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPlanningParameterManagementDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDocumentDetail(ModelMap aModelMap) {
		BCiPlanningParameterManagementOTO data = planningParameterFacade.getPlanningParameterManagement();
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Reads baselineBudget.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTransportPlanningParameterBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetBrowse(ModelMap aModelMap, @Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiTransportPlanningParameterBrowseViewOTO browseView = this.planningParameterFacade.getTransportPlanningParameterBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting the BaselineBudget grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTransportPlanningParameterBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnTransportPlanningParameterGridViewType gridViewType = BCnTransportPlanningParameterGridViewType.valueOf(aDataFilter.getGridConfigCode());

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = this.planningParameterFacade.modifyTransportPlanningParameterGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read BaselineBudget data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readTransportPlanningParameterBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.planningParameterFacade.getTransportPlanningParameterBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Available car model name list for filter
	 *
	 * @return car model name list
	 */
	@RequestMapping(value = "/getAvailableFilterCarModelCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCarModelCodeList(ModelMap aModelMap) {

		List<String> d = planningParameterFacade.getAvailableFilterCarModelCodeList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return available car model list
	 */
	@RequestMapping(value = "/getAvailableCarModelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam("planningParameterDefinitionType") BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@RequestParam("planningParameterId") BCcDataId aPlanningParameterId) {

		List<BCiKeyValueOTO<BCcDataId, String>> d = planningParameterFacade.getAvailableCarModelList(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Available customer category code list for filter
	 *
	 * @return customer category code list
	 */
	@RequestMapping(value = "/getAvailableFilterCustomerCategoryCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCustomerCategoryCodeList(ModelMap aModelMap) {

		List<String> d = planningParameterFacade.getAvailableFilterCustomerCategoryCodeList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * @return available transship point list
	 */
	@RequestMapping(value = "/getAvailableTransshipPointList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableTransshipPointList(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> d = planningParameterFacade.getAvailableTransshipPointList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Available car model name list for filter
	 *
	 * @return car model name list
	 */
	@RequestMapping(value = "/getAvailableFilterTransshipPointNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterTransshipPointNameList(ModelMap aModelMap) {

		List<String> d = planningParameterFacade.getAvailableFilterTransshipPointNameList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Gets browse view for the correction planning parameters
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter Data filter
	 * @return browse view for the correction planning parameters
	 */

	@RequestMapping(value = "/readCorrectionPlanningParameterBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCorrectionPlanningParameterBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCorrectionPlanningParameterBrowseViewOTO browseView = this.planningParameterFacade.getCorrectionPlanningParameterBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting the CorrectionPlanningParameter grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCorrectionPlanningParameterBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCorrectionPlanningParameterBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCorrectionPlanningParameterGridViewType gridViewType = BCnCorrectionPlanningParameterGridViewType.valueOf(aDataFilter.getGridConfigCode());

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = this.planningParameterFacade.modifyCorrectionPlanningParameterGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read CorrectionPlanningParameter browse data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readCorrectionPlanningParameterBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCorrectionPlanningParameterBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.planningParameterFacade.getCorrectionPlanningParameterBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Reads Planning Parameter.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readStockPlanningParameterBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readStockPlanningParameterBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiStockPlanningParameterBrowseViewOTO stockPlanningParameterBrowseView = this.planningParameterFacade.getStockPlanningParameterBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, stockPlanningParameterBrowseView);
	}

	/**
	 * Information for setting the Planning Parameter grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readStockPlanningParameterBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readStockPlanningParameterBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnStockPlanningParameterGridViewType stockPlanningParameterGridViewType = BCnStockPlanningParameterGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(stockPlanningParameterGridViewType);
		configuration = planningParameterFacade.modifyStockPlanningParameterGridConfiguration(
				stockPlanningParameterGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Planning Parameter data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readStockPlanningParameterBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readStockPlanningParameterBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.planningParameterFacade.getStockPlanningParameterBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// Transport Planning Parameter -----------------------------------------------------------

	/**
	 * Gets Transport Planning Parameter Detail.
	 *
	 * @param aTransportPlanningParameterId BCcDataId
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readTransportPlanningParameterDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTransportPlanningParameterDetail(
			ModelMap aModelMap,
			@RequestParam("transportPlanningParameterId") BCcDataId aTransportPlanningParameterId) {
		BCiTransportPlanningParameterDetailOTO data = planningParameterFacade.getTransportPlanningParameterDetail(aTransportPlanningParameterId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets Transport Planning Parameter Detail for new.
	 *
	 * @param aModelMap model map to fill in
	 * @param aTransportPlanningParameterId BCcDataId of item its data will be copied as initial values for the new TransportPlanningParameter
	 */
	@RequestMapping(value = "/readTransportPlanningParameterDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTransportPlanningParameterDetailForNew(
			ModelMap aModelMap,
			@RequestParam("transportPlanningParameterId") BCcDataId aTransportPlanningParameterId) {

		//TODO RKU 22.09.2021 update PlanningParameterJsonController.readTransportPlanningParameterDetailForNew when the refactoring on BL will have done
		BCiTransportPlanningParameterDetailOTO data = planningParameterFacade.getTransportPlanningParameterDetailForNew(
				aTransportPlanningParameterId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Create Transport Planning Parameter.
	 *
	 * @param aModelMap map with output data
	 * @param aNewTransportPlanningParameterITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createTransportPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createTransportPlanningParameter(
			ModelMap aModelMap,
			@Valid BCcgdNewTransportPlanningParameterITO aNewTransportPlanningParameterITO,
			BindingResult aBindingResult) {
		BCiPlanningParameterOperationResultOTO transportPlanningParameter = planningParameterFacade.createTransportPlanningParameter(
				aNewTransportPlanningParameterITO);
		this.getJsonSerializer().fillConvertedObject(aModelMap, transportPlanningParameter);
	}

	/**
	 * Modify Transport Planning Parameter Data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedTransportPlanningParameterITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyTransportPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyTransportPlanningParameter(
			ModelMap aModelMap,
			@Valid BCcgdChangedTransportPlanningParameterITO aChangedTransportPlanningParameterITO,
			BindingResult aBindingResult) {
		BCiPlanningParameterOperationResultOTO modifiedTransportPlanningParameter = planningParameterFacade.modifyTransportPlanningParameter(
				aChangedTransportPlanningParameterITO);
		getJsonSerializer().fillConvertedObject(aModelMap, modifiedTransportPlanningParameter);
	}

	/**
	 * Delete Transport Planning Parameter
	 *
	 * @param aModelMap map with output data
	 * @param aTransportPlanningParameterId identifier of the person
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteTransportPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteTransportPlanningParameter(
			ModelMap aModelMap,
			@RequestParam(value = "transportPlanningParameterId") final BCcDataId aTransportPlanningParameterId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		BCiPlanningParameterOperationResultOTO transportPlanningParameter = planningParameterFacade.deleteTransportPlanningParameter(
				aTransportPlanningParameterId,
				aChangeTimestamp);

		this.getJsonSerializer().fillConvertedObject(aModelMap, transportPlanningParameter);
	}

	/**
	 * Load grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aTransportPlanningParameterId filter by year
	 */
	@RequestMapping(value = "/readTransportPlanningParameterHistoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readTransportPlanningParameterHistoryList(
			ModelMap aModelMap,
			@RequestParam(value = "transportPlanningParameterId", required = false) BCcDataId aTransportPlanningParameterId) {

		List<BCiTransportPlanningParameterHistoryItemOTO> transportPlanningParameterHistoryList = planningParameterFacade.getTransportPlanningParameterHistoryList(
				aTransportPlanningParameterId);
		getJsonSerializer().fillConvertedList(aModelMap, transportPlanningParameterHistoryList);
	}

//Stock Planning Parameter -----------------------------------------------------------

	/**
	 * Reads dialog detail.
	 *
	 * @param aModelMap map with output data
	 * @param aStockPlanningParameterId Stock Planning Parameter Id
	 */
	@RequestMapping(value = "/readStockPlanningParameterDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readStockPlanningParameterDetail(
			ModelMap aModelMap,
			@RequestParam("stockPlanningParameterId") BCcDataId aStockPlanningParameterId) {

		BCiStockPlanningParameterDetailOTO stockPlanningParameterDetail = this.planningParameterFacade.getStockPlanningParameterDetail(
				aStockPlanningParameterId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, stockPlanningParameterDetail);
	}

	/**
	 * Reads dialog detail for new.
	 *
	 * @param aModelMap map with output data
	 * @param aStockPlanningParameterId BCcDataId of item its data will be copied as initial values for the new StockPlanningParameter
	 */
	@RequestMapping(value = "/readStockPlanningParameterDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readStockPlanningParameterDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "stockPlanningParameterId") BCcDataId aStockPlanningParameterId) {

		//TODO Finish PL implementation
		BCiStockPlanningParameterDetailOTO stockPlanningParameterDetail = this.planningParameterFacade.getStockPlanningParameterDetailForNew(
				aStockPlanningParameterId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, stockPlanningParameterDetail);
	}

	/**
	 * Reads dialog history.
	 *
	 * @param aModelMap map with output data
	 * @param aStockPlanningParameterId Stock Planning Parameter Id
	 */
	@RequestMapping(value = "/readStockPlanningParameterHistory" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readStockPlanningParameterHistory(
			ModelMap aModelMap,
			@RequestParam("stockPlanningParameterId") BCcDataId aStockPlanningParameterId) {

		List<BCiStockPlanningParameterHistoryItemOTO> stockPlanningHistoryList = this.planningParameterFacade.getStockPlanningParameterHistoryList(
				aStockPlanningParameterId);

		getJsonSerializer().fillConvertedList(aModelMap, stockPlanningHistoryList);
	}

	/**
	 * Creates Stock Planning Parameter.
	 *
	 * @param aModelMap map with output data
	 * @param aNewStockPlanningParameterITO new stock planning parameter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createStockPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createStockPlanningParameter(
			ModelMap aModelMap,
			BCcgdNewStockPlanningParameterITO aNewStockPlanningParameterITO,
			BindingResult aBindingResult) {

		BCiPlanningParameterOperationResultOTO stockPlanningResult = planningParameterFacade.createStockPlanningParameter(
				aNewStockPlanningParameterITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, stockPlanningResult);
	}

	/**
	 * Update Stock Planning Parameter.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedStockPlanningParameterITO changed stock planning parameter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyStockPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyStockPlanningParameter(
			ModelMap aModelMap,
			BCcgdChangedStockPlanningParameterITO aChangedStockPlanningParameterITO,
			BindingResult aBindingResult) {

		BCiPlanningParameterOperationResultOTO stockPlanningResult = planningParameterFacade.modifyStockPlanningParameter(
				aChangedStockPlanningParameterITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, stockPlanningResult);
	}

	/**
	 * Delete the selected Stock Planning Parameter.
	 *
	 * @param aModelMap map with output data
	 * @param aStockPlanningParameterId the Stock Planning Parameter identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteBudgetAnalysis" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteBudgetAnalysis(
			ModelMap aModelMap,
			@RequestParam("stockPlanningParameterId") BCcDataId aStockPlanningParameterId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		BCiPlanningParameterOperationResultOTO transportPlanningParameter = planningParameterFacade.deleteStockPlanningParameter(
				aStockPlanningParameterId,
				aChangeTimestamp);

		this.getJsonSerializer().fillConvertedObject(aModelMap, transportPlanningParameter);
	}

	/**
	 * Available customer category list
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam("planningParameterDefinitionType") BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@RequestParam("planningParameterId") BCcDataId aPlanningParameterId) {

		List<BCiCustomerCategorySelectableTreeItemOTO> d = planningParameterFacade.getAvailableCustomerCategoryList(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	// Correction Planning Parameter -----------------------------------------------------------

	/**
	 * Gets Correction Planning Parameter Detail.
	 *
	 * @param aCorrectionPlanningParameterId BCcDataId
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readCorrectionPlanningParameterDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCorrectionPlanningParameterDetail(
			ModelMap aModelMap,
			@RequestParam("correctionPlanningParameterId") BCcDataId aCorrectionPlanningParameterId) {
		BCiCorrectionPlanningParameterDetailOTO data = planningParameterFacade.getCorrectionPlanningParameterDetail(
				aCorrectionPlanningParameterId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets Correction Planning Parameter Detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aCorrectionPlanningParameterId BCcDataId of item its data will be copied as initial values for the new CorrectionPlanningParameter
	 */
	@RequestMapping(value = "/readCorrectionPlanningParameterDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCorrectionPlanningParameterDetailForNew(
			ModelMap aModelMap,
			@RequestParam("correctionPlanningParameterId") BCcDataId aCorrectionPlanningParameterId) {

		//TODO Finish PL implementation
		BCiCorrectionPlanningParameterDetailOTO data = planningParameterFacade.getCorrectionPlanningParameterDetailForNew(
				aCorrectionPlanningParameterId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Create Correction Planning Parameter.
	 *
	 * @param aModelMap map with output data
	 * @param aNewCorrectionPlanningParameterITO data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createCorrectionPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createCorrectionPlanningParameter(
			ModelMap aModelMap,
			@Valid BCcgdNewCorrectionPlanningParameterITO aNewCorrectionPlanningParameterITO,
			BindingResult aBindingResult) {

		BCiPlanningParameterOperationResultOTO correctionPlanningParameter = planningParameterFacade.createCorrectionPlanningParameter(
				aNewCorrectionPlanningParameterITO);
		this.getJsonSerializer().fillConvertedObject(aModelMap, correctionPlanningParameter);
	}

	/**
	 * Modify Correction Planning Parameter Data.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedCorrectionPlanningParameterITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyCorrectionPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyCorrectionPlanningParameter(
			ModelMap aModelMap,
			@Valid BCcgdChangedCorrectionPlanningParameterITO aChangedCorrectionPlanningParameterITO,
			BindingResult aBindingResult) {

		BCiPlanningParameterOperationResultOTO modifiedCorrectionPlanningParameter = planningParameterFacade.modifyCorrectionPlanningParameter(
				aChangedCorrectionPlanningParameterITO);
		getJsonSerializer().fillConvertedObject(aModelMap, modifiedCorrectionPlanningParameter);
	}

	/**
	 * Delete Correction Planning Parameter
	 *
	 * @param aModelMap map with output data
	 * @param aCorrectionPlanningParameterId identifier of the person
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deleteCorrectionPlanningParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteCorrectionPlanningParameter(
			ModelMap aModelMap,
			@RequestParam(value = "correctionPlanningParameterId") final BCcDataId aCorrectionPlanningParameterId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {

		BCiPlanningParameterOperationResultOTO transportPlanningParameter = planningParameterFacade.deleteCorrectionPlanningParameter(
				aCorrectionPlanningParameterId,
				aChangeTimestamp);

		this.getJsonSerializer().fillConvertedObject(aModelMap, transportPlanningParameter);
	}

	/**
	 * Load grid data.
	 *
	 * @param aModelMap map with output data
	 * @param aCorrectionPlanningParameterId filter by year
	 */
	@RequestMapping(value = "/readCorrectionPlanningParameterHistoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readCorrectionPlanningParameterHistoryList(
			ModelMap aModelMap,
			@RequestParam(value = "correctionPlanningParameterId", required = false) BCcDataId aCorrectionPlanningParameterId) {

		List<BCiCorrectionPlanningParameterHistoryItemOTO> correctionPlanningParameterHistoryList = planningParameterFacade.getCorrectionPlanningParameterHistoryList(
				aCorrectionPlanningParameterId);
		getJsonSerializer().fillConvertedList(aModelMap, correctionPlanningParameterHistoryList);
	}

	/**
	 * Returns available PR codes list
	 *
	 * @param aCorrectionPlanningParameterId parameter id
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailablePrCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePrCodeList(
			ModelMap aModelMap,
			@RequestParam(value = "correctionPlanningParameterId", required = false) BCcDataId aCorrectionPlanningParameterId) {

		List<String> d = planningParameterFacade.getAvailablePrCodeList(aCorrectionPlanningParameterId);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Returns available Nadin action list
	 *
	 * @param aCorrectionPlanningParameterId parameter id
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableNadinActionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableNadinActionList(
			ModelMap aModelMap,
			@RequestParam(value = "correctionPlanningParameterId", required = false) BCcDataId aCorrectionPlanningParameterId) {
		List<BCiNadinActionKeyValueOTO> d = planningParameterFacade.getAvailableNadinActionList(aCorrectionPlanningParameterId);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Creates the asynchronous update task
	 *
	 * @param aModelMap map with output data
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return the asynchronous process ID
	 */
	@RequestMapping(value = "/readUpdatePlanningParameterDependentDataAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getUpdatePlanningParameterDependentDataAsyncProcess(
			ModelMap aModelMap,
			@RequestParam("planningParameterDefinitionType") BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@RequestParam("planningParameterId") BCcDataId aPlanningParameterId) {

		String processId = this.planningParameterFacade.getUpdatePlanningParameterDependentDataAsyncProcess(
				aPlanningParameterDefinitionType,
				aPlanningParameterId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets affected
	 *
	 * @param aPlanningParameterDefinitionType planning parameter definition type
	 * @param aPlanningParameterId planning parameter id
	 * @return affected car count
	 */
	@RequestMapping(value = "/readAffectedCarCount" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAffectedCarCount(
			ModelMap aModelMap,
			@RequestParam("planningParameterDefinitionType") BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			@RequestParam("planningParameterId") BCcDataId aPlanningParameterId) {
		Long count = planningParameterFacade.getAffectedCarCount(aPlanningParameterDefinitionType, aPlanningParameterId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "count", count);
	}

	/**
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readPlanningParametersStatistics" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPlanningParametersStatistics(ModelMap aModelMap) {
		BCiPlanningParametersStatisticsOTO planningParametersStatisticsOTO = planningParameterFacade.getPlanningParametersStatistics();
		getJsonSerializer().fillConvertedBasicData(aModelMap, planningParametersStatisticsOTO);
	}
}
