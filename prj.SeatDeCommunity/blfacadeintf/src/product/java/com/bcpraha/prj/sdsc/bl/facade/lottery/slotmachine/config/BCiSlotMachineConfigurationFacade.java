package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSlotMachinePeriodGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSlotMachinePrizeCategoryGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSlotMachineRestrictionGridViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiChangedSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiCopiedSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachinePrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiNewSlotMachineRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCnSlotMachineImageFieldType;

/**
 * <p>
 * Title: {@link BCiSlotMachineConfigurationFacade}
 * </p>
 * <p>
 * Description: Slot machine configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2017 10:29
 */
@Validated
public interface BCiSlotMachineConfigurationFacade {

	/**
	 * Gets slot machine configuration url
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return slot machine configuration url
	 */
	String getSlotMachineConfigurationUrl(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets slot machine configuration view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @return slot machine configuration view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineConfigurationViewOTO getSlotMachineConfigurationView(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets slot machine period browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aDataFilter data filter
	 * @return slot machine period browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePeriodBrowseViewOTO getSlotMachinePeriodBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine period grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySlotMachinePeriodGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnSlotMachinePeriodGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachinePeriodBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets slot machine period detail
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return slot machine period detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePeriodDetailOTO getSlotMachinePeriodDetail(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine period detail for new period
	 *
	 * @param aCompetitionId Identifier of the slot machine period
	 * @return slot machine period detail
	 */
	@NotNull
	@ValidTO
	BCiSlotMachinePeriodDetailOTO getSlotMachinePeriodDetailForNewPeriod(@NotNull BCcDataId aCompetitionId);

	/**
	 * Creates new "slot machine period"
	 *
	 * @param aNewSlotMachinePeriodITO slot machine period data
	 * @return Identifier of the new slot machine period
	 */
	BCcDataId createSlotMachinePeriod(@NotNull @Valid @ValidTO BCiNewSlotMachinePeriodITO aNewSlotMachinePeriodITO);

	/**
	 * Creates new "slot machine period" as copy of existing period
	 *
	 * @param aCopiedSlotMachinePeriodITO slot machine period data
	 * @return Identifier of the new slot machine period
	 */
	BCcDataId copySlotMachinePeriod(@NotNull @Valid @ValidTO BCiCopiedSlotMachinePeriodITO aCopiedSlotMachinePeriodITO);

	/**
	 * Deletes existing "slot machine period"
	 *
	 * @param aSlotMachinePeriodId Identifier of the "slot machine period"
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSlotMachinePeriod(@NotNull BCcDataId aSlotMachinePeriodId, @NotNull Long aChangeTimestamp);

	/**
	 * Publishes "slot machine period"
	 *
	 * @param aSlotMachinePeriodId Identifier of the "slot machine period"
	 * @param aChangeTimestamp change timestamp
	 */
	void publishSlotMachinePeriod(@NotNull BCcDataId aSlotMachinePeriodId, @NotNull Long aChangeTimestamp);

	/**
	 * Withdraw "slot machine period"
	 *
	 * @param aSlotMachinePeriodId Identifier of the "slot machine period"
	 * @param aChangeTimestamp change timestamp
	 */
	void withdrawSlotMachinePeriod(@NotNull BCcDataId aSlotMachinePeriodId, @NotNull Long aChangeTimestamp);

	/**
	 * Validates "slot machine period"
	 *
	 * @param aSlotMachinePeriodId Identifier of the "slot machine period"
	 * @return message OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMessageOTO validateSlotMachinePeriod(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets the base data of the "slot machine period"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine period"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePeriodBaseDataOTO getSlotMachinePeriodBaseData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets the default values for creation of the new "slot machine period"
	 *
	 * @param aCompetitionId Identifier of the slot machine period
	 * @return the base data of the "slot machine period"
	 */
	@NotNull
	@ValidTO
	BCiSlotMachinePeriodBaseDataOTO getSlotMachinePeriodBaseDataForNewPeriod(@NotNull BCcDataId aCompetitionId);

	/**
	 * Modifies "slot machine period"
	 *
	 * @param aChangedSlotMachinePeriodITO slot machine period data
	 */
	void modifySlotMachinePeriodBaseData(@NotNull @Valid @ValidTO BCiChangedSlotMachinePeriodBaseDataITO aChangedSlotMachinePeriodITO);

	/**
	 * Gets the data of the "slot machine info layout definition"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine info layout definition"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineInfoLayoutDefinitionDataOTO getSlotMachineInfoLayoutDefinitionData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Modifies "slot machine info layout definition"
	 *
	 * @param aSlotMachineInfoLayoutDefinitionDataITO slot machine info layout definition data
	 */
	void modifySlotMachineInfoLayoutDefinitionData(@NotNull @Valid @ValidTO BCiSlotMachineInfoLayoutDefinitionDataITO aSlotMachineInfoLayoutDefinitionDataITO);

	/**
	 * Gets the data of the "slot machine panel layout definition"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine panel layout definition"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePanelLayoutDefinitionDataOTO getSlotMachinePanelLayoutDefinitionData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Modifies "slot machine panel layout definition"
	 *
	 * @param aSlotMachinePanelLayoutDefinitionDataITO slot machine panel layout definition data
	 */
	void modifySlotMachinePanelLayoutDefinitionData(@NotNull @Valid @ValidTO BCiSlotMachinePanelLayoutDefinitionDataITO aSlotMachinePanelLayoutDefinitionDataITO);

	/**
	 * Gets the data of the "slot machine rules definition"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine rules definition"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineRulesDefinitionDataOTO getSlotMachineRulesDefinitionData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Modifies "slot machine rules definition"
	 *
	 * @param aSlotMachineRulesDefinitionDataITO slot machine rules definition data
	 */
	void modifySlotMachineRulesDefinitionData(@NotNull @Valid @ValidTO BCiSlotMachineRulesDefinitionDataITO aSlotMachineRulesDefinitionDataITO);

	/**
	 * Gets the data of the "slot machine overview definition"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine overview definition"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineOverviewDefinitionDataOTO getSlotMachineOverviewDefinitionData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Modifies "slot machine overview definition"
	 *
	 * @param aSlotMachineOverviewDefinitionDataITO slot machine overview definition data
	 */
	void modifySlotMachineOverviewDefinitionData(@NotNull @Valid @ValidTO BCiSlotMachineOverviewDefinitionDataITO aSlotMachineOverviewDefinitionDataITO);

	/**
	 * Gets the data of the "slot machine prize overview definition"
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine prize overview definition"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeOverviewDefinitionDataOTO getSlotMachinePrizeOverviewDefinitionData(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Modifies "slot machine prize overview definition"
	 *
	 * @param aSlotMachinePrizeOverviewDefinitionDataITO slot machine prize overview definition data
	 */
	void modifySlotMachinePrizeOverviewDefinitionData(@NotNull @Valid @ValidTO BCiSlotMachinePrizeOverviewDefinitionDataITO aSlotMachinePrizeOverviewDefinitionDataITO);


	/* Slot machine prize category */

	/**
	 * Gets slot machine prize category browse view
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aDataFilter data filter
	 * @return slot machine prize category browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeCategoryBrowseViewOTO getSlotMachinePrizeCategoryBrowseView(
			@NotNull BCcDataId aSlotMachinePeriodId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine prize category grid configuration according to given view type.
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySlotMachinePrizeCategoryGridConfiguration(
			@NotNull BCcDataId aSlotMachinePeriodId,
			@NotNull BCnSlotMachinePrizeCategoryGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachinePrizeCategoryBrowseExportAsyncProcess(
			@NotNull BCcDataId aSlotMachinePeriodId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets slot machine prize category detail
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return slot machine prize category detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeCategoryDetailOTO getSlotMachinePrizeCategoryDetail(@NotNull BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Gets slot machine prize category detail for new category
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return slot machine prize category detail
	 */
	@NotNull
	@ValidTO
	BCiSlotMachinePrizeCategoryDetailOTO getSlotMachinePrizeCategoryDetailForNewCategory(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Creates new "slot machine prize category"
	 *
	 * @param aNewSlotMachinePrizeCategoryITO slot machine prize category data
	 * @return Identifier of the new slot machine prize category
	 */
	@NotNull
	BCcDataId createSlotMachinePrizeCategory(@NotNull @Valid @ValidTO BCiNewSlotMachinePrizeCategoryITO aNewSlotMachinePrizeCategoryITO);

	/**
	 * Deletes existing "slot machine prize category"
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the "slot machine prize category"
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSlotMachinePrizeCategory(@NotNull BCcDataId aSlotMachinePrizeCategoryId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets the base data of the "slot machine prize category"
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return the base data of the "slot machine prize category"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeCategoryBaseDataOTO getSlotMachinePrizeCategoryBaseData(@NotNull BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Gets the base data of the "slot machine prize category" for new category
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return the base data of the "slot machine prize category"
	 */
	@NotNull
	@ValidTO
	BCiSlotMachinePrizeCategoryBaseDataOTO getSlotMachinePrizeCategoryBaseDataForNewCategory(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Modifies "slot machine prize category"
	 *
	 * @param aChangedSlotMachinePrizeCategoryBaseDataITO slot machine prize category data
	 */
	void modifySlotMachinePrizeCategoryBaseData(@NotNull @Valid @ValidTO BCiChangedSlotMachinePrizeCategoryBaseDataITO aChangedSlotMachinePrizeCategoryBaseDataITO);


	/**
	 * Gets the data of the "slot machine prize category monetary"
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return the data of the "slot machine prize category monetary"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeCategoryMonetaryDataOTO getSlotMachinePrizeCategoryMonetaryData(@NotNull BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Modifies "slot machine prize category monetary" data
	 *
	 * @param aSlotMachinePrizeCategoryMonetaryDataITO slot machine prize category monetary data
	 */
	void modifySlotMachinePrizeCategoryMonetaryData(@NotNull @Valid @ValidTO BCiSlotMachinePrizeCategoryMonetaryDataITO aSlotMachinePrizeCategoryMonetaryDataITO);
	
	/**
	 * Gets the data of the "slot machine prize category settings"
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize  category
	 * @return the data of the "slot machine prize category settings"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeCategorySettingsDataOTO getSlotMachinePrizeCategorySettingsData(@NotNull BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Modifies "slot machine prize category settings" data
	 *
	 * @param aSlotMachinePrizeCategorySettingsDataITO slot machine prize category settings data
	 */
	void modifySlotMachinePrizeCategorySettingsData(@NotNull @Valid @ValidTO BCiSlotMachinePrizeCategorySettingsDataITO aSlotMachinePrizeCategorySettingsDataITO);

	/* Slot machine prize parameter */

	/**
	 * Gets slot machine prize parameter browse view
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @param aDataFilter data filter
	 * @return slot machine prize category browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeParameterBrowseViewOTO getSlotMachinePrizeParameterBrowseView(
			@NotNull BCcDataId aSlotMachinePrizeCategoryId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine prize parameter grid configuration according to given view type.
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySlotMachinePrizeParameterGridConfiguration(
			@NotNull BCcDataId aSlotMachinePrizeCategoryId,
			@NotNull BCnSlotMachinePrizeCategoryGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachinePrizeParameterBrowseExportAsyncProcess(
			@NotNull BCcDataId aSlotMachinePrizeCategoryId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets slot machine prize parameter detail
	 *
	 * @param aSlotMachinePrizeParameterId Identifier of the "slot machine prize parameter"
	 * @return slot machine prize parameter detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachinePrizeParameterDetailOTO getSlotMachinePrizeParameterDetail(@NotNull BCcDataId aSlotMachinePrizeParameterId);

	/**
	 * Gets slot machine prize parameter detail for new parameter
	 *
	 * @param aSlotMachinePrizeCategoryId Identifier of the "slot machine prize category"
	 * @return slot machine prize parameter detail for new parameter
	 */
	@NotNull
	@ValidTO
	BCiSlotMachinePrizeParameterDetailOTO getSlotMachinePrizeParameterDetailForNewParameter(@NotNull BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Creates new "slot machine prize parameter"
	 *
	 * @param aNewSlotMachinePrizeParameterITO slot machine prize parameter data
	 * @return Identifier of the new slot machine prize parameter
	 */
	BCcDataId createSlotMachinePrizeParameter(@NotNull @Valid @ValidTO BCiNewSlotMachinePrizeParameterITO aNewSlotMachinePrizeParameterITO);

	/**
	 * Modifies "slot machine prize parameter"
	 *
	 * @param aChangedSlotMachinePrizeParameterITO slot machine prize parameter data
	 */
	void modifySlotMachinePrizeParameter(@NotNull @Valid @ValidTO BCiChangedSlotMachinePrizeParameterITO aChangedSlotMachinePrizeParameterITO);

	/**
	 * Deletes existing "slot machine period"
	 *
	 * @param aSlotMachinePrizeParameterId Identifier of the "slot machine prize parameter"
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSlotMachinePrizeParameter(@NotNull BCcDataId aSlotMachinePrizeParameterId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets slot machine period draw report async process
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachineDrawReportAsyncProcess(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine prize overview report async process
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachinePrizeOverviewReportAsyncProcess(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine daily overview report async process
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachineDailyOverviewReportAsyncProcess(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets slot machine salesman report async process
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachineSalesmanReportAsyncProcess(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets distribute new slot machine prizes async process
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return process identifier.
	 */
	@NotNull
	String getDistributeNewSlotMachinePrizesAsyncProcess(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets distribute new slot machine prizes async process
	 *
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return process identifier.
	 */
	@NotNull
	String getRedistributeAllSlotMachinePrizesAsyncProcess(@NotNull BCcDataId aSlotMachinePeriodId);

	/* Slot machine restriction */

	/**
	 * Gets slot machine restriction browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aDataFilter data filter
	 * @return slot machine restriction browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineRestrictionBrowseViewOTO getSlotMachineRestrictionBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify slot machine restriction grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySlotMachineRestrictionGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnSlotMachineRestrictionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSlotMachineRestrictionBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets slot machine restriction detail OTO
	 *
	 * @param aSlotMachineRestrictionId identifier of the slot machine restriction
	 * @return slot machine restriction detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineRestrictionDetailOTO getSlotMachineRestrictionDetail(@NotNull BCcDataId aSlotMachineRestrictionId);

	/**
	 * Gets slot machine restriction detail OTO
	 *
	 * @param aCompetitionId identifier of the competition
	 * @return slot machine restriction detail
	 */
	@NotNull
	@ValidTO
	BCiSlotMachineRestrictionDetailOTO getSlotMachineRestrictionDetailForNewRestriction(@NotNull BCcDataId aCompetitionId);

	/**
	 * Create new slot machine restriction
	 *
	 * @param aNewSlotMachineRestrictionITO slot machine restriction data
	 * @return identifier of the new slot machine restriction
	 */
	@NotNull
	BCcDataId createSlotMachineRestriction(@NotNull @Valid @ValidTO BCiNewSlotMachineRestrictionITO aNewSlotMachineRestrictionITO);

	/**
	 * Modifies slot machine restriction
	 *
	 * @param aChangedSlotMachineRestrictionITO slot machine restriction data
	 */
	void modifySlotMachineRestriction(@NotNull @Valid @ValidTO BCiChangedSlotMachineRestrictionITO aChangedSlotMachineRestrictionITO);

	/**
	 * Deletes slot machine restriction
	 *
	 * @param aSlotMachineRestrictionId identifier of the slot machine restriction
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSlotMachineRestriction(@NotNull BCcDataId aSlotMachineRestrictionId, @NotNull Long aChangeTimestamp);


	/* Support methods */

	/**
	 * Gets list of available salesmen for the slot machine restriction
	 *
	 * @param aSearchPattern search pattern
	 * @return list of available salesman
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineRestrictionSalesmanList(String aSearchPattern);

	/**
	 * Gets list of available slot machine periods for the slot machine restriction
	 *
	 * @param aCompetitionId identifier of the competition
	 * @return list of available slot machine periods
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineRestrictionPeriodList(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets list of available slot machine prize categories for the slot machine restriction
	 *
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 * @return list of available slot machine prize categories
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineRestrictionPrizeCategoryList(@NotNull BCcDataId aSlotMachinePeriodId);

	/**
	 * Gets list of available slot machine images
	 *
	 * @param aSlotMachinePeriodId identifier of the slot machine period
	 * @param aSlotMachinePrizeCategoryId identifier of the slot machine prize category
	 * @return slot machine image list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineImageList(
			@NotNull BCcDataId aSlotMachinePeriodId,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * @return available competition list for the slot machine copying
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineCopyingCompetitionList();

	/**
	 * Gets list of available slot machine periods for the slot machine copying
	 *
	 * @param aCompetitionId identifier of the competition
	 * @return list of available slot machine periods
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSlotMachineCopyingPeriodList(@NotNull BCcDataId aCompetitionId);

	/**
	 * Uploads image field descriptor
	 *
	 * @param aNewImageITO new image ITO
	 * @param aFieldType field type
	 * @return image field descriptor
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSlotMachineImageFieldKeyValueOTO uploadSlotMachineImage(
			@NotNull @Valid @ValidTO BCiDocumentITO aNewImageITO,
			@NotNull BCnSlotMachineImageFieldType aFieldType);

}
