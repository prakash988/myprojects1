package com.bcpraha.prj.hdsm.pl.controller.meinefzg;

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
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnMeineFzgGridViewType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.meinefzg.BCiMeineFzgFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerShortInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgBrowseOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.meinefzg.BCiMeineFzgPortletDataOTO;

/**
 * <p>
 * Title: {@link BCcMeineFzgJsonController}
 * </p>
 * <p>
 * Description: This controller returns data for MeineFahrzeug
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author solan
 * @date 30-Oct-19 15:06
 */
@Controller
@RequestMapping(value = "/meineFzg")
public class BCcMeineFzgJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiMeineFzgFacade meineFzgFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read browse
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMeineFzgBrowse" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void readMeineFzgBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter, BindingResult aBindingResult) {
		BCiMeineFzgBrowseOTO haendlerBrowseView = this.meineFzgFacade.getBrowseData(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, haendlerBrowseView);
	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aFilteringEntity filteringEntity filter enity
	 * @param aFilterValue filter value
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMeineFzgBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@RequestParam(value = "filteringEntity", required = false) BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "filterValue", required = false) String aFilterValue,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCnMeineFzgGridViewType viewType = BCnMeineFzgGridViewType.valueOf(aConfigCode);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);
		meineFzgFacade.modifyMeineFzgGridConfiguration(viewType, configuration, aFilteringEntity, aFilterValue);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read meineFzg data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readMeineFzgBrowseExport" + EXTENSION_TYPE, method = RequestMethod.POST)
	public void readMeineFzgBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.meineFzgFacade.getMeineFzgBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read Region List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseRegion" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseRegionList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> regionList = this.meineFzgFacade.getPossibleTextValuesForRegion();
		getJsonSerializer().fillConvertedList(aModelMap, regionList);
	}

	/**
	 * Read Distrikt List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseDistrict" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDistriktList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> distriktList = this.meineFzgFacade.getPossibleTextValuesForDistrict();
		getJsonSerializer().fillConvertedList(aModelMap, distriktList);
	}

	/**
	 * Read Modellgruppe List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseModellgruppe" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseModellgruppeList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> modellgruppeList = this.meineFzgFacade.getPossibleTextValuesForModellGruppe();
		getJsonSerializer().fillConvertedList(aModelMap, modellgruppeList);
	}

	/**
	 * Read Modell List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseModell" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseModellList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> modellList = this.meineFzgFacade.getPossibleTextValuesForModellName();
		getJsonSerializer().fillConvertedList(aModelMap, modellList);
	}

	/**
	 * Read Auftragsart List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseAuftragsart" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseAuftragsartList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> auftragsartList = this.meineFzgFacade.getPossibleTextValuesForAuftragsart();
		getJsonSerializer().fillConvertedList(aModelMap, auftragsartList);
	}

	/**
	 * Read StatusBestellung List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseStatusBestellung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseStatusBestellungList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> statusBestellungList = this.meineFzgFacade.getPossibleTextValuesForBestellungStatus();
		getJsonSerializer().fillConvertedList(aModelMap, statusBestellungList);
	}
	/**
	 * Read VerkaufsTypeCode List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseVerkaufsTypCode" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseVerkaufsTypCodeList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> verkaufsTypCodeList = this.meineFzgFacade.getPossibleTextValuesForVerkaufstypCode();
		getJsonSerializer().fillConvertedList(aModelMap, verkaufsTypCodeList);
	}

	/**
	 * Read VerkaufsType List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseVerkaufsTyp" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseVerkaufsTypList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> verkaufsTypList = this.meineFzgFacade.getPossibleTextValuesForVerkaufstyp();
		getJsonSerializer().fillConvertedList(aModelMap, verkaufsTypList);
	}

	/**
	 * Read EndKundenVerkaufsTypeCode List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseEndKundenVerkaufsTypCode" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseEndKundenVerkaufsTypCodeList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> endKundenVerkaufsTypCodeList = this.meineFzgFacade.getPossibleTextValuesForEndkundeVerkaufstypCode();
		getJsonSerializer().fillConvertedList(aModelMap, endKundenVerkaufsTypCodeList);
	}

	/**
	 * Read KundenVertragsart List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseKundenVertragsart" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readMeineFzgBrowseKundenVertragsart(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> kundenVertragsartList = this.meineFzgFacade.getPossibleTextValuesForKundenvertragsart();
		getJsonSerializer().fillConvertedList(aModelMap, kundenVertragsartList);
	}

	/**
	 * Read EndKundenVerkaufsType List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseEndKundenVerkaufsTyp" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseEndKundenVerkaufsTypList(ModelMap aModelMap)
	{
		List<BCiCommonString4ComboOTO> endKundenVerkaufsTypList = this.meineFzgFacade.getPossibleTextValuesForEndkundeVerkaufstyp();
		getJsonSerializer().fillConvertedList(aModelMap, endKundenVerkaufsTypList);
	}

	/**
	 * Read Phase bestellung List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowsePhaseBestellung" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowsePhaseBestellungList(ModelMap aModelMap)
	{
		List<BCiKeyValueOTO<String, String>> phaseBestellungList = this.meineFzgFacade.getPossibleValuesForBestellungPhase();
		getJsonSerializer().fillConvertedList(aModelMap, phaseBestellungList);
	}

	/**
	 * Read Standtage-Klasse List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseStandtageKlasse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseStandtageKlasseList(ModelMap aModelMap)
	{
		List<BCiKeyValueOTO<String, String>> standtageKlasseList = this.meineFzgFacade.getPossibleValuesForStandtageKlasseSeitFaktura();
		getJsonSerializer().fillConvertedList(aModelMap, standtageKlasseList);
	}

	/**
	 * Read Altersklasse List for browse filter.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readMeineFzgBrowseAltersklasse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseAltersklasseList(ModelMap aModelMap)
	{
		List<BCiKeyValueOTO<String, String>> altersklasseList = this.meineFzgFacade.getPossibleValuesForAlterKlasseSeitHaendlerZulassung();
		getJsonSerializer().fillConvertedList(aModelMap, altersklasseList);
	}

	// Meine Fahrzeuge portlet

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) {
		BCiMeineFzgPortletBasicInfoOTO portletBasicInfo = this.meineFzgFacade.getPortletBasicInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * get portlet data
	 *
	 * @param aModelMap map with output data
	 * @param aFilteringEntity Entity of cOption
	 * @param aSecondComponentValue string value of dOption
	 */
	@RequestMapping(value = "/readPortletData" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletData(
			ModelMap aModelMap,
			@RequestParam(value = "cOption") BCnMeineFzgPortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "dOption") String aSecondComponentValue) {
		BCiMeineFzgPortletDataOTO portletData = this.meineFzgFacade.getPortletData(aFilteringEntity, aSecondComponentValue);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Gets districts
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readDistrikte" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readDistrikte(ModelMap aModelMap) {
		List<BCiDistriktOTO> distrikteList = this.meineFzgFacade.getDistriktList();
		getJsonSerializer().fillConvertedList(aModelMap, distrikteList);
	}

	/**
	 * Gets regions
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRegionen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readRegionen(ModelMap aModelMap) {
		List<BCiRegionOTO> regionenList = this.meineFzgFacade.getRegionList();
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
			@RequestParam(value = "cOption") BCnMeineFzgPortletFilteringEntity aFilteringEntity) {
		List<BCiHaendlerShortInfoOTO> haendlerList = this.meineFzgFacade.getHaendlerListByCriteria(aStringHaendler, aFilteringEntity);
		getJsonSerializer().fillConvertedList(aModelMap, haendlerList);
	}
}
