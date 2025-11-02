package com.bcpraha.prj.sdsc.pl.controller.slotmachine;

import java.io.IOException;
import java.util.Calendar;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.web.controller.BCcAbstractJsonController;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config.BCiSlotMachineConfigurationFacade;
import com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config.BCiSlotMachinePreviewFacade;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachinePeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachinePrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdChangedSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdCopiedSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdNewSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePreviewITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePreviewDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCnSlotMachineImageFieldType;

/**
 * <p> Title: {@link BCcSlotMachineConfigJsonController} </p> <p> Description: Slot machine configuration controller </p> <p> Copyright:
 * Copyright (c) 2016 Baader Computer </p> <p> Company: Baader Computer </p>
 *
 * @author Divya Sharma
 * @date 21-09-2017 11:56
 */
@Controller
@RequestMapping(value = "/slotMachineConfig")
public class BCcSlotMachineConfigJsonController extends BCcAbstractJsonController {

	@Autowired
	private BCiSlotMachineConfigurationFacade slotMachineConfigurationFacade;

	@Autowired
	private BCiSlotMachinePreviewFacade slotMachinePreviewFacade;

	// ----------------------------------------------------------------------
	// CONFIGURATION
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine url
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachineConfigUrl" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineConfigurationUrl(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		String applicationUrl = slotMachineConfigurationFacade.getSlotMachineConfigurationUrl(aCompetitionId);
		getJsonSerializer().fillConvertedPrimitiveObject(aModelMap, "url", applicationUrl);
	}

	/**
	 * Reads the slot machine configuration view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachineConfigurationView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineConfigurationView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiSlotMachineConfigurationViewOTO slotMachineConfigurationViewOTO = slotMachineConfigurationFacade.getSlotMachineConfigurationView(
				aCompetitionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineConfigurationViewOTO);
	}

	// ----------------------------------------------------------------------
	// INFO
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine configuration view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachineInfoData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineInfoData(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiSlotMachineInfoLayoutDefinitionDataOTO slotMachineConfigurationViewOTO = slotMachineConfigurationFacade.getSlotMachineInfoLayoutDefinitionData(
				aCompetitionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineConfigurationViewOTO);
	}

	/**
	 * saves the slot machine configuration view
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePanelInfoDataITO competition id
	 */
	@RequestMapping(value = "/modifySlotMachinePanelInfoData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void modifySlotMachinePanelInfoData(
			ModelMap aModelMap,
			@RequestParam(value = "SlotMachinePanelLayoutDefinition") BCiSlotMachineInfoLayoutDefinitionDataITO aSlotMachinePanelInfoDataITO) {

		slotMachineConfigurationFacade.modifySlotMachineInfoLayoutDefinitionData(aSlotMachinePanelInfoDataITO);
	}

	// ----------------------------------------------------------------------
	// LAYOUT
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine configuration view
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId competition id
	 */
	@RequestMapping(value = "/readSlotMachinePanelLayoutDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePanelLayoutDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePanelLayoutDefinitionDataOTO slotMachineConfigurationViewOTO = slotMachineConfigurationFacade.getSlotMachinePanelLayoutDefinitionData(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineConfigurationViewOTO);
	}

	/**
	 * saves the slot machine configuration view
	 *
	 * @param aModelMap the model map
	 * @param aSlotMachinePanelLayoutDefinitionDataITO the data
	 */
	@RequestMapping(value = "/modifySlotMachinePanelLayoutDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void modifySlotMachinePanelLayoutDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePanelLayoutDefinition") BCiSlotMachinePanelLayoutDefinitionDataITO aSlotMachinePanelLayoutDefinitionDataITO) {

		slotMachineConfigurationFacade.modifySlotMachinePanelLayoutDefinitionData(aSlotMachinePanelLayoutDefinitionDataITO);
	}

	// ----------------------------------------------------------------------
	// BROWSE
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine browse view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachinePeriodBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePeriodBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiSlotMachinePeriodBrowseViewOTO slotMachinePeriodBrowseViewOTO = slotMachineConfigurationFacade.getSlotMachinePeriodBrowseView(
				aCompetitionId, createSimpleFilter());
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePeriodBrowseViewOTO);
	}

	/**
	 * creates new period
	 *
	 * @param aModelMap model map
	 * @param aBindingResult result of the validation process
	 * @param aNewSlotMachinePeriodITO data for creation process
	 */
	@RequestMapping(value = "/createSlotMachinePeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createSlotMachinePeriod(
			ModelMap aModelMap,
			BCcgdNewSlotMachinePeriodITO aNewSlotMachinePeriodITO,
			BindingResult aBindingResult) {

		BCcDataId newSlotMachinePeriod = slotMachineConfigurationFacade.createSlotMachinePeriod(aNewSlotMachinePeriodITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, newSlotMachinePeriod);
	}

	// ----------------------------------------------------------------------
	// DETAIL
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine Period Detail
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePeriodDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePeriodDetail(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTO = slotMachineConfigurationFacade.getSlotMachinePeriodDetail(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePeriodDetailOTO);
	}

	/**
	 * Gets defaults for a new period
	 *
	 * @param aModelMap map with output data
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachinePeriodDetailForNewPeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSlotMachinePeriodDetailForNewPeriod(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiSlotMachinePeriodDetailOTO slotMachinePeriodDetailOTO = slotMachineConfigurationFacade.getSlotMachinePeriodDetailForNewPeriod(
				aCompetitionId);
		getJsonSerializer().fillConvertedObject(aModelMap, slotMachinePeriodDetailOTO);
	}

	/**
	 * Deletes SlotMachine Period.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId car selection code
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteSlotMachinePeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteSlotMachinePeriod(
			ModelMap aModelMap, @RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		slotMachineConfigurationFacade.deleteSlotMachinePeriod(aSlotMachinePeriodId, aChangeTimestamp);
	}

	/**
	 * publishes SlotMachine Period.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId car selection code
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/publishSlotMachinePeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void publishSlotMachinePeriod(
			ModelMap aModelMap, @RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		slotMachineConfigurationFacade.publishSlotMachinePeriod(aSlotMachinePeriodId, aChangeTimestamp);
	}

	/**
	 * withdraws SlotMachine Period.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId car selection code
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/withdrawSlotMachinePeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void withdrawSlotMachinePeriod(
			ModelMap aModelMap, @RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		slotMachineConfigurationFacade.withdrawSlotMachinePeriod(aSlotMachinePeriodId, aChangeTimestamp);
	}

	/**
	 * Validates the period for a collision with other existing period
	 *
	 * @param aModelMap - map with output data
	 * @param aSlotMachinePeriodId - ID
	 */
	@RequestMapping(value = "/validateSlotMachinePeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void validateSlotMachinePeriod(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiMessageOTO messageOTO = slotMachineConfigurationFacade.validateSlotMachinePeriod(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedObject(aModelMap, messageOTO);
	}

	/**
	 * Generate "slot machine draw" report.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/generateDrawReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateSlotMachineDrawReport(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		String processId = slotMachineConfigurationFacade.getSlotMachineDrawReportAsyncProcess(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Distribute new slot machine prizes
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/distributeNewPrizes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void distributeNewPrizes(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		String processId = slotMachineConfigurationFacade.getDistributeNewSlotMachinePrizesAsyncProcess(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Redistribute all slot machine prizes
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/redistributeAllPrizes" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void redistributeNewPrizes(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		String processId = slotMachineConfigurationFacade.getRedistributeAllSlotMachinePrizesAsyncProcess(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate "slot machine prizes overview" report.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/generatePrizeOverviewReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateSlotMachinePrizesOverviewReport(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		String processId = slotMachineConfigurationFacade.getSlotMachinePrizeOverviewReportAsyncProcess(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate "slot machine prizes overview" report.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/generateSalesmanReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateSlotMachineSalesmanReport(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		String processId = slotMachineConfigurationFacade.getSlotMachineSalesmanReportAsyncProcess(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	/**
	 * Generate "slot machine daily overview" report.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/generateDailyOverviewReport" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void generateSlotMachineDailyOverviewReport(
			ModelMap aModelMap,
			@RequestParam("slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		String processId = slotMachineConfigurationFacade.getSlotMachineDailyOverviewReportAsyncProcess(aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedProcessId(aModelMap, processId);
	}

	// ----------------------------------------------------------------------
	// DETAIL - BASE DATA
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine Period base data
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePeriodBaseData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePeriodBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePeriodBaseDataOTO slotMachinePeriodBaseDataOTO = slotMachineConfigurationFacade.getSlotMachinePeriodBaseData(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePeriodBaseDataOTO);
	}

	/**
	 * modifies period base data
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aChangedSlotMachinePeriodITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachinePeriodBaseData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePeriodBaseData(
			ModelMap aModelMap,
			BCcgdChangedSlotMachinePeriodBaseDataITO aChangedSlotMachinePeriodITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachinePeriodBaseData(aChangedSlotMachinePeriodITO);
	}

	/**
	 * Gets defaults for a new period
	 *
	 * @param aModelMap map with output data
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachinePeriodBaseDataForNewPeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSlotMachinePeriodBaseDataForNewPeriod(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiSlotMachinePeriodBaseDataOTO slotMachinePeriodBaseDataOTO = slotMachineConfigurationFacade.getSlotMachinePeriodBaseDataForNewPeriod(
				aCompetitionId);
		getJsonSerializer().fillConvertedObject(aModelMap, slotMachinePeriodBaseDataOTO);
	}

	// ----------------------------------------------------------------------
	// DETAIL - MONETARY DATA
	// ----------------------------------------------------------------------

	/**
	 * Gets defaults for a new period
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePrizeCategoryId competition id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategoryMonetaryData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSlotMachinePrizeCategoryMonetaryData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSlotMachinePrizeCategoryMonetaryDataOTO slotMachinePrizeCategoryMonetaryData = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryMonetaryData(
				aSlotMachinePrizeCategoryId);
		getJsonSerializer().fillConvertedObject(aModelMap, slotMachinePrizeCategoryMonetaryData);
	}

	/**
	 * Gets defaults for a new period
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePrizeCategoryMonetaryDataITO competition id
	 */
	@RequestMapping(value = "/modifySlotMachinePrizeCategoryMonetaryData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePrizeCategoryMonetaryData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryMonetaryDataITO") BCiSlotMachinePrizeCategoryMonetaryDataITO aSlotMachinePrizeCategoryMonetaryDataITO) {

		slotMachineConfigurationFacade.modifySlotMachinePrizeCategoryMonetaryData(
				aSlotMachinePrizeCategoryMonetaryDataITO);
	}

	// ----------------------------------------------------------------------
	// DETAIL - RULES
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine Period Rules
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachineRulesDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineRulesDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachineRulesDefinitionDataOTO slotMachineRulesDefinitionDataOTO = slotMachineConfigurationFacade.getSlotMachineRulesDefinitionData(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineRulesDefinitionDataOTO);
	}

	/**
	 * modifies period rules
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aSlotMachineRulesDefinitionDataITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachineRulesDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachineRulesDefinitionData(
			ModelMap aModelMap,
			BCcgdSlotMachineRulesDefinitionDataITO aSlotMachineRulesDefinitionDataITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachineRulesDefinitionData(aSlotMachineRulesDefinitionDataITO);
	}

	private BCiDataFilterITO<?> createSimpleFilter() {
		BCiDataFilterITO<?> filter = BCsFilterUtils.createFilter(null, null, -1, -1);

		return filter;
	}

	// ----------------------------------------------------------------------
	// DETAIL - RULES
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine prize overview
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeOverviewDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeOverviewDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePrizeOverviewDefinitionDataOTO slotMachinePrizeOverviewDefinitionDataOTO = slotMachineConfigurationFacade.getSlotMachinePrizeOverviewDefinitionData(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeOverviewDefinitionDataOTO);
	}

	/**
	 * modifies period rules
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aSlotMachinePrizeOverviewDefinitionDataITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachinePrizeOverviewDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePrizeOverviewDefinitionData(
			ModelMap aModelMap,
			BCcgdSlotMachinePrizeOverviewDefinitionDataITO aSlotMachinePrizeOverviewDefinitionDataITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachinePrizeOverviewDefinitionData(aSlotMachinePrizeOverviewDefinitionDataITO);
	}

	// ----------------------------------------------------------------------
	// DETAIL - PRIZE
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine browse view
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategoryBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeCategoryBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePrizeCategoryBrowseViewOTO slotMachinePrizeCategoryBrowseViewOTO = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBrowseView(
				aSlotMachinePeriodId, createSimpleFilter());
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeCategoryBrowseViewOTO);
	}

	/**
	 * Reads the slot machine prize category Detail
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeCategoryId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategoryDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeCategoryDetail(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSlotMachinePrizeCategoryDetailOTO slotMachinePrizeCategoryDetailOTO = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryDetail(
				aSlotMachinePrizeCategoryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeCategoryDetailOTO);
	}

	/**
	 * Reads the slot machine prize category Detail for a new period
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategoryDetailForNewPeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSlotMachinePrizeCategoryDetailForNewPeriod(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePrizeCategoryDetailOTO slotMachinePrizeCategoryDetailOTO = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryDetailForNewCategory(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedObject(aModelMap, slotMachinePrizeCategoryDetailOTO);
	}

	/**
	 * creates new prize category
	 *
	 * @param aModelMap model map
	 * @param aBindingResult result of the validation process
	 * @param aNewSlotMachinePrizeCategoryITO data for creation process
	 */
	@RequestMapping(value = "/createSlotMachinePrizeCategory" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createSlotMachinePrizeCategory(
			ModelMap aModelMap,
			BCcgdNewSlotMachinePrizeCategoryITO aNewSlotMachinePrizeCategoryITO,
			BindingResult aBindingResult) {

		BCcDataId newSlotMachinePrizeCategoryITO = slotMachineConfigurationFacade.createSlotMachinePrizeCategory(aNewSlotMachinePrizeCategoryITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, newSlotMachinePrizeCategoryITO);
	}

	/**
	 * Deletes SlotMachine Prize Category.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePrizeCategoryId car selection code
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteSlotMachinePrizeCategory" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteSlotMachinePrizeCategory(
			ModelMap aModelMap, @RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		slotMachineConfigurationFacade.deleteSlotMachinePrizeCategory(aSlotMachinePrizeCategoryId, aChangeTimestamp);
	}

	// ----------------------------------------------------------------------
	// DETAIL - PRIZE - BASE DATA
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine prize category base data
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeCategoryId slotMachinePrizeCategory id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategoryBaseData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeCategoryBaseData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryBaseDataOTO = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBaseData(
				aSlotMachinePrizeCategoryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeCategoryBaseDataOTO);
	}

	/**
	 * modifies prize category base data
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aChangedSlotMachinePrizeCategoryBaseDataITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachinePrizeCategoryBaseData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePrizeCategoryBaseData(
			ModelMap aModelMap,
			BCcgdChangedSlotMachinePrizeCategoryBaseDataITO aChangedSlotMachinePrizeCategoryBaseDataITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachinePrizeCategoryBaseData(aChangedSlotMachinePrizeCategoryBaseDataITO);
	}

	/**
	 * Gets defaults for a prize category new period
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategoryBaseDataForNewCategory" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSlotMachinePrizeCategoryBaseDataForNewCategory(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePrizeCategoryBaseDataOTO slotMachinePrizeCategoryBaseDataOTO = slotMachineConfigurationFacade.getSlotMachinePrizeCategoryBaseDataForNewCategory(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedObject(aModelMap, slotMachinePrizeCategoryBaseDataOTO);
	}

	/**
	 * Gets list of available slot machine images
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 * @param aSlotMachinePrizeCategoryId identifier of the slot machine prize category
	 */
	@RequestMapping(value = "/readAvailableSlotMachineImageList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableSlotMachineImageList(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId,
			@RequestParam(value = "slotMachinePrizeCategoryId", required = false) BCcDataId aSlotMachinePrizeCategoryId) {
		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineImageList = this.slotMachineConfigurationFacade.getAvailableSlotMachineImageList(
				aSlotMachinePeriodId,
				aSlotMachinePrizeCategoryId);
		getJsonSerializer().fillConvertedList(aModelMap, availableSlotMachineImageList);
	}

	// ----------------------------------------------------------------------
	// SLOT MACHINE PREVIEW
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine preview data
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId aSlotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePreviewData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePreviewData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachinePreviewDataOTO slotMachinePreviewDataOTO = slotMachinePreviewFacade.getSlotMachinePreviewData(aSlotMachinePeriodId);

		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePreviewDataOTO);
	}

	/**
	 * Gets list of available slot machine images
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 */
	@RequestMapping(value = "/readAvailablePreviewSlotMachineImageList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailablePreviewSlotMachineImageList(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineImageList = slotMachinePreviewFacade.getAvailableSlotMachineImageList(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedList(aModelMap, availableSlotMachineImageList);
	}

	/**
	 * Generate slot machine preview draw
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePreviewITO data
	 * @param aBindingResult binding result
	 */
	@RequestMapping(value = "/generateSlotMachinePreviewDraw" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void generateSlotMachinePreviewDraw(
			ModelMap aModelMap,
			BCcgdSlotMachinePreviewITO aSlotMachinePreviewITO,
			BindingResult aBindingResult) {

		slotMachinePreviewFacade.modifySlotMachinePreview(aSlotMachinePreviewITO);

	}

	/**
	 * Generate slot machine preview draw
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId aSlotMachinePeriod id
	 */
	@RequestMapping(value = "/deleteSlotMachinePreview" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void resetSlotMachinePreviewDraws(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		slotMachinePreviewFacade.deleteSlotMachinePreview(aSlotMachinePeriodId);

	}

	/**
	 * Reads the slot machine view
	 *
	 * @param aModelMap model map
	 * @param aLotteryPeriodId aSlotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachineView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineView(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryPeriodId") BCcDataId aLotteryPeriodId) {

		BCiSlotMachineViewOTO slotMachineViewOTO = slotMachinePreviewFacade.getSlotMachineView(aLotteryPeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineViewOTO);
	}

	/**
	 * Reads the slot machine view
	 *
	 * @param aModelMap model map
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aUseExtraCoins free game result
	 */
	@RequestMapping(value = "/readSlotMachineGameResult" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineGameResult(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryPeriodId") BCcDataId aLotteryPeriodId,
			@RequestParam(value = "useExtraCoins", required = false) Boolean aUseExtraCoins) {

		BCiSlotMachineGameResultOTO slotMachineGameResultOTO = slotMachinePreviewFacade.playSlotMachine(
				aLotteryPeriodId,
				aUseExtraCoins);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineGameResultOTO);
	}

	/**
	 * Reads the slot machine view
	 *
	 * @param aModelMap model map
	 * @param aLotteryPeriodId Identifier of the lottery period
	 */
	@RequestMapping(value = "/readSlotMachinePrizeData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeData(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryPeriodId") BCcDataId aLotteryPeriodId) {

		BCiSlotMachinePrizeDataOTO slotMachinePrizeDataOTO = slotMachinePreviewFacade.getSlotMachinePrizeData(
				aLotteryPeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeDataOTO);
	}

	/**
	 * Reads the slot machine prize selection data
	 *
	 * @param aModelMap model map
	 * @param aLotteryDrawId lottery draw id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeSelectionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeSelectionData(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryDrawId") BCcDataId aLotteryDrawId) {

		BCiSlotMachinePrizeSelectionDataOTO slotMachinePrizeSelectionDataOTO = slotMachinePreviewFacade.getPrizeSelectionData(aLotteryDrawId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeSelectionDataOTO);
	}

	/**
	 * Reads the slot machine prize parameter data
	 *
	 * @param aModelMap model map
	 * @param aLotteryPrizeId lottery prize id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeParameterData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeParameterData(
			ModelMap aModelMap,
			@RequestParam(value = "lotteryPrizeId") BCcDataId aLotteryPrizeId) {

		BCiSlotMachinePrizeParameterDataOTO slotMachinePrizeParameterDataOTO = slotMachinePreviewFacade.getPrizeParameterData(
				aLotteryPrizeId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeParameterDataOTO);
	}

	/**
	 * Selects slot machine prize
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeSelectionITO slot machine prize selection data
	 * @param aBindingResult binding result
	 */
	@RequestMapping(value = "/selectSlotMachinePrize" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void selectSlotMachinePrize(
			ModelMap aModelMap,
			@Valid BCcgdSlotMachinePrizeSelectionITO aSlotMachinePrizeSelectionITO,
			BindingResult aBindingResult) {

		slotMachinePreviewFacade.selectSlotMachinePrize(
				aSlotMachinePrizeSelectionITO);
	}

	// ----------------------------------------------------------------------
	// DETAIL - PRIZE CATEGORY - SETTINGS
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine prize category settings data
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeCategoryId slotMachinePrizeCategory id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeCategorySettingsData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeCategorySettingsData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSlotMachinePrizeCategorySettingsDataOTO slotMachinePrizeCategorySettingsDataOTO = slotMachineConfigurationFacade.getSlotMachinePrizeCategorySettingsData(
				aSlotMachinePrizeCategoryId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeCategorySettingsDataOTO);
	}

	/**
	 * modifies prize category settings data
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aSlotMachinePrizeCategorySettingsDataITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachinePrizeCategorySettingsData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePrizeCategorySettingsData(
			ModelMap aModelMap,
			BCcgdSlotMachinePrizeCategorySettingsDataITO aSlotMachinePrizeCategorySettingsDataITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachinePrizeCategorySettingsData(aSlotMachinePrizeCategorySettingsDataITO);
	}

	// ----------------------------------------------------------------------
	// DETAIL - PRIZE CATEGORY - PARAMETER
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine browse view
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeCategoryId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeParameterBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeParameterBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSlotMachinePrizeParameterBrowseViewOTO slotMachinePrizeParameterBrowseViewOTO = slotMachineConfigurationFacade.getSlotMachinePrizeParameterBrowseView(
				aSlotMachinePrizeCategoryId, createSimpleFilter());
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeParameterBrowseViewOTO);
	}

	/**
	 * Reads the slot machine prize category Detail
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePrizeParameterId SlotMachine Prize Parameter id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeParameterDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachinePrizeParameterDetail(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeParameterId") BCcDataId aSlotMachinePrizeParameterId) {

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = slotMachineConfigurationFacade.getSlotMachinePrizeParameterDetail(
				aSlotMachinePrizeParameterId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachinePrizeParameterDetailOTO);
	}

	/**
	 * modifies prize parameter base data
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aChangedSlotMachinePrizeParameterITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachinePrizeParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePrizeParameter(
			ModelMap aModelMap,
			BCcgdChangedSlotMachinePrizeParameterITO aChangedSlotMachinePrizeParameterITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachinePrizeParameter(aChangedSlotMachinePrizeParameterITO);
	}

	/**
	 * Reads the slot machine prize category Detail for a new period
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePrizeCategoryId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachinePrizeParameterDetailForNewParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readSlotMachinePrizeParameterDetailForNewParameter(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePrizeCategoryId") BCcDataId aSlotMachinePrizeCategoryId) {

		BCiSlotMachinePrizeParameterDetailOTO slotMachinePrizeParameterDetailOTO = slotMachineConfigurationFacade.getSlotMachinePrizeParameterDetailForNewParameter(
				aSlotMachinePrizeCategoryId);
		getJsonSerializer().fillConvertedObject(aModelMap, slotMachinePrizeParameterDetailOTO);
	}

	/**
	 * creates new prize category
	 *
	 * @param aModelMap model map
	 * @param aBindingResult result of the validation process
	 * @param aNewSlotMachinePrizeParameterITO data for creation process
	 */
	@RequestMapping(value = "/createSlotMachinePrizeParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createSlotMachinePrizeParameter(
			ModelMap aModelMap,
			BCcgdNewSlotMachinePrizeParameterITO aNewSlotMachinePrizeParameterITO,
			BindingResult aBindingResult) {

		BCcDataId newSlotMachinePrizeParameterITO = slotMachineConfigurationFacade.createSlotMachinePrizeParameter(
				aNewSlotMachinePrizeParameterITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, newSlotMachinePrizeParameterITO);
	}

	/**
	 * Deletes SlotMachine Prize Category.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachinePrizeParameterId car selection code
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteSlotMachinePrizeParameter" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteSlotMachinePrizeParameter(
			ModelMap aModelMap, @RequestParam(value = "slotMachinePrizeParameterId") BCcDataId aSlotMachinePrizeParameterId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		slotMachineConfigurationFacade.deleteSlotMachinePrizeParameter(aSlotMachinePrizeParameterId, aChangeTimestamp);
	}

	// ----------------------------------------------------------------------
	// DETAIL - OVERVIEW
	// ----------------------------------------------------------------------

	/**
	 * Reads the slot machine Period Overview
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachinePeriod id
	 */
	@RequestMapping(value = "/readSlotMachineOverviewDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineOverviewDefinitionData(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		BCiSlotMachineOverviewDefinitionDataOTO slotMachineOverviewDefinitionDataOTO = slotMachineConfigurationFacade.getSlotMachineOverviewDefinitionData(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineOverviewDefinitionDataOTO);
	}

	/**
	 * modifies period rules
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aSlotMachineOverviewDefinitionDataITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachineOverviewDefinitionData" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachineOverviewDefinitionData(
			ModelMap aModelMap,
			BCcgdSlotMachineOverviewDefinitionDataITO aSlotMachineOverviewDefinitionDataITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachineOverviewDefinitionData(aSlotMachineOverviewDefinitionDataITO);
	}

	// SLOT MACHINE PERIOD COPYING

	/**
	 * Gets list of available competition
	 *
	 * @param aModelMap map with output data
	 */
	@RequestMapping(value = "/readAvailableSlotMachineCopyCompetitionList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableSlotMachineCopyCompetitionList(
			ModelMap aModelMap) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineCopyingCompetitionList = slotMachineConfigurationFacade.getAvailableSlotMachineCopyingCompetitionList();
		getJsonSerializer().fillConvertedList(aModelMap, availableSlotMachineCopyingCompetitionList);
	}

	/**
	 * Gets list of available periods
	 *
	 * @param aModelMap map with output data
	 * @param aCompetitionId identifier of the competition
	 */
	@RequestMapping(value = "/readAvailableSlotMachineCopyPeriodList" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void readAvailableSlotMachineCopyPeriodList(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		List<BCiKeyValueOTO<BCcDataId, String>> availableSlotMachineCopyingPeriodList = slotMachineConfigurationFacade.getAvailableSlotMachineCopyingPeriodList(
				aCompetitionId);
		getJsonSerializer().fillConvertedList(aModelMap, availableSlotMachineCopyingPeriodList);
	}

	/**
	 * copies slot machine period
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aCopiedSlotMachinePeriodITO data
	 */
	@RequestMapping(value = "/copySlotMachinePeriod" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void copySlotMachinePeriod(
			ModelMap aModelMap,
			BCcgdCopiedSlotMachinePeriodITO aCopiedSlotMachinePeriodITO,
			BindingResult aBindingResult) {

		BCcDataId newSlotMachinePeriodId = slotMachineConfigurationFacade.copySlotMachinePeriod(aCopiedSlotMachinePeriodITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, newSlotMachinePeriodId);
	}

	// COMMON ========================================================================================================================

	/**
	 * Uploads the slot machine image
	 *
	 * @param aModelMap model map
	 * @param aFieldType BCnSlotMachineImageFieldType
	 * @param aImage image
	 * @throws IOException e
	 */
	@RequestMapping(value = "/uploadSlotMachineImage" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void uploadSlotMachineImage(
			ModelMap aModelMap,
			@RequestParam(value = "fieldType") BCnSlotMachineImageFieldType aFieldType,
			@RequestParam(value = "image") MultipartFile aImage)
			throws IOException {

		String originalFilename = aImage.getOriginalFilename();
		if (originalFilename == null) {
			throw new IllegalArgumentException("The original file name is null!");
		}

		BCigdDocumentITO doc = new BCcgdDocumentITO();
		doc.setDocumentData(aImage.getBytes());
		doc.setCreateDate(Calendar.getInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, LocaleContextHolder.getLocale()).getTime());
		doc.setDocumentExtension(BCsFileUtils.getFileExtension(originalFilename));
		doc.setDocumentName(BCsFileUtils.getFileName(originalFilename));
		doc.setTemporary(false);

		BCiSlotMachineImageFieldKeyValueOTO r = slotMachineConfigurationFacade.uploadSlotMachineImage(doc, aFieldType);
		getJsonSerializer().fillConvertedBasicData(aModelMap, r);
	}

	/**
	 * Reads the slot machine restriction browse view
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readSlotMachineRestrictionBrowseView" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineRestrictionBrowseView(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		BCiSlotMachineRestrictionBrowseViewOTO slotMachineRestrictionBrowseViewOTO = slotMachineConfigurationFacade.getSlotMachineRestrictionBrowseView(
				aCompetitionId, createSimpleFilter());
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineRestrictionBrowseViewOTO);
	}

	/**
	 * Reads the slot machine restriction detail
	 *
	 * @param aModelMap model map
	 * @param aSlotMachineRestrictionId competition id
	 */
	@RequestMapping(value = "/readSlotMachineRestrictionDetail" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineRestrictionDetail(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachineRestrictionId") BCcDataId aSlotMachineRestrictionId) {

		BCiSlotMachineRestrictionDetailOTO slotMachineRestrictionDetailOTO = slotMachineConfigurationFacade.getSlotMachineRestrictionDetail(
				aSlotMachineRestrictionId);
		getJsonSerializer().fillConvertedBasicData(aModelMap, slotMachineRestrictionDetailOTO);
	}

	/**
	 * Reads the slot machine restriction Salesman List
	 *
	 * @param aModelMap model map
	 * @param aSearchPattern - an Action name or part of salesman name defined by user
	 */
	@RequestMapping(value = "/readSlotMachineRestrictionSalesmanList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readSlotMachineRestrictionSalesmanList(
			ModelMap aModelMap,
			@RequestParam(value = "likeString", required = false) String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = slotMachineConfigurationFacade.getAvailableSlotMachineRestrictionSalesmanList(
				aSearchPattern);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads the slot machine Restriction Period List
	 *
	 * @param aModelMap model map
	 * @param aCompetitionId competition id
	 */
	@RequestMapping(value = "/readAvailableSlotMachineRestrictionPeriodList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableSlotMachineRestrictionPeriodList(
			ModelMap aModelMap,
			@RequestParam(value = "competitionId") BCcDataId aCompetitionId) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = slotMachineConfigurationFacade.getAvailableSlotMachineRestrictionPeriodList(
				aCompetitionId);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * Reads the slot machine Prize Category List
	 *
	 * @param aModelMap model map
	 * @param aSlotMachinePeriodId slotMachine period id
	 */
	@RequestMapping(value = "/readAvailableSlotMachineRestrictionPrizeCategoryList" + EXTENSION_TYPE, method = {
			RequestMethod.POST, RequestMethod.GET
	})
	public void readAvailableSlotMachineRestrictionPrizeCategoryList(
			ModelMap aModelMap,
			@RequestParam(value = "slotMachinePeriodId") BCcDataId aSlotMachinePeriodId) {

		List<BCiKeyValueOTO<BCcDataId, String>> resultData = slotMachineConfigurationFacade.getAvailableSlotMachineRestrictionPrizeCategoryList(
				aSlotMachinePeriodId);
		getJsonSerializer().fillConvertedList(aModelMap, resultData);
	}

	/**
	 * creates new restriction
	 *
	 * @param aModelMap model map
	 * @param aBindingResult result of the validation process
	 * @param aNewSlotMachineRestrictionITO data for creation process
	 */
	@RequestMapping(value = "/createSlotMachineRestriction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void createSlotMachineRestriction(
			ModelMap aModelMap,
			BCcgdNewSlotMachineRestrictionITO aNewSlotMachineRestrictionITO,
			BindingResult aBindingResult) {

		BCcDataId newSlotMachinePeriod = slotMachineConfigurationFacade.createSlotMachineRestriction(aNewSlotMachineRestrictionITO);
		this.getJsonSerializer().fillConvertedIdentifier(aModelMap, newSlotMachinePeriod);
	}

	/**
	 * modifies restriction data
	 *
	 * @param aModelMap model map
	 * @param aBindingResult binding result
	 * @param aChangedSlotMachineRestrictionITO data to be modified
	 */
	@RequestMapping(value = "/modifySlotMachineRestriction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void modifySlotMachinePeriodBaseData(
			ModelMap aModelMap,
			BCcgdChangedSlotMachineRestrictionITO aChangedSlotMachineRestrictionITO,
			BindingResult aBindingResult) {

		slotMachineConfigurationFacade.modifySlotMachineRestriction(aChangedSlotMachineRestrictionITO);
	}

	/**
	 * Deletes SlotMachine Restriction.
	 *
	 * @param aModelMap map with output data
	 * @param aSlotMachineRestrictionId restriction id
	 * @param aChangeTimestamp change time stamp
	 */
	@RequestMapping(value = "/deleteSlotMachineRestriction" + EXTENSION_TYPE, method = {
			RequestMethod.GET, RequestMethod.POST
	})
	public void deleteSlotMachineRestriction(
			ModelMap aModelMap, @RequestParam(value = "slotMachineRestrictionId") BCcDataId aSlotMachineRestrictionId,
			@RequestParam(value = "changeTimestamp") Long aChangeTimestamp) {
		slotMachineConfigurationFacade.deleteSlotMachineRestriction(aSlotMachineRestrictionId, aChangeTimestamp);
	}

}
