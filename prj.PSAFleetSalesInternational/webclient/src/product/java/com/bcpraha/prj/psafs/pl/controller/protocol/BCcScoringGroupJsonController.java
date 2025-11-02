package com.bcpraha.prj.psafs.pl.controller.protocol;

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

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.grid.config.BCiGridConfigurationManager;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringGroupGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.util.BCsGridUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiScoringGroupFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdChangedScoringGroupBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdNewScoringGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCcgdScoringGroupValidationAttributesITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiAvailableProtocolTypeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupHistoryDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupProtocolTypeModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.BCiScoringGroupValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsDataFilterITO;
import com.bcpraha.prj.psafs.pl.to.grid.BCcgdPsafsExportDataFilterITO;

/**
 * <p>
 * Title: {@link BCcScoringGroupJsonController}
 * </p>
 * <p>
 * Description: Scoring Group Json Controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author bretislav.kindl
 * @date 03.08.2023 15:32
 */
@Controller
@RequestMapping(value = "/scoringGroup")
public class BCcScoringGroupJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiScoringGroupFacade scoringGroupFacade;

	@Autowired
	private BCiGridConfigurationManager configurationManager;

	/**
	 * Read browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readScoringGroupBrowseView" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroupBrowse(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiScoringGroupBrowseViewOTO browseViewOTO = this.scoringGroupFacade.getScoringGroupBrowseView(aDataFilter);

		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readScoringGroupBrowseViewDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScoringGroupBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		BCnScoringGroupGridViewType gridViewType = BCnScoringGroupGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		configuration = scoringGroupFacade.modifyScoringGroupGridConfiguration(gridViewType, configuration);

		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		getJsonSerializer().fillConvertedBasicData(aModelMap, mergedConfiguration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readScoringGroupBrowseViewExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroupBrowseViewExport(
			ModelMap aModelMap,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = scoringGroupFacade.getScoringGroupBrowseExportAsyncProcess(aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Read available Filter Market Name List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMarketNameList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMarketNameList(ModelMap aModelMap) {
		List<BCiKeyValueOTO<String, String>> list = this.scoringGroupFacade.getAvailableFilterMarketNameList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Filter Mandant List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableFilterMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableFilterMandantList(ModelMap aModelMap) {
		List<BCnMandant> list = this.scoringGroupFacade.getAvailableFilterMandantList();
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	// ScoringGroup detail--------------------------------------------------------------------------------------------

	/**
	 * Gets the Scoring Group Detail
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the identifier of the protocol
	 */
	@RequestMapping(value = "/readScoringGroupDetail" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroupDetail(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId", required = true) BCcDataId aScoringGroupId) {

		BCiScoringGroupDetailOTO data = scoringGroupFacade.getScoringGroupDetail(aScoringGroupId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	/**
	 * Read Scoring Group Detail For New.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readScoringGroupDetailForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readProtocolTypeDetailForNew(ModelMap aModelMap) {
		BCiScoringGroupDetailOTO detail = this.scoringGroupFacade.getScoringGroupDetailForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Gets Scoring Group History Data
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId scoring group id
	 */
	@RequestMapping(value = "/readScoringGroupHistoryData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })

	public void readScoringGroupHistoryData(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId) {

		BCiScoringGroupHistoryDataOTO scoringGroupHistoryData = scoringGroupFacade.getScoringGroupHistoryData(
				aScoringGroupId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, scoringGroupHistoryData);
	}

	// PROTOCOL BASE CONDITION STATE MODIFICATION ------------------------------------------------------------------------------------------------------------

	/**
	 * Gets Available Scoring Group State List.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId Scoring Group Id
	 */
	@RequestMapping(value = "/readAvailableScoringGroupStateList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableScoringGroupStateList(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId) {
		List<BCnScoringGroupState> list = this.scoringGroupFacade.getAvailableScoringGroupStateList(
				aScoringGroupId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Modify Scoring Group State
	 *
	 * @param aModelMap model map to fill in
	 * @param aScoringGroupId Scoring Group Id
	 * @param aScoringGroupState Scoring Group State
	 * @param aChangeTimeStamp Change Time Stamp
	 */
	@RequestMapping(value = "/modifyScoringGroupState" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyScoringGroupState(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam("scoringGroupState") BCnScoringGroupState aScoringGroupState,
			@RequestParam("changeTimeStamp") Long aChangeTimeStamp) {

		BCiModificationResultOTO data = this.scoringGroupFacade.modifyScoringGroupState(
				aScoringGroupId,
				aScoringGroupState,
				aChangeTimeStamp);

		getJsonSerializer().fillConvertedBasicData(aModelMap, data);
	}

	// ScoringGroup Base Data------------------------------------------------------------------------------------------

	/**
	 * Read Scoring Group base data.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId Scoring Group Id
	 */
	@RequestMapping(value = "/readScoringGroupBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroupBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId) {
		BCiScoringGroupBaseDataOTO scoringGroupBaseData = this.scoringGroupFacade.getScoringGroupBaseData(
				aScoringGroupId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, scoringGroupBaseData);
	}

	/**
	 * Read Scoring Group Base Data For New.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readScoringGroupBaseDataForNew" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroupBaseDataForNew(ModelMap aModelMap) {
		BCiScoringGroupBaseDataOTO detail = this.scoringGroupFacade.getScoringGroupBaseDataForNew();
		getJsonSerializer().fillConvertedBasicData(aModelMap, detail);
	}

	/**
	 * Read Available Market List.
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableMarketList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMarketList(
			ModelMap aModelMap) {
		List<BCiKeyValueOTO<BCcDataId, String>> marketNameList = this.scoringGroupFacade.getAvailableMarketList();
		getJsonSerializer().fillConvertedList(aModelMap, marketNameList);
	}

	/**
	 * Read Available Mandant List.
	 *
	 * @param aModelMap map with output data
	 * @param aMarketId market id
	 */
	@RequestMapping(value = "/readAvailableMandantList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableMandantList(
			ModelMap aModelMap,
			@RequestParam(value = "marketId") BCcDataId aMarketId) {
		List<BCiMandantKeyValueOTO> list = this.scoringGroupFacade.getAvailableMandantList(aMarketId);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Read Available Car Model Set List.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId scoring group id
	 * @param aMarketId market id
	 * @param aMandantId mandant id
	 */
	@RequestMapping(value = "/readAvailableCarModelSetList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableCarModelSetList(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId", required = false) BCcDataId aScoringGroupId,
			@RequestParam(value = "marketId", required = true) BCcDataId aMarketId,
			@RequestParam(value = "mandantId", required = true) BCcDataId aMandantId) {
		List<BCiKeyValueOTO<BCcDataId, String>> modelSetList = this.scoringGroupFacade.getAvailableCarModelSetList(
				aScoringGroupId,
				aMarketId,
				aMandantId);
		getJsonSerializer().fillConvertedList(aModelMap, modelSetList);
	}

	/**
	 * Read Available Protocol Type List.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupValidationAttributesITO ScoringGroupValidationAttributes
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readAvailableProtocolTypeList" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readAvailableProtocolTypeList(
			ModelMap aModelMap,
			@Valid BCcgdScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			BindingResult aBindingResult) {
		List<BCiAvailableProtocolTypeItemOTO> list = this.scoringGroupFacade.getAvailableProtocolTypeList(aScoringGroupValidationAttributesITO);
		getJsonSerializer().fillConvertedList(aModelMap, list);
	}

	/**
	 * Add scoring group protocol types
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupValidationAttributesITO scoring group data
	 * @param aProtocolBaseConditionIdList new base condition ids
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/addScoringGroupProtocolTypes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void addScoringGroupProtocolTypes(
			ModelMap aModelMap,
			@RequestParam(value = "protocolBaseConditionIdList", required = false) List<BCcDataId> aProtocolBaseConditionIdList,
			@Valid BCcgdScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			BindingResult aBindingResult) {
		BCiScoringGroupProtocolTypeModificationResultOTO result = this.scoringGroupFacade.addScoringGroupProtocolTypes(
				aScoringGroupValidationAttributesITO,
				aProtocolBaseConditionIdList);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Validation method
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupValidationAttributesITO ScoringGroupValidationAttributes
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/validateScoringGroupAttributes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateScoringGroupAttributes(
			ModelMap aModelMap,
			@Valid BCcgdScoringGroupValidationAttributesITO aScoringGroupValidationAttributesITO,
			BindingResult aBindingResult) {
		BCiScoringGroupValidationResultOTO result = this.scoringGroupFacade.validateScoringGroupAttributes(aScoringGroupValidationAttributesITO);

		getJsonSerializer().fillConvertedBasicData(aModelMap, result);
	}

	/**
	 * Create New Scoring Group
	 *
	 * @param aModelMap map with output data
	 * @param aSkippedValidationMessageList – skipped validations
	 * @param aNewScoringGroupITO new scoring group ITO
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/createScoringGroup" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void createScoringGroup(
			ModelMap aModelMap,
			@RequestParam(value = "skippedValidationMessageList", required = false) List<String> aSkippedValidationMessageList,
			@Valid BCcgdNewScoringGroupITO aNewScoringGroupITO,
			BindingResult aBindingResult) {

		BCiScoringGroupModificationResultOTO resultOTO = this.scoringGroupFacade.createScoringGroup(
				aNewScoringGroupITO,
				aSkippedValidationMessageList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Modify Scoring Group
	 *
	 * @param aModelMap map with output data
	 * @param aSkippedValidationMessageList – skipped validations
	 * @param aChangedScoringGroupBaseDataITO modified scoring group data
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/modifyScoringGroupBaseData" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void modifyScoringGroupBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "skippedValidationMessageList", required = false) List<String> aSkippedValidationMessageList,
			@Valid BCcgdChangedScoringGroupBaseDataITO aChangedScoringGroupBaseDataITO,
			BindingResult aBindingResult) {

		BCiScoringGroupModificationResultOTO resultOTO = this.scoringGroupFacade.modifyScoringGroupBaseData(
				aChangedScoringGroupBaseDataITO,
				aSkippedValidationMessageList);
		getJsonSerializer().fillConvertedBasicData(aModelMap, resultOTO);
	}

	/**
	 * Delete Scoring Group
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId id of Scoring Group to delete
	 * @param aChangeTimestamp timestamp
	 */
	@RequestMapping(value = "/deleteScoringGroup" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void deleteScoringGroup(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		this.scoringGroupFacade.deleteScoringGroup(aScoringGroupId, aChangeTimestamp);
	}

	// ScoringGroup Discounts -------------------------------------------------------------------------------------------

	/**
	 * Read Browse view.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId Scoring Group Id
	 * @param aReferenceDate reference date
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readScoringGroupCarModelBrowse" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readScoringGroupCarModelBrowse(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "referenceDate", required = false) Date aReferenceDate,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCiScoringGroupCarModelBrowseViewOTO browseViewOTO = this.scoringGroupFacade.getScoringGroupCarModelBrowseView(
				aScoringGroupId,
				aReferenceDate,
				aDataFilter);
		getJsonSerializer().fillConvertedBasicData(aModelMap, browseViewOTO);

	}

	/**
	 * Information for setting browse grid.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId Scoring Group Id
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */
	@RequestMapping(value = "/readScoringGroupCarModelBrowseDefaultGridConfiguration" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readScoringGroupCarModelBrowseDefaultGridConfiguration(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@Valid BCcgdPsafsDataFilterITO aDataFilter,
			BindingResult aBindingResult) {
		BCnScoringGroupCarModelGridViewType gridViewType = BCnScoringGroupCarModelGridViewType.valueOf(aDataFilter.getGridConfigCode());
		BCiGridConfigurationOTO configuration = configurationManager.loadSimpleConfiguration(gridViewType);
		BCiGridConfigurationOTO mergedConfiguration = BCsGridUtils.mergeAndConvert2ConfigurationOTO(aDataFilter, configuration);
		configuration = scoringGroupFacade.modifyScoringGroupCarModelGridConfiguration(
				aScoringGroupId,
				gridViewType,
				mergedConfiguration);

		getJsonSerializer().fillConvertedBasicData(aModelMap, configuration);
	}

	/**
	 * Read data export.
	 *
	 * @param aModelMap map with output data
	 * @param aScoringGroupId the identifier of the scoring group
	 * @param aReferenceDate reference date
	 * @param aDataFilter filter with given fields
	 * @param aBindingResult result of the validation process
	 */

	@RequestMapping(value = "/readScoringGroupCarModelBrowseExport" + EXTENSION_TYPE, method = { RequestMethod.GET, RequestMethod.POST })
	public void readSubSubChannelBrowseExport(
			ModelMap aModelMap,
			@RequestParam(value = "scoringGroupId") BCcDataId aScoringGroupId,
			@RequestParam(value = "referenceDate") Date aReferenceDate,
			@Valid BCcgdPsafsExportDataFilterITO aDataFilter,
			BindingResult aBindingResult) {

		String processId = scoringGroupFacade.getScoringGroupCarModelBrowseExportAsyncProcess(aScoringGroupId, aReferenceDate, aDataFilter);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

}
