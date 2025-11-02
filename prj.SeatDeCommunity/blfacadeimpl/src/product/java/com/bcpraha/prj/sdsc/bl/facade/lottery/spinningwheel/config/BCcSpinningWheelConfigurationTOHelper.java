package com.bcpraha.prj.sdsc.bl.facade.lottery.spinningwheel.config;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPeriodItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config.BCiSpinningWheelPrizeCategoryItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelPrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCiSpinningWheelRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelConfigurationViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelPeriodBaseDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelPeriodBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelPeriodDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelPeriodExtraSecurityActionOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelPrizeCategoryBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelPrizeCategoryDetailOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config.BCigdSpinningWheelRulesDefinitionDataOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCcSpinningWheelConfigurationTOHelper}
 * </p>
 * <p>
 * Description: Spinning wheel configuration TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 15:44
 */
@Service
public class BCcSpinningWheelConfigurationTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSpinningWheelConfigurationViewOTO}
	 *
	 * @param aSpinningWheelConfigurationViewOTO TO to fill
	 * @param aCompetitionEO competition EO
	 * @param aViewSpinningWheelPeriodListPermissionLevel permission level
	 * @param aViewLotteryRestrictionListPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSpinningWheelConfigurationViewOTO fillSpinningWheelConfigurationViewOTO(
			BCigdSpinningWheelConfigurationViewOTO aSpinningWheelConfigurationViewOTO,
			BCcCompetitionEO aCompetitionEO,
			BCnPermissionLevel aViewSpinningWheelPeriodListPermissionLevel,
			BCnPermissionLevel aViewLotteryRestrictionListPermissionLevel) {

		aSpinningWheelConfigurationViewOTO.setCompetitionId(aCompetitionEO.getCompetitionId());
		aSpinningWheelConfigurationViewOTO.setCompetitionName(aCompetitionEO.getCompetitionName());
		aSpinningWheelConfigurationViewOTO.setDisplaySince(aCompetitionEO.getDisplaySince());
		aSpinningWheelConfigurationViewOTO.setDisplayUntil(aCompetitionEO.getDisplayUntil());
		aSpinningWheelConfigurationViewOTO.setViewSpinningWheelPeriodListPermissionLevel(aViewSpinningWheelPeriodListPermissionLevel);
		aSpinningWheelConfigurationViewOTO.setViewLotteryRestrictionListPermissionLevel(aViewLotteryRestrictionListPermissionLevel);

		return aSpinningWheelConfigurationViewOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPeriodBrowseViewOTO}
	 *
	 * @param aSpinningWheelPeriodBrowseViewOTO TO to fill
	 * @param aData data
	 * @param aTotalCount count
	 * @param aSpinningWheelPeriodCreationPermissionLevel permission level
	 * @param aSpinningWheelPeriodCopyingPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSpinningWheelPeriodBrowseViewOTO fillSpinningWheelPeriodBrowseViewOTO(
			BCigdSpinningWheelPeriodBrowseViewOTO aSpinningWheelPeriodBrowseViewOTO,
			List<BCiSpinningWheelPeriodItemOTO> aData,
			Long aTotalCount,
			BCnPermissionLevel aSpinningWheelPeriodCreationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodCopyingPermissionLevel) {

		fillBaseDataList(aSpinningWheelPeriodBrowseViewOTO, aData, aTotalCount);
		aSpinningWheelPeriodBrowseViewOTO.setSpinningWheelPeriodCreationPermissionLevel(aSpinningWheelPeriodCreationPermissionLevel);
		aSpinningWheelPeriodBrowseViewOTO.setSpinningWheelPeriodCopyingPermissionLevel(aSpinningWheelPeriodCopyingPermissionLevel);

		return aSpinningWheelPeriodBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPeriodDetailOTO}
	 *
	 * @param aSpinningWheelPeriodDetailOTO TO to fill
	 * @param aSpinningWheelPeriodEO spinning wheel period
	 * @param aSpinningWheelPeriodExtraSecurityActionOTO extra security action
	 * @param aSpinningWheelPeriodDeletionPermissionLevel permission level
	 * @param aSpinningWheelPeriodPublicationPermissionLevel permission level
	 * @param aSpinningWheelPeriodWithdrawalPermissionLevel permission level
	 * @param aSpinningWheelPeriodValidationPermissionLevel permission level
	 * @param aSpinningWheelPeriodBaseDataViewingPermissionLevel permission level
	 * @param aSpinningWheelRulesDefinitionDataViewingPermissionLevel permission level
	 * @param aSpinningWheelPrizeCategoryListViewingPermissionLevel permission level
	 * @param aSpinningWheelPreviewViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSpinningWheelPeriodDetailOTO fillSpinningWheelPeriodDetailOTO(
			BCigdSpinningWheelPeriodDetailOTO aSpinningWheelPeriodDetailOTO,
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			BCiSpinningWheelPeriodExtraSecurityActionOTO aSpinningWheelPeriodExtraSecurityActionOTO,
			BCnPermissionLevel aSpinningWheelPeriodDeletionPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodPublicationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodWithdrawalPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodValidationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodBaseDataViewingPermissionLevel,
			BCnPermissionLevel aSpinningWheelRulesDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSpinningWheelPrizeCategoryListViewingPermissionLevel,
			BCnPermissionLevel aSpinningWheelPreviewViewingPermissionLevel) {

		BCcLotteryPeriodEO lotteryPeriodEO = aSpinningWheelPeriodEO.getLotteryPeriod();

		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodId(aSpinningWheelPeriodEO.getLotteryPeriodId());
		aSpinningWheelPeriodDetailOTO.setState(aSpinningWheelPeriodEO.getSpinningWheelPeriodState());
		aSpinningWheelPeriodDetailOTO.setPeriodName(lotteryPeriodEO.getLotteryPeriodName());
		aSpinningWheelPeriodDetailOTO.setTitle(aSpinningWheelPeriodEO.getTitle());
		aSpinningWheelPeriodDetailOTO.setValidSince(lotteryPeriodEO.getValidSince());
		aSpinningWheelPeriodDetailOTO.setValidUntil(lotteryPeriodEO.getValidUntil());
		aSpinningWheelPeriodDetailOTO.setChangeTimestamp(aSpinningWheelPeriodEO.getChangeTimestamp());

		aSpinningWheelPeriodDetailOTO.setExtraSecurityAction(aSpinningWheelPeriodExtraSecurityActionOTO);

		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodDeletionPermissionLevel(aSpinningWheelPeriodDeletionPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodPublicationPermissionLevel(aSpinningWheelPeriodPublicationPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodWithdrawalPermissionLevel(aSpinningWheelPeriodWithdrawalPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodValidationPermissionLevel(aSpinningWheelPeriodValidationPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelPeriodBaseDataPermissionLevel(aSpinningWheelPeriodBaseDataViewingPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelRulesDefinitionDataPermissionLevel(
				aSpinningWheelRulesDefinitionDataViewingPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelPrizeCategoryListPermissionLevel(aSpinningWheelPrizeCategoryListViewingPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelPreviewPermissionLevel(aSpinningWheelPreviewViewingPermissionLevel);

		return aSpinningWheelPeriodDetailOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPeriodDetailOTO}
	 *
	 * @param aSpinningWheelPeriodDetailOTO TO to fill
	 * @param aSpinningWheelPeriodDeletionPermissionLevel permission level
	 * @param aSpinningWheelPeriodPublicationPermissionLevel permission level
	 * @param aSpinningWheelPeriodWithdrawalPermissionLevel permission level
	 * @param aSpinningWheelPeriodValidationPermissionLevel permission level
	 * @param aSpinningWheelPeriodBaseDataViewingPermissionLevel permission level
	 * @param aSpinningWheelRulesDefinitionDataViewingPermissionLevel permission level
	 * @param aSpinningWheelPrizeCategoryListViewingPermissionLevel permission level
	 * @param aSpinningWheelPreviewViewingPermissionLevel permission level
	 * @return filled TO
	 */
	public BCigdSpinningWheelPeriodDetailOTO fillSpinningWheelPeriodDetailOTOForNewPeriod(
			BCigdSpinningWheelPeriodDetailOTO aSpinningWheelPeriodDetailOTO,
			BCnPermissionLevel aSpinningWheelPeriodDeletionPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodPublicationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodWithdrawalPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodValidationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPeriodBaseDataViewingPermissionLevel,
			BCnPermissionLevel aSpinningWheelRulesDefinitionDataViewingPermissionLevel,
			BCnPermissionLevel aSpinningWheelPrizeCategoryListViewingPermissionLevel,
			BCnPermissionLevel aSpinningWheelPreviewViewingPermissionLevel) {

		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodId(null);
		aSpinningWheelPeriodDetailOTO.setState(BCnSpinningWheelPeriodState.INVALID);
		aSpinningWheelPeriodDetailOTO.setPeriodName(null);
		aSpinningWheelPeriodDetailOTO.setTitle(null);
		aSpinningWheelPeriodDetailOTO.setValidSince(null);
		aSpinningWheelPeriodDetailOTO.setValidUntil(null);
		aSpinningWheelPeriodDetailOTO.setChangeTimestamp(null);

		aSpinningWheelPeriodDetailOTO.setExtraSecurityAction(null);

		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodDeletionPermissionLevel(aSpinningWheelPeriodDeletionPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodPublicationPermissionLevel(aSpinningWheelPeriodPublicationPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodWithdrawalPermissionLevel(aSpinningWheelPeriodWithdrawalPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setSpinningWheelPeriodValidationPermissionLevel(aSpinningWheelPeriodValidationPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelPeriodBaseDataPermissionLevel(aSpinningWheelPeriodBaseDataViewingPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelRulesDefinitionDataPermissionLevel(
				aSpinningWheelRulesDefinitionDataViewingPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelPrizeCategoryListPermissionLevel(aSpinningWheelPrizeCategoryListViewingPermissionLevel);
		aSpinningWheelPeriodDetailOTO.setViewSpinningWheelPreviewPermissionLevel(aSpinningWheelPreviewViewingPermissionLevel);

		return aSpinningWheelPeriodDetailOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPeriodExtraSecurityActionOTO}
	 *
	 * @param aSpinningWheelPeriodExtraSecurityActionOTO TO to fill
	 * @param aSpinningWheelDrawReportGenerationPermissionLevel permission level
	 * @param aSpinningWheelPrizeOverviewReportGenerationPermissionLevel permission level
	 * @param aSpinningWheelDailyOverviewReportGenerationPermissionLevel permission level
	 * @param aSpinningWheelSalesmanReportGenerationPermissionLevel permission level
	 * @param aSpinningWheelPrizesDistributionPermissionLevel permission level
	 * @param aSpinningWheelPrizesRedistributionPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSpinningWheelPeriodExtraSecurityActionOTO fillSpinningWheelPeriodExtraSecurityActionOTO(
			BCigdSpinningWheelPeriodExtraSecurityActionOTO aSpinningWheelPeriodExtraSecurityActionOTO,
			BCnPermissionLevel aSpinningWheelDrawReportGenerationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPrizeOverviewReportGenerationPermissionLevel,
			BCnPermissionLevel aSpinningWheelDailyOverviewReportGenerationPermissionLevel,
			BCnPermissionLevel aSpinningWheelSalesmanReportGenerationPermissionLevel,
			BCnPermissionLevel aSpinningWheelPrizesDistributionPermissionLevel,
			BCnPermissionLevel aSpinningWheelPrizesRedistributionPermissionLevel) {

		aSpinningWheelPeriodExtraSecurityActionOTO.setSpinningWheelDrawReportGenerationPermissionLevel(
				aSpinningWheelDrawReportGenerationPermissionLevel);
		aSpinningWheelPeriodExtraSecurityActionOTO.setSpinningWheelPrizeOverviewReportGenerationPermissionLevel(
				aSpinningWheelPrizeOverviewReportGenerationPermissionLevel);
		aSpinningWheelPeriodExtraSecurityActionOTO.setSpinningWheelDailyOverviewReportGenerationPermissionLevel(
				aSpinningWheelDailyOverviewReportGenerationPermissionLevel);
		aSpinningWheelPeriodExtraSecurityActionOTO.setSpinningWheelSalesmanReportGenerationPermissionLevel(
				aSpinningWheelSalesmanReportGenerationPermissionLevel);
		aSpinningWheelPeriodExtraSecurityActionOTO.setNewSpinningWheelPrizesDistributionPermissionLevel(
				aSpinningWheelPrizesDistributionPermissionLevel);
		aSpinningWheelPeriodExtraSecurityActionOTO.setAllSpinningWheelPrizesRedistributionPermissionLevel(
				aSpinningWheelPrizesRedistributionPermissionLevel);

		return aSpinningWheelPeriodExtraSecurityActionOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelRulesDefinitionDataOTO}
	 *
	 * @param aSpinningWheelRulesDefinitionDataOTO TO to fill
	 * @param aSpinningWheelPeriodEO spinning wheel period
	 * @param aMinimalNoPrizeCount minimal no prize count
	 * @param aSpinningWheelRulesDefinitionDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSpinningWheelRulesDefinitionDataOTO fillSpinningWheelRulesDefinitionDataOTO(
			BCigdSpinningWheelRulesDefinitionDataOTO aSpinningWheelRulesDefinitionDataOTO,
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			Integer aMinimalNoPrizeCount,
			BCnPermissionLevel aSpinningWheelRulesDefinitionDataModificationPermissionLevel) {

		BCcLotteryPeriodEO lotteryPeriodEO = aSpinningWheelPeriodEO.getLotteryPeriod();

		aSpinningWheelRulesDefinitionDataOTO.setSpinningWheelPeriodId(aSpinningWheelPeriodEO.getLotteryPeriodId());
		aSpinningWheelRulesDefinitionDataOTO.setChangeTimestamp(aSpinningWheelPeriodEO.getChangeTimestamp());
		aSpinningWheelRulesDefinitionDataOTO.setNoPrizeCount(lotteryPeriodEO.getNoPrizeCount());
		aSpinningWheelRulesDefinitionDataOTO.setMaximalDrawsPerDay(aSpinningWheelPeriodEO.getMaximalDrawsPerDay());
		aSpinningWheelRulesDefinitionDataOTO.setMaximalWonPrizes(aSpinningWheelPeriodEO.getMaximalWonPrizes());
		aSpinningWheelRulesDefinitionDataOTO.setCoinsPerAttempt(aSpinningWheelPeriodEO.getCoinsPerAttempt());
		aSpinningWheelRulesDefinitionDataOTO.setMinimalCoinsForWin(aSpinningWheelPeriodEO.getMinimalCoinsForWin());
		aSpinningWheelRulesDefinitionDataOTO.setMinimalNoWinningDraws(aSpinningWheelPeriodEO.getMinimalNoWinningDraws());
		aSpinningWheelRulesDefinitionDataOTO.setMinimalNoPrizeCount(aMinimalNoPrizeCount);

		aSpinningWheelRulesDefinitionDataOTO.setSpinningWheelRulesDefinitionDataModificationPermissionLevel(
				aSpinningWheelRulesDefinitionDataModificationPermissionLevel);

		return aSpinningWheelRulesDefinitionDataOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPeriodBaseDataOTO}
	 *
	 * @param aSpinningWheelPeriodBaseDataOTO TO to fill
	 * @param aSpinningWheelPeriodEO spinning wheel period
	 * @param aSpinningWheelPeriodBaseDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSpinningWheelPeriodBaseDataOTO fillSpinningWheelPeriodBaseDataOTO(
			BCigdSpinningWheelPeriodBaseDataOTO aSpinningWheelPeriodBaseDataOTO,
			BCcSpinningWheelPeriodEO aSpinningWheelPeriodEO,
			BCnPermissionLevel aSpinningWheelPeriodBaseDataModificationPermissionLevel) {

		BCcLotteryPeriodEO lotteryPeriodEO = aSpinningWheelPeriodEO.getLotteryPeriod();

		aSpinningWheelPeriodBaseDataOTO.setSpinningWheelPeriodId(aSpinningWheelPeriodEO.getLotteryPeriodId());
		aSpinningWheelPeriodBaseDataOTO.setPeriodName(lotteryPeriodEO.getLotteryPeriodName());
		aSpinningWheelPeriodBaseDataOTO.setValidSince(lotteryPeriodEO.getValidSince());
		aSpinningWheelPeriodBaseDataOTO.setValidUntil(lotteryPeriodEO.getValidUntil());
		aSpinningWheelPeriodBaseDataOTO.setTopLine(aSpinningWheelPeriodEO.getTopLine());
		aSpinningWheelPeriodBaseDataOTO.setTitle(aSpinningWheelPeriodEO.getTitle());
		aSpinningWheelPeriodBaseDataOTO.setSubtitle(aSpinningWheelPeriodEO.getSubtitle());
		aSpinningWheelPeriodBaseDataOTO.setDescription(aSpinningWheelPeriodEO.getDescription());
		aSpinningWheelPeriodBaseDataOTO.setSpinningWheelTheme(aSpinningWheelPeriodEO.getSpinningWheelTheme());
		aSpinningWheelPeriodBaseDataOTO.setChangeTimestamp(aSpinningWheelPeriodEO.getChangeTimestamp());

		aSpinningWheelPeriodBaseDataOTO.setSpinningWheelPeriodBaseDataModificationPermissionLevel(
				aSpinningWheelPeriodBaseDataModificationPermissionLevel);

		return aSpinningWheelPeriodBaseDataOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPeriodBaseDataOTO}
	 *
	 * @param aSpinningWheelPeriodBaseDataOTO TO to fill
	 * @param aSpinningWheelPeriodBaseDataModificationPermissionLevel permission level
	 * @return Filled TO
	 */
	public BCigdSpinningWheelPeriodBaseDataOTO fillSpinningWheelPeriodBaseDataOTOForNewPeriod(
			BCigdSpinningWheelPeriodBaseDataOTO aSpinningWheelPeriodBaseDataOTO,
			BCnPermissionLevel aSpinningWheelPeriodBaseDataModificationPermissionLevel) {

		aSpinningWheelPeriodBaseDataOTO.setSpinningWheelPeriodId(null);
		aSpinningWheelPeriodBaseDataOTO.setPeriodName(null);
		aSpinningWheelPeriodBaseDataOTO.setValidSince(null);
		aSpinningWheelPeriodBaseDataOTO.setValidUntil(null);
		aSpinningWheelPeriodBaseDataOTO.setTopLine(null);
		aSpinningWheelPeriodBaseDataOTO.setTitle(null);
		aSpinningWheelPeriodBaseDataOTO.setSubtitle(null);
		aSpinningWheelPeriodBaseDataOTO.setDescription(null);
		aSpinningWheelPeriodBaseDataOTO.setSpinningWheelTheme(null);
		aSpinningWheelPeriodBaseDataOTO.setChangeTimestamp(null);

		aSpinningWheelPeriodBaseDataOTO.setSpinningWheelPeriodBaseDataModificationPermissionLevel(
				aSpinningWheelPeriodBaseDataModificationPermissionLevel);

		return aSpinningWheelPeriodBaseDataOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPrizeCategoryBrowseViewOTO}
	 *
	 * @param aSpinningWheelPrizeCategoryBrowseViewOTO TO to fill
	 * @param aData data
	 * @param aTotalCount count
	 * @param aSpinningWheelPrizeCategoryCreationPermissionLevel permission level
	 * @return Filled TO
	 */
	BCigdSpinningWheelPrizeCategoryBrowseViewOTO fillSpinningWheelPrizeCategoryBrowseViewOTO(
			BCigdSpinningWheelPrizeCategoryBrowseViewOTO aSpinningWheelPrizeCategoryBrowseViewOTO,
			List<BCiSpinningWheelPrizeCategoryItemOTO> aData,
			Long aTotalCount,
			BCnPermissionLevel aSpinningWheelPrizeCategoryCreationPermissionLevel) {

		fillBaseDataList(aSpinningWheelPrizeCategoryBrowseViewOTO, aData, aTotalCount);

		aSpinningWheelPrizeCategoryBrowseViewOTO.setSpinningWheelPrizeCategoryCreationPermissionLevel(
				aSpinningWheelPrizeCategoryCreationPermissionLevel);

		return aSpinningWheelPrizeCategoryBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiSpinningWheelPrizeCategoryDetailOTO}
	 *
	 * @param aSpinningWheelPrizeCategoryDetailOTO TO to fill
	 * @param aLotteryPrizeCategoryEO lottery prize category EO
	 * @param aSpinningWheelPrizeCategoryDeletionPermissionLevel permission level
	 * @param aViewSpinningWheelPrizeCategoryBaseDataPermissionLevel permission level
	 * @param aViewSpinningWheelPrizeCategorySettingsDataPermissionLevel permission level
	 * @param aViewSpinningWheelPrizeCategoryMonetaryDataPermissionLevel permission level
	 * @param aViewSpinningWheelPrizeParameterListPermissionLevel permission level
	 * @return Filled TO
	 */
	BCigdSpinningWheelPrizeCategoryDetailOTO fillSpinningWheelPrizeCategoryDetailOTO(
			BCigdSpinningWheelPrizeCategoryDetailOTO aSpinningWheelPrizeCategoryDetailOTO,
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCnPermissionLevel aSpinningWheelPrizeCategoryDeletionPermissionLevel,
			BCnPermissionLevel aViewSpinningWheelPrizeCategoryBaseDataPermissionLevel,
			BCnPermissionLevel aViewSpinningWheelPrizeCategorySettingsDataPermissionLevel,
			BCnPermissionLevel aViewSpinningWheelPrizeCategoryMonetaryDataPermissionLevel,
			BCnPermissionLevel aViewSpinningWheelPrizeParameterListPermissionLevel) {

		aSpinningWheelPrizeCategoryDetailOTO.setSpinningWheelPrizeCategoryId(
				getValueOrNull(aLotteryPrizeCategoryEO, BCcLotteryPrizeCategoryEO::getLotteryPrizeCategoryId));
		aSpinningWheelPrizeCategoryDetailOTO.setPrizeCategoryName(
				getValueOrNull(aLotteryPrizeCategoryEO, BCcLotteryPrizeCategoryEO::getPrizeCategoryName));
		aSpinningWheelPrizeCategoryDetailOTO.setChangeTimestamp(
				getValueOrNull(aLotteryPrizeCategoryEO, BCcLotteryPrizeCategoryEO::getChangeTimestamp));

		aSpinningWheelPrizeCategoryDetailOTO.setSpinningWheelPrizeCategoryDeletionPermissionLevel(
				aSpinningWheelPrizeCategoryDeletionPermissionLevel);
		aSpinningWheelPrizeCategoryDetailOTO.setViewSpinningWheelPrizeCategoryBaseDataPermissionLevel(
				aViewSpinningWheelPrizeCategoryBaseDataPermissionLevel);
		aSpinningWheelPrizeCategoryDetailOTO.setViewSpinningWheelPrizeCategorySettingsDataPermissionLevel(
				aViewSpinningWheelPrizeCategorySettingsDataPermissionLevel);
		aSpinningWheelPrizeCategoryDetailOTO.setViewSpinningWheelPrizeCategoryMonetaryDataPermissionLevel(
				aViewSpinningWheelPrizeCategoryMonetaryDataPermissionLevel);
		aSpinningWheelPrizeCategoryDetailOTO.setViewSpinningWheelPrizeParameterListPermissionLevel(
				aViewSpinningWheelPrizeParameterListPermissionLevel);

		return aSpinningWheelPrizeCategoryDetailOTO;
	}

}
