package com.bcpraha.prj.hdsm.pl.controller.fbcvfwplaner;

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
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnFbcVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerJahresReportFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiAbstractFbcVfwPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerBrowseFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerPortletFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2022.BCiFbcVfwPlaner2022Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Facade;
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
import com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse.BCiFbcVfwPlanerBrowseViewOTO;

/**
 * Description: This controller returns any data appointed in the Fbc-Vfw Planer context.
 *
 * @author jakub.moravec
 * @date 19.10.2021
 */
@Controller
@RequestMapping(value = "/fbcVfwPlaner")
public class BCcFbcVfwPlanerJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiFbcVfwPlaner2021Facade fbcVfwPlaner2021Facade;

	@Autowired
	private BCiFbcVfwPlaner2022Facade fbcVfwPlaner2022Facade;

	@Autowired
	private BCiFbcVfwPlaner2023Facade fbcVfwPlaner2023Facade;

	@Autowired
	private BCiFbcVfwPlanerBrowseFacade fbcVfwPlanerBrowseFacade;

	@Autowired
	private BCiFbcVfwPlanerPortletFacade fbcVfwPlanerPortletFacade;

	@Autowired
	private BCiPlanerJahresReportFacade planerJahresReportFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;


	private BCiAbstractFbcVfwPlanerFacade getLatestFbcVfwPlanerFacade() {
		return fbcVfwPlaner2023Facade;
	}

	private BCiAbstractFbcVfwPlanerFacade getFbcVfwPlanerFacade(Integer aJahr) {
		switch (aJahr) {
		case 2021:
			return fbcVfwPlaner2021Facade;
		case 2022:
			return fbcVfwPlaner2022Facade;
		case 2023:
			return fbcVfwPlaner2023Facade;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported year.", null);
		}
	}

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

		BCiFbcVfwPlanerBrowseViewOTO vfwPlanerBrowseView = this.fbcVfwPlanerBrowseFacade.getPlanerBrowseView(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, vfwPlanerBrowseView);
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
	public void readVfwBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnFbcVfwPlanerGridViewType viewType = BCnFbcVfwPlanerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		fbcVfwPlanerBrowseFacade.modifyPlanerGridConfiguration(viewType, configuration);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read VfwPlaner data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
			throws Exception {

		String processId = this.fbcVfwPlanerBrowseFacade.getPlanerBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read VfwPlaner data report.
	 *
	 * @param aModelMap map with output data
	 * @param aJahr year for report data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPlanerBrowseReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPlanerBrowseReport(ModelMap aModelMap, @RequestParam(value = "jahr", required = true) Integer aJahr)
			throws Exception {

		String processId = getFbcVfwPlanerFacade(aJahr).createFbcVfwPlanerReportAsync(aJahr);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read VfwPlaner data report.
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
	 * Read VfwPlaner Jahre of report.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readSupportedJahreOfReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readSupportedJahreOfReport(ModelMap aModelMap)
			throws Exception {

		List<Integer> yearList = fbcVfwPlanerBrowseFacade.getSupportedJahreOfFbcReport();
		getJsonSerializer().fillConvertedList(aModelMap, yearList);
	}

	/**
	 * Read VfwPlaner Jahre of jahresreport.
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readSupportedJahreOfJahresReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readSupportedJahreOfJahresReport(ModelMap aModelMap)
			throws Exception {

		List<Integer> yearList = fbcVfwPlanerBrowseFacade.getSupportedJahreOfJahresreport();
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
		List<BCiKeyValueOTO<Long, String>> availableDealersList = this.getLatestFbcVfwPlanerFacade().getHaendlerArtList();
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

		BCiPlanerBasicInfoOTO basicInfo = getFbcVfwPlanerFacade(aRequest.getJahr()).getPlanerBasicInfo(aRequest);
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
		List<Integer> supportedJahre = this.getLatestFbcVfwPlanerFacade().getSupportedJahre();
		getJsonSerializer().fillConvertedList(aModelMap, supportedJahre);
	}

	/**
	 * get default jahr for planner
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getDefaultJahr" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getDefaultJahr(ModelMap aModelMap) {
		Integer jahr = this.getLatestFbcVfwPlanerFacade().getDefaultJahr();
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

		BCiPlanerResultOTO schedulerData = getFbcVfwPlanerFacade(aPlanerRequest.getJahr()).getPlanerData(aPlanerRequest);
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
		this.getFbcVfwPlanerFacade(aPlanerModifyJvzITO.getJahr()).modifyPlanerJvzEinstufung(aPlanerModifyJvzITO);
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
		List<BCiPlanerJvzEinstufungHistorieOTO> JVZHistorie = this.getFbcVfwPlanerFacade(aPlanerRequest.getJahr()).getPlanerJvzEinstufungHistorie(
				aPlanerRequest.getIdHaendler(),
				aPlanerRequest.getJahr());
		getJsonSerializer().fillConvertedList(aModelMap, JVZHistorie);
	}

	/**
	 * Read stichtag messung for Planer Ausnahmegenehmigung with included id
	 *
	 * @param aModelMap map with output data
	 * @param aPlanerRequest request object
	 * @param aIdStichtagmessungToInclude request param IdStichtagmessungToInclude
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readStichtagmessungWithId" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStichtagmessungWithId(
			ModelMap aModelMap,
			@RequestParam(value = "idStichtagmessungToInclude") Long aIdStichtagmessungToInclude,
			@Valid BCcgdPlanerRequestITO aPlanerRequest
	) throws Exception {

		switch (aPlanerRequest.getJahr()) {
//		case 2019:
//			BCiPlanerAusnahmegenehmigungStichtagmessungOTO stichtagmessung2019
//					= this.vfwPlaner2019Facade.getAllowedStichtagmessungForAusnahmegenehmigung(
//					aPlanerRequest.getIdHaendler(),
//					aPlanerRequest.getJahr(),
//					aIdStichtagmessungToInclude);
//
//			getJsonSerializer().fillConvertedBasicData(aModelMap, stichtagmessung2019);
//			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported year.", null);
		}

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
				this.getFbcVfwPlanerFacade(aPlanerRequest.getJahr()).getAllowedStichtagmessungForAusnahmegenehmigung(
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

		int year = BCsHMDDateUtils.getYearSharedByTwoDates(aPlanerModifyAusnahmegenehmigungITO.getModellSetVon(), aPlanerModifyAusnahmegenehmigungITO.getModellSetBis());
		this.getFbcVfwPlanerFacade(year).modifyPlanerAusnahmegenehmigung(aPlanerModifyAusnahmegenehmigungITO);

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
				this.getLatestFbcVfwPlanerFacade().viewPlanerAusnahmegenehmigung(aIdAusnahmegenehmigung);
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

		int year = BCsHMDDateUtils.getYearSharedByTwoDates(aPlanerAusnahmegenehmigungITO.getModellSetVon(), aPlanerAusnahmegenehmigungITO.getModellSetBis());
		this.getFbcVfwPlanerFacade(year).createPlanerAusnahmegenehmigung(aPlanerAusnahmegenehmigungITO);
	}

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) throws Exception {

		BCiPortletBasicInfoOTO portletBasicInfo = this.fbcVfwPlanerPortletFacade.getPortletBasicInfo();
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

		BCiOutputDataObject portletData = this.fbcVfwPlanerPortletFacade.getPortletData(aPortletRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}
}