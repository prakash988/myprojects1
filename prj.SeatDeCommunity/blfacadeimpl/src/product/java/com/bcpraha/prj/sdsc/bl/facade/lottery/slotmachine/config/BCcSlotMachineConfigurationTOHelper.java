package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.config;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnImageType;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config.BCiSlotMachineRestrictionItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCsLocalizedEnumUtils;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineImageKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachineOverviewPuzzleDefinitionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCcgdSlotMachinePrizeParameterOptionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineImageKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineOverviewPuzzleDefinitionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePreviewDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachinePrizeParameterOptionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCiSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineImageFieldKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineImageKeyValueOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineInfoLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineOverviewPuzzleDefinitionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePanelLayoutDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePreviewDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategoryBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategoryMonetaryDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeCategorySettingsDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeOverviewDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeParameterBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeParameterDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachinePrizeParameterOptionItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineRestrictionBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineRestrictionDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCigdSlotMachineRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config.BCnSlotMachineImageFieldType;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionOptionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineButtonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePrizeOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePuzzleEO;
import com.bcpraha.prj.sdsc.dal.eo.prize.BCcPrizeDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcResponsiveImageEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineConfigurationTOHelper}
 * </p>
 * <p>
 * Description: Slot machine configuration TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.09.2017 10:46
 */
