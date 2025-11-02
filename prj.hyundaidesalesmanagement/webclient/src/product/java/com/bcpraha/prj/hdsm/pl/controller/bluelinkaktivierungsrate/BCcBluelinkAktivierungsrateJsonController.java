package com.bcpraha.prj.hdsm.pl.controller.bluelinkaktivierungsrate;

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
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnBluelinkAktivierungsrateFahrzeugeGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsratePortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateJsonController}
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
@RequestMapping(value = "/bluelinkaktivierungsrate")
public class BCcBluelinkAktivierungsrateJsonController extends BCcAbstractJsonController {
	@Autowired
	private BCiGridConfigurationManager configurationManager;
	@Autowired
	private BCiBluelinkAktivierungsrateFacade bluelinkAktivierungsrateFacade;

	/**
	 * get combobox values for status datum and the default date, default value for showDelivered
	 * @param aModelMap model map
	 * @throws Exception exc
	 */
	@RequestMapping(value = "/getBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getBasicInfo(
			ModelMap aModelMap) throws Exception {
		var result = bluelinkAktivierungsrateFacade.getBasicInfo();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	/**
	 * @param aModelMap model map
	 * @param aDate status datum
	 * @param aShowDelivered show only delivered cars
	 * @throws Exception exc
	 */
	@RequestMapping(value = "/getData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getData(
			ModelMap aModelMap,
			@RequestParam Date aDate,
			@RequestParam BCnShowDelivered aShowDelivered
	) throws Exception {
		var result = bluelinkAktivierungsrateFacade.getData(aDate, aShowDelivered);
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
	@RequestMapping(value = "/readBluelinkAktivierungsrateFahrzeugeBrowseDefaultGridConfiguration"
			+ EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBluelinkAktivierungsrateFahrzeugeBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@RequestParam(value = "filterObj") BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnBluelinkAktivierungsrateFahrzeugeGridViewType viewType = BCnBluelinkAktivierungsrateFahrzeugeGridViewType.valueOf(aConfigCode);
		viewType = bluelinkAktivierungsrateFacade.modifyViewType(viewType);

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
	@RequestMapping(value = "/readBluelinkAktivierungsrateFahrzeugeBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBluelinkAktivierungsrateFahrzeugeBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "filterObj") BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj
			, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		var browseView = this.bluelinkAktivierungsrateFacade.getFahrzeugeBrowseView(aDataFilter, aFilterObj);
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
	@RequestMapping(value = "/readBluelinkAktivierungsrateFahrzeugeBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBluelinkAktivierungsrateFahrzeugeBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "filterObj") BCiBluelinkAktivierungsrateFahrzeugeFilterITO aFilterObj,
			@Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.bluelinkAktivierungsrateFacade.getFahrzeugeBrowseExportAsyncProcess(aDataFilter, aFilterObj);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read BluelinkAktivierungsrate data Report (main grid export)
	 *
	 * @param aModelMap map with output data
	 * @param aDate status datum for which report is generated
	 * @param aShowDelivered show only delivered cars
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readBluelinkAktivierungsrateReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBluelinkAktivierungsrateReport(
			ModelMap aModelMap,
			@RequestParam(value = "date", required = true) Date aDate,
			@RequestParam(value = "showDelivered", required = true) BCnShowDelivered aShowDelivered
	)
			throws Exception {
		String processId = bluelinkAktivierungsrateFacade.createReportAsync(aDate, aShowDelivered);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}
	/**
	 * get portlet defaults and values for status datum combo
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) {
		BCiBluelinkAktivierungsratePortletBasicInfoOTO portletBasicInfo = this.bluelinkAktivierungsrateFacade.getPortletBasicInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * get portlet data
	 *
	 * @param aModelMap map with output data
	 * @param aDate status datum
	 * @param aShowDelivered show only delivered cars
	 * @param aFilteringEntity Entity of cOption (district, region etc)
	 * @param aSecondComponentValue string value of dOption (value of the areas under the cOption influence)
	 */
	@RequestMapping(value = "/readPortletData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "date", required = true) Date aDate,
			@RequestParam(value = "showDelivered", required = true) BCnShowDelivered aShowDelivered,
			@RequestParam(value = "cOption") BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "dOption") String aSecondComponentValue) {
		BCiBluelinkAktivierungsratePortletDataOTO portletData = this.bluelinkAktivierungsrateFacade.getPortletData(
				aFilteringEntity,
				aDate,
				aShowDelivered,
				aSecondComponentValue);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Get districts
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readDistrikte" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readDistrikte(ModelMap aModelMap) {
		List<BCiDistriktOTO> distrikteList = this.bluelinkAktivierungsrateFacade.getDistriktList();
		getJsonSerializer().fillConvertedList(aModelMap, distrikteList);
	}

	/**
	 * Get regions
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRegionen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readRegionen(ModelMap aModelMap) {
		List<BCiRegionOTO> regionenList = this.bluelinkAktivierungsrateFacade.getRegionList();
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
			@RequestParam(value = "cOption") BCnBluelinkAktivierungsratePortletFilteringEntity aFilteringEntity) {
		List<BCiHaendlerShortInfoOTO> haendlerList = this.bluelinkAktivierungsrateFacade.getHaendlerListByCriteria(
				aStringHaendler,
				aFilteringEntity);
		getJsonSerializer().fillConvertedList(aModelMap, haendlerList);
	}
}
