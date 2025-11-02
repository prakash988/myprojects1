package com.bcpraha.prj.sdsc.pl.controller.competition;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCiSaleRegistrationFacade;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationForceValidationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationActionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescDataFilterITO;
import com.bcpraha.prj.sdsc.pl.to.grid.BCcgdSeatdescExportDataFilterITO;
import com.bcpraha.prj.sdsc.pl.view.BCiViewConfigurationManager;

/**
 * <p>
 * Title: {@link BCcSalesRegistrationJsonController}
 * </p>
 * <p>
 * Description: BCcSalesRegistrationJsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Sreeraj Rajappan
 * @date 21-01-2019 15:10
 */
@Controller
@RequestMapping(value = "/salesRegistration")
public class BCcSalesRegistrationJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiSaleRegistrationFacade saleRegistrationFacade;

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiViewConfigurationManager viewConfigurationManager;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Reads the the view configuration for the sales rating view
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readSalesRatingView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionSalesRatingView(
			ModelMap aModelMap) {

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.SALES_RATING);

		BCiViewConfigurationOTO viewConfigurationOTO = saleRegistrationFacade.modifySalesRatingViewConfiguration(viewConfiguration);

		getJsonSerializer().fillConvertedObject(aModelMap, viewConfigurationOTO);
	}

	/**
	 * Reads the competition sales rating overview
	 *
	 * @param aModelMap model map
	 * @param aSalesmanGroupDefinitionId salesman group definition
	 * @param aDistrictId district id
	 * @param aRegionId region id
	 * @param aSalesRatingType sales rating type
	 * @param aSalesRatingFilterType sales rating filter type
	 * @param aSaleRatingCarBrandFilter sale Rating Car Brand Filter
	 */
	@RequestMapping(value = "/readCompetitionSalesRatingOverview" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readCompetitionSalesRatingOverview(
			ModelMap aModelMap,
			@RequestParam(value = "salesmanGroupDefinitionId", required = false) BCcDataId aSalesmanGroupDefinitionId,
			@RequestParam(value = "districtId", required = false) BCcDataId aDistrictId,
			@RequestParam(value = "regionId", required = false) BCcDataId aRegionId,
			@RequestParam(value = "salesRatingType", required = false) BCnSalesRatingType aSalesRatingType,
			@RequestParam(value = "salesRatingFilterType", required = false) BCnSalesRatingFilterType aSalesRatingFilterType,
			@RequestParam(value = "saleRatingCarBrandFilter", required = false) BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter) {

		BCiSalesRatingOverviewOTO salesRatingOverviewOTO = saleRegistrationFacade.getSalesRatingOverview(
				aSalesmanGroupDefinitionId,
				aDistrictId,
				aRegionId,
				aSalesRatingType,
				aSalesRatingFilterType,
				aSaleRatingCarBrandFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, salesRatingOverviewOTO);
	}

	/**
	 * Reads the the view configuration for the sales registration list view
	 *
	 * @param aModelMap model map
	 * @param aSalesmanId the identifier of the salesman salesman
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @param aSaleRegistrationFilterType sale registration filter type
	 */
	@RequestMapping(value = "/readSaleRegistrationListView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationListView(
			ModelMap aModelMap,
			@RequestParam(value = "salesmanId", required = false) BCcDataId aSalesmanId,
			@RequestParam(value = "saleRegistrationId", required = false) BCcDataId aSaleRegistrationId,
			@RequestParam(value = "saleRegistrationFilterType", required = false) BCnSaleRegistrationFilterType aSaleRegistrationFilterType) {

//		if (aSalesmanId != null) {
//			sessionFacade.changeEmulatedSalesmanContext(aSalesmanId);
//		}

		BCiViewConfigurationOTO viewConfiguration = viewConfigurationManager.loadViewConfiguration(BCnViewType.SALE_REGISTRATION_LIST);

		BCiViewConfigurationOTO viewConfigurationOTO = saleRegistrationFacade.modifySaleRegistrationListViewConfiguration(
				aSaleRegistrationId,
				aSaleRegistrationFilterType,
				viewConfiguration);

		getJsonSerializer().fillConvertedObject(aModelMap, viewConfigurationOTO);
	}

	/**
	 * Reads the the view configuration for the Sale registration browse view
	 *
	 * @param aModelMap model map
	 * @param aSaleRegistrationId selected sale registration
	 * @param aYear year
	 * @param aSaleRegistrationFilterType sale registration filter type.
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSaleRegistrationBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "saleRegistrationId", required = false) BCcDataId aSaleRegistrationId,
			@RequestParam(value = "year", required = false) Integer aYear,
			@RequestParam(value = "saleRegistrationFilterType", required = false) BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiSaleRegistrationBrowseViewOTO saleRegistrationBrowseView = saleRegistrationFacade.getSaleRegistrationBrowseView(
				aSaleRegistrationId, aYear,
				aSaleRegistrationFilterType,
				aDataFilter);

		getJsonSerializer().fillConvertedObject(aModelMap, saleRegistrationBrowseView);
	}

	/**
	 * Reads the the view configuration for the Sale registration browse view
	 *
	 * @param aModelMap model map
	 * @param aYear year
	 * @param aSaleRegistrationFilterType sale registration filter type.
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSaleRegistrationBrowseViewExport" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "year", required = false) Integer aYear,
			@RequestParam(value = "saleRegistrationFilterType", required = false) BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			@Valid BCcgdSeatdescExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = saleRegistrationFacade.getSaleRegistrationBrowseExportAsyncProcess(aYear, aSaleRegistrationFilterType, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Information for setting Sale registration browse grid.
	 *
	 * @param aModelMap model map
	 * @param aDataFilter data filter
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSaleRegistrationBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSalesmanRankingBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnSaleRegistrationGridViewType viewType = BCnSaleRegistrationGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		saleRegistrationFacade.modifySaleRegistrationGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSaleRegistrationId aSaleRegistrationId
	 */
	@RequestMapping(value = "/readSaleRegistrationActionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationActionData(
			ModelMap aModelMap,
			@RequestParam(value = "saleRegistrationId") BCcDataId aSaleRegistrationId) {

		BCiSaleRegistrationActionDataOTO saleRegistrationActionDataOTO = saleRegistrationFacade.getSaleRegistrationActionData(
				aSaleRegistrationId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, saleRegistrationActionDataOTO);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSaleRegistrationId aSaleRegistrationId
	 */
	@RequestMapping(value = "/updateSaleRegistration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void updateSaleRegistration(
			ModelMap aModelMap,
			@RequestParam(value = "saleRegistrationId") BCcDataId aSaleRegistrationId) {

		saleRegistrationFacade.updateSaleRegistration(aSaleRegistrationId);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSaleRegistrationId aSaleRegistrationId
	 */
	@RequestMapping(value = "/deleteSaleRegistration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteSaleRegistration(
			ModelMap aModelMap,
			@RequestParam(value = "saleRegistrationId") BCcDataId aSaleRegistrationId) {

		saleRegistrationFacade.deleteSaleRegistration(aSaleRegistrationId);
	}

	/**
	 * Reads the the view configuration for the forum list view
	 *
	 * @param aModelMap model map
	 * @param aSaleRegistrationId aSaleRegistrationId
	 */
	@RequestMapping(value = "/readSaleRegistrationStatistics" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationStatistics(
			ModelMap aModelMap,
			@RequestParam(value = "saleRegistrationId") BCcDataId aSaleRegistrationId) {

		BCiSaleRegistrationStatisticsOTO saleRegistrationStatistics = saleRegistrationFacade.getSaleRegistrationStatistics(
				aSaleRegistrationId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, saleRegistrationStatistics);
	}

	/**
	 * Reads the the Sale Registration Creation Data
	 *
	 * @param aModelMap model map
	 */
	@RequestMapping(value = "/readSaleRegistrationCreationData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationStatistics(ModelMap aModelMap) {

		BCiSaleRegistrationCreationDataOTO data = saleRegistrationFacade.getSaleRegistrationCreationData();

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Reads the the Sale Registration Creation Data
	 *
	 * @param aModelMap model map
	 * @param aSkipExternalCarValidation boolean
	 * @param aSaleRegistrationITO data
	 * @param aBindingResult1 result of the validation process
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult2 result of the validation process
	 */
	@RequestMapping(value = "/createSaleRegistration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void createSaleRegistration(
			ModelMap aModelMap,
			@RequestParam(value = "skipExternalCarValidation", required = false) Boolean aSkipExternalCarValidation,
			@Valid BCcgdSaleRegistrationITO aSaleRegistrationITO,
			BindingResult aBindingResult1,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult2) {

		BCiSaleRegistrationCreationResultOTO data = saleRegistrationFacade.createSaleRegistration(
				aSaleRegistrationITO,
				aSkipExternalCarValidation,
				aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Reads the the view configuration for the forum list viewDeletes the deleteSalesmanSale
	 *
	 * @param aModelMap model map
	 * @param aSalesmanId Identifier of the salesman
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 */
	@RequestMapping(value = "/deleteAvailableSale" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void deleteAvailableSale(
			ModelMap aModelMap,
			@RequestParam(value = "salesmanId", required = false) BCcDataId aSalesmanId,
			@RequestParam(value = "commissionNumber", required = false) String aCommissionNumber,
			@RequestParam(value = "commissionYear", required = false) Integer aCommissionYear) {

		saleRegistrationFacade.deleteAvailableSale(aSalesmanId, aCommissionNumber, aCommissionYear);
	}

	/**
	 * Reads the the view configuration for the forum list viewDeletes the deleteSalesmanSale
	 *
	 * @param aModelMap model map
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear commission year
	 * @param aVin the vin
	 * @param aDataFilter data filter (filter for saleRegistrationBrowseView)
	 * @param aBindingResult binding result
	 */
	@RequestMapping(value = "/findSaleRegistration" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void findSaleRegistration(
			ModelMap aModelMap,
			@RequestParam(value = "commissionNumber", required = false) String aCommissionNumber,
			@RequestParam(value = "commissionYear", required = false) Integer aCommissionYear,
			@RequestParam(value = "vin", required = false) String aVin,
			@Valid BCcgdSeatdescDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCiSaleRegistrationSearchResultOTO data = saleRegistrationFacade.findSaleRegistration(
				aCommissionNumber,
				aCommissionYear,
				aVin,
				aDataFilter
		);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Reads the Sale Registration Force Validation Data
	 *
	 * @param aModelMap model map
	 * @param aSaleRegistrationId aSaleRegistrationId
	 */
	@RequestMapping(value = "/readSaleRegistrationForceValidationData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSaleRegistrationForceValidationData(
			ModelMap aModelMap,
			@RequestParam(value = "saleRegistrationId") BCcDataId aSaleRegistrationId) {

		BCiSaleRegistrationForceValidationDataOTO saleRegistrationForceValidationData = saleRegistrationFacade.getSaleRegistrationForceValidationData(
				aSaleRegistrationId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, saleRegistrationForceValidationData);
	}

	/**
	 * Modifies Sale Registration Force Validation Data
	 *
	 * @param aModelMap model map with data
	 * @param aSaleRegistrationForceValidationDataITO modification ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifySaleRegistrationForceValidationData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySaleRegistrationForceValidationData(
			ModelMap aModelMap,
			@Valid BCcgdSaleRegistrationForceValidationDataITO aSaleRegistrationForceValidationDataITO,
			BindingResult aBindingResult) {
		saleRegistrationFacade.modifySaleRegistrationForceValidationData(aSaleRegistrationForceValidationDataITO);
	}
}