@Service
public class BCcSlotMachineConfigurationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSlotMachineConfigurationViewOTO}
	 *
	 * @param aSlotMachineConfigurationViewOTO TO to fill
	 * @param aCompetitionEO competition EO
	 * @param aViewSlotMachinePeriodListPermissionLevel permission level
	 * @param aViewSlotMachineRestrictionListPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachineConfigurationViewOTO fillSlotMachineConfigurationViewOTO(
			BCigdSlotMachineConfigurationViewOTO aSlotMachineConfigurationViewOTO,
			BCcCompetitionEO aCompetitionEO,
			BCnPermissionLevel aViewSlotMachinePeriodListPermissionLevel,
			BCnPermissionLevel aViewSlotMachineRestrictionListPermissionLevel) {

		aSlotMachineConfigurationViewOTO.setCompetitionId(aCompetitionEO.getCompetitionId());
		aSlotMachineConfigurationViewOTO.setCompetitionName(aCompetitionEO.getCompetitionName());
		aSlotMachineConfigurationViewOTO.setDisplaySince(aCompetitionEO.getDisplaySince());
		aSlotMachineConfigurationViewOTO.setDisplayUntil(aCompetitionEO.getDisplayUntil());
		aSlotMachineConfigurationViewOTO.setViewSlotMachinePeriodListPermissionLevel(aViewSlotMachinePeriodListPermissionLevel);
		aSlotMachineConfigurationViewOTO.setViewSlotMachineRestrictionListPermissionLevel(aViewSlotMachineRestrictionListPermissionLevel);

		return aSlotMachineConfigurationViewOTO;
	}

	/**
	 * Fills {@link BCigdSlotMachinePeriodBrowseViewOTO}
	 *
	 * @param aSlotMachinePeriodBrowseViewOTO TO to fill
	 * @param aData data
	 * @param aTotalCount count
	 * @param aSlotMachinePeriodCreationPermissionLevel permission level
	 * @param aSlotMachinePeriodCopyingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePeriodBrowseViewOTO fillSlotMachinePeriodBrowseViewOTO(
			BCigdSlotMachinePeriodBrowseViewOTO aSlotMachinePeriodBrowseViewOTO,
			List<BCiSlotMachinePeriodItemOTO> aData,
			Long aTotalCount,
			BCnPermissionLevel aSlotMachinePeriodCreationPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodCopyingPermissionLevel) {

		fillBaseDataList(aSlotMachinePeriodBrowseViewOTO, aData, aTotalCount);
		aSlotMachinePeriodBrowseViewOTO.setSlotMachinePeriodCreationPermissionLevel(aSlotMachinePeriodCreationPermissionLevel);
		aSlotMachinePeriodBrowseViewOTO.setSlotMachinePeriodCopyingPermissionLevel(aSlotMachinePeriodCopyingPermissionLevel);

		return aSlotMachinePeriodBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePeriodDetailOTO}
	 *
	 * @param aSlotMachinePeriodDetailOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period
	 * @param aSlotMachinePeriodExtraSecurityActionOTO extra security action
	 * @param aSlotMachinePeriodDeletionPermissionLevel permission level
	 * @param aSlotMachinePeriodPublicationPermissionLevel permission level
	 * @param aSlotMachinePeriodWithdrawalPermissionLevel permission level
	 * @param aSlotMachinePeriodValidationPermissionLevel permission level
	 * @param aSlotMachinePeriodBaseDataViewingPermissionLevel permission level
	 * @param aSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachineRulesDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachineOverviewDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryListViewingPermissionLevel permission level
	 * @param aSlotMachinePreviewViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSlotMachinePeriodDetailOTO fillSlotMachinePeriodDetailOTO(
			BCigdSlotMachinePeriodDetailOTO aSlotMachinePeriodDetailOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCiSlotMachinePeriodExtraSecurityActionOTO aSlotMachinePeriodExtraSecurityActionOTO,
			BCnPermissionLevel aSlotMachinePeriodDeletionPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodPublicationPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodWithdrawalPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodValidationPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodBaseDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachineRulesDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachineOverviewDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryListViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePreviewViewingPermissionLevel) {

		BCcSlotMachineInfoEO slotMachineInfoEO = aSlotMachinePeriodEO.getSlotMachineInfo();
		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();

		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());

		aSlotMachinePeriodDetailOTO.setState(aSlotMachinePeriodEO.getSlotMachinePeriodState());
		aSlotMachinePeriodDetailOTO.setSlotMachineMode(aSlotMachinePeriodEO.getSlotMachineMode());
		aSlotMachinePeriodDetailOTO.setPeriodName(lotteryPeriodEO.getLotteryPeriodName());
		aSlotMachinePeriodDetailOTO.setTitle(slotMachineInfoEO.getTitle());
		aSlotMachinePeriodDetailOTO.setValidSince(lotteryPeriodEO.getValidSince());
		aSlotMachinePeriodDetailOTO.setValidUntil(lotteryPeriodEO.getValidUntil());
		aSlotMachinePeriodDetailOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());

		aSlotMachinePeriodDetailOTO.setExtraSecurityAction(aSlotMachinePeriodExtraSecurityActionOTO);

		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodDeletionPermissionLevel(aSlotMachinePeriodDeletionPermissionLevel);
		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodPublicationPermissionLevel(aSlotMachinePeriodPublicationPermissionLevel);
		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodWithdrawalPermissionLevel(aSlotMachinePeriodWithdrawalPermissionLevel);
		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodValidationPermissionLevel(aSlotMachinePeriodValidationPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePeriodBaseDataPermissionLevel(aSlotMachinePeriodBaseDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachineInfoLayoutDefinitionDataPermissionLevel(
				aSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePanelLayoutDefinitionDataPermissionLevel(
				aSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachineRulesDefinitionDataPermissionLevel(aSlotMachineRulesDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachineOverviewDefinitionDataPermissionLevel(
				aSlotMachineOverviewDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePrizeOverviewDefinitionDataPermissionLevel(
				aSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePrizeCategoryListPermissionLevel(aSlotMachinePrizeCategoryListViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePreviewPermissionLevel(aSlotMachinePreviewViewingPermissionLevel);

		return aSlotMachinePeriodDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePeriodDetailOTO}
	 *
	 * @param aSlotMachinePeriodDetailOTO TO to fill
	 * @param aSlotMachinePeriodDeletionPermissionLevel permission level
	 * @param aSlotMachinePeriodPublicationPermissionLevel permission level
	 * @param aSlotMachinePeriodWithdrawalPermissionLevel permission level
	 * @param aSlotMachinePeriodValidationPermissionLevel permission level
	 * @param aSlotMachinePeriodBaseDataViewingPermissionLevel permission level
	 * @param aSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachineRulesDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachineOverviewDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryListViewingPermissionLevel permission level
	 * @param aSlotMachinePreviewViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSlotMachinePeriodDetailOTO fillSlotMachinePeriodDetailOTOForNewPeriod(
			BCigdSlotMachinePeriodDetailOTO aSlotMachinePeriodDetailOTO,
			BCnPermissionLevel aSlotMachinePeriodDeletionPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodPublicationPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodWithdrawalPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodValidationPermissionLevel,
			BCnPermissionLevel aSlotMachinePeriodBaseDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachineRulesDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachineOverviewDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryListViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePreviewViewingPermissionLevel) {

		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodId(null);
		aSlotMachinePeriodDetailOTO.setState(BCnSlotMachinePeriodState.INVALID);
		aSlotMachinePeriodDetailOTO.setSlotMachineMode(BCnSlotMachineMode.SIMPLE);
		aSlotMachinePeriodDetailOTO.setPeriodName(null);
		aSlotMachinePeriodDetailOTO.setTitle(null);
		aSlotMachinePeriodDetailOTO.setValidSince(null);
		aSlotMachinePeriodDetailOTO.setValidUntil(null);
		aSlotMachinePeriodDetailOTO.setChangeTimestamp(null);

		aSlotMachinePeriodDetailOTO.setExtraSecurityAction(null);

		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodDeletionPermissionLevel(aSlotMachinePeriodDeletionPermissionLevel);
		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodPublicationPermissionLevel(aSlotMachinePeriodPublicationPermissionLevel);
		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodWithdrawalPermissionLevel(aSlotMachinePeriodWithdrawalPermissionLevel);
		aSlotMachinePeriodDetailOTO.setSlotMachinePeriodValidationPermissionLevel(aSlotMachinePeriodValidationPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePeriodBaseDataPermissionLevel(aSlotMachinePeriodBaseDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachineInfoLayoutDefinitionDataPermissionLevel(
				aSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePanelLayoutDefinitionDataPermissionLevel(
				aSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachineRulesDefinitionDataPermissionLevel(aSlotMachineRulesDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachineOverviewDefinitionDataPermissionLevel(
				aSlotMachineOverviewDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePrizeOverviewDefinitionDataPermissionLevel(
				aSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePrizeCategoryListPermissionLevel(aSlotMachinePrizeCategoryListViewingPermissionLevel);
		aSlotMachinePeriodDetailOTO.setViewSlotMachinePreviewPermissionLevel(aSlotMachinePreviewViewingPermissionLevel);

		return aSlotMachinePeriodDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePeriodExtraSecurityActionOTO}
	 *
	 * @param aSlotMachinePeriodExtraSecurityActionOTO TO to fill
	 * @param aSlotMachineDrawReportGenerationPermissionLevel permission level
	 * @param aSlotMachinePrizeOverviewReportGenerationPermissionLevel permission level
	 * @param aSlotMachineDailyOverviewReportGenerationPermissionLevel permission level
	 * @param aSlotMachineSalesmanReportGenerationPermissionLevel permission level
	 * @param aSlotMachinePrizesDistributionPermissionLevel permission level
	 * @param aSlotMachinePrizesRedistributionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePeriodExtraSecurityActionOTO fillSlotMachinePeriodExtraSecurityActionOTO(
			BCigdSlotMachinePeriodExtraSecurityActionOTO aSlotMachinePeriodExtraSecurityActionOTO,
			BCnPermissionLevel aSlotMachineDrawReportGenerationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeOverviewReportGenerationPermissionLevel,
			BCnPermissionLevel aSlotMachineDailyOverviewReportGenerationPermissionLevel,
			BCnPermissionLevel aSlotMachineSalesmanReportGenerationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizesDistributionPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizesRedistributionPermissionLevel) {

		aSlotMachinePeriodExtraSecurityActionOTO.setSlotMachineDrawReportGenerationPermissionLevel(
				aSlotMachineDrawReportGenerationPermissionLevel);
		aSlotMachinePeriodExtraSecurityActionOTO.setSlotMachinePrizeOverviewReportGenerationPermissionLevel(
				aSlotMachinePrizeOverviewReportGenerationPermissionLevel);
		aSlotMachinePeriodExtraSecurityActionOTO.setSlotMachineDailyOverviewReportGenerationPermissionLevel(
				aSlotMachineDailyOverviewReportGenerationPermissionLevel);
		aSlotMachinePeriodExtraSecurityActionOTO.setSlotMachineSalesmanReportGenerationPermissionLevel(
				aSlotMachineSalesmanReportGenerationPermissionLevel);
		aSlotMachinePeriodExtraSecurityActionOTO.setNewSlotMachinePrizesDistributionPermissionLevel(
				aSlotMachinePrizesDistributionPermissionLevel);
		aSlotMachinePeriodExtraSecurityActionOTO.setAllSlotMachinePrizesRedistributionPermissionLevel(
				aSlotMachinePrizesRedistributionPermissionLevel);

		return aSlotMachinePeriodExtraSecurityActionOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePeriodBaseDataOTO}
	 *
	 * @param aSlotMachinePeriodBaseDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aSlotMachinePeriodBaseDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePeriodBaseDataOTO fillSlotMachinePeriodBaseDataOTO(
			BCigdSlotMachinePeriodBaseDataOTO aSlotMachinePeriodBaseDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnPermissionLevel aSlotMachinePeriodBaseDataModificationPermissionLevel) {

		BCcSlotMachineInfoEO slotMachineInfoEO = aSlotMachinePeriodEO.getSlotMachineInfo();
		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();

		aSlotMachinePeriodBaseDataOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachinePeriodBaseDataOTO.setValidSince(lotteryPeriodEO.getValidSince());
		aSlotMachinePeriodBaseDataOTO.setValidUntil(lotteryPeriodEO.getValidUntil());
		aSlotMachinePeriodBaseDataOTO.setPeriodName(lotteryPeriodEO.getLotteryPeriodName());
		aSlotMachinePeriodBaseDataOTO.setTitle(slotMachineInfoEO.getTitle());
		aSlotMachinePeriodBaseDataOTO.setTopLine(slotMachineInfoEO.getTopLine());
		aSlotMachinePeriodBaseDataOTO.setDescription(slotMachineInfoEO.getDescription());
		aSlotMachinePeriodBaseDataOTO.setSlotMachineMode(aSlotMachinePeriodEO.getSlotMachineMode());
		aSlotMachinePeriodBaseDataOTO.setSlotMachineTheme(aSlotMachinePeriodEO.getSlotMachineTheme());
		aSlotMachinePeriodBaseDataOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());

		aSlotMachinePeriodBaseDataOTO.setSlotMachinePeriodBaseDataModificationPermissionLevel(
				aSlotMachinePeriodBaseDataModificationPermissionLevel);

		return aSlotMachinePeriodBaseDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePeriodBaseDataOTO}
	 *
	 * @param aSlotMachinePeriodBaseDataOTO TO to fill
	 * @param aSlotMachinePeriodBaseDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePeriodBaseDataOTO fillSlotMachinePeriodBaseDataOTOForNewPeriod(
			BCigdSlotMachinePeriodBaseDataOTO aSlotMachinePeriodBaseDataOTO,
			BCnPermissionLevel aSlotMachinePeriodBaseDataModificationPermissionLevel) {

		aSlotMachinePeriodBaseDataOTO.setSlotMachinePeriodId(null);
		aSlotMachinePeriodBaseDataOTO.setValidSince(null);
		aSlotMachinePeriodBaseDataOTO.setValidUntil(null);
		aSlotMachinePeriodBaseDataOTO.setPeriodName(null);
		aSlotMachinePeriodBaseDataOTO.setTitle(null);
		aSlotMachinePeriodBaseDataOTO.setTopLine(null);
		aSlotMachinePeriodBaseDataOTO.setDescription(null);
		aSlotMachinePeriodBaseDataOTO.setSlotMachineMode(null);
		aSlotMachinePeriodBaseDataOTO.setSlotMachineTheme(null);
		aSlotMachinePeriodBaseDataOTO.setChangeTimestamp(null);

		aSlotMachinePeriodBaseDataOTO.setSlotMachinePeriodBaseDataModificationPermissionLevel(
				aSlotMachinePeriodBaseDataModificationPermissionLevel);

		return aSlotMachinePeriodBaseDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineInfoLayoutDefinitionDataOTO}
	 *
	 * @param aSlotMachineInfoLayoutDefinitionDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period
	 * @param aSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachineInfoLayoutDefinitionDataOTO fillSlotMachineInfoLayoutDefinitionDataOTO(
			BCigdSlotMachineInfoLayoutDefinitionDataOTO aSlotMachineInfoLayoutDefinitionDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnPermissionLevel aSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel) {

		BCcSlotMachineInfoEO slotMachineInfoEO = aSlotMachinePeriodEO.getSlotMachineInfo();

		aSlotMachineInfoLayoutDefinitionDataOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachineInfoLayoutDefinitionDataOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());

		aSlotMachineInfoLayoutDefinitionDataOTO.setCurrentPrizeLabel(
				getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getCurrentPrizeLabel));
		aSlotMachineInfoLayoutDefinitionDataOTO.setCurrentPrizeText(
				getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getCurrentPrizeText));
		aSlotMachineInfoLayoutDefinitionDataOTO.setWinningSlotMachineImageLabel(
				getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getWinningSlotMachineImageLabel));
		aSlotMachineInfoLayoutDefinitionDataOTO.setCoinsPerAttemptLabel(
				getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getCoinsPerAttemptLabel));
		aSlotMachineInfoLayoutDefinitionDataOTO.setAvailableCoinsLabel(
				getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getAvailableCoinsLabel));
		aSlotMachineInfoLayoutDefinitionDataOTO.setAvailableExtraCoinsLabel(
				getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getAvailableExtraCoinsLabel));

		aSlotMachineInfoLayoutDefinitionDataOTO.setWinningSlotMachineImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getWinningSlotMachineImage),
						BCnSlotMachineImageFieldType.WINNING_SLOT_MACHINE));

		BCcSlotMachineButtonEO startButtonEO = getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getStartButton);

		aSlotMachineInfoLayoutDefinitionDataOTO.setStartButtonEnabledImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						startButtonEO != null ? startButtonEO.getEnabledButtonImage() : null,
						BCnSlotMachineImageFieldType.START_BUTTON));
		aSlotMachineInfoLayoutDefinitionDataOTO.setStartButtonDisabledImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						startButtonEO != null ? startButtonEO.getDisabledButtonImage() : null,
						BCnSlotMachineImageFieldType.START_BUTTON));
		aSlotMachineInfoLayoutDefinitionDataOTO.setStartButtonPressedImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						startButtonEO != null ? startButtonEO.getPressedButtonImage() : null,
						BCnSlotMachineImageFieldType.START_BUTTON));

		BCcSlotMachineButtonEO extraStartButtonEO = getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getExtraStartButton);

		aSlotMachineInfoLayoutDefinitionDataOTO.setExtraStartButtonEnabledImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						extraStartButtonEO != null ? extraStartButtonEO.getEnabledButtonImage() : null,
						BCnSlotMachineImageFieldType.EXTRA_START_BUTTON));
		aSlotMachineInfoLayoutDefinitionDataOTO.setExtraStartButtonDisabledImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						extraStartButtonEO != null ? extraStartButtonEO.getDisabledButtonImage() : null,
						BCnSlotMachineImageFieldType.EXTRA_START_BUTTON));
		aSlotMachineInfoLayoutDefinitionDataOTO.setExtraStartButtonPressedImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						extraStartButtonEO != null ? extraStartButtonEO.getPressedButtonImage() : null,
						BCnSlotMachineImageFieldType.EXTRA_START_BUTTON));

		BCcSlotMachineButtonEO stopButtonEO = getValueOrNull(slotMachineInfoEO, BCcSlotMachineInfoEO::getStopButton);

		aSlotMachineInfoLayoutDefinitionDataOTO.setStopButtonEnabledImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						stopButtonEO != null ? stopButtonEO.getEnabledButtonImage() : null,
						BCnSlotMachineImageFieldType.STOP_BUTTON));
		aSlotMachineInfoLayoutDefinitionDataOTO.setStopButtonDisabledImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						stopButtonEO != null ? stopButtonEO.getDisabledButtonImage() : null,
						BCnSlotMachineImageFieldType.STOP_BUTTON));
		aSlotMachineInfoLayoutDefinitionDataOTO.setStopButtonPressedImage(
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						stopButtonEO != null ? stopButtonEO.getPressedButtonImage() : null,
						BCnSlotMachineImageFieldType.STOP_BUTTON));

		aSlotMachineInfoLayoutDefinitionDataOTO.setSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel(
				aSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel);

		return aSlotMachineInfoLayoutDefinitionDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePanelLayoutDefinitionDataOTO}
	 *
	 * @param aSlotMachinePanelLayoutDefinitionDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdSlotMachinePanelLayoutDefinitionDataOTO fillSlotMachinePanelLayoutDefinitionDataOTO(
			BCigdSlotMachinePanelLayoutDefinitionDataOTO aSlotMachinePanelLayoutDefinitionDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnPermissionLevel aSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel) {

		BCcSlotMachinePanelEO slotMachinePanelEO = aSlotMachinePeriodEO.getSlotMachinePanel();
		BCcSlotMachineBoxEO slotMachineBoxEO = getValueOrNull(slotMachinePanelEO, BCcSlotMachinePanelEO::getSlotMachineBox);

		Collection<BCcSlotMachineImageEO> emptySlotMachineImageList = Collections.emptyList();
		Collection<BCcSlotMachineImageEO> slotMachineImageCollection = getValueOrDefault(
				slotMachineBoxEO,
				BCcSlotMachineBoxEO::getSlotMachineImageCollection,
				emptySlotMachineImageList);
		List<BCiSlotMachineImageKeyValueOTO> slotMachineImageList = slotMachineImageCollection.stream().sorted(Comparator.comparing(
				BCcSlotMachineImageEO::getSortOrder)).map(
				e -> fillSlotMachineImageKeyValueOTO(
						new BCcgdSlotMachineImageKeyValueOTO(),
						e)).collect(Collectors.toList());

		BCigdSlotMachineImageKeyValueOTO slotMachineImageKeyValueOTO = fillSlotMachineImageKeyValueOTO(
				new BCcgdSlotMachineImageKeyValueOTO(),
				null);

		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachinePanelLayoutDefinitionDataOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());
		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachinePanelBackgroundImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(slotMachinePanelEO, BCcSlotMachinePanelEO::getBackgroundImage),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_PANEL));
		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachineBoxBackgroundImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getBackgroundImage),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_BOX));
		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachineImageList(slotMachineImageList);
		aSlotMachinePanelLayoutDefinitionDataOTO.setDefaultSlotMachineImage(slotMachineImageKeyValueOTO);
		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachineX(getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getX));
		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachineY(getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getY));
		aSlotMachinePanelLayoutDefinitionDataOTO.setLeverX(getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getLeverX));
		aSlotMachinePanelLayoutDefinitionDataOTO.setLeverY(getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getLeverY));
		aSlotMachinePanelLayoutDefinitionDataOTO.setLeverImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getLeverImage),
				BCnSlotMachineImageFieldType.LEVER));
		aSlotMachinePanelLayoutDefinitionDataOTO.setLeverAnimation(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getLeverAnimation),
				BCnSlotMachineImageFieldType.LEVER));
		aSlotMachinePanelLayoutDefinitionDataOTO.setLeverStartDelay(getValueOrNull(slotMachineBoxEO, BCcSlotMachineBoxEO::getStartDelay));

		aSlotMachinePanelLayoutDefinitionDataOTO.setSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel(
				aSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel);

		return aSlotMachinePanelLayoutDefinitionDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineImageKeyValueOTO}
	 *
	 * @param aSlotMachineImageKeyValueOTO TO to fill
	 * @param aSlotMachineImageEO slot machine image EO
	 * @return Filled TO
	 */
	public BCigdSlotMachineImageKeyValueOTO fillSlotMachineImageKeyValueOTO(
			BCigdSlotMachineImageKeyValueOTO aSlotMachineImageKeyValueOTO,
			BCcSlotMachineImageEO aSlotMachineImageEO) {

		fillSlotMachineImageFieldKeyValueOTO(
				aSlotMachineImageKeyValueOTO,
				getValueOrNull(aSlotMachineImageEO, BCcSlotMachineImageEO::getImage),
				BCnSlotMachineImageFieldType.SLOT_MACHINE_IMAGE);

		aSlotMachineImageKeyValueOTO.setSlotMachineImageId(getValueOrNull(aSlotMachineImageEO, BCcSlotMachineImageEO::getSlotMachineImageId));
		aSlotMachineImageKeyValueOTO.setTitle(getValueOrNull(aSlotMachineImageEO, BCcSlotMachineImageEO::getTitle));

		return aSlotMachineImageKeyValueOTO;
	}

	/**
	 * Fills {@link BCiKeyValueOTO}
	 *
	 * @param aKeyValueOTO TO to fill
	 * @param aSlotMachineImageEO slot machine image EO
	 * @return Filled TO
	 */
	public BCigdKeyValueOTO<BCcDataId, String> fillSlotMachineImageKeyValueOTO(
			BCigdKeyValueOTO<BCcDataId, String> aKeyValueOTO,
			BCcSlotMachineImageEO aSlotMachineImageEO) {

		String title = aSlotMachineImageEO.getTitle() != null ? aSlotMachineImageEO.getTitle() : "";
		title += " (" + aSlotMachineImageEO.getImage().getFileName() + ")";

		fillKeyValueOTO(aKeyValueOTO, aSlotMachineImageEO.getSlotMachineImageId(), title);

		return aKeyValueOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineRulesDefinitionDataOTO}
	 *
	 * @param aSlotMachineRulesDefinitionDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aMinimalNoPrizeCount minimal no prize count
	 * @param aSlotMachineRulesDefinitionDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachineRulesDefinitionDataOTO fillSlotMachineRulesDefinitionDataOTO(
			BCigdSlotMachineRulesDefinitionDataOTO aSlotMachineRulesDefinitionDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			Integer aMinimalNoPrizeCount,
			BCnPermissionLevel aSlotMachineRulesDefinitionDataModificationPermissionLevel) {

		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();

		aSlotMachineRulesDefinitionDataOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachineRulesDefinitionDataOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());
		aSlotMachineRulesDefinitionDataOTO.setNoPrizeCount(lotteryPeriodEO.getNoPrizeCount());
		aSlotMachineRulesDefinitionDataOTO.setMaximalDrawsPerDay(aSlotMachinePeriodEO.getMaximalDrawsPerDay());
		aSlotMachineRulesDefinitionDataOTO.setMaximalWonPrizes(aSlotMachinePeriodEO.getMaximalWonPrizes());
		aSlotMachineRulesDefinitionDataOTO.setCoinsPerAttempt(aSlotMachinePeriodEO.getCoinsPerAttempt());
		aSlotMachineRulesDefinitionDataOTO.setMinimalCoinsForWin(aSlotMachinePeriodEO.getMinimalCoinsForWin());
		aSlotMachineRulesDefinitionDataOTO.setMinimalNoWinningDraws(aSlotMachinePeriodEO.getMinimalNoWinningDraws());
		aSlotMachineRulesDefinitionDataOTO.setMinimalNoPrizeCount(aMinimalNoPrizeCount);

		aSlotMachineRulesDefinitionDataOTO.setSlotMachineRulesDefinitionDataModificationPermissionLevel(
				aSlotMachineRulesDefinitionDataModificationPermissionLevel);

		return aSlotMachineRulesDefinitionDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineOverviewDefinitionDataOTO}
	 *
	 * @param aSlotMachineOverviewDefinitionDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period
	 * @param aSlotMachineOverviewDefinitionDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachineOverviewDefinitionDataOTO fillSlotMachineOverviewDefinitionDataOTO(
			BCigdSlotMachineOverviewDefinitionDataOTO aSlotMachineOverviewDefinitionDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnPermissionLevel aSlotMachineOverviewDefinitionDataModificationPermissionLevel) {

		BCcSlotMachineOverviewEO slotMachineOverviewEO = aSlotMachinePeriodEO.getSlotMachineOverview();

		aSlotMachineOverviewDefinitionDataOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachineOverviewDefinitionDataOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());
		aSlotMachineOverviewDefinitionDataOTO.setTitle(getValueOrNull(slotMachineOverviewEO, BCcSlotMachineOverviewEO::getTitle));
		aSlotMachineOverviewDefinitionDataOTO.setBackgroundImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(slotMachineOverviewEO, BCcSlotMachineOverviewEO::getBackgroundImage),
				BCnSlotMachineImageFieldType.OVERVIEW_BACKGROUND));
		aSlotMachineOverviewDefinitionDataOTO.setPuzzleActive(getValueOrDefault(
				slotMachineOverviewEO,
				BCcSlotMachineOverviewEO::isPuzzleActive,
				false));

		Collection<BCcSlotMachinePuzzleEO> emptySlotMachinePuzzleList = Collections.emptyList();
		Collection<BCcSlotMachinePuzzleEO> puzzleCollection = getValueOrDefault(
				slotMachineOverviewEO,
				BCcSlotMachineOverviewEO::getSlotMachinePuzzleCollection,
				emptySlotMachinePuzzleList);

		Map<Integer, BCcSlotMachinePuzzleEO> puzzleMap = puzzleCollection.stream()
				.collect(Collectors.toMap(BCcSlotMachinePuzzleEO::getPuzzlePosition, e -> e));

		aSlotMachineOverviewDefinitionDataOTO.setPuzzleDefinition1(
				fillSlotMachineOverviewPuzzleDefinitionOTO(new BCcgdSlotMachineOverviewPuzzleDefinitionOTO(), puzzleMap.get(1)));
		aSlotMachineOverviewDefinitionDataOTO.setPuzzleDefinition2(
				fillSlotMachineOverviewPuzzleDefinitionOTO(new BCcgdSlotMachineOverviewPuzzleDefinitionOTO(), puzzleMap.get(2)));
		aSlotMachineOverviewDefinitionDataOTO.setPuzzleDefinition3(
				fillSlotMachineOverviewPuzzleDefinitionOTO(new BCcgdSlotMachineOverviewPuzzleDefinitionOTO(), puzzleMap.get(3)));
		aSlotMachineOverviewDefinitionDataOTO.setPuzzleDefinition4(
				fillSlotMachineOverviewPuzzleDefinitionOTO(new BCcgdSlotMachineOverviewPuzzleDefinitionOTO(), puzzleMap.get(4)));
		aSlotMachineOverviewDefinitionDataOTO.setPuzzleDefinition5(
				fillSlotMachineOverviewPuzzleDefinitionOTO(new BCcgdSlotMachineOverviewPuzzleDefinitionOTO(), puzzleMap.get(5)));
		aSlotMachineOverviewDefinitionDataOTO.setPuzzleDefinition6(
				fillSlotMachineOverviewPuzzleDefinitionOTO(new BCcgdSlotMachineOverviewPuzzleDefinitionOTO(), puzzleMap.get(6)));

		aSlotMachineOverviewDefinitionDataOTO.setSlotMachineOverviewDefinitionDataModificationPermissionLevel(
				aSlotMachineOverviewDefinitionDataModificationPermissionLevel);

		return aSlotMachineOverviewDefinitionDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineOverviewPuzzleDefinitionOTO}
	 *
	 * @param aSlotMachineOverviewPuzzleDefinitionOTO TO to fill
	 * @param aSlotMachinePuzzleEO puzzle EO
	 * @return Filled TO
	 */
	public BCigdSlotMachineOverviewPuzzleDefinitionOTO fillSlotMachineOverviewPuzzleDefinitionOTO(
			BCigdSlotMachineOverviewPuzzleDefinitionOTO aSlotMachineOverviewPuzzleDefinitionOTO,
			BCcSlotMachinePuzzleEO aSlotMachinePuzzleEO) {

		BCigdSlotMachineImageFieldKeyValueOTO activeImageFieldKeyValueOTO =
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						getValueOrNull(
								aSlotMachinePuzzleEO,
								BCcSlotMachinePuzzleEO::getActiveImage),
						BCnSlotMachineImageFieldType.PUZZLE);

		BCigdSlotMachineImageFieldKeyValueOTO defaultImageFieldKeyValueOTO =
				fillSlotMachineImageFieldKeyValueOTO(
						new BCcgdSlotMachineImageFieldKeyValueOTO(),
						getValueOrNull(
								aSlotMachinePuzzleEO,
								BCcSlotMachinePuzzleEO::getDefaultImage),
						BCnSlotMachineImageFieldType.PUZZLE);

		aSlotMachineOverviewPuzzleDefinitionOTO.setTitle(getValueOrNull(aSlotMachinePuzzleEO, BCcSlotMachinePuzzleEO::getTitle));
		aSlotMachineOverviewPuzzleDefinitionOTO.setActiveSince(getValueOrDefault(
				aSlotMachinePuzzleEO,
				BCcSlotMachinePuzzleEO::getActiveSince,
				BCsDateTimeUtils.createCurrentDate()));
		aSlotMachineOverviewPuzzleDefinitionOTO.setActiveImage(activeImageFieldKeyValueOTO);
		aSlotMachineOverviewPuzzleDefinitionOTO.setDefaultImage(defaultImageFieldKeyValueOTO);

		return aSlotMachineOverviewPuzzleDefinitionOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeOverviewDefinitionDataOTO}
	 *
	 * @param aSlotMachinePrizeOverviewDefinitionOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period
	 * @param aSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeOverviewDefinitionDataOTO fillSlotMachinePrizeOverviewDefinitionDataOTO(
			BCigdSlotMachinePrizeOverviewDefinitionDataOTO aSlotMachinePrizeOverviewDefinitionOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCnPermissionLevel aSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel) {

		BCcSlotMachinePrizeOverviewEO currentSlotMachinePrizeOverviewEO = aSlotMachinePeriodEO.getCurrentSlotMachinePrizeOverview();
		BCcSlotMachinePrizeOverviewEO wonSlotMachinePrizeOverviewEO = aSlotMachinePeriodEO.getWonSlotMachinePrizeOverview();

		aSlotMachinePrizeOverviewDefinitionOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachinePrizeOverviewDefinitionOTO.setChangeTimestamp(aSlotMachinePeriodEO.getChangeTimestamp());
		aSlotMachinePrizeOverviewDefinitionOTO.setCurrentPrizeOverviewBackgroundImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(
						currentSlotMachinePrizeOverviewEO,
						BCcSlotMachinePrizeOverviewEO::getBackgroundImage),
				BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND));
		aSlotMachinePrizeOverviewDefinitionOTO.setWonPrizeOverviewActive(aSlotMachinePeriodEO.isWonSlotMachinePrizeOverviewActive());
		aSlotMachinePrizeOverviewDefinitionOTO.setWonPrizeOverviewBackgroundImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				getValueOrNull(
						wonSlotMachinePrizeOverviewEO,
						BCcSlotMachinePrizeOverviewEO::getBackgroundImage),
				BCnSlotMachineImageFieldType.PRIZE_OVERVIEW_BACKGROUND));

		aSlotMachinePrizeOverviewDefinitionOTO.setSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel(
				aSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel);

		return aSlotMachinePrizeOverviewDefinitionOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePreviewDataOTO}
	 *
	 * @param aSlotMachinePreviewDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period id
	 * @param aSlotMachinePreviewEO slot machine preview
	 * @param aSlotMachinePreviewModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePreviewDataOTO fillSlotMachinePreviewDataOTO(
			BCigdSlotMachinePreviewDataOTO aSlotMachinePreviewDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCcSlotMachinePreviewEO aSlotMachinePreviewEO,
			BCnPermissionLevel aSlotMachinePreviewModificationPermissionLevel) {

		Date previewDate = aSlotMachinePreviewEO != null ? aSlotMachinePreviewEO.getCurrentDate() : BCsDateTimeUtils.createCurrentDate();

		BCiKeyValueOTO<BCcDataId, String> slotMachineImageOTO = null;
		if (aSlotMachinePreviewEO != null && aSlotMachinePreviewEO.getNextSlotMachineImage() != null) {
			slotMachineImageOTO = fillSlotMachineImageKeyValueOTO(new BCcgdKeyValueOTO<>(), aSlotMachinePreviewEO.getNextSlotMachineImage());
		}

		aSlotMachinePreviewDataOTO.setSlotMachinePeriodId(aSlotMachinePeriodEO.getLotteryPeriodId());
		aSlotMachinePreviewDataOTO.setSlotMachineImage(slotMachineImageOTO);
		aSlotMachinePreviewDataOTO.setPreviewDate(previewDate);
		aSlotMachinePreviewDataOTO.setSlotMachinePreviewModificationPermissionLevel(aSlotMachinePreviewModificationPermissionLevel);

		return aSlotMachinePreviewDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeCategoryBrowseViewOTO}
	 *
	 * @param aSlotMachinePrizeCategoryBrowseViewOTO TO to fill
	 * @param aData data
	 * @param aTotalCount count
	 * @param aSlotMachinePrizeCategoryCreationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeCategoryBrowseViewOTO fillSlotMachinePrizeCategoryBrowseViewOTO(
			BCigdSlotMachinePrizeCategoryBrowseViewOTO aSlotMachinePrizeCategoryBrowseViewOTO,
			List<BCiSlotMachinePrizeCategoryItemOTO> aData,
			Long aTotalCount,
			BCnPermissionLevel aSlotMachinePrizeCategoryCreationPermissionLevel) {

		fillBaseDataList(aSlotMachinePrizeCategoryBrowseViewOTO, aData, aTotalCount);

		aSlotMachinePrizeCategoryBrowseViewOTO.setSlotMachinePrizeCategoryCreationPermissionLevel(
				aSlotMachinePrizeCategoryCreationPermissionLevel);

		return aSlotMachinePrizeCategoryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeCategoryDetailOTO}
	 *
	 * @param aSlotMachinePrizeCategoryDetailOTO TO to fill
	 * @param aLotteryPrizeCategoryEO lottery prize category EO
	 * @param aSlotMachinePrizeCategoryDeletionPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryBaseDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeCategorySettingsDataViewingPermissionLevel permission level
	 * @param aSlotMachinePrizeParameterListViewingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeCategoryDetailOTO fillSlotMachinePrizeCategoryDetailOTO(
			BCigdSlotMachinePrizeCategoryDetailOTO aSlotMachinePrizeCategoryDetailOTO,
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCnPermissionLevel aSlotMachinePrizeCategoryDeletionPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryBaseDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategorySettingsDataViewingPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeParameterListViewingPermissionLevel) {

		aSlotMachinePrizeCategoryDetailOTO.setSlotMachinePrizeCategoryId(
				getValueOrNull(aLotteryPrizeCategoryEO, BCcLotteryPrizeCategoryEO::getLotteryPrizeCategoryId));
		aSlotMachinePrizeCategoryDetailOTO.setChangeTimestamp(
				getValueOrNull(aLotteryPrizeCategoryEO, BCcLotteryPrizeCategoryEO::getChangeTimestamp));
		aSlotMachinePrizeCategoryDetailOTO.setPrizeCategoryName(
				getValueOrNull(aLotteryPrizeCategoryEO, BCcLotteryPrizeCategoryEO::getPrizeCategoryName));

		aSlotMachinePrizeCategoryDetailOTO.setSlotMachinePrizeCategoryDeletionPermissionLevel(aSlotMachinePrizeCategoryDeletionPermissionLevel);
		aSlotMachinePrizeCategoryDetailOTO.setViewSlotMachinePrizeCategoryBaseDataPermissionLevel(
				aSlotMachinePrizeCategoryBaseDataViewingPermissionLevel);
		aSlotMachinePrizeCategoryDetailOTO.setViewSlotMachinePrizeCategoryMonetaryDataPermissionLevel(
				aSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel);
		aSlotMachinePrizeCategoryDetailOTO.setViewSlotMachinePrizeCategorySettingsDataPermissionLevel(
				aSlotMachinePrizeCategorySettingsDataViewingPermissionLevel);
		aSlotMachinePrizeCategoryDetailOTO.setViewSlotMachinePrizeParameterListPermissionLevel(
				aSlotMachinePrizeParameterListViewingPermissionLevel);

		return aSlotMachinePrizeCategoryDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeCategoryBaseDataOTO}
	 *
	 * @param aSlotMachinePrizeCategoryBaseDataOTO TO to fill
	 * @param aLotteryPrizeCategoryEO prize category EO
	 * @param aSlotMachineImageEO slot machine image EO
	 * @param aSlotMachinePrizeCategoryBaseDataModificationPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeCategoryBaseDataOTO fillSlotMachinePrizeCategoryBaseDataOTO(
			BCigdSlotMachinePrizeCategoryBaseDataOTO aSlotMachinePrizeCategoryBaseDataOTO,
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCcSlotMachineImageEO aSlotMachineImageEO,
			BCnPermissionLevel aSlotMachinePrizeCategoryBaseDataModificationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel) {

		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachinePrizeCategoryId(aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
		aSlotMachinePrizeCategoryBaseDataOTO.setChangeTimestamp(aLotteryPrizeCategoryEO.getChangeTimestamp());
		aSlotMachinePrizeCategoryBaseDataOTO.setPrizeCategoryName(aLotteryPrizeCategoryEO.getPrizeCategoryName());
		aSlotMachinePrizeCategoryBaseDataOTO.setPrizeCategoryDescription(aLotteryPrizeCategoryEO.getPrizeCategoryDescription());
		aSlotMachinePrizeCategoryBaseDataOTO.setExtraDraw(aLotteryPrizeCategoryEO.isExtraDrawPrize());
		aSlotMachinePrizeCategoryBaseDataOTO.setFirstWin(aLotteryPrizeCategoryEO.isFirstWin());

		BCiKeyValueOTO<BCcDataId, String> slotMachineImageKeyValue = null;
		if (aSlotMachineImageEO != null) {
			slotMachineImageKeyValue = fillSlotMachineImageKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					aSlotMachineImageEO);
		}
		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachineImage(slotMachineImageKeyValue);
		aSlotMachinePrizeCategoryBaseDataOTO.setPrizeTotalCount(aLotteryPrizeCategoryEO.getPrizeTotalCount());
		aSlotMachinePrizeCategoryBaseDataOTO.setBusinessSalesmanPrizeTotalCount(aLotteryPrizeCategoryEO.getBusinessSalesmanPrizeTotalCount());
		aSlotMachinePrizeCategoryBaseDataOTO.setMinimalCoinsForWin(aLotteryPrizeCategoryEO.getMinimalCoinsForWin());
		aSlotMachinePrizeCategoryBaseDataOTO.setMinimalNoWinningDraws(aLotteryPrizeCategoryEO.getMinimalNoWinningDraws());

		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(
				aSlotMachinePrizeCategoryBaseDataModificationPermissionLevel);
		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel(
				aSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel);

		return aSlotMachinePrizeCategoryBaseDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeCategoryBaseDataOTO}
	 *
	 * @param aSlotMachinePrizeCategoryBaseDataOTO TO to fill
	 * @param aSlotMachinePrizeCategoryBaseDataModificationPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeCategoryBaseDataOTO fillSlotMachinePrizeCategoryBaseDataOTOForNewCategory(
			BCigdSlotMachinePrizeCategoryBaseDataOTO aSlotMachinePrizeCategoryBaseDataOTO,
			BCnPermissionLevel aSlotMachinePrizeCategoryBaseDataModificationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel) {

		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachinePrizeCategoryId(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setChangeTimestamp(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setPrizeCategoryName(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setPrizeCategoryDescription(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setExtraDraw(false);
		aSlotMachinePrizeCategoryBaseDataOTO.setFirstWin(false);
		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachineImage(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setMinimalCoinsForWin(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setMinimalNoWinningDraws(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setPrizeTotalCount(null);
		aSlotMachinePrizeCategoryBaseDataOTO.setBusinessSalesmanPrizeTotalCount(null);

		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(
				aSlotMachinePrizeCategoryBaseDataModificationPermissionLevel);
		aSlotMachinePrizeCategoryBaseDataOTO.setSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel(
				aSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel);

		return aSlotMachinePrizeCategoryBaseDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeCategorySettingsDataOTO}
	 *
	 * @param aSlotMachinePrizeCategorySettingsDataOTO TO to fill
	 * @param aLotteryPrizeCategoryEO lottery prize category
	 * @param aLotteryPrizeCategoryImageFieldType image field type
	 * @param aSlotMachinePrizeCategorySettingsDataModificationPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeCategorySettingsDataOTO fillSlotMachinePrizeCategorySettingsDataOTO(
			BCigdSlotMachinePrizeCategorySettingsDataOTO aSlotMachinePrizeCategorySettingsDataOTO,
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCnSlotMachineImageFieldType aLotteryPrizeCategoryImageFieldType,
			BCnPermissionLevel aSlotMachinePrizeCategorySettingsDataModificationPermissionLevel) {

		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = aLotteryPrizeCategoryEO.getLotteryPrizeCollection();
		if (lotteryPrizeCollection.size() != 1) {
			throw new BCxInvalidDataException("Invalid lottery prize collection size [" + lotteryPrizeCollection.size() + "], prize category ["
					+ aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "]");
		}
		BCcLotteryPrizeEO lotteryPrizeEO = lotteryPrizeCollection.stream()
				.findFirst()
				.orElseThrow(() -> new IllegalStateException("The lottery prize doesn't exist!"));

		aSlotMachinePrizeCategorySettingsDataOTO.setSlotMachinePrizeCategoryId(aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
		aSlotMachinePrizeCategorySettingsDataOTO.setChangeTimestamp(aLotteryPrizeCategoryEO.getChangeTimestamp());
		aSlotMachinePrizeCategorySettingsDataOTO.setPrizeWinnerTitle(aLotteryPrizeCategoryEO.getPrizeWinnerTitle());
		aSlotMachinePrizeCategorySettingsDataOTO.setPrizeWinnerDescription(aLotteryPrizeCategoryEO.getPrizeWinnerDescription());
		aSlotMachinePrizeCategorySettingsDataOTO.setPrizeImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				lotteryPrizeEO.getPrizeImage(),
				BCnSlotMachineImageFieldType.PRIZE));

		aSlotMachinePrizeCategorySettingsDataOTO.setX(aLotteryPrizeCategoryEO.getPrizeCategoryImageX());
		aSlotMachinePrizeCategorySettingsDataOTO.setY(aLotteryPrizeCategoryEO.getPrizeCategoryImageY());
		aSlotMachinePrizeCategorySettingsDataOTO.setPrizeCategoryImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				aLotteryPrizeCategoryEO.getPrizeCategoryImage(),
				aLotteryPrizeCategoryImageFieldType));
		aSlotMachinePrizeCategorySettingsDataOTO.setWonPrizeCategoryImage(fillSlotMachineImageFieldKeyValueOTO(
				new BCcgdSlotMachineImageFieldKeyValueOTO(),
				aLotteryPrizeCategoryEO.getWonPrizeCategoryImage(),
				aLotteryPrizeCategoryImageFieldType));

		aSlotMachinePrizeCategorySettingsDataOTO.setSlotMachinePrizeCategorySettingsDataModificationPermissionLevel(
				aSlotMachinePrizeCategorySettingsDataModificationPermissionLevel);

		return aSlotMachinePrizeCategorySettingsDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeParameterBrowseViewOTO}
	 *
	 * @param aSlotMachinePrizeParameterBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount count
	 * @param aSlotMachinePrizeParameterCreationPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeParameterBrowseViewOTO fillSlotMachinePrizeParameterBrowseViewOTO(
			BCigdSlotMachinePrizeParameterBrowseViewOTO aSlotMachinePrizeParameterBrowseViewOTO,
			List<BCiSlotMachinePrizeParameterItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aSlotMachinePrizeParameterCreationPermissionLevel) {

		fillBaseDataList(aSlotMachinePrizeParameterBrowseViewOTO, aDataList, aTotalCount);
		aSlotMachinePrizeParameterBrowseViewOTO.setSlotMachinePrizeParameterCreationPermissionLevel(
				aSlotMachinePrizeParameterCreationPermissionLevel);

		return aSlotMachinePrizeParameterBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeParameterDetailOTO}
	 *
	 * @param aSlotMachinePrizeParameterDetailOTO TO to fill
	 * @param aLotteryPrizeParameterDefinitionEO lottery prize parameter definition EO
	 * @param aSlotMachinePrizeParameterModificationPermissionLevel permission level
	 * @param aSlotMachinePrizeParameterDeletionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeParameterDetailOTO fillSlotMachinePrizeParameterDetailOTO(
			BCigdSlotMachinePrizeParameterDetailOTO aSlotMachinePrizeParameterDetailOTO,
			BCcLotteryPrizeParameterDefinitionEO aLotteryPrizeParameterDefinitionEO,
			BCnPermissionLevel aSlotMachinePrizeParameterModificationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeParameterDeletionPermissionLevel) {

		List<BCiSlotMachinePrizeParameterOptionItemOTO> parameterOptionList = aLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionOptionCollection()
				.stream()
				.sorted(Comparator.comparing(BCcLotteryPrizeParameterDefinitionOptionEO::getSortOrder))
				.map(e -> fillSlotMachinePrizeParameterOptionItemOTO(new BCcgdSlotMachinePrizeParameterOptionItemOTO(), e))
				.collect(Collectors.toList());

		aSlotMachinePrizeParameterDetailOTO.setSlotMachinePrizeParameterId(aLotteryPrizeParameterDefinitionEO.getLotteryPrizeParameterDefinitionId());
		aSlotMachinePrizeParameterDetailOTO.setChangeTimestamp(aLotteryPrizeParameterDefinitionEO.getChangeTimestamp());
		aSlotMachinePrizeParameterDetailOTO.setParameterName(aLotteryPrizeParameterDefinitionEO.getParameterName());
		aSlotMachinePrizeParameterDetailOTO.setParameterType(aLotteryPrizeParameterDefinitionEO.getParameterType());
		aSlotMachinePrizeParameterDetailOTO.setIsMandatory(aLotteryPrizeParameterDefinitionEO.isMandatory());
		aSlotMachinePrizeParameterDetailOTO.setParameterOptionList(parameterOptionList);

		aSlotMachinePrizeParameterDetailOTO.setSlotMachinePrizeParameterModificationPermissionLevel(
				aSlotMachinePrizeParameterModificationPermissionLevel);
		aSlotMachinePrizeParameterDetailOTO.setSlotMachinePrizeParameterDeletionPermissionLevel(
				aSlotMachinePrizeParameterDeletionPermissionLevel);

		return aSlotMachinePrizeParameterDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeParameterDetailOTO}
	 *
	 * @param aSlotMachinePrizeParameterDetailOTO TO to fill
	 * @param aSlotMachinePrizeParameterModificationPermissionLevel permission level
	 * @param aSlotMachinePrizeParameterDeletionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeParameterDetailOTO fillSlotMachinePrizeParameterDetailOTOForNewParameter(
			BCigdSlotMachinePrizeParameterDetailOTO aSlotMachinePrizeParameterDetailOTO,
			BCnPermissionLevel aSlotMachinePrizeParameterModificationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeParameterDeletionPermissionLevel) {

		aSlotMachinePrizeParameterDetailOTO.setSlotMachinePrizeParameterId(null);
		aSlotMachinePrizeParameterDetailOTO.setChangeTimestamp(null);
		aSlotMachinePrizeParameterDetailOTO.setParameterName(null);
		aSlotMachinePrizeParameterDetailOTO.setParameterType(null);
		aSlotMachinePrizeParameterDetailOTO.setIsMandatory(true);
		aSlotMachinePrizeParameterDetailOTO.setParameterOptionList(Collections.emptyList());

		aSlotMachinePrizeParameterDetailOTO.setSlotMachinePrizeParameterModificationPermissionLevel(
				aSlotMachinePrizeParameterModificationPermissionLevel);
		aSlotMachinePrizeParameterDetailOTO.setSlotMachinePrizeParameterDeletionPermissionLevel(
				aSlotMachinePrizeParameterDeletionPermissionLevel);

		return aSlotMachinePrizeParameterDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeParameterOptionItemOTO}
	 *
	 * @param aSlotMachinePrizeParameterOptionItemOTO TO to fill
	 * @param aLotteryPrizeParameterDefinitionOptionEO lottery prize parameter definition option EO
	 * @return filled TO
	 */
	public BCigdSlotMachinePrizeParameterOptionItemOTO fillSlotMachinePrizeParameterOptionItemOTO(
			BCigdSlotMachinePrizeParameterOptionItemOTO aSlotMachinePrizeParameterOptionItemOTO,
			BCcLotteryPrizeParameterDefinitionOptionEO aLotteryPrizeParameterDefinitionOptionEO) {

		aSlotMachinePrizeParameterOptionItemOTO.setPrizeParameterDefinitionOptionId(aLotteryPrizeParameterDefinitionOptionEO.getLotteryPrizeParameterDefinitionOptionId());
		aSlotMachinePrizeParameterOptionItemOTO.setValue(aLotteryPrizeParameterDefinitionOptionEO.getValue());

		return aSlotMachinePrizeParameterOptionItemOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineRestrictionBrowseViewOTO}
	 *
	 * @param aSlotMachineRestrictionBrowseViewOTO TO to fill
	 * @param aDataList data list
	 * @param aTotalCount total count
	 * @param aSlotMachineRestrictionCreationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSlotMachineRestrictionBrowseViewOTO fillSlotMachineRestrictionBrowseViewOTO(
			BCigdSlotMachineRestrictionBrowseViewOTO aSlotMachineRestrictionBrowseViewOTO,
			List<BCiSlotMachineRestrictionItemOTO> aDataList,
			Long aTotalCount,
			BCnPermissionLevel aSlotMachineRestrictionCreationPermissionLevel) {

		fillBaseDataList(aSlotMachineRestrictionBrowseViewOTO, aDataList, aTotalCount);
		aSlotMachineRestrictionBrowseViewOTO.setSlotMachineRestrictionCreationPermissionLevel(aSlotMachineRestrictionCreationPermissionLevel);

		return aSlotMachineRestrictionBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineRestrictionDetailOTO}
	 *
	 * @param aSlotMachineRestrictionDetailOTO TO to fill
	 * @param aLotteryRestrictionEO slot machine restriction
	 * @param aSlotMachineRestrictionModificationPermissionLevel permission
	 * @param aSlotMachineRestrictionDeletionPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdSlotMachineRestrictionDetailOTO fillSlotMachineRestrictionDetailOTOForNewRestriction(
			BCigdSlotMachineRestrictionDetailOTO aSlotMachineRestrictionDetailOTO,
			BCcLotteryRestrictionEO aLotteryRestrictionEO,
			BCnPermissionLevel aSlotMachineRestrictionModificationPermissionLevel,
			BCnPermissionLevel aSlotMachineRestrictionDeletionPermissionLevel) {

		BCiKeyValueOTO<BCcDataId, String> salesmanKeyValueOTO = null;
		BCiKeyValueOTO<BCcDataId, String> slotMachinePeriodKeyValueOTO = null;
		BCiKeyValueOTO<BCcDataId, String> prizeCategoryKeyValueOTO = null;

		BCcSalesmanEO salesmanEO = aLotteryRestrictionEO.getSalesman();
		if (salesmanEO != null) {
			salesmanKeyValueOTO = fillSalesmanKeyValueOTO(new BCcgdKeyValueOTO<>(), salesmanEO);
		}

		BCcLotteryPeriodEO lotteryPeriodEO = aLotteryRestrictionEO.getLotteryPeriod();
		if (lotteryPeriodEO != null) {
			slotMachinePeriodKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					lotteryPeriodEO.getLotteryPeriodId(),
					lotteryPeriodEO.getLotteryPeriodName());
		}
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryRestrictionEO.getLotteryPrizeCategory();
		if (lotteryPrizeCategoryEO != null) {
			prizeCategoryKeyValueOTO = fillKeyValueOTO(
					new BCcgdKeyValueOTO<>(),
					lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(),
					lotteryPrizeCategoryEO.getPrizeCategoryName());
		}

		aSlotMachineRestrictionDetailOTO.setSlotMachineRestrictionId(aLotteryRestrictionEO.getLotteryRestrictionId());
		aSlotMachineRestrictionDetailOTO.setChangeTimestamp(aLotteryRestrictionEO.getChangeTimestamp());
		aSlotMachineRestrictionDetailOTO.setRestrictionType(aLotteryRestrictionEO.getRestrictionType());
		aSlotMachineRestrictionDetailOTO.setRestrictionMode(aLotteryRestrictionEO.getRestrictionMode());
		aSlotMachineRestrictionDetailOTO.setSalesman(salesmanKeyValueOTO);
		aSlotMachineRestrictionDetailOTO.setSlotMachinePeriod(slotMachinePeriodKeyValueOTO);
		aSlotMachineRestrictionDetailOTO.setPrizeCategory(prizeCategoryKeyValueOTO);

		aSlotMachineRestrictionDetailOTO.setSlotMachineRestrictionModificationPermissionLevel(aSlotMachineRestrictionModificationPermissionLevel);
		aSlotMachineRestrictionDetailOTO.setSlotMachineRestrictionDeletionPermissionLevel(aSlotMachineRestrictionDeletionPermissionLevel);

		return aSlotMachineRestrictionDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineRestrictionDetailOTO}
	 *
	 * @param aSlotMachineRestrictionDetailOTO TO to fill
	 * @param aSlotMachineRestrictionModificationPermissionLevel permission
	 * @param aSlotMachineRestrictionDeletionPermissionLevel permission
	 * @return Filled TO
	 */
	public BCigdSlotMachineRestrictionDetailOTO fillSlotMachineRestrictionDetailOTOForNewRestriction(
			BCigdSlotMachineRestrictionDetailOTO aSlotMachineRestrictionDetailOTO,
			BCnPermissionLevel aSlotMachineRestrictionModificationPermissionLevel,
			BCnPermissionLevel aSlotMachineRestrictionDeletionPermissionLevel) {

		aSlotMachineRestrictionDetailOTO.setSlotMachineRestrictionId(null);
		aSlotMachineRestrictionDetailOTO.setChangeTimestamp(null);
		aSlotMachineRestrictionDetailOTO.setRestrictionType(BCnLotteryRestrictionType.LOTTERY);
		aSlotMachineRestrictionDetailOTO.setRestrictionMode(BCnLotteryRestrictionMode.NO_WIN);
		aSlotMachineRestrictionDetailOTO.setSalesman(null);
		aSlotMachineRestrictionDetailOTO.setSlotMachinePeriod(null);
		aSlotMachineRestrictionDetailOTO.setPrizeCategory(null);

		aSlotMachineRestrictionDetailOTO.setSlotMachineRestrictionModificationPermissionLevel(aSlotMachineRestrictionModificationPermissionLevel);
		aSlotMachineRestrictionDetailOTO.setSlotMachineRestrictionDeletionPermissionLevel(aSlotMachineRestrictionDeletionPermissionLevel);

		return aSlotMachineRestrictionDetailOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineImageFieldKeyValueOTO}
	 *
	 * @param aSlotMachineImageFieldKeyValueOTO TO to fill
	 * @param aImageEO image EO
	 * @param aSlotMachineImageFieldType field type
	 * @return filled TO
	 */
	public BCigdSlotMachineImageFieldKeyValueOTO fillSlotMachineImageFieldKeyValueOTO(
			BCigdSlotMachineImageFieldKeyValueOTO aSlotMachineImageFieldKeyValueOTO,
			BCcImageEO aImageEO,
			BCnSlotMachineImageFieldType aSlotMachineImageFieldType) {

		Integer height = aSlotMachineImageFieldType.getHeight();
		Integer width = aSlotMachineImageFieldType.getWidth();

		String fieldDescription = "";
		if (width != null) {
			fieldDescription += BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_REQUIREDIMAGEWIDTH, width);
		}
		if (height != null) {
			fieldDescription += BCsLocalizator.getText(BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_REQUIREDIMAGEHEIGHT, height);
		}

		fillKeyValueOTO(
				aSlotMachineImageFieldKeyValueOTO,
				aImageEO != null ? aImageEO.getImageId() : null,
				aImageEO != null ? aImageEO.getFileName() : null);
		aSlotMachineImageFieldKeyValueOTO.setImageInfo(resolveSlotMachineImageInfo(aImageEO));
		aSlotMachineImageFieldKeyValueOTO.setFieldDescription(fieldDescription);
		aSlotMachineImageFieldKeyValueOTO.setFieldType(aSlotMachineImageFieldType);

		return aSlotMachineImageFieldKeyValueOTO;
	}

	private String resolveSlotMachineImageInfo(BCcImageEO aImageEO) {
		if (aImageEO == null) {
			return StringUtils.EMPTY;
		}

		BCcResponsiveImageEO responsiveImageEO = aImageEO.getResponsiveImageCollection()
				.stream()
				.filter(e -> BCnImageType.ORIGINAL.equals(e.getImageType()))
				.findFirst()
				.orElse(null);

		if (responsiveImageEO == null) {
			throw new IllegalStateException("There are no responsive image for image [" + aImageEO.getImageId() + "]");
		}

		String info = BCsLocalizator.getText(
				BCrgSDSCBundle.LOTTERY_SLOTMACHINE_CONFIG_FACADE_IMAGEINFO,
				responsiveImageEO.getWidth(),
				responsiveImageEO.getHeight());

		return info;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeCategoryMonetaryDataOTO}
	 *
	 * @param aSlotMachinePrizeCategoryMonetaryDataOTO OTO to fill
	 * @param aPrizeRefusalDeadlineTypeList prize refusal deadline type list
	 * @param aLotteryPrizeCategoryEO lottery prize category
	 * @param aPrizeDefinitionEO prize definition
	 * @param aSlotMachinePrizeCategoryPriceModificationPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel permission level
	 * @param aSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel permission level
	 * @return filled OTO
	 */
	public BCigdSlotMachinePrizeCategoryMonetaryDataOTO fillSlotMachinePrizeCategoryMonetaryData(
			BCigdSlotMachinePrizeCategoryMonetaryDataOTO aSlotMachinePrizeCategoryMonetaryDataOTO,
			List<BCnPrizeRefusalDeadlineType> aPrizeRefusalDeadlineTypeList,
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCcPrizeDefinitionEO aPrizeDefinitionEO,
			BCnPermissionLevel aSlotMachinePrizeCategoryPriceModificationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel,
			BCnPermissionLevel aSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel) {

		aSlotMachinePrizeCategoryMonetaryDataOTO.setSlotMachinePrizeCategoryId(aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId());
		aSlotMachinePrizeCategoryMonetaryDataOTO.setPrice(getValueOrNull(aPrizeDefinitionEO, BCcPrizeDefinitionEO::getPrice));
		aSlotMachinePrizeCategoryMonetaryDataOTO.setPrizeRefusalDeadlineType(
				getValueOrDefault(aPrizeDefinitionEO, BCcPrizeDefinitionEO::getPrizeRefusalDeadlineType, BCnPrizeRefusalDeadlineType.ABSOLUTE));
		aSlotMachinePrizeCategoryMonetaryDataOTO.setRefusalDecisionPeriod(
				getValueOrNull(aPrizeDefinitionEO, BCcPrizeDefinitionEO::getRefusalDecisionPeriod));
		aSlotMachinePrizeCategoryMonetaryDataOTO.setPrizeRefusalDeadline(
				getValueOrNull(aPrizeDefinitionEO, BCcPrizeDefinitionEO::getRefusalDeadline));
		aSlotMachinePrizeCategoryMonetaryDataOTO.setPrizeAvailableAt(
				getValueOrNull(aPrizeDefinitionEO, BCcPrizeDefinitionEO::getPrizeAvailableAt));
		aSlotMachinePrizeCategoryMonetaryDataOTO.setPrizeCount(getValueOrDefault(aPrizeDefinitionEO, BCcPrizeDefinitionEO::getPrizeCount, 1));
		aSlotMachinePrizeCategoryMonetaryDataOTO.setPrizeSplitPossible(getValueOrDefault(
				aPrizeDefinitionEO,
				BCcPrizeDefinitionEO::isPrizeSplitPossible,
				false));

		List<BCiLocalizedEnumOTO> availablePrizeRefusalDeadlineTypeList = aPrizeRefusalDeadlineTypeList.stream()
				.map(BCsLocalizedEnumUtils::initializeLocalizedEnumOTO)
				.collect(Collectors.toList());
		aSlotMachinePrizeCategoryMonetaryDataOTO.setAvailablePrizeRefusalDeadlineTypeList(availablePrizeRefusalDeadlineTypeList);

		aSlotMachinePrizeCategoryMonetaryDataOTO.setSlotMachinePrizeCategoryPriceModificationPermissionLevel(
				aSlotMachinePrizeCategoryPriceModificationPermissionLevel);
		aSlotMachinePrizeCategoryMonetaryDataOTO.setSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
				aSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel);
		aSlotMachinePrizeCategoryMonetaryDataOTO.setSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(
				aSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel);

		return aSlotMachinePrizeCategoryMonetaryDataOTO;
	}

}
