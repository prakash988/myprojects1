package com.bcpraha.prj.hdsm.pl.controller.anfrage;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageAnlassGridViewType;

import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.anfrage.BCiAnfrageAnlassFacade;
import com.bcpraha.prj.hdsm.bl.facade.anfrage.BCiAnfrageFacade;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

import java.util.List;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassJsonController}
 * </p>
 * <p>
 * Description: Anfrage Anlass Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 14:19
 */
@Controller
@RequestMapping(value = "anfrageanlass")
public class BCcAnfrageAnlassJsonController extends BCcAbstractJsonController {
	protected static final String EXTENSION_TYPE = ".json";

	@Autowired
	private BCiAnfrageAnlassFacade anfrageAnlassFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;
	@Autowired
	private BCiAnfrageFacade anfrageFacade;

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aConfigCode grid configuration code
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readAnfrageAnlassBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageAnlassBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) throws Exception {

		BCnAnfrageAnlassGridViewType viewType = BCnAnfrageAnlassGridViewType.valueOf(aConfigCode);
		//viewType = anfrageAnlassFacade.modifyViewType(viewType);
		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read browse
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/readAnfrageAnlassBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageAnlassBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter) {
		BCiAnfrageAnlassBrowseViewOTO anfrageAnlassBrowseView = this.anfrageAnlassFacade.getBrowseData(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, anfrageAnlassBrowseView);
	}

	/**
	 * Function for update Geprüft of Anfrage anlass
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 */
	@RequestMapping(value = "/updateGeprueft" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updateGeprueft(ModelMap aModelMap, @Valid BCcgdAnfrageAnlassGeprueftUpdateRequestITO aRequest) {
		anfrageAnlassFacade.updateGeprueftForAnfrageAnlass(aRequest);
	}

	/**
	 * Get list of Anfrage types
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readAnfrageTypCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageTypCombo(ModelMap aModelMap) throws Exception {
		List<BCiCommonString4ComboOTO> resultDataList = this.anfrageAnlassFacade.getAnfrageTypList4Combo();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

    /**
     * Read AnfrageAnlass data export.
     *
     * @param aModelMap map with output data
     * @param aDataFilter filter with given fields
     * @param aBindingResult result of the validation process
     * @throws Exception exception
     */
    @RequestMapping(value = "/readAnfrageAnlassBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
    public void readAnfrageAnlassBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult)
        throws Exception {

        String processId = this.anfrageAnlassFacade.getAnfrageAnlassBrowseExportAsyncProcess(aDataFilter);
        getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
    }

	/**
	 * Function for deleting Anfrage anlass detail
	 *
	 * @param aRequest requested object
	 */
	@RequestMapping(value = "/deleteAnfrageAnlassDetail" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void deleteAnfrageAnlassDetail(
			ModelMap aModelMap,
			@Valid BCcgdAnfrageAnlassDeleteRequestITO aRequest,
			BindingResult aBindingResult) {
		anfrageAnlassFacade.deleteAnfrageAnlass(aRequest);
	}

	/**
	 * Get full info for Anfrage anlass detail..
	 *
	 * @param aModelMap map with output data
	 * @param aIdAnfrageAnlass ID of Anfrage anlass
	 */
	@RequestMapping(value = "/readFullInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readFullInfo(ModelMap aModelMap, @RequestParam("idAnfrageAnlass") Long aIdAnfrageAnlass) {
		BCiAnfrageAnlassInfoOTO anfrageTypFullInfo = anfrageAnlassFacade.getAnfrageAnlassBasicInfo(aIdAnfrageAnlass);
		getJsonSerializer().fillConvertedObject(aModelMap, anfrageTypFullInfo);
	}

	/**
	 * Get AnfrageAnlass template (new or copy)
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAnfrageAnlassTemplate" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAnfrageAnlassTemplate(
			ModelMap aModelMap,
			@Valid BCcgdAnfrageAnlassTemplateRequestITO aRequest,
			BindingResult aBindingResult) {
		BCiAnfrageAnlassInfoOTO anfrageTypAnlassItem = anfrageAnlassFacade.getAnfrageAnlassTemplateForNew(aRequest);
		getJsonSerializer().fillConvertedObject(aModelMap, anfrageTypAnlassItem);
	}

	/**
	 * Function for inserting Anfrage anlass detail
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/insertAnfrageAnlassDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void insertAnfrageAnlassDetail(ModelMap aModelMap, @Valid BCcgdAnfrageAnlassInfoITO aRequest, BindingResult aBindingResult) {
		Long id = anfrageAnlassFacade.insertAnfrageAnlass(aRequest);
		getJsonSerializer().fillConvertedIdentifier(aModelMap, id);
	}

	/**
	 * Get list of user groups to be selected as Einzelfreigabe role
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBenutzerRolleList4EinzelfreigabeCombo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenutzerRolleList4EinzelfreigabeCombo(
			ModelMap aModelMap) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageAnlassFacade.getBenutzerRolleList4EinzelfreigabeCombo();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of localized items for combobox Sichtbarkeit
	 *
	 * @param aModelMap map with output data
	 * @throws Exception exception
	 */
	@RequestMapping(value = "/readSichtbarkeitCombo" + EXTENSION_TYPE, method
			= RequestMethod.GET)
	public void readSichtbarkeitCombo(ModelMap aModelMap) throws Exception {
		List<BCiLocalizedEnumOTO> resultDataList =
				anfrageAnlassFacade.getSichtbarkeitList();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	;

	/**
	 * Get list of user roles for the combobox "Zustaendigkeit fuer status Freigegeben"
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBenutzerGrpList4ZustaendigkeitCombo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenutzerGrpList4ZustaendigkeitCombo(
			ModelMap aModelMap) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageAnlassFacade.getBenutzerRolleList4ZustaendigkeitCombo();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of user roles for the tagfield "Erstellung"
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBenutzerRolleList4ErstellungCombo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenutzerRolleList4ErstellungCombo(
			ModelMap aModelMap) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageAnlassFacade.getBenutzerRolleList4ErstellungCombo();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of user roles for the tagfield "Bearbeitung"
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBenutzerRolleList4BearbeitungCombo" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readBenutzerRolleList4BearbeitungCombo(
			ModelMap aModelMap) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageAnlassFacade.getBenutzerRolleList4BearbeitungCombo();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Function for updating Anfrage anlass detail
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateAnfrageAnlassDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateAnfrageAnlassDetail(ModelMap aModelMap, @Valid BCcgdAnfrageAnlassInfoITO aRequest, BindingResult aBindingResult) {
		anfrageAnlassFacade.updateAnfrageAnlass(aRequest);
	}


}
