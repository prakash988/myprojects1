package com.bcpraha.prj.psafs.pl.controller.salesarea;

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
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAreaGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.admin.BCiSalesAreaFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCcgdChangedSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCcgdNewSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcSalesAreaJsonController}
 * </p>
 * <p>
 * Description: BCcSalesAreaJsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jaroslav.rulisek
 * @date 06.08.2021 10:59
 */

@Controller
@RequestMapping(value = "/salesArea")
public class BCcSalesAreaJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSalesAreaFacade salesAreaFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/* SALES ANALYSIS BROWSE */

	/**
	 * Read sales analysis.
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaType sales area type
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesAreaBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAreaBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaType", required = true) BCnSalesAreaType aSalesAreaType,
			@Valid BCcgdPsafsDataFilterITO aDataFilter, BindingResult aBindingResult) {

		BCiSalesAreaBrowseViewOTO browseView = this.salesAreaFacade.getSalesAreaBrowseView(aSalesAreaType, aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aSalesAreaType sales area type
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesAreaBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSalesAreaBrowseViewDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaType", required = true) BCnSalesAreaType aSalesAreaType,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnSalesAreaGridViewType viewType = BCnSalesAreaGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		salesAreaFacade.modifySalesAreaGridConfiguration(aSalesAreaType, viewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read sales analysis data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aSalesAreaType sales area type
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readSalesAreaBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAreaBrowseViewExport(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaType", required = true) BCnSalesAreaType aSalesAreaType,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = this.salesAreaFacade.getSalesAreaBrowseExportAsyncProcess(aSalesAreaType, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read availableFilterMarketNameList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = this.salesAreaFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, availableFilterMarketNameList);
	}

	/**
	 * Read AvailableFilterMandantList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> availableNameList = this.salesAreaFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, availableNameList);
	}

	/**
	 * Read AvailableMandantList.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId) {
		List<BCiMandantKeyValueOTO> availableNameList = this.salesAreaFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, availableNameList);
	}

	/**
	 * Read AvailableMarketList.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableNameList = this.salesAreaFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, availableNameList);
	}

	/**
	 * Gets sales area detail
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaId the identifier of the sales area
	 */
	@RequestMapping(value = "/readSalesAreaDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAreaDetail(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaId", required = true) BCcDataId aSalesAreaId) {

		BCiSalesAreaDetailOTO data = salesAreaFacade.getSalesAreaDetail(aSalesAreaId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read Sales Area Detail For New
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaType Sales Area Type
	 */
	@RequestMapping(value = "/readSalesAreaDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSalesAreaDetailForNew(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaType", required = true) BCnSalesAreaType aSalesAreaType) {
		BCiSalesAreaDetailOTO result = salesAreaFacade.getSalesAreaDetailForNew(aSalesAreaType);
		this.getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Creates sales area
	 *
	 * @param aModelMap map with output data
	 * @param aNewSalesAreaITO the input data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createSalesAreaDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createSalesAreaDetailData(
			ModelMap aModelMap,
			@Valid BCcgdNewSalesAreaITO aNewSalesAreaITO,
			BindingResult aBindingResult) {
		BCcDataId id = salesAreaFacade.createSalesArea(aNewSalesAreaITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Delete sales area
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaId identifier of the person
	 * @param aChangeTimestamp change Timestamp
	 */
	@RequestMapping(value = "/deleteSalesArea" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteSalesArea(
			ModelMap aModelMap,
			@RequestParam(value = "salesAreaId") final BCcDataId aSalesAreaId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		this.salesAreaFacade.deleteSalesArea(aSalesAreaId, aChangeTimestamp);
	}

	/**
	 * Modifies sales area
	 *
	 * @param aModelMap map with output data
	 * @param aSalesAreaITO the input data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateSalesAreaDetailData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateSalesAreaDetailData(
			ModelMap aModelMap,
			@Valid BCcgdChangedSalesAreaITO aSalesAreaITO,
			BindingResult aBindingResult) {
		salesAreaFacade.modifySalesArea(aSalesAreaITO);
	}

	/**
	 * Read available User List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aSalesAreaType Sales Area Type
	 * @param aSearchPattern a pattern to search by
	 */
	@RequestMapping(value = "/readAvailableResponsibleUserList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableResponsibleUserList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") final BCcDataId aMarketId,
			@RequestParam(value = "mandantId") final BCcDataId aMandantId,
			@RequestParam(value = "salesAreaType") BCnSalesAreaType aSalesAreaType,
			@RequestParam(value = "searchPattern", required = false) String aSearchPattern) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableResponsibleUserList = this.salesAreaFacade.getAvailableResponsibleUserList(
				aMarketId,
				aMandantId,
				aSalesAreaType,
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, availableResponsibleUserList);
	}

	/**
	 * Read available Dealer Sales Area List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @param aSalesAreaId the identifier of the sales area (optional)
	 * @param aSalesAreaType Sales Area Type
	 */
	@RequestMapping(value = "/readAvailableDealerSalesAreaList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableDealerSalesAreaList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId", required = true) final BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) final BCcDataId aMandantId,
			@RequestParam(value = "salesAreaId", required = false) final BCcDataId aSalesAreaId,
			@RequestParam(value = "salesAreaType", required = true) BCnSalesAreaType aSalesAreaType) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableDealerSalesAreaList = this.salesAreaFacade.getAvailableDealerSalesAreaList(
				aMarketId,
				aMandantId,
				aSalesAreaId,
				aSalesAreaType);
		getJsonSerializer().fillConvertedList(aModelMap, availableDealerSalesAreaList);
	}
}
