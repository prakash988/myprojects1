package com.bcpraha.prj.psafs.pl.controller.sales;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAnalysisGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.sales.BCiSalesFacade;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesAnalysisBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.sales.BCiSalesDetailOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcSalesJsonController}
 * </p>
 * <p>
 * Description: Json controller for sales analysis
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marek.svoboda
 * @version $Rev$
 * @date 3.3.2021 14:15:00
 */

@Controller
@RequestMapping(value = "/sales")
public class BCcSalesJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSalesFacade salesFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* SALES ANALYSIS BROWSE */

	/**
	 * Read sales analysis.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesAnalysisBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAnalysisBrowse(ModelMap aModelMap, @Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiSalesAnalysisBrowseViewOTO salesAnalysisBrowseView = this.salesFacade.getSalesAnalysisBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, salesAnalysisBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesAnalysisBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSalesAnalysisBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult
			/*@RequestParam(value = "gridConfigCode", required = true) String aConfigCode*/) {

		BCnSalesAnalysisGridViewType viewType = BCnSalesAnalysisGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		salesFacade.modifySalesAnalysisGridConfiguration(viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read sales analysis data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesAnalysisBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAnalysisBrowseExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.salesFacade.getSalesAnalysisBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Update sales
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readUpdateSelectedSalesData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void getUpdateSelectedSalesData(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = salesFacade.getUpdateSelectedSalesDataAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.salesFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableFilterMarketNameList = this.salesFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	//Sales Analysis detail---------------------------------------------------------------------------------------------------------

	/**
	 * Get detail by a given ID.
	 *
	 * @param aModelMap map with output data
	 * @param aSaleId data ID identifying
	 */
	@RequestMapping(value = "/readSalesDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readBonusDetail(
			ModelMap aModelMap,
			@RequestParam("saleId") BCcDataId aSaleId
	) {
		BCiSalesDetailOTO detail = this.salesFacade.getSalesDetail(aSaleId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}
}
