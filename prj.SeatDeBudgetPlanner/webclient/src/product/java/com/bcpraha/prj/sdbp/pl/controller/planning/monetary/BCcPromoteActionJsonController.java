package com.bcpraha.prj.sdbp.pl.controller.planning.monetary;

import java.util.Date;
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
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalBankActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalIncentiveActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionDocumentGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionVersionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiExternalActionFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionDocumentFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionStatisticsFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdChangedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdCopiedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiExternalActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCcgdChangedPromoteActionDocumentITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document.BCiPromoteActionDocumentDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCiExternalBankActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCiExternalIncentiveActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCcgdNewDataDocumentITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcPromoteActionJsonController}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vivek.gn
 * @date 8/1/2019 3:34 PM
 */
@Controller
@RequestMapping("promoteAction")
public class BCcPromoteActionJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPromoteActionFacade promoteActionFacade;

	@Autowired
	private BCiPromoteActionStatisticsFacade promoteActionStatisticsFacade;

	@Autowired
	private BCiPromoteActionDocumentFacade promoteActionDocumentFacade;

	@Autowired
	private BCiExternalActionFacade externalSystemFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Reads promoteAction.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionBrowse(ModelMap aModelMap, @Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiPromoteActionBrowseViewOTO promoteActionBrowseView = this.promoteActionFacade.getPromoteActionBrowseView(null, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, promoteActionBrowseView);
	}

	/**
	 * Information for setting the promoteAction grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aPublishedSince published since date
	 * @param aPublishedUntil published until date
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "publishedSince", required = false) final Date aPublishedSince,
			@RequestParam(value = "publishedUntil", required = false) final Date aPublishedUntil,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPromoteActionGridViewType promoteActionGridViewType = BCnPromoteActionGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(promoteActionGridViewType);
		configuration = promoteActionFacade.modifyPromoteActionGridConfiguration(
				promoteActionGridViewType,
				aPublishedSince,
				aPublishedUntil,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read promoteAction data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.promoteActionFacade.getPromoteActionBrowseExportAsyncProcess(null, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read promoteAction documents.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId promoteAction ID
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionDocumentBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDocumentBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiPromoteActionDocumentBrowseViewOTO promoteActionDocumentBrowseView =
				promoteActionDocumentFacade.getPromoteActionDocumentBrowseView(aPromoteActionId, aDataFilter);

		getJsonSerializer().fillConvertedObjectFields(aModelMap, promoteActionDocumentBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aPromoteActionId identifier of the promoteAction
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionDocumentBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDocumentBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();

		BCnPromoteActionDocumentGridViewType promoteActionDocumentGridViewType = BCnPromoteActionDocumentGridViewType.valueOf(gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(promoteActionDocumentGridViewType);
		configuration = promoteActionDocumentFacade.modifyPromoteActionDocumentGridConfiguration(
				aPromoteActionId,
				promoteActionDocumentGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);

	}

	/**
	 * Read promoteAction document data export.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId identifier of the promoteAction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionDocumentBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDocumentBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = promoteActionDocumentFacade.getPromoteActionDocumentBrowseExportAsyncProcess(aPromoteActionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read promoteAction document detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aPromoteActionDocumentId dealer'person ID
	 */
	@RequestMapping(value = "/readPromoteActionDocumentDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDocumentDetail(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionDocumentId", required = true) final BCcDataId aPromoteActionDocumentId) {
		BCiPromoteActionDocumentDetailOTO promoteActionDocumentDetailOTO = promoteActionDocumentFacade.getPromoteActionDocumentDetail(
				aPromoteActionDocumentId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, promoteActionDocumentDetailOTO);
	}

	/**
	 * Gets promoteAction document as template for a creation.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId identifier of the promoteActionVersion Id
	 */
	@RequestMapping(value = "/readPromoteActionDocumentDetailForNewDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDocumentDetailForNewDocument(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionVersionId") BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionDocumentDetailOTO promoteActionDocumentTemplate = promoteActionDocumentFacade.getPromoteActionDocumentDetailForNewDocument(
				aPromoteActionVersionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, promoteActionDocumentTemplate);
	}

	/**
	 * Update promoteAction document by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aChangedPromoteActionDocument data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updatePromoteActionDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updatePromoteActionDocumentDetail(
			ModelMap aModelMap,
			@Valid BCcgdChangedPromoteActionDocumentITO aChangedPromoteActionDocument,
			BindingResult aBindingResult) {
		promoteActionDocumentFacade.modifyPromoteActionDocument(aChangedPromoteActionDocument);
	}

	/**
	 * Create promoteAction document.
	 *
	 * @param aModelMap map with output data
	 * @param aNewPromoteActionDocument data for creation process
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPromoteActionDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createPromoteActionDocument(
			ModelMap aModelMap,
			@Valid BCcgdNewDataDocumentITO aNewPromoteActionDocument,
			BindingResult aBindingResult) {
		BCcDataId promoteActionDocumentId = promoteActionDocumentFacade.createPromoteActionDocument(aNewPromoteActionDocument);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, promoteActionDocumentId);
	}

	/**
	 * Delete promoteAction document
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionDocumentId identifier of the person
	 * @param aChangeTimestamp change timestamp
	 */
	@RequestMapping(value = "/deletePromoteActionDocument" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deletePromoteActionDocument(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionDocumentId") final BCcDataId aPromoteActionDocumentId,
			@RequestParam(value = "changeTimestamp") final Long aChangeTimestamp) {
		this.promoteActionDocumentFacade.deletePromoteActionDocument(aPromoteActionDocumentId, aChangeTimestamp);
	}

	/**
	 * Gets Available promoteAction Version list
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId promoteActionId
	 */
	@RequestMapping(value = "/getAvailablePromoteActionVersionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePromoteActionVersionList(ModelMap aModelMap, @RequestParam("promoteActionId") BCcDataId aPromoteActionId) {

		List<BCiKeyValueOTO<BCcDataId, String>> d = promoteActionDocumentFacade.getAvailablePromoteActionVersionList(aPromoteActionId);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	//Promote Action Statistics Data Sub Tab-------------------------------------------------------------------------------

	/**
	 * Gets promote action statistics
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 * @param aPromoteActionCarBrand PromoteActionCarBrand
	 * @param aPrimaryGroupingType groupingType
	 * @param aSecondaryGroupingType groupingType
	 * @param aIncludeForecast includeForecast
	 */
	@RequestMapping(value = "/readPromoteActionStatisticsData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionStatisticsData(
			ModelMap aModelMap,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId,
			@RequestParam("promoteActionCarBrand") BCnPromoteActionCarBrand aPromoteActionCarBrand,
			@RequestParam("primaryGroupingType") BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			@RequestParam("secondaryGroupingType") BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			@RequestParam("includeForecast") Boolean aIncludeForecast) {

		BCiPromoteActionStatisticsDataOTO d = promoteActionStatisticsFacade.getPromoteActionStatisticsData(
				aPromoteActionVersionId, aPromoteActionCarBrand,
				aPrimaryGroupingType, aSecondaryGroupingType, aIncludeForecast);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Generate "promoteActionStatisticsData" report.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId identifier of the statisticsData
	 * @param aPromoteActionCarBrand PromoteActionCarBrand
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aIncludeForecast includeForecast
	 * @param aIncludeForecastWithPrognosis include forecast with prognosis
	 */
	@RequestMapping(value = "/generateStatisticsDataReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateStatisticsDataReport(
			ModelMap aModelMap,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId,
			@RequestParam("promoteActionCarBrand") BCnPromoteActionCarBrand aPromoteActionCarBrand,
			@RequestParam("primaryGroupingType") BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			@RequestParam("secondaryGroupingType") BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			@RequestParam("includeForecast") Boolean aIncludeForecast,
			@RequestParam("includeForecastWithPrognosis") Boolean aIncludeForecastWithPrognosis) {

		String processId = promoteActionStatisticsFacade.getPromoteActionStatisticsReportAsyncProcess(
				aPromoteActionVersionId,
				aPromoteActionCarBrand,
				aPrimaryGroupingType,
				aSecondaryGroupingType,
				aIncludeForecast,
				aIncludeForecastWithPrognosis);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets the detail of existing promote action
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId ID
	 * @param aPromoteActionVersionId ID
	 */
	@RequestMapping(value = "/readPromoteActionDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDetail(
			ModelMap aModelMap,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionDetailOTO d = promoteActionFacade.getPromoteActionDetail(aPromoteActionId, aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Gets the detail of existing Promote action
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 */
	@RequestMapping(value = "/readPromoteActionBaseData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionBaseData(ModelMap aModelMap, @RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionDataOTO d = promoteActionFacade.getPromoteActionData(aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Gets defaults for a new Promote action
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 */
	@RequestMapping(value = "/readPromoteActionBaseDataForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionBaseDataForNew(
			ModelMap aModelMap,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionDataOTO d = promoteActionFacade.getPromoteActionDataForNewPromoteAction(aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Gets defaults for a new Promote action
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 */
	@RequestMapping(value = "/readPromoteActionDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionDetailForNew(ModelMap aModelMap, @RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId) {

		BCiPromoteActionDetailOTO d = promoteActionFacade.getPromoteActionDetailForNewPromoteAction(aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Gets Available years list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailablePlanningYearList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePlanningYear(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, Integer>> d = promoteActionFacade.getAvailablePlanningYearList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Gets  Available Volume Basis Version list
	 *
	 * @param aModelMap map with output data
	 * @param aPlanningYearId ID
	 * @param aDataSourceType BCnDataSourceType
	 */
	@RequestMapping(value = "/getAvailableVolumeBasisVersionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableVolumeBasisVersionList(
			ModelMap aModelMap,
			@RequestParam("planningYearId") BCcDataId aPlanningYearId,
			@RequestParam("dataSourceType") BCnDataSourceType aDataSourceType) {
		List<BCiAvailableVolumeBasisVersionOTO> d = promoteActionFacade.getAvailableVolumeBasisVersionList(aPlanningYearId, aDataSourceType);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Creates new Promote Action
	 *
	 * @param aModelMap model map with data
	 * @param aNewPromoteActionITO new Promote Action data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPromoteAction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createPromoteAction(
			ModelMap aModelMap,
			@Valid BCcgdNewPromoteActionDataITO aNewPromoteActionITO,
			BindingResult aBindingResult) {
		BCcDataId promoteActionId = promoteActionFacade.createPromoteAction(aNewPromoteActionITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, promoteActionId);
	}

	/**
	 * Copy Promote Action Version
	 *
	 * @param aModelMap model map with data
	 * @param aNewPromoteActionVersionDataITO new Promote Action data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/copyPromoteActionVersion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void copyPromoteActionVersion(
			ModelMap aModelMap,
			@Valid BCcgdCopiedPromoteActionVersionDataITO aNewPromoteActionVersionDataITO,
			BindingResult aBindingResult) {
		BCcDataId promoteActionId = promoteActionFacade.copyPromoteActionVersion(aNewPromoteActionVersionDataITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, promoteActionId);
	}

	/**
	 * Creates new Promote Action Version
	 *
	 * @param aModelMap model map with data
	 * @param aNewPromoteActionVersionDataITO new Promote Action data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createPromoteActionVersion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createPromoteActionVersion(
			ModelMap aModelMap,
			@Valid BCcgdNewPromoteActionVersionDataITO aNewPromoteActionVersionDataITO,
			BindingResult aBindingResult) {
		BCcDataId promoteActionId = promoteActionFacade.createPromoteActionVersion(aNewPromoteActionVersionDataITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, promoteActionId);
	}

	/**
	 * Gets the available Car model list
	 *
	 * @param aModelMap model map with data
	 * @param aVolumeBasisVersionId ID
	 * @param aDataSourceType the data source type
	 * @param aPromoteActionCarBrand the data source type
	 */
	@RequestMapping(value = "/getAvailableCarModelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam("volumeBasisVersionId") BCcDataId aVolumeBasisVersionId,
			@RequestParam("dataSourceType") BCnDataSourceType aDataSourceType,
			@RequestParam("promoteActionCarBrand") BCnPromoteActionCarBrand aPromoteActionCarBrand) {
		List<BCiAvailableCarModelItemOTO> d = promoteActionFacade.getAvailableCarModelList(
				aVolumeBasisVersionId,
				aDataSourceType,
				aPromoteActionCarBrand);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Gets the available Customer category list
	 *
	 * @param aModelMap model map with data
	 * @param aVolumeBasisVersionId ID
	 * @param aDataSourceType the data source type
	 */
	@RequestMapping(value = "/getAvailableCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam("volumeBasisVersionId") BCcDataId aVolumeBasisVersionId,
			@RequestParam("dataSourceType") BCnDataSourceType aDataSourceType) {
		List<BCiAvailableCustomerCategoryItemOTO> d = promoteActionFacade.getAvailableCustomerCategoryList(
				aVolumeBasisVersionId,
				aDataSourceType);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Gets the available External action list
	 *
	 * @param aModelMap model map with data
	 * @param aDataSourceType the data source type
	 * @param aPlanningYearId ID
	 */
	@RequestMapping(value = "/getAvailableExternalActionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableExternalActionList(
			ModelMap aModelMap,
			@RequestParam("planningYearId") BCcDataId aPlanningYearId,
			@RequestParam("dataSourceType") BCnDataSourceType aDataSourceType) {
		List<BCiExternalActionKeyValueOTO> d = promoteActionFacade.getAvailableExternalActionList(aPlanningYearId, aDataSourceType);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}
	/* Published Promote action  */

	/**
	 * Read Published Promote Action  overview data.
	 *
	 * @param aModelMap map with output data
	 * @param aFilterITO filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPublishedPromoteActionOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPublishedPromoteActionOverview(
			ModelMap aModelMap,
			@Valid BCcgdPublishedPromoteActionFilterITO aFilterITO,
			BindingResult aBindingResult) {

		BCiPublishedPromoteActionOverviewOTO publishedPromoteActionOverview = promoteActionFacade.getPublishedPromoteActionOverview(
				aFilterITO);

		getJsonSerializer().fillConvertedObject(aModelMap, publishedPromoteActionOverview);
	}

	/**
	 * Reads promoteActionVersion.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionVersionBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionVersionBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiPromoteActionVersionBrowseViewOTO promoteActionVersionBrowseView = this.promoteActionFacade.getPromoteActionVersionBrowseView(
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, promoteActionVersionBrowseView);
	}

	/**
	 * Information for setting the promoteActionVersion grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionVersionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionVersionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnPromoteActionVersionGridViewType promoteActionVersionGridViewType = BCnPromoteActionVersionGridViewType.valueOf(
				aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(promoteActionVersionGridViewType);
		configuration = promoteActionFacade.modifyPromoteActionVersionGridConfiguration(
				promoteActionVersionGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read promoteActionVersion data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionVersionBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionVersionBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.promoteActionFacade.getPromoteActionVersionBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets Available Promote Action group Name list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterPromoteActionTypeGroupNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterPromoteActionTypeGroupNameList(ModelMap aModelMap) {
		List<String> promoteActionTypesGroupNameList = promoteActionFacade.getAvailableFilterPromoteActionTypeGroupNameList();
		getJsonSerializer().fillConvertedList(aModelMap, promoteActionTypesGroupNameList);
	}

	/**
	 * Gets Available Promote Action types list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterPromoteActionTypeNameList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterPromoteActionTypeNameList(ModelMap aModelMap) {
		List<String> promoteActionTypesNameList = promoteActionFacade.getAvailableFilterPromoteActionTypeNameList();
		getJsonSerializer().fillConvertedList(aModelMap, promoteActionTypesNameList);
	}

	/**
	 * Gets Available years list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterPlanningYearList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterPlanningYearList(ModelMap aModelMap) {

		List<Integer> filterPlanningYearList = promoteActionFacade.getAvailableFilterPlanningYearList();
		getJsonSerializer().fillConvertedList(aModelMap, filterPlanningYearList);
	}

	/**
	 * Delete the selected Promote Action
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId the promote action identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deletePromoteAction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deletePromoteAction(
			ModelMap aModelMap,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		promoteActionFacade.deletePromoteAction(aPromoteActionId, aChangeTimestamp);
	}

	/**
	 * Gets Changed promote action data
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId the identifier of the promote action
	 * @param aPromoteActionVersionId the identifier of the promote action version
	 * @param aPromoteActionTypeId the identifier of the promote action type
	 */
	@RequestMapping(value = "/readChangedPromoteActionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readChangedPromoteActionData(
			ModelMap aModelMap,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId,
			@RequestParam("promoteActionTypeId") BCcDataId aPromoteActionTypeId) {

		BCiChangedPromoteActionDataOTO filterPlanningYearList = promoteActionFacade.getChangedPromoteActionData(
				aPromoteActionId,
				aPromoteActionVersionId,
				aPromoteActionTypeId);
		getJsonSerializer().fillConvertedObject(aModelMap, filterPlanningYearList);
	}

	/**
	 * Gets defaults for a new Promote action
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 * @param aPromoteActionId ID
	 */
	@RequestMapping(value = "/readPromoteActionVersionBaseDataForNewVersion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionVersionBaseDataForNewVersion(
			ModelMap aModelMap,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId) {
		BCiNewPromoteActionVersionBaseDataOTO newPromoteActionVersionBaseData = promoteActionFacade.getNewPromoteActionVersionBaseDataForNewVersion(
				aPromoteActionId,
				aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, newPromoteActionVersionBaseData);
	}

	/**
	 * Gets defaults for a new Promote action
	 *
	 * @param aModelMap map with output data
	 * @param aChangedPromoteActionVersionDataITO ID
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/modifyPromoteActionVersion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyPromoteActionVersion(
			ModelMap aModelMap,
			@Valid BCcgdChangedPromoteActionVersionDataITO aChangedPromoteActionVersionDataITO,
			BindingResult aBindingResult) {
		BCiPromoteActionVersionModificationResultOTO a = promoteActionFacade.modifyPromoteActionVersion(aChangedPromoteActionVersionDataITO);
		getJsonSerializer().fillConvertedObject(aModelMap, a);
	}

	//EXTERNAL BANK ACTION BROWSE VIEW------------------------------------------------------------------

	/**
	 * Reads External Bank Action.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId promoteAction ID
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readExternalBankActionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalBankActionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiExternalBankActionBrowseViewOTO externalBankActionBrowseView =
				externalSystemFacade.getExternalBankActionBrowseView(aPromoteActionId, aDataFilter);

		getJsonSerializer().fillConvertedObjectFields(aModelMap, externalBankActionBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aPromoteActionId identifier of the promoteAction
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalBankActionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalBankActionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();

		BCnExternalBankActionGridViewType externalBankActionGridViewType = BCnExternalBankActionGridViewType.valueOf(
				gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(externalBankActionGridViewType);
		configuration = externalSystemFacade.modifyExternalBankActionGridConfiguration(
				aPromoteActionId,
				externalBankActionGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);

	}

	/**
	 * Read External Bank Action data export.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId identifier of the promoteAction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalBankActionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalBankActionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = externalSystemFacade.getExternalBankActionBrowseExportAsyncProcess(aPromoteActionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//EXTERNAL INCENTIVE ACTION BROWSE VIEW------------------------------------------------------------------

	/**
	 * Reads External Incentive Action.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId promoteAction ID
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readExternalIncentiveActionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalIncentiveActionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiExternalIncentiveActionBrowseViewOTO externalIncentiveActionBrowseView =
				externalSystemFacade.getExternalIncentiveActionBrowseView(aPromoteActionId, aDataFilter);

		getJsonSerializer().fillConvertedObjectFields(aModelMap, externalIncentiveActionBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aPromoteActionId identifier of the promoteAction
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalIncentiveActionBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalIncentiveActionBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) final BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String gridConfigCode = aDataFilter.getGridConfigCode();

		BCnExternalIncentiveActionGridViewType externalIncentiveActionGridViewType = BCnExternalIncentiveActionGridViewType.valueOf(
				gridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(externalIncentiveActionGridViewType);
		configuration = externalSystemFacade.modifyExternalIncentiveActionGridConfiguration(
				aPromoteActionId,
				externalIncentiveActionGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);

	}

	/**
	 * Read External incentive Action data export.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId identifier of the promoteAction
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readExternalIncentiveActionBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readExternalIncentiveActionBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = externalSystemFacade.getExternalIncentiveActionBrowseExportAsyncProcess(aPromoteActionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
	//Update External Data-------------------------------------------

	/**
	 * Read External Data Update.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionId identifier of the promoteAction
	 */
	@RequestMapping(value = "/updateExternalData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updateExternalData(
			ModelMap aModelMap,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId) {

		String processId = externalSystemFacade.getUpdateExternalActionDataAsyncProcess(aPromoteActionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	//Promote Action Plan--------------------------------------------------------

	/**
	 * Gets Available Promote Action version state list
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 * @param aBudgetSectionState budget Section State
	 * @param aTocSectionState toc section state
	 */
	@RequestMapping(value = "/getAvailablePromoteActionVersionStateList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionVersionStateList(
			ModelMap aModelMap,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId,
			@RequestParam("budgetSectionState") BCnPromoteActionSectionState aBudgetSectionState,
			@RequestParam("tocSectionState") BCnPromoteActionSectionState aTocSectionState) {

		List<BCnPromoteActionVersionState> promoteActionVersionStateList = promoteActionFacade.getAvailablePromoteActionVersionStateList(
				aPromoteActionVersionId,
				aBudgetSectionState,
				aTocSectionState);
		getJsonSerializer().fillConvertedList(aModelMap, promoteActionVersionStateList);
	}

	/**
	 * Gets defaults for a  Promote action plan data
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionVersionId ID
	 */
	@RequestMapping(value = "/readPromoteActionPlanData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionPlanData(ModelMap aModelMap, @RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId) {
		BCiPromoteActionPlanDataOTO d = promoteActionFacade.getPromoteActionPlanData(aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Modify Promote Action Plan Data.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionPlanDataITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyPromoteActionPlanData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyPromoteActionPlanData(
			ModelMap aModelMap,
			@Valid BCcgdPromoteActionPlanDataITO aPromoteActionPlanDataITO,
			BindingResult aBindingResult) {
		BCiPromoteActionPlanModificationResultOTO a = promoteActionFacade.modifyPromoteActionPlanData(aPromoteActionPlanDataITO);
		getJsonSerializer().fillConvertedObject(aModelMap, a);
	}

	/**
	 * Modify Promote Action Approval State.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionApprovalStateModificationDataITO data to be modified
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyPromoteActionApprovalState" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyPromoteActionApprovalState(
			ModelMap aModelMap,
			@Valid BCcgdPromoteActionApprovalStateModificationDataITO aPromoteActionApprovalStateModificationDataITO,
			BindingResult aBindingResult) {
		promoteActionFacade.modifyPromoteActionApprovalState(aPromoteActionApprovalStateModificationDataITO);
	}

	/**
	 * Read Promote Action budget Plan Template export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @param aPromoteActionVersionId Id
	 */
	@RequestMapping(value = "/readPromoteActionBudgetPlanTemplateExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoteActionBudgetPlanTemplateExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult,
			@RequestParam(value = "promoteActionVersionId") BCcDataId aPromoteActionVersionId) {

		String processId = promoteActionFacade.getPromoteActionBudgetPlanTemplateAsyncProcess(aPromoteActionVersionId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read Promote Action version overview data.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPromoteActionVersionOverview" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoteActionVersionOverview(
			ModelMap aModelMap) {

		BCiPromoteActionVersionOverviewOTO promoteActionVersionOverview = promoteActionFacade.getPromoteActionVersionOverview();
		getJsonSerializer().fillConvertedObject(aModelMap, promoteActionVersionOverview);
	}

	/**
	 * Gets Available Filter Car Model Code list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterCarModelCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCarModelCodeList(ModelMap aModelMap) {

		List<String> availableFilterCarModelCodeList = promoteActionFacade.getAvailableFilterCarModelCodeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterCarModelCodeList);
	}

	/**
	 * Gets Available Filter Customer Category Code list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableFilterCustomerCategoryCodeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableFilterCustomerCategoryCodeList(ModelMap aModelMap) {

		List<String> availableFilterCustomerCategoryCodeList = promoteActionFacade.getAvailableFilterCustomerCategoryCodeList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterCustomerCategoryCodeList);
	}

	/**
	 * Gets Available Car Brand list
	 *
	 * @param aModelMap map with output data
	 * @param aPlanningYearId id of planning year
	 */
	@RequestMapping(value = "/getAvailablePromoteActionCarBrandList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePromoteActionCarBrandList(
			ModelMap aModelMap,
			@RequestParam("planningYearId") BCcDataId aPlanningYearId) {

		List<BCnPromoteActionCarBrand> promoteActionCarBrandList = promoteActionFacade.getAvailablePromoteActionCarBrandList(aPlanningYearId);
		getJsonSerializer().fillConvertedList(aModelMap, promoteActionCarBrandList);
	}

	/**
	 * Gets Available Baseline Budget list
	 *
	 * @param aModelMap map with output data
	 * @param aPlanningYearId id of planning year
	 * @param aCarBrand car brand
	 */
	@RequestMapping(value = "/getAvailableBaselineBudgetList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBaselineBudgetList(
			ModelMap aModelMap,
			@RequestParam("planningYearId") BCcDataId aPlanningYearId,
			@RequestParam("carBrand") BCnPromoteActionCarBrand aCarBrand) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableBaselineBudgetList = promoteActionFacade.getAvailableBaselineBudgetList(
				aPlanningYearId, aCarBrand);
		getJsonSerializer().fillConvertedList(aModelMap, availableBaselineBudgetList);
	}
}
