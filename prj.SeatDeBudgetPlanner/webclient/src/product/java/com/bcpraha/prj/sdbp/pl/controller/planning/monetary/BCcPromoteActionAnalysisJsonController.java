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
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.BCiPromoteActionAnalysisFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.common.BCiPlanningSheetKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCcgdPromoteActionAnalysisFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCiPromoteActionAnalysisFilterOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisJsonController}
 * </p>
 * <p>
 * Description: Promote Action Analysis Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 28.03.2023 9:36
 */
@Controller
@RequestMapping("promoteActionAnalysis")
public class BCcPromoteActionAnalysisJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiPromoteActionAnalysisFacade promoteActionAnalysisFacade;

	/**
	 * Reads promoteAction.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 * @param aPromoteActionAnalysisFilterITO the  filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionAnalysisBrowse" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionAnalysisBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionAnalysisType", required = true) final BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			@Valid BCcgdPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO,
			BindingResult aBindingResult) {

		BCiPromoteActionAnalysisDataOTO data = this.promoteActionAnalysisFacade.getPromoteActionAnalysisData(
				aPromoteActionAnalysisType,
				aPromoteActionAnalysisFilterITO);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read promoteAction document data export.
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 * @param aPromoteActionAnalysisFilterITO the  filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readPromoteActionAnalysisReportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readPromoteActionAnalysisReportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionAnalysisType", required = true) final BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			@Valid BCcgdPromoteActionAnalysisFilterITO aPromoteActionAnalysisFilterITO,
			BindingResult aBindingResult) {

		String processId = promoteActionAnalysisFacade.getPromoteActionAnalysisReportAsyncProcess(
				aPromoteActionAnalysisType,
				aPromoteActionAnalysisFilterITO);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets promote action analysis filter data
	 *
	 * @param aModelMap map with output data
	 * @param aPromoteActionAnalysisType the promote action analysis type
	 */
	@RequestMapping(value = "/readPromoteActionAnalysisFilter" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readPromoteActionAnalysisFilter(
			ModelMap aModelMap,
			@RequestParam(value = "promoteActionAnalysisType", required = true) final BCnPromoteActionAnalysisType aPromoteActionAnalysisType) {

		BCiPromoteActionAnalysisFilterOTO data = this.promoteActionAnalysisFacade.getPromoteActionAnalysisFilter(
				aPromoteActionAnalysisType,
				null);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Gets Available promoteAction list
	 *
	 * @param aModelMap map with output data
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aCustomerCategoryIdList customer category ID list
	 */
	@RequestMapping(value = "/readAvailablePromoteActionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePromoteActionList(
			ModelMap aModelMap,
			@RequestParam(value = "validSince", required = true) final Date aValidSince,
			@RequestParam(value = "validUntil", required = true) final Date aValidUntil,
			@RequestParam(value = "customerCategoryIdList", required = false) final List<BCcDataId> aCustomerCategoryIdList) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = promoteActionAnalysisFacade.getAvailablePromoteActionList(aValidSince, aValidUntil, aCustomerCategoryIdList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets the list of available customer categories
	 *
	 * @param aYear the year (from the filter validSince - validUntil)
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCustomerCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCustomerCategoryList(ModelMap aModelMap, @RequestParam(value = "year", required = true) final Integer aYear) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = promoteActionAnalysisFacade.getAvailableCustomerCategoryList(aYear);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets the list of available car models
	 *
	 * @param aYear the year (from the filter validSince - validUntil)
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableCarModelList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableCarModelList(ModelMap aModelMap, @RequestParam(value = "year", required = true) final Integer aYear) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = promoteActionAnalysisFacade.getAvailableCarModelList(aYear);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets the list of available promote action type groups
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailablePromoteActionTypeGroupList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePromoteActionTypeGroupList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> list = promoteActionAnalysisFacade.getAvailablePromoteActionTypeGroupList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets the list of available data source types
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableDataSourceTypeList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableDataSourceTypeList(ModelMap aModelMap) {
		List<BCnDataSourceType> list = promoteActionAnalysisFacade.getAvailableDataSourceTypeList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Gets the list of available planning sheets
	 *
	 * @param aYear the year (from the filter validSince - validUntil)
	 * @param aDataSourceTypeList the data source type list (filter)
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailablePlanningSheetList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailablePlanningSheetList(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = true) final Integer aYear,
			@RequestParam(value = "dataSourceTypes", required = true) final   List<BCnDataSourceType> aDataSourceTypeList) {
		List<BCiPlanningSheetKeyValueOTO> list = promoteActionAnalysisFacade.getAvailablePlanningSheetList(aYear, aDataSourceTypeList);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * G Gets the list of available planning sheets
	 *
	 * @param aYear the year (from the filter validSince - validUntil)
	 * @param aCarBrand the car brand
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableBaselineBudgetList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void getAvailableBaselineBudgetList(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = true) final Integer aYear,
			@RequestParam(value = "carBrand", required = true) BCnCarBrand aCarBrand) {

		List<BCiKeyValueOTO<BCcDataId, String>> list = promoteActionAnalysisFacade.getAvailableBaselineBudgetList(aYear, aCarBrand);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

}
