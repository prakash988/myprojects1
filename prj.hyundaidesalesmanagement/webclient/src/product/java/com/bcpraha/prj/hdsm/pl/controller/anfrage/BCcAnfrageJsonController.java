package com.bcpraha.prj.hdsm.pl.controller.anfrage;
import java.util.List;
import javax.validation.Valid;

import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;
import com.bcpraha.prj.hdsm.common.to.anfrage.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnMeineAnfragePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnAnfrageGridViewType;
import com.bcpraha.prj.hdsm.bl.common.grid.BCnKulanzquoteGridViewType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.hdsm.bl.facade.anfrage.BCiAnfrageFacade;
import com.bcpraha.prj.hdsm.bl.facade.haendler.BCiHaendlerFacade;
import com.bcpraha.prj.hdsm.common.to.admin.BCiDistriktOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCiRegionOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCcgdCommentRestrictEmpfaengerRequestITO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonEmpfaengerItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcAnfrageJsonController}
 * </p>
 * <p>
 * Description:AnfrageJsonController
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 17:18
 */
@Controller
@RequestMapping(value = "anfrage")
public class BCcAnfrageJsonController extends BCcAbstractJsonController {
	/**
	 * The constant EXTENSION_TYPE.
	 */
	protected static final String EXTENSION_TYPE = ".json";

	@Autowired
	private BCiAnfrageFacade anfrageFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	@Autowired
	private BCiHaendlerFacade haendlerFacade;

