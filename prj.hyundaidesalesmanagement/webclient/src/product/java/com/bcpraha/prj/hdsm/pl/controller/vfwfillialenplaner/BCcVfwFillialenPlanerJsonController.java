package com.bcpraha.prj.hdsm.pl.controller.vfwfillialenplaner;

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
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwFillialenPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerJahresReportFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFillialenPlanerBrowseFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFillialenPlanerPortletFacade;

import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerModifyJvzITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerJvzEinstufungHistorieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResultOTO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse.BCiVfwFillialenPlanerBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerJsonController}
 * </p>
 * <p>
 * Description: Controller for Vfw Fillialen Planer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 16:40
 */
@Controller
@RequestMapping(value = "/vfwFillialenPlaner")
public class BCcVfwFillialenPlanerJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiVfwFillialenPlanerFacade vfwFillialenPlanerFacade;

	@Autowired
	private BCiVfwFillialenPlanerBrowseFacade vfwFillialenPlanerBrowseFacade;

	@Autowired
	private BCiVfwFillialenPlanerPortletFacade vfwFillialenPlanerPortletFacade;

	@Autowired
	private BCiPlanerJahresReportFacade planerJahresReportFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read LagerWagen.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		BCiVfwFillialenPlanerBrowseViewOTO vfwFillialenPlanerBrowseView = this.vfwFillialenPlanerBrowseFacade.getPlanerBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, vfwFillialenPlanerBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readVfwFillialenBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnVfwFillialenPlanerGridViewType viewType = BCnVfwFillialenPlanerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		vfwFillialenPlanerBrowseFacade.modifyPlanerGridConfiguration(viewType, configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read VfwFillialenPlaner data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.vfwFillialenPlanerBrowseFacade.getPlanerBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read VfwFillialenPlaner data report.
	 *
	 * @param aModelMap map with output data
	 * @param aJahr year for report data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowseReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowseReport(ModelMap aModelMap, @RequestParam(value = "jahr", required = true) Integer aJahr)
			throws Exception {

		String processId = vfwFillialenPlanerFacade.createVfwFillialenPlanerReportAsync(aJahr);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read VfwFillialenPlaner data report.
	 *
	 * @param aModelMap map with output data
	 * @param aJahr year for report data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerJahresBrowseReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerJahresBrowseReport(ModelMap aModelMap, @RequestParam(value = "jahr", required = true) Integer aJahr)
			throws Exception {

		String processId = planerJahresReportFacade.createJahresPlanerReportAsync(aJahr);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read VfwFillialenPlaner Jahre of report.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readSupportedJahreOfReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readSupportedJahreOfReport(ModelMap aModelMap)
			throws Exception {

		List<Integer> yearList = vfwFillialenPlanerBrowseFacade.getSupportedJahreOfVfwReport();
		getJsonSerializer().fillConvertedList(aModelMap, yearList);
	}

	/**
	 * Read VfwFillialenPlaner Jahre of jahresreport.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readSupportedJahreOfJahresReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readSupportedJahreOfJahresReport(ModelMap aModelMap)
			throws Exception {

		List<Integer> yearList = vfwFillialenPlanerBrowseFacade.getSupportedJahreOfJahresreport();
		getJsonSerializer().fillConvertedList(aModelMap, yearList);
	}

	/**
	 * Gets available dealers
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowseDealers" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowseDealers(
			ModelMap aModelMap) throws Exception {
		List<BCiKeyValueOTO<Long, String>> availableDealersList = this.vfwFillialenPlanerFacade.getHaendlerArtList();
		getJsonSerializer().fillConvertedList(aModelMap, availableDealersList);
	}

	/**
	 * Read Planer basic info
	 *
	 * @param aModelMap map with output data
	 * @param aRequest the HTTP request
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBasicInfo(ModelMap aModelMap, @Valid BCcgdPlanerRequestITO aRequest, BindingResult aBindingResult)
			throws Exception {

		BCiPlanerBasicInfoOTO basicInfo = vfwFillialenPlanerFacade.getPlanerBasicInfo(aRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, basicInfo);
	}

	/**
	 * Read supported jahre
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readSupportedJahre" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readSupportedJahre(ModelMap aModelMap)
			throws Exception {

		/* NPTASK ladislav.nagy 01.04.2020 23:14  Why PL calls this method so often? */
		List<Integer> supportedJahre = this.vfwFillialenPlanerFacade.getSupportedJahre();
		getJsonSerializer().fillConvertedList(aModelMap, supportedJahre);
	}

	/**
	 * get default jahr for planner
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getDefaultJahr" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getDefaultJahr(ModelMap aModelMap) {
		Integer jahr = this.vfwFillialenPlanerFacade.getDefaultJahr();
		aModelMap.addAttribute("defaultJahr", jahr);
	}

	/**
	 * Filling data for detail in Planer.
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerRequest requested object
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanersData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanersData(ModelMap aModelMap, @Valid BCcgdPlanerRequestITO aPlanerRequest, BindingResult aBindingResult)
			throws Exception {

		BCiPlanerResultOTO schedulerData = vfwFillialenPlanerFacade.getPlanerData(aPlanerRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, schedulerData);
	}

	/**
	 * Modify haendler JVZ einstufung
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerModifyJvzITO Changed heandler JVZ einstufung
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/modifyJvzEinstufung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void modifyPlanerJvzEinstufung(
			ModelMap aModelMap,
			@Valid BCcgdPlanerModifyJvzITO aPlanerModifyJvzITO,
			BindingResult aBindingResult) throws Exception {
		this.vfwFillialenPlanerFacade.modifyPlanerJvzEinstufung(aPlanerModifyJvzITO);
	}

	/**
	 * Read Planer JVZ einstufung historie
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerRequest request object
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readJVZHistorie" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readJVZHistorie(
			ModelMap aModelMap, @Valid BCcgdPlanerRequestITO aPlanerRequest
	) throws Exception {
		List<BCiPlanerJvzEinstufungHistorieOTO> JVZHistorie = this.vfwFillialenPlanerFacade.getPlanerJvzEinstufungHistorie(
				aPlanerRequest.getIdHaendler(),
				aPlanerRequest.getJahr());
		getJsonSerializer().fillConvertedList(aModelMap, JVZHistorie);
	}

	/**
	 * Read stichtag messung for Planer Ausnahmegenehmigung
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerRequest request object
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readStichtagmessung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStichtagmessung(
			ModelMap aModelMap, @Valid BCcgdPlanerRequestITO aPlanerRequest
	) throws Exception {

		BCiPlanerAusnahmegenehmigungStichtagmessungOTO stichtagmessung =
				this.vfwFillialenPlanerFacade.getAllowedStichtagmessungForAusnahmegenehmigung(
						aPlanerRequest.getIdHaendler(),
						aPlanerRequest.getJahr()
				);
		getJsonSerializer().fillConvertedBasicData(aModelMap, stichtagmessung);
	}

	/**
	 * Modify Ausnahmegenehmigung for benutzer
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerModifyAusnahmegenehmigungITO Changed heandler Ausnahmegenehmigung
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/modifyPlanerAusnahmegenehmigung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void modifyPlanerAusnahmegenehmigung(
			ModelMap aModelMap, @Valid BCcgdPlanerAusnahmegenehmigungITO aPlanerModifyAusnahmegenehmigungITO, BindingResult aBindingResult
	) throws Exception {

		int year = BCsHMDDateUtils.getYearSharedByTwoDates(
				aPlanerModifyAusnahmegenehmigungITO.getModellSetVon(),
				aPlanerModifyAusnahmegenehmigungITO.getModellSetBis());
		this.vfwFillialenPlanerFacade.modifyPlanerAusnahmegenehmigung(aPlanerModifyAusnahmegenehmigungITO);
	}

	/**
	 * Read view data for Planer Ausnahmegenehmigung
	 *
	 * @param aModelMap map with output data
	 * @param aIdAusnahmegenehmigung request param id ausnahmegenehmigung
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readAusnahmegenehmigung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAusnahmegenehmigung(
			ModelMap aModelMap, @RequestParam(value = "idAusnahmegenehmigung") Long aIdAusnahmegenehmigung
	) throws Exception {

		/* LPTASK ladislav.nagy 08.07.2021 0:49  The following code is not 100% clean.
		    We should find year of the stored AG and find and ask the facade responsible for that year.
		     But at this moment there is no difference among the years from AG point of view. */
		BCiPlanerAusnahmegenehmigungOTO stichtagmessung =
				this.vfwFillialenPlanerFacade.viewPlanerAusnahmegenehmigung(aIdAusnahmegenehmigung);
		getJsonSerializer().fillConvertedBasicData(aModelMap, stichtagmessung);
	}

	/**
	 * create Ausnahmegenehmigung for benutzer
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerAusnahmegenehmigungITO new Ausnahmegenehmigung object
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/createPlanerAusnahmegenehmigung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void createPlanerAusnahmegenehmigung(
			ModelMap aModelMap, @Valid BCcgdPlanerAusnahmegenehmigungITO aPlanerAusnahmegenehmigungITO, BindingResult aBindingResult
	) throws Exception {

		int year = BCsHMDDateUtils.getYearSharedByTwoDates(
				aPlanerAusnahmegenehmigungITO.getModellSetVon(),
				aPlanerAusnahmegenehmigungITO.getModellSetBis());
		this.vfwFillialenPlanerFacade.createPlanerAusnahmegenehmigung(aPlanerAusnahmegenehmigungITO);
	}

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) throws Exception {

		BCiPortletBasicInfoOTO portletBasicInfo = this.vfwFillialenPlanerPortletFacade.getPortletBasicInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * get portlet data
	 *
	 * @param aModelMap map with output data
	 * @param aPortletRequest jahr and idHaendler
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPortletData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletData(ModelMap aModelMap, @Valid BCcgdPortletRequestITO aPortletRequest) throws Exception {

		BCiOutputDataObject portletData = this.vfwFillialenPlanerPortletFacade.getPortletData(aPortletRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}
}
