package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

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
import com.bcpraha.prj.sdsc.bl.common.grid.BCnLotteryRestrictionGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSpinningWheelPeriodGridViewType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSpinningWheelPrizeCategoryGridViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiChangedLotteryRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiLotteryRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiLotteryRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.config.BCiNewLotteryRestrictionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPeriodBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPrizeCategoryBaseDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiChangedSpinningWheelPrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiCopiedSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPeriodITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPrizeCategoryITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiNewSpinningWheelPrizeParameterITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryMonetaryDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategorySettingsDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCnSpinningWheelImageFieldType;

/**
 * <p>
 * Title: {@link BCiSpinningWheelConfigurationFacade}
 * </p>
 * <p>
 * Description: Spinning wheel configuration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.07.2024 11:04
 */
@Validated
public interface BCiSpinningWheelConfigurationFacade {

	/**
	 * Gets spinning wheel configuration url
	 *
	 * @param aCompetitionId the identifier of the competition
	 * @return spinning wheel configuration url
	 */
	String getSpinningWheelConfigurationUrl(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets spinning wheel configuration view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @return spinning wheel configuration view OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelConfigurationViewOTO getSpinningWheelConfigurationView(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets spinning wheel period browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aDataFilter data filter
	 * @return spinning wheel period browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPeriodBrowseViewOTO getSpinningWheelPeriodBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify spinning wheel period grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySpinningWheelPeriodGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnSpinningWheelPeriodGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelPeriodBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets spinning wheel period detail
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return spinning wheel period detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPeriodDetailOTO getSpinningWheelPeriodDetail(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel period detail for new period
	 *
	 * @param aCompetitionId Identifier of the spinning wheel period
	 * @return spinning wheel period detail
	 */
	@NotNull
	@ValidTO
	BCiSpinningWheelPeriodDetailOTO getSpinningWheelPeriodDetailForNewPeriod(@NotNull BCcDataId aCompetitionId);

	/**
	 * Creates new "spinning wheel period"
	 *
	 * @param aNewSpinningWheelPeriodITO spinning wheel period data
	 * @return Identifier of the new spinning wheel period
	 */
	BCcDataId createSpinningWheelPeriod(@NotNull @Valid @ValidTO BCiNewSpinningWheelPeriodITO aNewSpinningWheelPeriodITO);

	/**
	 * Creates new "spinning wheel period" as copy of existing period
	 *
	 * @param aCopiedSpinningWheelPeriodITO spinning wheel period data
	 * @return Identifier of the new spinning wheel period
	 */
	BCcDataId copySpinningWheelPeriod(@NotNull @Valid @ValidTO BCiCopiedSpinningWheelPeriodITO aCopiedSpinningWheelPeriodITO);

	/**
	 * Deletes existing "spinning wheel period"
	 *
	 * @param aSpinningWheelPeriodId Identifier of the "spinning wheel period"
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSpinningWheelPeriod(@NotNull BCcDataId aSpinningWheelPeriodId, @NotNull Long aChangeTimestamp);

	/**
	 * Publishes "spinning wheel period"
	 *
	 * @param aSpinningWheelPeriodId Identifier of the "spinning wheel period"
	 * @param aChangeTimestamp change timestamp
	 */
	void publishSpinningWheelPeriod(@NotNull BCcDataId aSpinningWheelPeriodId, @NotNull Long aChangeTimestamp);

	/**
	 * Withdraw "spinning wheel period"
	 *
	 * @param aSpinningWheelPeriodId Identifier of the "spinning wheel period"
	 * @param aChangeTimestamp change timestamp
	 */
	void withdrawSpinningWheelPeriod(@NotNull BCcDataId aSpinningWheelPeriodId, @NotNull Long aChangeTimestamp);

	/**
	 * Validates "spinning wheel period"
	 *
	 * @param aSpinningWheelPeriodId Identifier of the "spinning wheel period"
	 * @return message OTO
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiMessageOTO validateSpinningWheelPeriod(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets the base data of the "spinning wheel period"
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return the base data of the "spinning wheel period"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPeriodBaseDataOTO getSpinningWheelPeriodBaseData(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets the default values for creation of the new "spinning wheel period"
	 *
	 * @param aCompetitionId Identifier of the spinning wheel period
	 * @return the base data of the "spinning wheel period"
	 */
	@NotNull
	@ValidTO
	BCiSpinningWheelPeriodBaseDataOTO getSpinningWheelPeriodBaseDataForNewPeriod(@NotNull BCcDataId aCompetitionId);

	/**
	 * Modifies "spinning wheel period"
	 *
	 * @param aChangedSpinningWheelPeriodITO spinning wheel period data
	 */
	void modifySpinningWheelPeriodBaseData(@NotNull @Valid @ValidTO BCiChangedSpinningWheelPeriodBaseDataITO aChangedSpinningWheelPeriodITO);

	/**
	 * Gets the data of the "spinning wheel rules definition"
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return the base data of the "spinning wheel rules definition"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelRulesDefinitionDataOTO getSpinningWheelRulesDefinitionData(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Modifies "spinning wheel rules definition"
	 *
	 * @param aSpinningWheelRulesDefinitionDataITO spinning wheel rules definition data
	 */
	void modifySpinningWheelRulesDefinitionData(@NotNull @Valid @ValidTO BCiSpinningWheelRulesDefinitionDataITO aSpinningWheelRulesDefinitionDataITO);

	/* Spinning wheel prize category */

	/**
	 * Gets spinning wheel prize category browse view
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @param aDataFilter data filter
	 * @return spinning wheel prize category browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeCategoryBrowseViewOTO getSpinningWheelPrizeCategoryBrowseView(
			@NotNull BCcDataId aSpinningWheelPeriodId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify spinning wheel prize category grid configuration according to given view type.
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySpinningWheelPrizeCategoryGridConfiguration(
			@NotNull BCcDataId aSpinningWheelPeriodId,
			@NotNull BCnSpinningWheelPrizeCategoryGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelPrizeCategoryBrowseExportAsyncProcess(
			@NotNull BCcDataId aSpinningWheelPeriodId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets spinning wheel prize category detail
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return spinning wheel prize category detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeCategoryDetailOTO getSpinningWheelPrizeCategoryDetail(@NotNull BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Gets spinning wheel prize category detail for new category
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return spinning wheel prize category detail
	 */
	@NotNull
	@ValidTO
	BCiSpinningWheelPrizeCategoryDetailOTO getSpinningWheelPrizeCategoryDetailForNewCategory(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Creates new "spinning wheel prize category"
	 *
	 * @param aNewSpinningWheelPrizeCategoryITO spinning wheel prize category data
	 * @return Identifier of the new spinning wheel prize category
	 */
	@NotNull
	BCcDataId createSpinningWheelPrizeCategory(@NotNull @Valid @ValidTO BCiNewSpinningWheelPrizeCategoryITO aNewSpinningWheelPrizeCategoryITO);

	/**
	 * Deletes existing "spinning wheel prize category"
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the "spinning wheel prize category"
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSpinningWheelPrizeCategory(@NotNull BCcDataId aSpinningWheelPrizeCategoryId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets the base data of the "spinning wheel prize category"
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return the base data of the "spinning wheel prize category"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeCategoryBaseDataOTO getSpinningWheelPrizeCategoryBaseData(@NotNull BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Gets the base data of the "spinning wheel prize category" for new category
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return the base data of the "spinning wheel prize category"
	 */
	@NotNull
	@ValidTO
	BCiSpinningWheelPrizeCategoryBaseDataOTO getSpinningWheelPrizeCategoryBaseDataForNewCategory(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Modifies "spinning wheel prize category"
	 *
	 * @param aChangedSpinningWheelPrizeCategoryBaseDataITO spinning wheel prize category data
	 */
	void modifySpinningWheelPrizeCategoryBaseData(@NotNull @Valid @ValidTO BCiChangedSpinningWheelPrizeCategoryBaseDataITO aChangedSpinningWheelPrizeCategoryBaseDataITO);

	/**
	 * Gets the data of the "spinning wheel prize category monetary"
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return the data of the "spinning wheel prize category monetary"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeCategoryMonetaryDataOTO getSpinningWheelPrizeCategoryMonetaryData(@NotNull BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Modifies "spinning wheel prize category monetary" data
	 *
	 * @param aSpinningWheelPrizeCategoryMonetaryDataITO spinning wheel prize category monetary data
	 */
	void modifySpinningWheelPrizeCategoryMonetaryData(@NotNull @Valid @ValidTO BCiSpinningWheelPrizeCategoryMonetaryDataITO aSpinningWheelPrizeCategoryMonetaryDataITO);

	/**
	 * Gets the data of the "spinning wheel prize category settings"
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize  category
	 * @return the data of the "spinning wheel prize category settings"
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeCategorySettingsDataOTO getSpinningWheelPrizeCategorySettingsData(@NotNull BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Modifies "spinning wheel prize category settings" data
	 *
	 * @param aSpinningWheelPrizeCategorySettingsDataITO spinning wheel prize category settings data
	 */
	void modifySpinningWheelPrizeCategorySettingsData(@NotNull @Valid @ValidTO BCiSpinningWheelPrizeCategorySettingsDataITO aSpinningWheelPrizeCategorySettingsDataITO);

	/* Spinning wheel prize parameter */

	/**
	 * Gets spinning wheel prize parameter browse view
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @param aDataFilter data filter
	 * @return spinning wheel prize category browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeParameterBrowseViewOTO getSpinningWheelPrizeParameterBrowseView(
			@NotNull BCcDataId aSpinningWheelPrizeCategoryId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify spinning wheel prize parameter grid configuration according to given view type.
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @param aViewType view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifySpinningWheelPrizeParameterGridConfiguration(
			@NotNull BCcDataId aSpinningWheelPrizeCategoryId,
			@NotNull BCnSpinningWheelPrizeCategoryGridViewType aViewType, /* HPTASK marketa.jarkovska 17.07.2024 12:44 really BCnSpinningWheelPrizeCategoryGridViewType? it was in the slot machine.. */
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelPrizeParameterBrowseExportAsyncProcess(
			@NotNull BCcDataId aSpinningWheelPrizeCategoryId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getSpinningWheelPrizeParameterBrowseExport(
			@NotNull BCcDataId aSpinningWheelPrizeCategoryId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets spinning wheel prize parameter detail
	 *
	 * @param aSpinningWheelPrizeParameterId Identifier of the "spinning wheel prize parameter"
	 * @return spinning wheel prize parameter detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiSpinningWheelPrizeParameterDetailOTO getSpinningWheelPrizeParameterDetail(@NotNull BCcDataId aSpinningWheelPrizeParameterId);

	/**
	 * Gets spinning wheel prize parameter detail for new parameter
	 *
	 * @param aSpinningWheelPrizeCategoryId Identifier of the "spinning wheel prize category"
	 * @return spinning wheel prize parameter detail for new parameter
	 */
	@NotNull
	@ValidTO
	BCiSpinningWheelPrizeParameterDetailOTO getSpinningWheelPrizeParameterDetailForNewParameter(@NotNull BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Creates new "spinning wheel prize parameter"
	 *
	 * @param aNewSpinningWheelPrizeParameterITO spinning wheel prize parameter data
	 * @return Identifier of the new spinning wheel prize parameter
	 */
	BCcDataId createSpinningWheelPrizeParameter(@NotNull @Valid @ValidTO BCiNewSpinningWheelPrizeParameterITO aNewSpinningWheelPrizeParameterITO);

	/**
	 * Modifies "spinning wheel prize parameter"
	 *
	 * @param aChangedSpinningWheelPrizeParameterITO spinning wheel prize parameter data
	 */
	void modifySpinningWheelPrizeParameter(@NotNull @Valid @ValidTO BCiChangedSpinningWheelPrizeParameterITO aChangedSpinningWheelPrizeParameterITO);

	/**
	 * Deletes existing "spinning wheel period"
	 *
	 * @param aSpinningWheelPrizeParameterId Identifier of the "spinning wheel prize parameter"
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteSpinningWheelPrizeParameter(@NotNull BCcDataId aSpinningWheelPrizeParameterId, @NotNull Long aChangeTimestamp);

	/**
	 * Gets spinning wheel period draw report
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getSpinningWheelDrawReport(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel period draw report async process
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelDrawReportAsyncProcess(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel prize overview report
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getSpinningWheelPrizeOverviewReport(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel prize overview report async process
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelPrizeOverviewReportAsyncProcess(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel daily overview report
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getSpinningWheelDailyOverviewReport(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel daily overview report async process
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelDailyOverviewReportAsyncProcess(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel salesman report
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getSpinningWheelSalesmanReport(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets spinning wheel salesman report async process
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return process identifier.
	 */
	@NotNull
	String getSpinningWheelSalesmanReportAsyncProcess(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets distribute new spinning wheel prizes async process
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return process identifier.
	 */
	@NotNull
	String getDistributeNewSpinningWheelPrizesAsyncProcess(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets distribute new spinning wheel prizes async process
	 *
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return process identifier.
	 */
	@NotNull
	String getRedistributeAllSpinningWheelPrizesAsyncProcess(@NotNull BCcDataId aSpinningWheelPeriodId);

	/* Lottery restriction */

	/**
	 * Gets lottery restriction browse view
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aDataFilter data filter
	 * @return lottery restriction browse view
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiLotteryRestrictionBrowseViewOTO getLotteryRestrictionBrowseView(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiDataFilterITO<?> aDataFilter);

	/**
	 * Modify lottery restriction grid configuration according to given view type.
	 *
	 * @param aCompetitionId Identifier of the competition
	 * @param aViewType wave view type
	 * @param aGridConfiguration grid configuration to be modified
	 * @return modified grid configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiGridConfigurationOTO modifyLotteryRestrictionGridConfiguration(
			@NotNull BCcDataId aCompetitionId,
			@NotNull BCnLotteryRestrictionGridViewType aViewType,
			@NotNull @Valid @ValidTO BCiGridConfigurationOTO aGridConfiguration);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aFilter data filter
	 * @return process identifier.
	 */
	@NotNull
	String getLotteryRestrictionBrowseExportAsyncProcess(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * @param aCompetitionId Identifier of the competition
	 * @param aFilter data filter
	 * @return document ID identifying a stored document.
	 */
	@NotNull
	BCcDataId getLotteryRestrictionBrowseExport(
			@NotNull BCcDataId aCompetitionId,
			@Valid @ValidTO BCiExportDataFilterITO<?> aFilter);

	/**
	 * Gets lottery restriction detail OTO
	 *
	 * @param aLotteryRestrictionId identifier of the lottery restriction
	 * @return lottery restriction detail
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiLotteryRestrictionDetailOTO getLotteryRestrictionDetail(@NotNull BCcDataId aLotteryRestrictionId);

	/**
	 * Gets lottery restriction detail OTO
	 *
	 * @param aCompetitionId identifier of the competition
	 * @return lottery restriction detail
	 */
	@NotNull
	@ValidTO
	BCiLotteryRestrictionDetailOTO getLotteryRestrictionDetailForNewRestriction(@NotNull BCcDataId aCompetitionId);

	/**
	 * Create new lottery restriction
	 *
	 * @param aNewLotteryRestrictionITO lottery restriction data
	 * @return identifier of the new lottery restriction
	 */
	@NotNull
	BCcDataId createLotteryRestriction(@NotNull @Valid @ValidTO BCiNewLotteryRestrictionITO aNewLotteryRestrictionITO);

	/**
	 * Modifies lottery restriction
	 *
	 * @param aChangedLotteryRestrictionITO lottery restriction data
	 */
	void modifyLotteryRestriction(@NotNull @Valid @ValidTO BCiChangedLotteryRestrictionITO aChangedLotteryRestrictionITO);

	/**
	 * Deletes lottery restriction
	 *
	 * @param aLotteryRestrictionId identifier of the lottery restriction
	 * @param aChangeTimestamp change timestamp
	 */
	void deleteLotteryRestriction(@NotNull BCcDataId aLotteryRestrictionId, @NotNull Long aChangeTimestamp);

	/* Support methods */

	/**
	 * Gets list of available salesmen for the spinning wheel restriction
	 *
	 * @param aSearchPattern search pattern
	 * @return list of available salesman
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelRestrictionSalesmanList(String aSearchPattern);

	/**
	 * Gets list of available spinning wheel periods for the spinning wheel restriction
	 *
	 * @param aCompetitionId identifier of the competition
	 * @return list of available spinning wheel periods
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelRestrictionPeriodList(@NotNull BCcDataId aCompetitionId);

	/**
	 * Gets list of available spinning wheel prize categories for the spinning wheel restriction
	 *
	 * @param aSpinningWheelPeriodId identifier of the spinning wheel period
	 * @return list of available spinning wheel prize categories
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelRestrictionPrizeCategoryList(@NotNull BCcDataId aSpinningWheelPeriodId);

	/**
	 * Gets list of available spinning wheel images
	 *
	 * @param aSpinningWheelPeriodId identifier of the spinning wheel period
	 * @param aSpinningWheelPrizeCategoryId identifier of the spinning wheel prize category
	 * @return spinning wheel image list
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelImageList(
			@NotNull BCcDataId aSpinningWheelPeriodId,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * @return available competition list for the spinning wheel copying
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelCopyingCompetitionList();

	/**
	 * Gets list of available spinning wheel periods for the spinning wheel copying
	 *
	 * @param aCompetitionId identifier of the competition
	 * @return list of available spinning wheel periods
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSpinningWheelCopyingPeriodList(@NotNull BCcDataId aCompetitionId);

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
	BCiSpinningWheelImageFieldKeyValueOTO uploadSpinningWheelImage(
			@NotNull @Valid @ValidTO BCiDocumentITO aNewImageITO,
			@NotNull BCnSpinningWheelImageFieldType aFieldType);
}