	/**
	 * Read Kulanzquote browse default grid configuration.
	 *
	 * @param aModelMap the  model map
	 * @param aConfigCode the config code
	 * @param aDataFilter the  data filter
	 * @param aBindingResult the  binding result
	 */
	@RequestMapping(value = "/readKulanzquoteBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKulanzquoteBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnKulanzquoteGridViewType viewType = BCnKulanzquoteGridViewType.valueOf(aConfigCode);

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 *  Gets Kulanz quote data
	 *
	 * @param aModelMap map with output data
	 * @param aJahr  Jahr data
	 * @param aDataFilter the  data filter
	 */
	@RequestMapping(value = "/readKulanzquoteBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKulanzquoteBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "jahr", required = true) Integer aJahr,
			@Valid BCcgdHdsmDataFilterITO aDataFilter) {
		BCiKulanzquoteBrowseViewOTO kulanzquoteBrowseView = this.anfrageFacade.getKulanzquoteBrowseData(aDataFilter, aJahr);
		getJsonSerializer().fillConvertedBasicData(aModelMap, kulanzquoteBrowseView);
	}

	/**
	 * Gets available haendlers
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBrowseDealers" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBrowseDealers(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<Long, String>> availableDealersList = this.haendlerFacade.getHaendlerArtList();
		getJsonSerializer().fillConvertedList(aModelMap, availableDealersList);
	}

	/**
	 * Read anfrage browse default grid configuration.
	 *
	 * @param aModelMap the  model map
	 * @param aConfigCode the config code
	 * @param aDataFilter the  data filter
	 * @param aBindingResult the  binding result
	 */
	@RequestMapping(value = "/readAnfrageBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "gridConfigCode", required = false) String aConfigCode,
			@RequestParam(value = "filteringEntity") BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "filterValue") String aFilterValue,
			@Valid BCcgdHdsmDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnAnfrageGridViewType viewType = BCnAnfrageGridViewType.valueOf(aConfigCode);

		BCiGridConfigurationOTO configuration = this.configurationManager.loadSimpleConfiguration(viewType);

		anfrageFacade.modifyAnfrageGridConfiguration(viewType,aFilteringEntity,aFilterValue, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read Anfrage data.
	 *
	 * @param aModelMap  map with output data
	 * @param aDataFilter filter with given fields
	 */
	@RequestMapping(value = "/readAnfrageBrowse" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageBrowse(ModelMap aModelMap, @Valid BCcgdHdsmDataFilterITO aDataFilter) {
		BCiAnfrageBrowseViewOTO anfrageBrowseView = this.anfrageFacade.getBrowseData(aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, anfrageBrowseView);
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
			@RequestParam(value = "cOption") BCnMeineAnfragePortletFilteringEntity aFilteringEntity,
			@RequestParam(value = "dOption") String aSecondComponentValue) {
		BCiMeineAnfragePortletDataOTO portletData = this.anfrageFacade.getPortletData(aFilteringEntity, aSecondComponentValue);
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletData);
	}

	/**
	 * Read Anfrage data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAnfrageBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageBrowseExport(ModelMap aModelMap, @Valid BCcgdHdsmExportDataFilterITO aDataFilter, BindingResult aBindingResult) {

		String processId = this.anfrageFacade.getAnfrageBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read KulanzQuote data export.
	 *
	 * @param aModelMap map with output data
	 * @param aJahr jahr filtering field
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readKulanzquoteBrowseExport" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKulanzquoteBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "jahr", required = true) Integer aJahr,
			@Valid BCcgdHdsmExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		String processId = this.anfrageFacade.getKulanzquoteBrowseExportAsyncProcess(aDataFilter, aJahr);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Get list of Anfrage types
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAnfrageTypCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageTypCombo(ModelMap aModelMap) {
		List<BCiCommonString4ComboOTO> resultDataList = this.anfrageFacade.getAnfrageTypList4Combo();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of localized items for combobox Zust�ndig in Browse grid
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readZustaendigFilterCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readZustaendigFilterCombo(ModelMap aModelMap) {

		List<BCiCommonString4ComboOTO> resultDataList = this.anfrageFacade.getZustaendigList4Filter();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of localized items for combobox ErstelltVon in Browse grid.3
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readErstelltVonFilterCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readErstelltVonFilterCombo(ModelMap aModelMap) {

		List<BCiCommonString4ComboOTO> resultDataList = this.anfrageFacade.getErstelltVonList4Filter();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Gets districts
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readDistrikte" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readDistrikte(ModelMap aModelMap) {
		List<BCiDistriktOTO> distrikteList = this.anfrageFacade.getDistriktList();
		getJsonSerializer().fillConvertedList(aModelMap, distrikteList);
	}

	/**
	 * Gets regions
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readRegionen" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readRegionen(ModelMap aModelMap) {
		List<BCiRegionOTO> regionenList = this.anfrageFacade.getRegionList();
		getJsonSerializer().fillConvertedList(aModelMap, regionenList);
	}

	/**
	 * Get basic info for Anfrage detail..
	 *
	 * @param aModelMap map with output data
	 * @param aRequest request for Anfrage basic info
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBasicInfo(ModelMap aModelMap, @Valid BCcgdAnfrageBasicInfoRequestITO aRequest, BindingResult aBindingResult) {
		BCiAnfrageBasicInfoOTO kulanzBasicInfo = anfrageFacade.getBasicInfo(aRequest);
		getJsonSerializer().fillConvertedObject(aModelMap, kulanzBasicInfo);
	}

	// Meine Anfrage portlet

	/**
	 * get portlet Basic info
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readPortletBasicInfo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readPortletBasicInfo(ModelMap aModelMap) {
		BCiMeineAnfragePortletBasicInfoOTO portletBasicInfo = this.anfrageFacade.getPortletBasicInfo();
		getJsonSerializer().fillConvertedBasicData(aModelMap, portletBasicInfo);
	}

	/**
	 * Load bemerkungen+dokumente data for Anfrage detail
	 *
	 * @param aModelMap model map with data
	 * @param aIdAnfrage Id of Anfrage
	 */
	@RequestMapping(value = "/readBemerkungenDokumente" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBemerkungenDokumente(ModelMap aModelMap, @RequestParam("id") Long aIdAnfrage) {

		List<BCiAnfrageCommentItemOTO> resultData = anfrageFacade.getBemerkungList(aIdAnfrage);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Get Kulanzquote  year for combo
	 *
	 * @param aModelMap with data
	 */
	@RequestMapping(value = "/readKulanzQuoteJahrCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readKulanzQuoteJahrCombo(ModelMap aModelMap) {
		List<Integer> getKulanzQuoteJahrCombo = this.anfrageFacade.getKulanzQuoteJahrCombo();
		getKulanzQuoteJahrCombo.add(2022);
		getJsonSerializer().fillConvertedList(aModelMap, getKulanzQuoteJahrCombo);
	}

	/**
	 * Prepares data for Kulanz history subtab in Kulanz detail.
	 *
	 * @param aModelMap map with output data
	 * @param aRequest Kulanz request with identifiers
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readHistory" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readHistory(ModelMap aModelMap, @Valid BCcgdAnfrageBasicInfoRequestITO aRequest, BindingResult aBindingResult) {
		List<BCiAnfrageHistorieItemOTO> kulanzHistoryList = anfrageFacade.getAnfrageHistoryList(aRequest);
		getJsonSerializer().fillConvertedList(aModelMap, kulanzHistoryList);
	}

	/**
	 * Get basic info for Anfrage detail.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readNewAnfrage" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readNewAnfrage(ModelMap aModelMap) {
			BCiAnfrageDefaultInfoOTO basicInfo = anfrageFacade.getAnfrageDefaultInfo();
		getJsonSerializer().fillConvertedObject(aModelMap, basicInfo);
	}

	/**
	 * Get list of of active users (used for Bearbeiter settings).
	 *
	 * @param aModelMap map with output data
	 * @param aRequest with necessary fields
	 */
	@RequestMapping(value = "/readBearbeiterStatusDlgCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBearbeiterStatusDlgCombo(ModelMap aModelMap, BCcgdAnfrageBasicInfoRequestITO aRequest) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageFacade.getBearbeiterList(aRequest);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Load Wertigkeit data for Kulanz detail
	 *
	 * @param aModelMap model map with data
	 * @param aWertigkeitRequest request from PL for Wertigkeit info
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readKulanz" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readKulanz(ModelMap aModelMap, @Valid BCcgdKulanzTabInfoITO aWertigkeitRequest, BindingResult aBindingResult) {

		var resultData = anfrageFacade.getKulanzInfo(aWertigkeitRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultData);
	}

	/**
	 * Get list of Status for Status dlg
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readStatus4StatusDlgCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStatus4StatusDlgCombo(ModelMap aModelMap, @Valid BCcgdAnfrageBasicInfoRequestITO aRequest, BindingResult aBindingResult) {
		List<BCiLocalizedEnumOTO> resultDataList = anfrageFacade.getStatusList4StatusChangeDialog(aRequest);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of Zuständig for Status dlg
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readZustaendig4StatusDlgCombo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readZustaendig4StatusDlgCombo(
			ModelMap aModelMap,
			@Valid BCcgdAnfrageStatusInfoITO aRequest,
			BindingResult aBindingResult) {

		List<BCiCommonLongAndStringOTO> resultDataList = anfrageFacade.getZustaendigList4StatusChangeDialog(aRequest);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Gets the combo data for Existing Anfrage
	 *
	 * @param aModelMap map with output data
	 * @param aAnfrageLike AnfrageLike
	 */
	@RequestMapping(value = "/readExistingAnfrageCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readExistingAnfrageCombo(
			ModelMap aModelMap,
			@RequestParam(value = "anfrageLike", required = false) String aAnfrageLike) {

		var resultData = anfrageFacade.getExistingAnfrageForCombo(aAnfrageLike);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Get list of options for combobox "Loesung"
	 *
	 * @param aModelMap map with output data
	 * @param aIdAnfrageAnlassLoesung  Id Anfrage AnlassLoesung
	 * @param aTyp AnfrageAnlassLoesung Typ
	 * @param aIdAnfrageAnlass identifier of selected Anlass
	 */
	@RequestMapping(value = "/readAnfrageAnlassLoesungList4Combo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageAnlassLoesungList4Combo(
			ModelMap aModelMap,
			@RequestParam("idAnfrageAnlassLoesung") Long aIdAnfrageAnlassLoesung,
			@RequestParam("idAnfrageAnlass") Long aIdAnfrageAnlass,
			@RequestParam("typ") BCnAnfrageAnlassLoesungTyp aTyp) {
		List<BCiAnfrageLoesungItemOTO> resultDataList = anfrageFacade.getAnfrageAnlassLoesungList4Combo(
				aIdAnfrageAnlassLoesung,
				aIdAnfrageAnlass,
				aTyp);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of Anlass types
	 *
	 * @param aModelMap map with output data
	 * @param aAnfrageTyp Kulanz selected by the user
	 */
	@RequestMapping(value = "/readAnlassCombo" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnlassCombo(
			ModelMap aModelMap,
			@RequestParam("anfrageTyp") BCnAnfrageTypProgramCode aAnfrageTyp) {
		List<BCiAnfrageAnlassComboOTO> resultDataList = anfrageFacade.getAnlassListCombo(aAnfrageTyp);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAnfrageTypList4ComboNewAnfrage" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readAnfrageTypList4ComboNewAnfrage(ModelMap aModelMap) {
		List<BCiLocalizedEnumOTO> resultDataList = anfrageFacade.getAnfrageTypList4ComboNewAnfrage();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Gets  SichtbarFuerCombo
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readSichtbarFuerCombo" + EXTENSION_TYPE, method
			= RequestMethod.GET)
	public void readSichtbarFuerCombo(ModelMap aModelMap) {
		List<BCiLocalizedEnumOTO> resultDataList =
				anfrageFacade.getSichtbarFuerList();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of BenutzerGrp for Freigabe
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readBenutzerGrp4Freigabe" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBenutzerGrp4Freigabe(ModelMap aModelMap) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageFacade.getBenutzerGrp4Freigabe();
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get default list of user groups.
	 *
	 * @param aModelMap map with output data
	 * @param aIdAnfrageAnlass IdAnfrageAnlass
	 */
	@RequestMapping(value = "/readDefaultCommentUserGroups" + EXTENSION_TYPE, method
			= RequestMethod.GET)
	public void readDefaultCommentUserGroups(
			ModelMap aModelMap,
			@RequestParam("idAnfrageAnlass") Long aIdAnfrageAnlass) {
		List<BCiCommonLongAndStringOTO> resultDataList =
				anfrageFacade.getDefaultCommentUserGroups(aIdAnfrageAnlass);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * Get list of user groups .
	 *
	 * @param aModelMap map with output data
	 * @param aClassification visibility of the comment
	 * @param aIdAnfrageAnlass IdAnfrageAnlass
	 */
	@RequestMapping(value = "/readCommentUserGroups" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readCommentUserGroups(
			ModelMap aModelMap,
			@RequestParam("classification") BCnAdminInternAllClassification aClassification,
			@RequestParam("idAnfrageAnlass") Long aIdAnfrageAnlass) {
		List<BCiCommonLongAndStringOTO> resultDataList = anfrageFacade.getCommentUserGroups(aClassification, aIdAnfrageAnlass);
		getJsonSerializer().fillConvertedList(aModelMap, resultDataList);
	}

	/**
	 * @param aModelMap model map with data
	 * @param aAnfrage AnfrageInfoITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/saveAnfrageBemerkung" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void saveAnfrageBemerkung(ModelMap aModelMap, @Valid BCcgdAnfrageInfoITO aAnfrage, BindingResult aBindingResult) {
		BCiAnfrageInsertInfoOTO insertResult = anfrageFacade.saveAnfrageBemerkung(aAnfrage);
		getJsonSerializer().fillConvertedBasicData(aModelMap, insertResult);
	}

	/**
	 * Returns data for initialization the Kulanz status dialog.
	 *
	 * @param aModelMap model map with data
	 * @param aAnfrageStatusInfoRequest request from PL for Status info
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readStatusInit" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readStatusInit(
			ModelMap aModelMap,
			@Valid BCcgdNewAnfrageStatusInfoITO aAnfrageStatusInfoRequest,
			BindingResult aBindingResult) {

		BCiAnfrageStatusInfoOTO resultData = anfrageFacade.getStatusInitValues(aAnfrageStatusInfoRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultData);
	}

	/**
	 * Function for updating AnfrageDetail
	 *
	 * @param aModelMap map with output data
	 * @param aAnfrage requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateAnfrageDetail" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void updateAnfrageDetail(ModelMap aModelMap, @Valid BCcgdAnfrageSaveInfoITO aAnfrage, BindingResult aBindingResult) {
		String msg = anfrageFacade.updateAnfrage(aAnfrage);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "message", msg);
	}

	/**
	 * Get info about results of uniqueness checking
	 *
	 * @param aModelMap map with output data
	 * @param aRequest Kulanz request with identifiers
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/checkKulanzDuplicity" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST	})
	public void checkKulanzDuplicity(ModelMap aModelMap, @Valid BCcgdAnfrageSaveInfoITO aRequest, BindingResult aBindingResult) {
		BCiAnfrageUniquenessInfoOTO kulanzBasicInfo = anfrageFacade.checkKulanzDuplicity(aRequest);
		getJsonSerializer().fillConvertedObject(aModelMap, kulanzBasicInfo);
	}

	/**
	 * @param aModelMap map with output data
	 * @param aIdKulanz  Identifier for  Kulanz
	 */
	@RequestMapping(value = "/readAnfrageBemerkungInfo" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAnfrageBemerkungInfo(
			ModelMap aModelMap,
			@RequestParam(value = "idKulanz", required = true) Long aIdKulanz) {

		var resultData = anfrageFacade.getAnfrageBemerkungInfo(aIdKulanz);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultData);
	}

	/**
	 * Get data for list of default items set for the Freigabe grid regardless on the saved values to
	 * the given Kulanz. This is useful when the user changes the Bereich/Anlass and the application
	 * reloads the Freigabe grid by the default items.
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readDefaultFreigabe" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readDefaultFreigabe(ModelMap aModelMap, @Valid BCcgdAnfrageBasicInfoRequestITO aRequest, BindingResult aBindingResult) {
		List<BCiAnfrageFreigabeItemOTO> data = anfrageFacade.getDefaultFreigabeList(aRequest);
		getJsonSerializer().fillConvertedList(aModelMap, data);
	}

	/**
	 * Get items of the Empfaenger-Liste restricted by the new value of "Sichbar fuer" field (the
	 * invalid values have been removed).
	 *
	 * @param aModelMap map with output data
	 * @param aRequest requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readRestrictedCommentUserGroups" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void restrictCommentUserGroups(
			ModelMap aModelMap,
			@Valid BCcgdCommentRestrictEmpfaengerRequestITO aRequest,
			BindingResult aBindingResult) {

		List<BCiCommonEmpfaengerItemOTO> resultData = anfrageFacade.restrictCommentUserGroups(aRequest);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}




	/**
	 * Import Bezuege.
	 *
	 * @param aModelMap      model map with data
	 * @param aRequest       request from PL
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/importBezuege" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void importBezuege(ModelMap aModelMap, @Valid BCcgdAnfrageBezugImportRequestITO aRequest, BindingResult aBindingResult) {
		BCiAnfrageBezugImportInfoOTO resultData = anfrageFacade.importBezuege(aRequest);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultData);
	}

	/**
	 * Get data for Bezug subtab.
	 *
	 * @param aModelMap      map with output data
	 * @param aRequest       requested object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readBezug" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void readBezug(ModelMap aModelMap, @Valid BCcgdAnfrageBezugInfoRequestITO aRequest, BindingResult aBindingResult) {
		BCiAnfrageBezugInfoOTO kulanzBasicInfo = anfrageFacade.getBezugInfo(aRequest);
		getJsonSerializer().fillConvertedObject(aModelMap, kulanzBasicInfo);
	}

	/**
	 * @param aModelMap model map with data
	 * @param aRequest  AnfrageBezugRequestITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/checkBezugItem" + EXTENSION_TYPE, method = RequestMethod.GET)
	public void checkBezugItem(ModelMap aModelMap, @Valid BCcgdAnfrageBezugRequestITO aRequest, BindingResult aBindingResult) {
		BCiAnfrageBezugItemOTO bezugItem = anfrageFacade.getAnfrageBezugItemInclVerification(aRequest);
		getJsonSerializer().fillConvertedObject(aModelMap, bezugItem);
	}

	/**
	 * Update the Einzelfreigabe record for the given parameter. It makes the same operation as the
	 * update method for Kulanz but this is used for the direct update of the Einzelfreigabe from the
	 * grid in the view mode.
	 *
	 * @param aModelMap model map with data
	 * @param aFreigabeItem input Freigabe item object
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/updateEinzelfreigabe" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void updateEinzelfreigabe(ModelMap aModelMap, @Valid BCcgdAnfrageFreigabeItemITO aFreigabeItem, BindingResult aBindingResult) {
		BCiAnfrageUpdateWrapperOTO wrapperOTO = anfrageFacade.updateEinzelfreigabe(aFreigabeItem);
		getJsonSerializer().fillConvertedObject(aModelMap, wrapperOTO);
	}
}
