package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePreviewEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineConfigurationSecurityResolver}
 * </p>
 * <p>
 * Description: Slot machine configuration security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2017 10:38
 */
@Service
public class BCcSlotMachineConfigurationSecurityResolver extends
		BCcCommonCompetitionSecurityResolver<BCnSlotMachineConfigurationSecurityAction>
		implements BCiSlotMachineConfigurationSecurityResolver {

	@Override
	public Class<BCnSlotMachineConfigurationSecurityAction> getSecurityActionClass() {
		return BCnSlotMachineConfigurationSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnSlotMachineConfigurationSecurityAction aSecurityAction) {

		if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_CONFIGURATION.equals(aSecurityAction)) {
			return resolveSlotMachineConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD_LIST.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.COPY_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodCopyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.PUBLISH_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodPublicationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.WITHDRAW_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodWithdrawalPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VALIDATE_SLOT_MACHINE_PERIOD.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodValidationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD_BASE_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PERIOD_BASE_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePeriodBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RULES_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachineRulesDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_RULES_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachineRulesDefinitionDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachineOverviewDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachineOverviewDefinitionDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PREVIEW.equals(aSecurityAction)) {
			return resolveSlotMachinePreviewViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PREVIEW.equals(aSecurityAction)) {
			return resolveSlotMachinePreviewModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.PLAY_SLOT_MACHINE_PREVIEW.equals(aSecurityAction)) {
			return resolveSlotMachinePreviewPlayingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.SELECT_SLOT_MACHINE_PREVIEW_PRIZE.equals(aSecurityAction)) {
			return resolveSlotMachinePreviewPrizeSelectionPermissionLevel(aSessionUser, aDataId, null);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_LIST.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PRIZE_CATEGORY.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PRIZE_CATEGORY.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategorySettingsDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeCategorySettingsDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeParameterListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeParameterViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeParameterCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeParameterModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeParameterDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_DRAW_REPORT.equals(aSecurityAction)) {
			return resolveSlotMachineDrawReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_PRIZE_OVERVIEW_REPORT.equals(aSecurityAction)) {
			return resolveSlotMachinePrizeOverviewReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_DAILY_OVERVIEW_REPORT.equals(aSecurityAction)) {
			return resolveSlotMachineDailyOverviewReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_SALESMAN_REPORT.equals(aSecurityAction)) {
			return resolveSlotMachineSalesmanReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.DISTRIBUTE_NEW_SLOT_MACHINE_PRIZES.equals(aSecurityAction)) {
			return resolveNewSlotMachinePrizesDistributionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.REDISTRIBUTE_ALL_SLOT_MACHINE_PRIZES.equals(aSecurityAction)) {
			return resolveAllSlotMachinePrizesRedistributionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RESTRICTION_LIST.equals(aSecurityAction)) {
			return resolveSlotMachineRestrictionListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RESTRICTION.equals(aSecurityAction)) {
			return resolveSlotMachineRestrictionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_RESTRICTION.equals(aSecurityAction)) {
			return resolveSlotMachineRestrictionCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_RESTRICTION.equals(aSecurityAction)) {
			return resolveSlotMachineRestrictionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_RESTRICTION.equals(aSecurityAction)) {
			return resolveSlotMachineRestrictionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnSlotMachineConfigurationSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineConfigurationViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_CONFIGURATION,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				null,
				false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD_LIST,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PERIOD,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.COPY_SLOT_MACHINE_PERIOD,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PERIOD,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.INVALID, BCnSlotMachinePeriodState.PREVIEW },
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean lotteryDrawExists = resolveLotteryDrawExists(
				aSlotMachinePeriodId,
				null,
				BCnLotteryDrawState.DRAWN,
				BCnLotteryDrawState.RESERVED);

		if (lotteryDrawExists) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodPublicationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.PUBLISH_SLOT_MACHINE_PERIOD,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PREVIEW },
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodWithdrawalPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.WITHDRAW_SLOT_MACHINE_PERIOD,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodValidationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VALIDATE_SLOT_MACHINE_PERIOD,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.INVALID },
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PERIOD_BASE_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePeriodBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PERIOD_BASE_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_INFO_LAYOUT_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PANEL_LAYOUT_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineRulesDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RULES_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineRulesDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_RULES_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineOverviewDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineOverviewDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_OVERVIEW_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				BCnSlotMachineMode.COMPLEX,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_OVERVIEW_DEFINITION_DATA,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				BCnSlotMachineMode.COMPLEX,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePreviewViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PREVIEW,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PREVIEW, BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePreviewModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PREVIEW,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PREVIEW, BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePreviewPlayingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.PLAY_SLOT_MACHINE_PREVIEW,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PREVIEW, BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePreviewEO slotMachinePreviewEO = slotMachineDAO.findSlotMachinePreview(aSlotMachinePeriodId, aSessionUser.getUserId());
		if (slotMachinePreviewEO == null || slotMachinePreviewEO.getNextSlotMachineImage() == null) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePreviewPrizeSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePreviewDrawId,
			BCcDataId aLotteryPrizeId) {

		BCiDaoManager daoManager = getDaoManager();

		BCcDataId slotMachinePeriodId = null;
		BCcDataId lotteryPrizeCategoryId = null;

		if (aSlotMachinePreviewDrawId != null) {
			BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

			BCcSlotMachinePreviewDrawEO slotMachinePreviewDrawEO = slotMachineDAO.getSlotMachinePreviewDraw(
					aSlotMachinePreviewDrawId,
					LockMode.NONE);
			BCcSlotMachinePreviewEO slotMachinePreviewEO = slotMachinePreviewDrawEO.getSlotMachinePreview();
			slotMachinePeriodId = slotMachinePreviewEO.getSlotMachinePeriod().getLotteryPeriodId();
		}
		else if (aLotteryPrizeId != null) {
			BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
			BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aLotteryPrizeId, LockMode.NONE);
			lotteryPrizeCategoryId = lotteryPrizeEO.getLotteryPrizeCategory().getLotteryPrizeCategoryId();
		}

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.PLAY_SLOT_MACHINE_PREVIEW,
				null,
				slotMachinePeriodId,
				lotteryPrizeCategoryId,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PREVIEW, BCnSlotMachinePeriodState.PUBLISHED },
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_LIST,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PRIZE_CATEGORY,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.INVALID, BCnSlotMachinePeriodState.PREVIEW },
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSlotMachinePeriodEO slotMachinePeriodEO = resolveSlotMachinePeriod(aSlotMachinePeriodId);
		if (BCnSlotMachineMode.SIMPLE.equals(slotMachinePeriodEO.getSlotMachineMode())) {
			Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = slotMachinePeriodEO.getLotteryPeriod().getLotteryPrizeCategoryCollection();
			if (lotteryPrizeCategoryCollection.size() > 0) {
				return BCnPermissionLevel.DISABLED;
			}
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PRIZE_CATEGORY,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean lotteryDrawExists = resolveLotteryDrawExists(
				null,
				aSlotMachinePrizeCategoryId,
				BCnLotteryDrawState.DRAWN,
				BCnLotteryDrawState.RESERVED);

		if (lotteryDrawExists) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_BASE_DATA,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(
				aSessionUser,
				aSlotMachinePrizeCategoryId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiPrizeDAO prizeDAO = daoManager.getPrizeDAO();

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = resolveLotteryPrizeCategory(aSlotMachinePrizeCategoryId);
		Long prizeCount = prizeDAO.getPrizeCount(null, null, lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(), null);

		if (prizeCount > 0) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = resolveLotteryPrizeCategory(aSlotMachinePrizeCategoryId);
		if (lotteryPrizeCategoryEO.isExtraDrawPrize()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_MONETARY_DATA,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = resolveLotteryPrizeCategory(aSlotMachinePrizeCategoryId);
		if (lotteryPrizeCategoryEO.isExtraDrawPrize()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryPriceModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(
				aSessionUser,
				aSlotMachinePrizeCategoryId);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(
				aSessionUser,
				aSlotMachinePrizeCategoryId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = resolveLotteryPrizeCategory(aSlotMachinePrizeCategoryId);

		BCiPrizeDAO prizeDAO = getDaoManager().getPrizeDAO();
		Long prizeCount = prizeDAO.getPrizeCount(null, null, lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(), null);
		if (prizeCount > 0) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategorySettingsDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeCategorySettingsDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_CATEGORY_SETTINGS_DATA,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeParameterListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_PARAMETER_LIST,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeParameterId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_PRIZE_PARAMETER,
				null,
				null,
				null,
				aSlotMachinePrizeParameterId,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_PRIZE_PARAMETER,
				null,
				null,
				aSlotMachinePrizeCategoryId,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeParameterId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_PRIZE_PARAMETER,
				null,
				null,
				null,
				aSlotMachinePrizeParameterId,
				null,
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isLotteryPrizeParameterDefinitionReferenced = getDaoManager().getLotteryDAO().resolveIsLotteryPrizeParameterDefinitionReferenced(
				aSlotMachinePrizeParameterId);

		if (isLotteryPrizeParameterDefinitionReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeParameterId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_PRIZE_PARAMETER,
				null,
				null,
				null,
				aSlotMachinePrizeParameterId,
				null,
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean isLotteryPrizeParameterDefinitionReferenced = getDaoManager().getLotteryDAO().resolveIsLotteryPrizeParameterDefinitionReferenced(
				aSlotMachinePrizeParameterId);

		if (isLotteryPrizeParameterDefinitionReferenced) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineDrawReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_DRAW_REPORT,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachinePrizeOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_PRIZE_OVERVIEW_REPORT,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineDailyOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_DAILY_OVERVIEW_REPORT,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineSalesmanReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.GENERATE_SLOT_MACHINE_SALESMAN_REPORT,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewSlotMachinePrizesDistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.DISTRIBUTE_NEW_SLOT_MACHINE_PRIZES,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveAllSlotMachinePrizesRedistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.REDISTRIBUTE_ALL_SLOT_MACHINE_PRIZES,
				null,
				aSlotMachinePeriodId,
				null,
				null,
				null,
				new BCnSlotMachinePeriodState[] { BCnSlotMachinePeriodState.PUBLISHED },
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;

	}

	/* The slot machine restrictions */

	@Override
	public BCnPermissionLevel resolveSlotMachineRestrictionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RESTRICTION_LIST,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineRestrictionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachineRestrictionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.VIEW_SLOT_MACHINE_RESTRICTION,
				null,
				null,
				null,
				null,
				aSlotMachineRestrictionId,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineRestrictionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.CREATE_SLOT_MACHINE_RESTRICTION,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineRestrictionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachineRestrictionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.MODIFY_SLOT_MACHINE_RESTRICTION,
				null,
				null,
				null,
				null,
				aSlotMachineRestrictionId,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSlotMachineRestrictionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachineRestrictionId) {

		BCnPermissionLevel permissionLevel = resolveSlotMachineConfigurationPermissionLevel(
				aSessionUser,
				BCnSlotMachineConfigurationSecurityAction.DELETE_SLOT_MACHINE_RESTRICTION,
				null,
				null,
				null,
				null,
				aSlotMachineRestrictionId,
				null,
				null,
				true);

		return permissionLevel;
	}

	/**
	 * Resolves the slot machine configuration permission level depending of the security action
	 *
	 * @param aSessionUser the session user
	 * @param aSecurityAction the security action
	 * @param aCompetitionId the identifier of the competition
	 * @param aSlotMachinePeriodId the identifier of the slot machine period
	 * @param aSlotMachinePrizeCategoryId the identifier of the slot machine prize category
	 * @param aSlotMachinePrizeParameterId the identifier of the slot machine prize parameter
	 * @param aSlotMachineRestrictionId the identifier of the slot machine restriction
	 * @param aSlotMachinePeriodStates slot machine period states
	 * @param aSlotMachineMode slot machine mode
	 * @param aWritableAccess the writable access
	 * @return the slot machine configuration permission level
	 */
	private BCnPermissionLevel resolveSlotMachineConfigurationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnSlotMachineConfigurationSecurityAction aSecurityAction,
			BCcDataId aCompetitionId,
			BCcDataId aSlotMachinePeriodId,
			BCcDataId aSlotMachinePrizeCategoryId,
			BCcDataId aSlotMachinePrizeParameterId,
			BCcDataId aSlotMachineRestrictionId,
			BCnSlotMachinePeriodState[] aSlotMachinePeriodStates,
			BCnSlotMachineMode aSlotMachineMode,
			boolean aWritableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcDataId competitionId;
		BCcSlotMachinePeriodEO slotMachinePeriodEO = null;
		if (aCompetitionId != null) {
			if (aSlotMachinePeriodId != null || aSlotMachinePrizeCategoryId != null || aSlotMachinePrizeParameterId != null
					|| aSlotMachineRestrictionId != null || aSlotMachinePeriodStates != null || aSlotMachineMode != null) {
				throw new IllegalArgumentException(
						"Parameters aSlotMachinePeriodId/aSlotMachinePrizeCategoryId/aSlotMachinePrizeParameterId/aSlotMachineRestrictionId/aSlotMachinePeriodStates/aSlotMachineMode have to be null ! ");
			}

			competitionId = aCompetitionId;
		}
		else if (aSlotMachinePeriodId != null) {
			if (aSlotMachinePrizeCategoryId != null || aSlotMachinePrizeParameterId != null) {
				throw new IllegalArgumentException("Parameters aSlotMachinePrizeParameterId/aSlotMachinePrizeCategoryId have to be null !");
			}

			slotMachinePeriodEO = resolveSlotMachinePeriod(aSlotMachinePeriodId);
			BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

			competitionId = resolveCompetitionId(lotteryPeriodEO);
		}
		else if (aSlotMachinePrizeCategoryId != null) {
			if (aSlotMachinePrizeParameterId != null) {
				throw new IllegalArgumentException("Parameters aSlotMachinePrizeParameterId have to be null !");
			}

			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
			BCcLotteryPeriodEO lotteryPeriodEO = lotteryPrizeCategoryEO.getLotteryPeriod();

			slotMachinePeriodEO = resolveSlotMachinePeriod(lotteryPeriodEO.getLotteryPeriodId());
			competitionId = resolveCompetitionId(lotteryPeriodEO);
		}
		else if (aSlotMachinePrizeParameterId != null) {
			BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryDAO.getLotteryPrizeParameterDefinition(
					aSlotMachinePrizeParameterId,
					LockMode.NONE);

			BCcLotteryPeriodEO lotteryPeriodEO = lotteryPrizeParameterDefinitionEO.getLotteryPrize().getLotteryPrizeCategory().getLotteryPeriod();

			slotMachinePeriodEO = resolveSlotMachinePeriod(lotteryPeriodEO.getLotteryPeriodId());
			competitionId = resolveCompetitionId(lotteryPeriodEO);
		}
		else if (aSlotMachineRestrictionId != null) {
			BCcLotteryRestrictionEO lotteryRestrictionEO = lotteryDAO.getLotteryRestriction(aSlotMachineRestrictionId, LockMode.NONE);
			BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryRestrictionEO.getLottery().getLotterySaleEvaluationGroupCollection()
					.stream()
					.findFirst()
					.orElseThrow(() -> new IllegalStateException("Invalid lottery"));

			competitionId = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetition().getCompetitionId();

			BCcLotteryPeriodEO lotteryPeriodEO = lotteryRestrictionEO.getLotteryPeriod();
			slotMachinePeriodEO = lotteryPeriodEO != null ? resolveSlotMachinePeriod(lotteryPeriodEO.getLotteryPeriodId()) : null;
		}
		else {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean lotteryExists = lotteryDAO.resolveLotteryExist(competitionId, BCnLotteryType.SLOT_MACHINE);

		if (!lotteryExists) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveCompetitionPermissionLevel(
				aSessionUser,
				aSecurityAction,
				competitionId,
				null,
				null,
				null,
				false,
				null,
				new BCnCompetitionType[] {
						BCnCompetitionType.SALESMAN_CLUB, BCnCompetitionType.SALESMAN_SEASONAL
				},
				null, aWritableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (slotMachinePeriodEO != null) {
			if (aSlotMachinePeriodStates != null) {
				boolean found = Arrays.asList(aSlotMachinePeriodStates).contains(slotMachinePeriodEO.getSlotMachinePeriodState());
				if (!found) {
					return aWritableAccess ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.HIDDEN;
				}
			}

			if (aSlotMachineMode != null && !BCsObjectUtils.objectsEqual(slotMachinePeriodEO.getSlotMachineMode(), aSlotMachineMode)) {
				return aWritableAccess ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.HIDDEN;
			}
		}

		return permissionLevel;
	}

	private boolean resolveLotteryDrawExists(
			BCcDataId aLotteryPeriodId,
			BCcDataId aLotteryPrizeCategoryId,
			BCnLotteryDrawState... aLotteryDrawStates) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		List<BCcLotteryDrawEO> lotteryDrawList = lotteryDAO.resolveLotteryDrawList(
				aLotteryPeriodId,
				aLotteryPrizeCategoryId,
				null,
				null,
				aLotteryDrawStates,
				false,
				0,
				1);

		return !lotteryDrawList.isEmpty();
	}

	private BCcDataId resolveCompetitionId(BCcLotteryPeriodEO aLotteryPeriodEO) {
		BCcLotteryEO lotteryEO = aLotteryPeriodEO.getLottery();
		Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = lotteryEO.getLotterySaleEvaluationGroupCollection();

		BCcDataId competitionId = lotterySaleEvaluationGroupCollection
				.stream()
				.findFirst()
				.map(e -> e.getSaleEvaluationGroup().getSalesCompetition().getCompetitionId())
				.orElse(null);

		return competitionId;
	}

	private BCcSlotMachinePeriodEO resolveSlotMachinePeriod(BCcDataId aSlotMachinePeriodId) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		return slotMachinePeriodEO;
	}

	private BCcLotteryPrizeCategoryEO resolveLotteryPrizeCategory(BCcDataId aSlotMachinePrizeCategoryId) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSlotMachinePrizeCategoryId, LockMode.NONE);
		return lotteryPrizeCategoryEO;
	}

	private BCcLotteryPrizeEO resolveLotteryPrize(BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO) {
		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = aLotteryPrizeCategoryEO.getLotteryPrizeCollection();

		if (lotteryPrizeCollection.size() > 1) {
			throw new IllegalStateException(
					"There are multiple prizes for this category[" + aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "]!");
		}

		BCcLotteryPrizeEO lotteryPrizeEO = lotteryPrizeCollection.stream().findFirst().orElseThrow(() -> new IllegalStateException(
				"There is not any prize for this category[" + aLotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "]!"));

		return lotteryPrizeEO;
	}

}
