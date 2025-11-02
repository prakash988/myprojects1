package com.bcpraha.prj.sdbp.pl.controller.budget;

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
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBaselineBudgetGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnBudgetAnalysisPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdbp.bl.facade.budget.BCiBaselineBudgetFacade;
import com.bcpraha.prj.sdbp.bl.facade.budget.BCiBudgetAnalysisFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdChangedBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCcgdNewBudgetAnalysisITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisGroupingTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisMonetaryBasisTypeOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisPromoteActionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis.BCiBudgetAnalysisVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdChangedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdCopiedBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCcgdNewBaselineBudgetITO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarModelSelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpDataFilterITO;
import com.bcpraha.prj.sdbp.pl.to.grid.BCcgdSeatdebpExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcBaselineBudgetJsonController}
 * </p>
 * <p>
 * Description: BaselineBudget Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author rulda
 * @date 9/2/2021
 */
@Controller
@RequestMapping("budget")
public class BCcBaselineBudgetJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiBaselineBudgetFacade baselineBudgetFacade;

	@Autowired
	private BCiBudgetAnalysisFacade budgetAnalysisFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Reads baselineBudget.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBaselineBudgetBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetBrowse(ModelMap aModelMap, @Valid BCcgdSeatdebpDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiBaselineBudgetBrowseViewOTO baselineBudgetBrowseView = baselineBudgetFacade.getBaselineBudgetBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, baselineBudgetBrowseView);
	}

	/**
	 * Information for setting the BaselineBudget grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBaselineBudgetBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBaselineBudgetGridViewType baselineBudgetGridViewType = BCnBaselineBudgetGridViewType.valueOf(aDataFilter.getGridConfigCode());

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(baselineBudgetGridViewType);
		configuration = baselineBudgetFacade.modifyBaselineBudgetGridConfiguration(baselineBudgetGridViewType, configuration);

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
	@RequestMapping(value = "/readBaselineBudgetBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.baselineBudgetFacade.getBaselineBudgetBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read BaselineBudget detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aBaselineBudgetId baseline budget ID
	 */
	@RequestMapping(value = "/readBaselineBudgetDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetDetail(
			ModelMap aModelMap,
			@RequestParam(value = "baselineBudgetId", required = true) final BCcDataId aBaselineBudgetId) {
		BCiBaselineBudgetDetailOTO baselineBudgetDocumentDetailOTO = baselineBudgetFacade.getBaselineBudgetDetail(aBaselineBudgetId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, baselineBudgetDocumentDetailOTO);
	}

	/**
	 * Gets defaults for a new BaselineBudget
	 *
	 * @param aModelMap map with output data
	 * @param aSourceBaselineBudgetId source baseline budget id
	 * @param aIsCopy is copied baseline budget (as opposed to creating a new version from a source)
	 */
	@RequestMapping(value = "/readBaselineBudgetDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetDetailForNew(
			ModelMap aModelMap,
			@RequestParam("baselineBudgetId") BCcDataId aSourceBaselineBudgetId,
			@RequestParam(value = "isCopy", required = false, defaultValue = "false") boolean aIsCopy) {
		BCiBaselineBudgetDetailOTO d = baselineBudgetFacade.getBaselineBudgetDetailForNew(aSourceBaselineBudgetId, aIsCopy);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Creates new Baseline budget
	 *
	 * @param aModelMap model map with data
	 * @param aNewBaselineBudgetITO new Baseline budget data
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/createBaselineBudget" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createBaselineBudget(
			ModelMap aModelMap,
			BCcgdNewBaselineBudgetITO aNewBaselineBudgetITO,
			BindingResult aBindingResult) {
		BCcDataId baselineBudgetId = baselineBudgetFacade.createBaselineBudget(aNewBaselineBudgetITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, baselineBudgetId);
	}

	/**
	 * @param aModelMap model map with data
	 * @param aCopiedBaselineBudgetITO copied baseline budget EO
	 * @param aBindingResult result
	 */
	@RequestMapping(value = "/copyBaselineBudget" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void copyBaselineBudget(
			ModelMap aModelMap,
			BCcgdCopiedBaselineBudgetITO aCopiedBaselineBudgetITO,
			BindingResult aBindingResult) {
		BCcDataId baselineBudgetId = baselineBudgetFacade.copyBaselineBudget(aCopiedBaselineBudgetITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, baselineBudgetId);
	}

	/**
	 * Delete the selected Baseline budget
	 *
	 * @param aModelMap map with output data
	 * @param aBaselineBudgetId the Baseline budget identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteBaselineBudget" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteBaselineBudget(
			ModelMap aModelMap,
			@RequestParam("baselineBudgetId") BCcDataId aBaselineBudgetId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		baselineBudgetFacade.deleteBaselineBudget(aBaselineBudgetId, aChangeTimestamp);
	}

	/**
	 * Modify Baseline Budget
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBaselineBudgetITO ID
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/modifyBaselineBudget" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyBaselineBudget(
			ModelMap aModelMap,
			@Valid BCcgdChangedBaselineBudgetITO aChangedBaselineBudgetITO,
			BindingResult aBindingResult) {
		baselineBudgetFacade.modifyBaselineBudget(aChangedBaselineBudgetITO);
		//getJsonSerializer().fillConvertedObject(aModelMap, a);
	}

	/**
	 * Gets Available market list for budget
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableCarBrandListBudget" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarBrandListBudget(ModelMap aModelMap) {

		List<com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand> list = baselineBudgetFacade.getAvailableCarBrandList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets Available market list for analysis
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableCarBrandListAnalysis" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarBrandListAnalysis(ModelMap aModelMap) {

		List<com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand> list = budgetAnalysisFacade.getAvailableCarBrandList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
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

		List<BCiKeyValueOTO<BCcDataId, Integer>> d = baselineBudgetFacade.getAvailablePlanningYearList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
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

		List<Integer> filterPlanningYearList = baselineBudgetFacade.getAvailableFilterPlanningYearList();
		getJsonSerializer().fillConvertedList(aModelMap, filterPlanningYearList);
	}

	/**
	 * Gets Available years list
	 *
	 * @param aModelMap map with output data
	 * @param aBaselineBudgetId the Baseline budget identifier
	 */
	@RequestMapping(value = "/getBaselineBudgetPlanTemplateAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getBaselineBudgetPlanTemplateAsyncProcess(
			ModelMap aModelMap,
			@RequestParam("baselineBudgetId") BCcDataId aBaselineBudgetId) {

		String id = baselineBudgetFacade.getBaselineBudgetPlanTemplateAsyncProcess(aBaselineBudgetId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, id);
	}

	/**
	 * Reads Budget Analysis.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBudgetAnalysisBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisBrowse(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiBudgetAnalysisBrowseViewOTO BudgetAnalysisBrowseView = budgetAnalysisFacade.getBudgetAnalysisBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, BudgetAnalysisBrowseView);
	}

	/**
	 * Information for setting the Budget Analysis grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBudgetAnalysisBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBudgetAnalysisGridViewType BudgetAnalysisGridViewType = BCnBudgetAnalysisGridViewType.valueOf(aDataFilter.getGridConfigCode());

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(BudgetAnalysisGridViewType);
		configuration = budgetAnalysisFacade.modifyBudgetAnalysisGridConfiguration(BudgetAnalysisGridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Budget Analysis data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBudgetAnalysisBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisBrowseBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.budgetAnalysisFacade.getBudgetAnalysisBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read BudgetAnalysis detail.
	 *
	 * @param aModelMap model map to fill in
	 * @param aBudgetAnalysisId budget analysis ID
	 * @return budget analysis detail
	 */
	@RequestMapping(value = "/readBudgetAnalysisDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisDetail(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = true) final BCcDataId aBudgetAnalysisId) {
		BCiBudgetAnalysisDetailOTO detail = budgetAnalysisFacade.getBudgetAnalysisDetail(aBudgetAnalysisId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets defaults for a new BudgetAnalysis
	 *
	 * @param aModelMap map with output data
	 * @param aBudgetAnalysisId source budget analysis id
	 * @return budget analysis detail OTO for new budget analysis
	 */
	@RequestMapping(value = "/readBudgetAnalysisDetailForNew" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) final BCcDataId aBudgetAnalysisId,
			@RequestParam(value = "budgetAnalysisType", required = false) final BCnBudgetAnalysisType aBudgetAnalysisType) {
		BCiBudgetAnalysisDetailOTO d = budgetAnalysisFacade.getBudgetAnalysisDetailForNew(aBudgetAnalysisId, aBudgetAnalysisType);
		getJsonSerializer().fillConvertedObject(aModelMap, d);
	}

	/**
	 * Creates new BudgetAnalysis
	 *
	 * @param aModelMap model map with data
	 * @param aNewBudgetAnalysisITO new budget analysis ITO
	 * @return Identifier of just created budget analysis
	 */
	@RequestMapping(value = "/createBudgetAnalysis" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createBudgetAnalysis(
			ModelMap aModelMap,
			BCcgdNewBudgetAnalysisITO aNewBudgetAnalysisITO,
			BindingResult aBindingResult) {
		BCcDataId budgetAnalysisId = budgetAnalysisFacade.createBudgetAnalysis(aNewBudgetAnalysisITO);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, budgetAnalysisId);
	}

	/**
	 * Modify BudgetAnalysis
	 *
	 * @param aModelMap map with output data
	 * @param aChangedBudgetAnalysisITO ID
	 * @param aBindingResult the binding result
	 */
	@RequestMapping(value = "/modifyBudgetAnalysis" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyBudgetAnalysis(
			ModelMap aModelMap,
			BCcgdChangedBudgetAnalysisITO aChangedBudgetAnalysisITO,
			BindingResult aBindingResult) {
		budgetAnalysisFacade.modifyBudgetAnalysis(aChangedBudgetAnalysisITO);
		//getJsonSerializer().fillConvertedObject(aModelMap, a);
	}

	/**
	 * Delete the selected Baseline Budget
	 *
	 * @param aModelMap map with output data
	 * @param aBudgetAnalysisId the Baseline Analysis identifier
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteBudgetAnalysis" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteBudgetAnalysis(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@RequestParam("changeTimestamp") Long aChangeTimestamp) {

		budgetAnalysisFacade.deleteBudgetAnalysis(aBudgetAnalysisId, aChangeTimestamp);
	}

	/**
	 * Gets available baseline budget list
	 *
	 * @param aPlanningYearId the planning year ID
	 * @param aCarBrand the car brand
	 * @return available baseline budget list
	 */
	@RequestMapping(value = "/getAvailableBaselineBudgetList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBaselineBudgetList(
			ModelMap aModelMap,
			@RequestParam(value = "planningYearId", required = true) BCcDataId aPlanningYearId,
			@RequestParam(value = "carBrand", required = true) BCnCarBrand aCarBrand
	) {
		List<BCiKeyValueOTO<BCcDataId, String>> result = budgetAnalysisFacade.getAvailableBaselineBudgetList(aPlanningYearId, aCarBrand);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets promote action version list
	 *
	 * @param aPromoteActionId the promote action id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @return version list
	 */
	@RequestMapping(value = "/getAvailablePromoteActionVersionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePromoteActionVersionList(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionId", required = true) BCcDataId aPromoteActionId,
			@RequestParam(value = "validSince", required = true) Date aValidSince,
			@RequestParam(value = "validUntil", required = true) Date aValidUntil
	) {
		List<BCiKeyValueOTO<BCcDataId, String>> result = budgetAnalysisFacade.getAvailablePromoteActionVersionList(
				aPromoteActionId,
				aValidSince,
				aValidUntil);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets available volume basis version list
	 *
	 * @param aPlanningYearId the identifier of the planning year
	 * @return available volume basis version list
	 */
	@RequestMapping(value = "/getAvailableVolumeBasisVersionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableVolumeBasisVersionList(
			ModelMap aModelMap,
			@RequestParam(value = "planningYearId", required = true) BCcDataId aPlanningYearId
	) {
		List<BCiBudgetAnalysisVolumeBasisVersionOTO> result = budgetAnalysisFacade.getAvailableVolumeBasisVersionList(aPlanningYearId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets budget analysis data type list
	 *
	 * @return available budget analysis data type list
	 */
	@RequestMapping(value = "/getAvailableBudgetAnalysisGroupingTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBudgetAnalysisGroupingTypeList(
			ModelMap aModelMap
	) {
		List<BCiBudgetAnalysisGroupingTypeOTO> result = budgetAnalysisFacade.getAvailableBudgetAnalysisGroupingTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets available data source type list
	 *
	 * @param aVolumeBasisVersionId the volume basis version ID
	 * @return available data source type list
	 */
	@RequestMapping(value = "/getAvailableDataSourceTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableDataSourceTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "volumeBasisVersionId", required = true) BCcDataId aVolumeBasisVersionId
	) {
		List<BCnDataSourceType> result = budgetAnalysisFacade.getAvailableDataSourceTypeList(aVolumeBasisVersionId);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets budget analysis value type list
	 *
	 * @return value type list
	 */
	@RequestMapping(value = "/getAvailableBudgetAnalysisKpiTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBudgetAnalysisKpiTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisType", required = false) final BCnBudgetAnalysisType aBudgetAnalysisType) {
		List<BCnBudgetAnalysisKpiType> result = budgetAnalysisFacade.getAvailableBudgetAnalysisKpiTypeList(aBudgetAnalysisType);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aTransactionId transaction id
	 * @param aSourceVolumeBasisVersionId source volume basis version id
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aTargetDataSourceType target data source type
	 * @param aPlanningYearId the identifier of the volume basis version
	 * @param aCarBrand car brand
	 * @return available car model list
	 * @deprecated PDA not used now - there is "getAvailableCarModelList2" supporting treeList
	 */
	@RequestMapping(value = "/getAvailableCarModelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarModelList(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam("selectionType") BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			@RequestParam("sourceVolumeBasisVersionId") BCcDataId aSourceVolumeBasisVersionId,
			@RequestParam("sourceDataSourceType") BCnDataSourceType aSourceDataSourceType,
			@RequestParam("targetVolumeBasisVersionId") BCcDataId aTargetVolumeBasisVersionId,
			@RequestParam("targetDataSourceType") BCnDataSourceType aTargetDataSourceType,
			@RequestParam(value = "planningYearId", required = true) BCcDataId aPlanningYearId,
			@RequestParam(value = "carBrand", required = true) BCnCarBrand aCarBrand
	) {
		List<BCiKeyValueOTO<BCcDataId, String>> result = budgetAnalysisFacade.getAvailableCarModelList(
				aBudgetAnalysisId,
				aTransactionId,
				aSelectionType,
				aSourceVolumeBasisVersionId,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionId,
				aTargetDataSourceType,
				aPlanningYearId,
				aCarBrand);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets available car model list
	 *
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aTransactionId transaction id
	 * @param aSourceVolumeBasisVersionId source volume basis version id
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aTargetDataSourceType target data source type
	 * @param aPlanningYearId the identifier of the volume basis version
	 * @param aCarBrand car brand
	 * @return available car model list
	 */
	@RequestMapping(value = "/getAvailableCarModelList2" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarModelList2(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam("selectionType") BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			@RequestParam("sourceVolumeBasisVersionId") BCcDataId aSourceVolumeBasisVersionId,
			@RequestParam("sourceDataSourceType") BCnDataSourceType aSourceDataSourceType,
			@RequestParam("targetVolumeBasisVersionId") BCcDataId aTargetVolumeBasisVersionId,
			@RequestParam("targetDataSourceType") BCnDataSourceType aTargetDataSourceType,
			@RequestParam(value = "planningYearId", required = true) BCcDataId aPlanningYearId,
			@RequestParam(value = "carBrand", required = true) BCnCarBrand aCarBrand
	) {
		List<BCiCarModelSelectableTreeItemOTO> result = budgetAnalysisFacade.getAvailableCarModelList2(
				aBudgetAnalysisId,
				aTransactionId,
				aSelectionType,
				aSourceVolumeBasisVersionId,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionId,
				aTargetDataSourceType,
				aPlanningYearId,
				aCarBrand);
		getJsonSerializer().fillConvertedList(aModelMap, result);
	}

	/**
	 * Gets available customer category list
	 *
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aTransactionId transaction id
	 * @param aSourceVolumeBasisVersionId source volume basis version id
	 * @param aSourceDataSourceType source data source type
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aTargetDataSourceType target data source type
	 * @return available customer category list
	 */
	@RequestMapping(value = "/getAvailableCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCustomerCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam(value = "transactionId", required = false) BCcDataId aTransactionId,
			@RequestParam("selectionType") BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			@RequestParam("sourceVolumeBasisVersionId") BCcDataId aSourceVolumeBasisVersionId,
			@RequestParam("sourceDataSourceType") BCnDataSourceType aSourceDataSourceType,
			@RequestParam("targetVolumeBasisVersionId") BCcDataId aTargetVolumeBasisVersionId,
			@RequestParam("targetDataSourceType") BCnDataSourceType aTargetDataSourceType
	) {
		List<BCiCustomerCategorySelectableTreeItemOTO> availableCustomerCategoryList = budgetAnalysisFacade.getAvailableCustomerCategoryList(
				aBudgetAnalysisId,
				aTransactionId,
				aSelectionType,
				aSourceVolumeBasisVersionId,
				aSourceDataSourceType,
				aTargetVolumeBasisVersionId,
				aTargetDataSourceType);
		getJsonSerializer().fillConvertedList(aModelMap, availableCustomerCategoryList);
	}

	/**
	 * Gets Available years list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableAnalysePlanningYear" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableAnalysePlanningYear(ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, Integer>> d = budgetAnalysisFacade.getAvailablePlanningYearList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Gets Available years list
	 *
	 * @param aModelMap map with output data
	 * @param aBudgetAnalysisId the budget analysis ID
	 * @param aBudgetAnalysisITO parameters
	 * @param aBindingResult result of the validation process
	 * @return budget analysis data OTO
	 */
	@RequestMapping(value = "/calculateBudgetAnalysisData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void calculateBudgetAnalysisData(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam(value = "budgetAnalysisType") final BCnBudgetAnalysisType aBudgetAnalysisType,
			BCcgdBudgetAnalysisITO aBudgetAnalysisITO,
			BindingResult aBindingResult) {

		BCiBudgetAnalysisDataOTO result = budgetAnalysisFacade.calculateBudgetAnalysisData(
				aBudgetAnalysisId,
				aBudgetAnalysisType,
				aBudgetAnalysisITO);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * Starts the transaction for the budget analysis
	 * the unique identifier of the budget analysis transaction
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/startBudgetAnalysisTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startBudgetAnalysisTransaction(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId)
			throws Exception {

		BCiStartTransactionResultOTO result = budgetAnalysisFacade.startBudgetAnalysisTransaction(aBudgetAnalysisId);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * Rollbacks budget analysis transaction
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId the budget analysis ID
	 * @param aTransactionId the transaction ID
	 */
	@RequestMapping(value = "/rollbackBudgetAnalysisTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackBudgetAnalysisTransaction(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@RequestParam("transactionId") BCcDataId aTransactionId) {
		budgetAnalysisFacade.rollbackBudgetAnalysisTransaction(aBudgetAnalysisId, aTransactionId);
	}

	/**
	 * Gets Available years list
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableBudgetAnalysisMonetaryBasisTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBudgetAnalysisMonetaryBasisTypeList(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisType") final BCnBudgetAnalysisType aBudgetAnalysisType,
			@RequestParam(value = "promoteActionTypeBudgetGroupIdList", required = false) final List<BCcDataId> aPromoteActionTypeBudgetGroupIdList) {
		List<BCiBudgetAnalysisMonetaryBasisTypeOTO> d = budgetAnalysisFacade.getAvailableBudgetAnalysisMonetaryBasisTypeList(
				aBudgetAnalysisType, aPromoteActionTypeBudgetGroupIdList);
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

	/**
	 * Reads Available budget analysis promote action browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBudgetAnalysisAvailablePromoteActionBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisAvailablePromoteActionBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam(value = "budgetAnalysisTransactionId", required = false) BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("carBrand") BCnCarBrand aCarBrand,
			@RequestParam("validSince") Date aValidSince,
			@RequestParam("validUntil") Date aValidUntil,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiBudgetAnalysisAvailablePromoteActionBrowseViewOTO budgetAnalysisAvailablePromoteActionBrowseView = budgetAnalysisFacade.getBudgetAnalysisAvailablePromoteActionBrowseView(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aCarBrand,
				aValidSince,
				aValidUntil,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, budgetAnalysisAvailablePromoteActionBrowseView);
	}

	/**
	 * Information for setting the Reads Available budget analysis promote action grid up.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBudgetAnalysisAvailablePromoteActionBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisAvailablePromoteActionBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@Valid BCcgdSeatdebpDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnBudgetAnalysisPromoteActionGridViewType budgetAnalysisPromoteActionGridViewType = BCnBudgetAnalysisPromoteActionGridViewType.valueOf(
				aDataFilter.getGridConfigCode());

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(budgetAnalysisPromoteActionGridViewType);
		configuration = budgetAnalysisFacade.modifyBudgetAnalysisAvailablePromoteActionGridConfiguration(
				aBudgetAnalysisId,
				budgetAnalysisPromoteActionGridViewType,
				configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Budget Analysis Available Promote Action Browse Export.
	 *
	 * @param aModelMap map with output data
	 * @param aBudgetAnalysisId result of the validation process
	 * @param aBudgetAnalysisTransactionId ID
	 * @param aTransactionId ID
	 * @param aCarBrand BCnCarBrand
	 * @param aValidSince Date
	 * @param aValidUntil Date
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/readBudgetAnalysisAvailablePromoteActionBrowseExport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisAvailablePromoteActionBrowseExport(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@RequestParam("budgetAnalysisTransactionId") BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("carBrand") BCnCarBrand aCarBrand,
			@RequestParam("validSince") Date aValidSince,
			@RequestParam("validUntil") Date aValidUntil,
			@Valid BCcgdSeatdebpExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.budgetAnalysisFacade.getBudgetAnalysisAvailablePromoteActionBrowseExportAsyncProcess(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aCarBrand,
				aValidSince,
				aValidUntil,
				aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Starts the transaction for the budget analysis
	 * the unique identifier of the budget analysis transaction
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aBudgetAnalysisTransactionId - ID
	 * @param aCarBrand - BCnCarBrand
	 * @param aValidSince - Date
	 * @param aValidUntil - Date
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/startBudgetAnalysisAvailablePromoteActionSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void startBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam("budgetAnalysisTransactionId") BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("carBrand") BCnCarBrand aCarBrand,
			@RequestParam("validSince") Date aValidSince,
			@RequestParam("validUntil") Date aValidUntil)
			throws Exception {

		BCcDataId budgetAnalysisTransactionId = budgetAnalysisFacade.startBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aCarBrand,
				aValidSince,
				aValidUntil);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, budgetAnalysisTransactionId);
	}

	/**
	 * start the transaction to select Budget Analysis Available Promote Action
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aBudgetAnalysisTransactionId - ID
	 * @param aTransactionId - ID
	 * @param aPromoteActionId - ID
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/selectBudgetAnalysisAvailablePromoteAction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void selectBudgetAnalysisAvailablePromoteAction(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam("budgetAnalysisTransactionId") BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId)
			throws Exception {

		budgetAnalysisFacade.selectBudgetAnalysisAvailablePromoteAction(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aPromoteActionId);
	}

	/**
	 * start the transaction to deselect Budget Analysis Available Promote Action
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aBudgetAnalysisTransactionId - ID
	 * @param aTransactionId - ID
	 * @param aPromoteActionId - ID
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/deselectBudgetAnalysisAvailablePromoteAction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deselectBudgetAnalysisAvailablePromoteAction(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam("budgetAnalysisTransactionId") BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId)
			throws Exception {

		budgetAnalysisFacade.deselectBudgetAnalysisAvailablePromoteAction(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aPromoteActionId);
	}

	/**
	 * commit Budget Analysis Available Promote Action Selection Transaction
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aBudgetAnalysisTransactionId - ID
	 * @param aTransactionId - ID
	 * @param aSelectionType - BCnBudgetAnalysisPromoteActionVersionSelectionType
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/commitBudgetAnalysisAvailablePromoteActionSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void commitBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam("budgetAnalysisTransactionId") BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("selectionType") BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType)
			throws Exception {

		budgetAnalysisFacade.commitBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId,
				aSelectionType);
	}

	/**
	 * Returns Budget Analysis Promote Action List
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aTransactionId - ID
	 * @param aCarBrand - BCnCarBrand
	 * @param aValidSince - Date
	 * @param aValidUntil - Date
	 * @param aSelectionType - BCnBudgetAnalysisPromoteActionVersionSelectionType
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/modifyBudgetAnalysisPromoteActionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyBudgetAnalysisPromoteActionList(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("carBrand") BCnCarBrand aCarBrand,
			@RequestParam("validSince") Date aValidSince,
			@RequestParam("validUntil") Date aValidUntil,
			@RequestParam("selectionType") BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType
	)
			throws Exception {
		List<BCiBudgetAnalysisPromoteActionItemOTO> budgetAnalysisPromoteActionList = budgetAnalysisFacade.modifyBudgetAnalysisPromoteActionList(
				aBudgetAnalysisId,
				aTransactionId,
				aCarBrand,
				aValidSince,
				aValidUntil,
				aSelectionType
		);
		getJsonSerializer().fillConvertedList(aModelMap, budgetAnalysisPromoteActionList);
	}

	/**
	 * Rollback Budget Analysis Available Promote Action Selection Transaction
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aBudgetAnalysisTransactionId - ID
	 * @param aTransactionId - ID
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction(
			ModelMap aModelMap,
			@RequestParam(value = "budgetAnalysisId", required = false) BCcDataId aBudgetAnalysisId,
			@RequestParam("budgetAnalysisTransactionId") BCcDataId aBudgetAnalysisTransactionId,
			@RequestParam("transactionId") BCcDataId aTransactionId)
			throws Exception {

		budgetAnalysisFacade.rollbackBudgetAnalysisAvailablePromoteActionSelectionTransaction(
				aBudgetAnalysisId,
				aBudgetAnalysisTransactionId,
				aTransactionId);
	}

	/**
	 * Read Budget Analysis Overview.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBudgetAnalysisOverview" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBudgetAnalysisOverview(
			ModelMap aModelMap) {

		BCiBudgetAnalysisOverviewOTO budgetAnalysisOverview = this.budgetAnalysisFacade.getBudgetAnalysisOverview();
		getJsonSerializer().fillConvertedBasicData(aModelMap, budgetAnalysisOverview);
	}

	/**
	 * Read Baseline Budget Analysis overview.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBaselineBudgetOverview" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBaselineBudgetOverview(
			ModelMap aModelMap) {

		BCiBaselineBudgetOverviewOTO baselineBudgetOverview = this.baselineBudgetFacade.getBaselineBudgetOverview();
		getJsonSerializer().fillConvertedBasicData(aModelMap, baselineBudgetOverview);
	}

	/**
	 * Starts the transaction for the budget analysis grid
	 *
	 * @param aModelMap - model map with data
	 * @param aBudgetAnalysisId - ID
	 * @param aTransactionId - ID
	 * @param aPromoteActionId - ID
	 * @param aValidSince - Date
	 * @param aValidUntil - Date
	 * @param aSelectionType - BCnBudgetAnalysisPromoteActionVersionSelectionType
	 * @param aIsSelected - boolean
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/modifyBudgetAnalysisPromoteActionSelection" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyBudgetAnalysisPromoteActionSelection(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("promoteActionId") BCcDataId aPromoteActionId,
			@RequestParam("validSince") Date aValidSince,
			@RequestParam("validUntil") Date aValidUntil,
			@RequestParam("selectionType") BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			@RequestParam(value = "isSelected", required = false) boolean aIsSelected)
			throws Exception {

		BCiBudgetAnalysisPromoteActionModificationResultOTO budgetAnalysisPromoteActionSelection = budgetAnalysisFacade.modifyBudgetAnalysisPromoteActionSelection(
				aBudgetAnalysisId,
				aTransactionId,
				aPromoteActionId,
				aValidSince,
				aValidUntil,
				aSelectionType, aIsSelected);
		getJsonSerializer().fillConvertedObject(aModelMap, budgetAnalysisPromoteActionSelection);
	}

	/**
	 * Starts the transaction for the budget analysis grid version change
	 *
	 * @param aModelMap - model map with data
	 * @param aTransactionId - ID
	 * @param aValidSince - Date
	 * @param aValidUntil - Date
	 * @param aPromoteActionVersionId - ID
	 * @throws Exception a common user exception
	 */
	@RequestMapping(value = "/modifyBudgetAnalysisPromoteActionVersion" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifyBudgetAnalysisPromoteActionVersion(
			ModelMap aModelMap,
			@RequestParam("budgetAnalysisId") BCcDataId aBudgetAnalysisId,
			@RequestParam("transactionId") BCcDataId aTransactionId,
			@RequestParam("validSince") Date aValidSince,
			@RequestParam("validUntil") Date aValidUntil,
			@RequestParam("promoteActionVersionId") BCcDataId aPromoteActionVersionId)
			throws Exception {

		BCiBudgetAnalysisPromoteActionModificationResultOTO budgetAnalysisPromoteActionSelection = budgetAnalysisFacade.modifyBudgetAnalysisPromoteActionVersion(
				aBudgetAnalysisId,
				aTransactionId,
				aValidSince,
				aValidUntil,
				aPromoteActionVersionId);
		getJsonSerializer().fillConvertedObject(aModelMap, budgetAnalysisPromoteActionSelection);
	}

	/**
	 * Gets Available Budget Analysis Type List
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getAvailableBudgetAnalysisTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBudgetAnalysisTypeList(ModelMap aModelMap) {

		List<BCnBudgetAnalysisType> d = budgetAnalysisFacade.getAvailableBudgetAnalysisTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, d);
	}

}
