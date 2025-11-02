package com.bcpraha.prj.sdsc.pl.controller.competition;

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
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnCompetitionSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnDistrictRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnRegionRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSalesmanRankingGridViewType;
import com.bcpraha.prj.sdsc.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.competition.BCiCompetitionFacade;
import com.bcpraha.prj.sdsc.bl.facade.competition.BCiRankingFacade;
import com.bcpraha.prj.sdsc.bl.facade.competition.BCiSalesFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiDistrictRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRankingListDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiRegionRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking.BCiSalesmanRankingBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.BCiCompetitionSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.pl.common.BCsControllerHelper;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescExportDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p> Title: {@link BCcCompetitionJsonController} </p> <p> Description: Forum JSON controller implementation. </p> <p> Copyright:
 * Copyright (c) 2016 Baader Computer </p> <p> Company: Baader Computer </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Oct 27, 2016 12:49:46 PM
 */
@Controller
@RequestMapping(value = "/competition")
public class BCcCompetitionJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiRankingFacade rankingFacade;

	@Autowired
	private BCiSalesFacade salesFacade;

	@Autowired
	private BCiCompetitionFacade competitionFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	protected static final String DONW_EXTENSION_TYPE = ".downmedia";

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readCompetitionRankingListView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionRankingListView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.COMPETITION_RANKING_LIST);

		rankingFacade.modifyCompetitionRankingListViewConfiguration(aCompetitionId, viewConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, viewConfiguration);
	}

	/**
	 * Reads the the competition overview
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readCompetitionOverview" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionOverview(
			ModelMap aModelMap,
			@RequestParam(value = "competitionOverviewId") BCcDataId aCompetitionId) {

		BCiCompetitionOverviewOTO competitionOverview = competitionFacade.getCompetitionOverview(aCompetitionId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, competitionOverview);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readRankingListData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRankingListData(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiRankingListDataOTO rankingListDataOTO = rankingFacade.getRankingListData(aCompetitionId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, rankingListDataOTO);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readAvailableSalesmanGroupDefinitionList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableSalesmanGroupDefinitionList(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		List<BCiKeyValueOTO<BCcDataId, String>> rankingListDataOTO = competitionFacade.getAvailableSalesmanGroupDefinitionList(aCompetitionId);

		getJsonSerializer().fillConvertedList(aModelMap, rankingListDataOTO);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aSalesmanGroupDefinitionId aSalesmanGroupDefinitionId
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesmanRankingBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanRankingBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId") BCcDataId aSalesmanGroupDefinitionId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiSalesmanRankingBrowseViewOTO salesmanRankingBrowseViewOTO = rankingFacade.getSalesmanRankingBrowseView(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDataFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, salesmanRankingBrowseViewOTO);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCompetitionId aCompetitionId
	 * @param aGridConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesmanRankingBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanRankingBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnSalesmanRankingGridViewType viewType = BCnSalesmanRankingGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		rankingFacade.modifySalesmanRankingGridConfiguration(aCompetitionId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCompetitionId aCompetitionId
	 * @param aGridConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRegionRankingBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRegionRankingBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnRegionRankingGridViewType viewType = BCnRegionRankingGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		rankingFacade.modifyRegionRankingGridConfiguration(aCompetitionId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aCompetitionId aCompetitionId
	 * @param aGridConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDistrictRankingBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readDistrictRankingBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "gridConfigCode") String aGridConfigCode,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnDistrictRankingGridViewType viewType = BCnDistrictRankingGridViewType.valueOf(aGridConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		rankingFacade.modifyDistrictRankingGridConfiguration(aCompetitionId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aSalesmanGroupDefinitionId aSalesmanGroupDefinitionId
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDistrictRankingBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readDistrictRankingBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId") BCcDataId aSalesmanGroupDefinitionId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiDistrictRankingBrowseViewOTO aDistrictRankingBrowseViewOTO = rankingFacade.getDistrictRankingBrowseView(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDataFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, aDistrictRankingBrowseViewOTO);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aSalesmanGroupDefinitionId aSalesmanGroupDefinitionId
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRegionRankingBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRegionRankingBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId") BCcDataId aSalesmanGroupDefinitionId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiRegionRankingBrowseViewOTO aRegionRankingBrowseViewOTO = rankingFacade.getRegionRankingBrowseView(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDataFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, aRegionRankingBrowseViewOTO);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readCompetitionInformationView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionInformationView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.COMPETITION_INFORMATION);

		BCiViewConfigurationOTO viewConfigurationOTO = competitionFacade.modifyCompetitionInformationViewConfiguration(
				aCompetitionId,
				viewConfiguration);

		getJsonSerializer().fillConvertedObject(aModelMap, viewConfigurationOTO);
	}

	/**
	 * Reads the the view configuration for the sales rating view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readCompetitionSalesRatingView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionSalesRatingView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.COMPETITION_SALES_RATING);

		BCiViewConfigurationOTO viewConfigurationOTO = salesFacade.modifyCompetitionSalesRatingViewConfiguration(
				aCompetitionId,
				viewConfiguration);

		getJsonSerializer().fillConvertedObject(aModelMap, viewConfigurationOTO);
	}

	/**
	 * Reads the competition sales rating overview
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aSalesmanGroupDefinitionId salesman group definition
	 * @param aDistrictId district id
	 * @param aRegionId region id
	 * @param aSalesRatingType sales rating type
	 * @param aSalesRatingFilterType sales rating filter type
	 * @param aSaleRatingCarBrandFilter Sale Rating Car Brand Filter
	 */
	@RequestMapping(value = "/readCompetitionSalesRatingOverview" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionSalesRatingOverview(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId", required = false) BCcDataId aSalesmanGroupDefinitionId,
			@RequestParam(value = "districtId", required = false) BCcDataId aDistrictId,
			@RequestParam(value = "regionId", required = false) BCcDataId aRegionId,
			@RequestParam(value = "salesRatingType", required = false) BCnSalesRatingType aSalesRatingType,
			@RequestParam(value = "salesRatingFilterType", required = false) BCnSalesRatingFilterType aSalesRatingFilterType,
			@RequestParam(value = "saleRatingCarBrandFilter", required = false) BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter) {

		BCiSalesRatingOverviewOTO salesRatingOverviewOTO = salesFacade.getSalesRatingOverview(
				aCompetitionId,
				aSalesmanGroupDefinitionId,
				aDistrictId,
				aRegionId,
				aSalesRatingType,
				aSalesRatingFilterType,
				aSaleRatingCarBrandFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, salesRatingOverviewOTO);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern aCompetitionId
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readAvailableSalesmanList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableSalesmanList(
			ModelMap aModelMap,
			@RequestParam(value = "searchPattern") BCiAbstractFilterNode aSearchPattern,
			@RequestParam(value = "competitionId", required = false) String aCompetitionId) {

		String value = BCsControllerHelper.decodeSearchPattern(aSearchPattern);

		List<BCiKeyValueOTO<BCcDataId, String>> salesmanList = competitionFacade.getAvailableSalesmanList(value);

		getJsonSerializer().fillConvertedList(aModelMap, salesmanList);
	}

	/**
	 * Reads the the view configuration for the sales registration list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readCompetitionSaleRegistrationListView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionSaleRegistrationListView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.COMPETITION_SALE_REGISTRATION_LIST);

		BCiViewConfigurationOTO viewConfigurationOTO = salesFacade.modifyCompetitionSaleRegistrationListViewConfiguration(
				aCompetitionId,
				viewConfiguration);

		getJsonSerializer().fillConvertedObject(aModelMap, viewConfigurationOTO);
	}

	/**
	 * Information for the sale registration browse grid configuration.
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSaleRegistrationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnCompetitionSaleRegistrationGridViewType viewType = BCnCompetitionSaleRegistrationGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		salesFacade.modifySaleRegistrationGridConfiguration(aCompetitionId, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the user list browse view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSaleRegistrationBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = salesFacade.getSaleRegistrationBrowseExportAsyncProcess(aCompetitionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Reads the user list browse view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 * @param aSalesmanGroupDefinitionId salesman group definition id
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesmanRankingBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanRankingBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId") BCcDataId aSalesmanGroupDefinitionId,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = rankingFacade.getSalesmanRankingBrowseExportAsyncProcess(aCompetitionId, aSalesmanGroupDefinitionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);

	}

	/**
	 * Reads the user list browse view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 * @param aSalesmanGroupDefinitionId salesman group definition id
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDistrictRankingBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readDistrictRankingBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId") BCcDataId aSalesmanGroupDefinitionId,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = rankingFacade.getDistrictRankingBrowseExportAsyncProcess(aCompetitionId, aSalesmanGroupDefinitionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);

	}

	/**
	 * Reads the user list browse view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 * @param aSalesmanGroupDefinitionId salesman group definition id
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRegionRankingBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readRegionRankingBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@RequestParam(value = "salesmanGroupDefinitionId") BCcDataId aSalesmanGroupDefinitionId,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = rankingFacade.getRegionRankingBrowseExportAsyncProcess(aCompetitionId, aSalesmanGroupDefinitionId, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);

	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSaleRegistrationBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiCompetitionSaleRegistrationBrowseViewOTO saleRegistrationBrowseView = salesFacade.getSaleRegistrationBrowseView(
				aCompetitionId,
				aDataFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, saleRegistrationBrowseView);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readInvalidSaleRegistrationReportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readInvalidSaleRegistrationReportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		String processId = salesFacade.getInvalidSaleRegistrationReportAsyncProcess(aCompetitionId);

		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * read salesman ranking list report async process id
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId aCompetitionId
	 */
	@RequestMapping(value = "/readSalesmanRankingListReportAsyncProcess" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanRankingListReportAsyncProcess(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		String processId = rankingFacade.getSalesmanRankingListReportAsyncProcess(aCompetitionId);

		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
}