package com.bcpraha.prj.hdsm.pl.controller.vfwPlaner;

import static com.bcpraha.common.util.common.BCsExceptionFactory.illegalStateException;

import java.util.Calendar;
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
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnVfwPlanerGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerJahresReportFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCiAbstractLwPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFillialenPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiAbstractVfwPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerBrowseFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerPortletFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2021.BCiVfwPlaner2021Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2022.BCiVfwPlaner2022Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2023.BCiVfwPlaner2023Facade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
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
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCcgdVfwAnfrageComboRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwAnfrageComboRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse.BCiVfwPlanerBrowseViewOTO;

/**
 * Description: This controller returns any data appointed in the Vfw-Planer context.
 *
 * @author vladislav.kostka
 * @date 05.03.2019
 */
@Controller
@RequestMapping(value = "/vfwPlaner")
public class BCcVfwPlanerJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiVfwPlaner2019Facade vfwPlaner2019Facade;

	@Autowired
	private BCiVfwPlaner2020Facade vfwPlaner2020Facade;

	@Autowired
	private BCiVfwPlaner2021Facade vfwPlaner2021Facade;

	@Autowired
	private BCiVfwPlaner2022Facade vfwPlaner2022Facade;

	@Autowired
	private BCiVfwPlaner2023Facade vfwPlaner2023Facade;

	@Autowired
	private BCiVfwPlanerBrowseFacade vfwPlanerBrowseFacade;

	@Autowired
	private BCiVfwPlanerPortletFacade vfwPlanerPortletFacade;

	@Autowired
	private BCiPlanerJahresReportFacade planerJahresReportFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;


	private BCiAbstractVfwPlanerFacade getLatestVfwPlanerFacade() {
		return vfwPlaner2023Facade;
	}

	private BCiAbstractVfwPlanerFacade getVfwPlanerFacade(Integer aJahr) {
		switch (aJahr) {
		case 2019:
			return vfwPlaner2019Facade;
		case 2020:
			return vfwPlaner2020Facade;
		case 2021:
			return vfwPlaner2021Facade;
		case 2022:
			return vfwPlaner2022Facade;
		case 2023:
			return vfwPlaner2023Facade;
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

		BCiVfwPlanerBrowseViewOTO vfwPlanerBrowseView = this.vfwPlanerBrowseFacade.getPlanerBrowseView(aDataFilter);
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

		BCnVfwPlanerGridViewType viewType = BCnVfwPlanerGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		vfwPlanerBrowseFacade.modifyPlanerGridConfiguration(viewType, configuration);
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

		String processId = this.vfwPlanerBrowseFacade.getPlanerBrowseExportAsyncProcess(aDataFilter);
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

		String processId = getVfwPlanerFacade(aJahr).createVfwPlanerReportAsync(aJahr);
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

		List<Integer> yearList = vfwPlanerBrowseFacade.getSupportedJahreOfVfwReport();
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

		List<Integer> yearList = vfwPlanerBrowseFacade.getSupportedJahreOfJahresreport();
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
		List<BCiKeyValueOTO<Long, String>> availableDealersList = this.getLatestVfwPlanerFacade().getHaendlerArtList();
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

		BCiPlanerBasicInfoOTO basicInfo = getVfwPlanerFacade(aRequest.getJahr()).getPlanerBasicInfo(aRequest);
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
		List<Integer> supportedJahre = this.getLatestVfwPlanerFacade().getSupportedJahre();
		getJsonSerializer().fillConvertedList(aModelMap, supportedJahre);
	}

	/**
	 * get default jahr for planner
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/getDefaultJahr" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getDefaultJahr(ModelMap aModelMap) {
		Integer jahr = this.getLatestVfwPlanerFacade().getDefaultJahr();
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

		BCiPlanerResultOTO schedulerData = getVfwPlanerFacade(aPlanerRequest.getJahr()).getPlanerData(aPlanerRequest);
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
		this.getVfwPlanerFacade(aPlanerModifyJvzITO.getJahr()).modifyPlanerJvzEinstufung(aPlanerModifyJvzITO);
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
		List<BCiPlanerJvzEinstufungHistorieOTO> JVZHistorie = this.getVfwPlanerFacade(aPlanerRequest.getJahr()).getPlanerJvzEinstufungHistorie(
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
		case 2019:
			BCiPlanerAusnahmegenehmigungStichtagmessungOTO stichtagmessung2019
					= this.vfwPlaner2019Facade.getAllowedStichtagmessungForAusnahmegenehmigung(
					aPlanerRequest.getIdHaendler(),
					aPlanerRequest.getJahr(),
					aIdStichtagmessungToInclude);

			getJsonSerializer().fillConvertedBasicData(aModelMap, stichtagmessung2019);
			break;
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
				this.getVfwPlanerFacade(aPlanerRequest.getJahr()).getAllowedStichtagmessungForAusnahmegenehmigung(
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
		this.getVfwPlanerFacade(year).modifyPlanerAusnahmegenehmigung(aPlanerModifyAusnahmegenehmigungITO);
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
				this.getLatestVfwPlanerFacade().viewPlanerAusnahmegenehmigung(aIdAusnahmegenehmigung);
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
		this.getVfwPlanerFacade(year).createPlanerAusnahmegenehmigung(aPlanerAusnahmegenehmigungITO);
	}

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) throws Exception {

		BCiPortletBasicInfoOTO portletBasicInfo = this.vfwPlanerPortletFacade.getPortletBasicInfo();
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

		BCiOutputDataObject portletData = this.vfwPlanerPortletFacade.getPortletData(aPortletRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Get list of Kulanzen for combobox in VFW exception dlg.
	 *
	 * @param aModelMap model map to fill in
	 * @param aRequestData data for getting list
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readKulanzCombo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readKulanzCombo(ModelMap aModelMap, @Valid BCcgdVfwAnfrageComboRequestITO aRequestData, BindingResult aBindingResult) {

		List<BCiCommonLongAndStringOTO> resultData;

		switch (aRequestData.getJahr()) {
		case 2023:
			resultData = vfwPlaner2023Facade.getAnfrageList4Ausnahmegenehmigung(aRequestData);
			break;
		default:
			throw illegalStateException("Unsupported state.", null);
		}
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Get list of Kulanzen for combobox in VFW exception dlg.
	 *
	 * @param aModelMap model map to fill in
	 */
	@RequestMapping(value = "/readModelSetCombo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readModelSetCombo(ModelMap aModelMap, @RequestParam(value = "idAnfrage") Long aIdAnfrage) {

		List<BCiCommonLongAndStringOTO> resultData;

		resultData = vfwPlaner2023Facade.getModelSetListForAnfrage(aIdAnfrage);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}
}