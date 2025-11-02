package com.bcpraha.prj.hdsm.pl.controller.retailforecasting;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;

import com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank.BCiKundenauftragsbankFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMonat;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCiRFLimitZielFacade;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCiRFVertriebKanaleFacade;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCiRetailForecastFacade;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCiRetailForecastPortletFacade;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdCreateStichtagITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastChangeStatusParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastErfassungITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastErfassungParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdForecastUebersichtParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdRFLimitAndZielITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdRFLimitAndZielParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalCopyParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdVertriebKanalListParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastErfassungOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletGraphBarItemOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiRFLimitAndZielOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiRFLimitAndZielParamsOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiStichtagPortletOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalFilterDataOTO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiVertriebKanalOTO;

/**
 * Description: This controller returns any data appointed in retail forecasting
 *
 * @author Jakub Moravec
 * @date 13.03.2019
 */
@Controller
@RequestMapping(value = "/retailforecasting")
public class BCcRetailForecastingJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiRetailForecastFacade retailForecastFacade;

	@Autowired
	private BCiKundenauftragsbankFacade kundenauftragsbankFacade;

	@Autowired
	private BCiRetailForecastPortletFacade retailForecastPortletFacade;

	@Autowired
	private BCiRFLimitZielFacade rfLimitZieleFacade;

	@Autowired
	private BCiRFVertriebKanaleFacade rfVertriebKanaleFacade;

	// ========== Retail-Forecasting ÜBERSICHT ==========

	/**
	 * Gets Übersicht default filter data
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readUbersichtFilterData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readUbersichtFilterData(ModelMap aModelMap) {
		BCiForecastFilterDataOTO processId = retailForecastFacade.getDefaultForecastFilterData();
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets year data for filter combo
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readStichtagYears4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStichtagYears4Combo(ModelMap aModelMap) {
		List<Integer> monthList = retailForecastFacade.getStichtagYearsList4Combo();
		getJsonSerializer().fillConvertedObject(aModelMap, monthList);
	}

	/**
	 * Gets Stichtag data for filter combo
	 *
	 * @param aModelMap map with output data
	 * @param aJahr     year
	 */
	@RequestMapping(value = "/readStichtagForYear4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStichtagForYear4Combo(ModelMap aModelMap, @RequestParam(value = "jahr") Integer aJahr) {
		List<BCiCommonLongAndStringOTO> monthList = retailForecastFacade.getStichtagForYearList4Combo(aJahr);
		getJsonSerializer().fillConvertedObject(aModelMap, monthList);
	}

	/**
	 * Gets Übersicht data
	 *
	 * @param aModelMap map with output data
	 * @param aRequest  request from PL
	 */
	@RequestMapping(value = "/readForecastUbersicht" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readForecastUbersicht(ModelMap aModelMap, @Valid BCcgdForecastUebersichtParamsITO aRequest) {
		BCiForecastOTO processId = retailForecastFacade.getForecastUebersicht(aRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Read Uebersicht data report.
	 *
	 * @param aModelMap   map with output data
	 * @param aStichTagId idStichtag
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readUebersichtReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readUebersichtReport(
			ModelMap aModelMap,
			@RequestParam(value = "stichTagId", required = true) Long aStichTagId)
			throws Exception {
		String processId = retailForecastFacade.createRFUebersichtReportAsync(aStichTagId);
		//String processId = kundenauftragsbankFacade.createKundenauftragsbankReportAsync(new Date(2022,10,8));
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// ========== Retail-Forecasting ERFASSUNG ==========

	/**
	 * Gets District data for filter combo
	 *
	 * @param aModelMap map with output data;
	 * @param aStichtag Stichtag id
	 */
	@RequestMapping(value = "/readDistrictForStichtag4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStichtagForYear4Combo(ModelMap aModelMap, @RequestParam(value = "stichtag") Long aStichtag) {
		List<BCiCommonLongAndStringOTO> monthList = retailForecastFacade.getDistriktForStichtagList4Combo(aStichtag);
		getJsonSerializer().fillConvertedObject(aModelMap, monthList);
	}

	/**
	 * Gets Erfassung data
	 *
	 * @param aModelMap map with output data
	 * @param aRequest  request from PL
	 */
	@RequestMapping(value = "/readForecastErfassung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readForecastErfassung(ModelMap aModelMap, @Valid BCcgdForecastErfassungParamsITO aRequest) {
		BCiForecastErfassungOTO processId = retailForecastFacade.getForecastErfassung(aRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Updates Erfassung data
	 *
	 * @param aModelMap map with output data
	 * @param aRequest  request from PL
	 */
	@RequestMapping(value = "/updateForecastErfassung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void updateForecastErfassung(ModelMap aModelMap, @Valid BCcgdForecastErfassungITO aRequest) {
		retailForecastFacade.modifyForecastErfassung(aRequest);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/abgabeDLV" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void abgabeDLV(
			ModelMap aModelMap,
			@Valid BCcgdForecastChangeStatusParamsITO aParams) throws Exception {
		retailForecastFacade.abgabeDLV(aParams);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/zurueckDLV" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void zurueckDLV(
			ModelMap aModelMap,
			@Valid BCcgdForecastChangeStatusParamsITO aParams) throws Exception {
		retailForecastFacade.zurueckDLV(aParams);
	}

	/**
	 * Changes stichtags status for the single distrikt
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/abgabeRL" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void abgabeRL(
			ModelMap aModelMap,
			@Valid BCcgdForecastChangeStatusParamsITO aParams) throws Exception {
		retailForecastFacade.abgabeRL(aParams);
	}

	/**
	 * Changes stichtags status for the whole region
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/abgabeRLRegion" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void abgabeRLRegion(
			ModelMap aModelMap,
			@Valid BCcgdForecastChangeStatusParamsITO aParams) throws Exception {
		retailForecastFacade.abgabeRLRegion(aParams);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/zurueckRL" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void zurueckRL(
			ModelMap aModelMap,
			@Valid BCcgdForecastChangeStatusParamsITO aParams) throws Exception {
		retailForecastFacade.zurueckRL(aParams);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/abschliessenErfassung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void abschliessenErfassung(
			ModelMap aModelMap,
			@Valid BCcgdForecastChangeStatusParamsITO aParams) throws Exception {
		retailForecastFacade.abschliessenDistrikt(aParams);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap   map with output data
	 * @param aStichTagId id stichtag
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/abschliessenAll" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void abschliessenAll(
			ModelMap aModelMap,
			@RequestParam(value = "stichTagId", required = true) Long aStichTagId) throws Exception {
		retailForecastFacade.abschliessenAll(aStichTagId);
	}

	/**
	 * Read Erfassung data report.
	 *
	 * @param aModelMap   map with output data
	 * @param aStichTagId idStichtag
	 * @param aDistrikt   distrikt
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readErfassungReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readErfassungReport(
			ModelMap aModelMap,
			@RequestParam(value = "stichTagId", required = true) Long aStichTagId,
			@RequestParam(value = "distrikt", required = true) Long aDistrikt)
			throws Exception {
		String processId = retailForecastFacade.createRFErfasssungReportAsync(aStichTagId, aDistrikt);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// ========== Retail-Forecasting VERTRIEB Kanal ==========

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aJahr     year
	 * @param aMonat    month
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readVertriebKanalList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readVertriebKanalList(
			ModelMap aModelMap,
			@RequestParam(value = "jahr") Integer aJahr,
			@RequestParam(value = "monat") BCnMonat aMonat) throws Exception {

		BCcgdVertriebKanalListParamsITO aParams = new BCcgdVertriebKanalListParamsITO();
		aParams.setMonat(aMonat);
		aParams.setYear(aJahr);
		BCiVertriebKanalOTO processId = rfVertriebKanaleFacade.getVertriebKanalList(aParams);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readDefaultVertriebKanalFilterData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readVertriebKanalFilterData(ModelMap aModelMap) throws Exception {
		BCiVertriebKanalFilterDataOTO processId = rfVertriebKanaleFacade.getDefaultVertriebKanalFilterData();
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aJahr     year
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readModelSetListForRetailForecasting4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readModelSetListForRetailForecasting4Combo(
			ModelMap aModelMap,
			@RequestParam(value = "jahr") Integer aJahr) throws Exception {
		List<BCiCommonLongAndStringOTO> modelSetList = rfVertriebKanaleFacade.getModelSetList4Combo(aJahr);
		getJsonSerializer().fillConvertedObject(aModelMap, modelSetList);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readVertriebKanalFilterDataYear4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readVertriebKanalFilterDataYear4Combo(ModelMap aModelMap) throws Exception {
		List<Integer> modelSetList = rfVertriebKanaleFacade.getFilterDataYearList4Combo();
		getJsonSerializer().fillConvertedObject(aModelMap, modelSetList);
	}

	/**
	 * Gets data for Month list in kanale kopieren
	 *
	 * @param aModelMap map with output data
	 * @param aMonth    month
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readVertriebKanalCopyMonthList4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readVertriebKanalCopyMonthList4Combo(
			ModelMap aModelMap,
			@RequestParam(value = "month") BCnMonat aMonth) throws Exception {
		List<BCnMonat> modelSetList = rfVertriebKanaleFacade.getVertriebKanalCopyMonthList4Combo(aMonth);
		getJsonSerializer().fillConvertedObject(aModelMap, modelSetList);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aParams   copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/copyVertriebKanalList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void copyVertriebKanalList(
			ModelMap aModelMap,
			@Valid BCcgdVertriebKanalCopyParamsITO aParams) throws Exception {
		rfVertriebKanaleFacade.copyVertriebKanalList(aParams);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @param aData     copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/modifyVertriebKanalList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyVertriebKanalList(
			ModelMap aModelMap,
			@Valid BCcgdVertriebKanalITO aData) throws Exception {
		rfVertriebKanaleFacade.modifyVertriebKanalList(aData);
	}

	// ========== Retail-Forecasting LIMITS/ZIELE ==========

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readDefaultRFLimitAndZielFilterData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readDefaultRFLimitAndZielFilterData(ModelMap aModelMap) throws Exception {
		BCiRFLimitAndZielParamsOTO processId = rfLimitZieleFacade.getDefaultRFLimitAndZielParams();
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Gets limits and ziele detail data
	 *
	 * @param aModelMap map with output data
	 * @param aParams   parameters
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readRFLimitDistriktZiel" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readRFLimitDistriktZiel(
			ModelMap aModelMap,
			@Valid BCcgdRFLimitAndZielParamsITO aParams) throws Exception {
		BCiRFLimitAndZielOTO processId = rfLimitZieleFacade.getRFLimitAndZiel(aParams);
		getJsonSerializer().fillConvertedBasicData(aModelMap, processId);
	}

	/**
	 * Read LimitsZiele data report.
	 *
	 * @param aModelMap map with output data
	 * @param aJahr     year for report data
	 * @param aMonat    month for report data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readLimitsZieleReport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readLimitsZieleReport(
			ModelMap aModelMap,
			@RequestParam(value = "jahr", required = true) Integer aJahr,
			@RequestParam(value = "monat", required = true) BCnMonat aMonat)
			throws Exception {
		String processId = rfLimitZieleFacade.createRFLimitZielReportAsync(aJahr, aMonat);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readLimitZielDataYear4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readLimitZielDataYear4Combo(ModelMap aModelMap) throws Exception {
		List<Integer> yearList = rfLimitZieleFacade.getLimitZielFilterDataYearList4Combo();
		getJsonSerializer().fillConvertedObject(aModelMap, yearList);
	}

	/**
	 * Gets haendler detail data
	 *
	 * @param aModelMap      map with output data
	 * @param aItemToProcess copy params
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/modifyRFLimitZielList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyRFLimitZielList(
			ModelMap aModelMap,
			@Valid BCcgdRFLimitAndZielITO aItemToProcess) throws Exception {
		rfLimitZieleFacade.modifyRFLimitZielList(aItemToProcess);
	}

	/**
	 * Create stichtag
	 *
	 * @param aModelMap map with output data
	 * @param aStichtag datumGeplant
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/createStichtag" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void createStichtag(
			ModelMap aModelMap,
			@Valid BCcgdCreateStichtagITO aStichtag) throws Exception {
		retailForecastFacade.createStichtag(aStichtag);
	}

	@RequestMapping(value = "/getAlleStichtage" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getAlleStichtage(
			ModelMap aModelMap) throws Exception {
		List<BCiStichtagPortletOTO> result = retailForecastPortletFacade.getAlleStichtageList();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	@RequestMapping(value = "/distriktForStichtagList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void distriktForStichtagList(
			ModelMap aModelMap,
			@Valid Long aIdStichtag) throws Exception {
		List<BCiCommonLongAndStringOTO> result = retailForecastPortletFacade.getDistriktForStichtagList(aIdStichtag);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	@RequestMapping(value = "/getGeoTypeList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getGeoTypeList(
			ModelMap aModelMap) throws Exception {
		List<BCnForecastGeoTyp> result = retailForecastPortletFacade.getGeoTypeList();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	@RequestMapping(value = "/getRegionList" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getRegionList(
			ModelMap aModelMap) throws Exception {
		List<BCiCommonLongAndStringOTO> result = retailForecastPortletFacade.getRegionList();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	@RequestMapping(value = "/getBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getBasicInfo(
			ModelMap aModelMap) throws Exception {
		BCiPortletForecastBasicInfoOTO result = retailForecastPortletFacade.getBasicInfo();
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}

	@RequestMapping(value = "/getGraphBarData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void getGraphBarData(
			ModelMap aModelMap,
			@Valid BCcgdPortletForecastGraphParamsITO aParams
	) throws Exception {
		List<BCiPortletGraphBarItemOTO> result = retailForecastPortletFacade.getGraphBarList(aParams);
		getJsonSerializer().fillConvertedObject(aModelMap, result);
	}
}