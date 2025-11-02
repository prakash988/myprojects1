package com.bcpraha.prj.hdsm.pl.controller.penetrationsRate;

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

import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnPenetrationsRateFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRatePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.penetrationsRate.BCiPenetrationsRateFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRatePortletDataOTO;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateJsonController}
 * </p>
 * <p>
 * Description: Bluelink Aktivierungsrate Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@Controller
@RequestMapping(value = "/penetrationsrate")
public class BCcPenetrationsRateJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiGridConfigurationManager configurationManager;
	@Autowired
	private BCiPenetrationsRateFacade penetrationsRateFacade;

	/**
	 * get combobox values for status datum and the default date, default value for showDelivered
	 * @param aModelMap model map
	 * @throws Exception exc
	 */
	@RequestMapping(value = "/getBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getBasicInfo(
			ModelMap aModelMap) throws Exception {
		var result = penetrationsRateFacade.getBasicInfo();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map
	 * @param aDate status datum
	 * @throws Exception exc
	 */
	@RequestMapping(value = "/getData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getData(
			ModelMap aModelMap,
			@RequestParam Date aDate
	) throws Exception {
		var result = penetrationsRateFacade.getData(aDate);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}


	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPenetrationsRateFahrzeugeBrowseDefaultGridConfiguration"
			+ EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPenetrationsRateFahrzeugeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@RequestParam(value = "filterObj") BCiPenetrationsRateFahrzeugeFilterITO aFilterObj,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnPenetrationsRateFahrzeugeGridViewType viewType = BCnPenetrationsRateFahrzeugeGridViewType.valueOf(aConfigCode);
		viewType = penetrationsRateFacade.modifyViewType(viewType);

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/** Browse grid data
	 * @param aModelMap model map
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @param aDataFilter dataFilter (filtering the data in the grid itself)
	 * @param aBindingResult binding result
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPenetrationsRateFahrzeugeBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPenetrationsRateFahrzeugeBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "filterObj") BCiPenetrationsRateFahrzeugeFilterITO aFilterObj
			, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		var browseView = this.penetrationsRateFacade.getFahrzeugeBrowseView(aDataFilter, aFilterObj);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseView);
	}

	/**
	 * Read Haendler data export.
	 *
	 * @param aModelMap map with output data
	 * @param aFilterObj Set of information determining certain rows from the fahrzeuge browse (identity info and logical info).
	 * The information are grouped in the main grid and in the portlet as a sensitive link.
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPenetrationsRateFahrzeugeBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPenetrationsRateFahrzeugeBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "filterObj") BCiPenetrationsRateFahrzeugeFilterITO aFilterObj,
			@Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.penetrationsRateFacade.getFahrzeugeBrowseExportAsyncProcess(aDataFilter, aFilterObj);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read PenetrationsRate data Report (main grid export)
	 *
	 * @param aModelMap map with output data
	 * @param aDate status datum for which report is generated
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPenetrationsRateReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPenetrationsRateReport(
			ModelMap aModelMap,
			@RequestParam(value = "date", required = true) Date aDate
	)
			throws Exception {
		String processId = penetrationsRateFacade.createReportAsync(aDate);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
	/**
	 * get portlet defaults and values for status datum combo
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) {
		BCiPenetrationsRatePortletBasicInfoOTO portletBasicInfo = this.penetrationsRateFacade.getPortletBasicInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * get portlet data
	 *
	 * @param aModelMap map with output data
	 * @param aDate status datum
	 * @param aFilteringEntity Entity of cOption (district, region etc)
	 * @param aSecondComponentValue string value of dOption (value of the areas under the cOption influence)
	 */
	@RequestMapping(value = "/readPortletData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "date", required = true) Date aDate,
			@RequestParam(value = "cOption") BCnPenetrationsRatePortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "dOption") String aSecondComponentValue) {
		BCiPenetrationsRatePortletDataOTO portletData = this.penetrationsRateFacade.getPortletData(
				aFilteringEntity,
				aDate,
				aSecondComponentValue);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Get districts
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readDistrikte" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readDistrikte(ModelMap aModelMap) {
		List<BCiDistriktOTO> distrikteList = this.penetrationsRateFacade.getDistriktList();
		getJsonSerializer().fillConvertedList(aModelMap, distrikteList);
	}

	/**
	 * Get regions
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRegionen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readRegionen(ModelMap aModelMap) {
		List<BCiRegionOTO> regionenList = this.penetrationsRateFacade.getRegionList();
		getJsonSerializer().fillConvertedList(aModelMap, regionenList);
	}

	/**
	 * Read haendler list for portlet
	 *
	 * @param aModelMap map with output data
	 * @param aStringHaendler string of heandler
	 * @param aFilteringEntity Entity of cOption
	 */
	@RequestMapping(value = "/readHaendlerList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHaendlerList(
			ModelMap aModelMap,
			@RequestParam(value = "stringHaendler") String aStringHaendler,
			@RequestParam(value = "cOption") BCnPenetrationsRatePortletFilteringEntity aFilteringEntity) {
		List<BCiHaendlerShortInfoOTO> haendlerList = this.penetrationsRateFacade.getHaendlerListByCriteria(
				aStringHaendler,
				aFilteringEntity);
		getJsonSerializer().fillConvertedList(aModelMap, haendlerList);
	}
}
