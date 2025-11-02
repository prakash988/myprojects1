package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCcSpinningWheelConfigurationSecurityResolver}
 * </p>
 * <p>
 * Description: Spinning wheel configuration security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 15:24
 */
@Service
public class BCcSpinningWheelConfigurationSecurityResolver extends
		BCcCommonCompetitionSecurityResolver<BCnSpinningWheelConfigurationSecurityAction>
		implements BCiSpinningWheelConfigurationSecurityResolver {

	@Override
	public Class<BCnSpinningWheelConfigurationSecurityAction> getSecurityActionClass() {
		return BCnSpinningWheelConfigurationSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnSpinningWheelConfigurationSecurityAction aSecurityAction) {

		if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_CONFIGURATION.equals(aSecurityAction)) {
			return resolveSpinningWheelConfigurationViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD_LIST.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.COPY_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodCopyingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.PUBLISH_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodPublicationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.WITHDRAW_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodWithdrawalPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VALIDATE_SPINNING_WHEEL_PERIOD.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodValidationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD_BASE_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PERIOD_BASE_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPeriodBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_RULES_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelRulesDefinitionDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_RULES_DEFINITION_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelRulesDefinitionDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PREVIEW.equals(aSecurityAction)) {
			return resolveSpinningWheelPreviewViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PREVIEW.equals(aSecurityAction)) {
			return resolveSpinningWheelPreviewModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.PLAY_SPINNING_WHEEL_PREVIEW.equals(aSecurityAction)) {
			return resolveSpinningWheelPreviewPlayingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.SELECT_SPINNING_WHEEL_PREVIEW_PRIZE.equals(aSecurityAction)) {
			return resolveSpinningWheelPreviewPrizeSelectionPermissionLevel(aSessionUser, aDataId, null);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_LIST.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PRIZE_CATEGORY.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PRIZE_CATEGORY.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_BASE_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryBaseDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_BASE_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryBaseDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryMonetaryDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategoryMonetaryDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategorySettingsDataViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeCategorySettingsDataModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeParameterListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeParameterViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeParameterCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeParameterModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PRIZE_PARAMETER.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeParameterDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_DRAW_REPORT.equals(aSecurityAction)) {
			return resolveSpinningWheelDrawReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_PRIZE_OVERVIEW_REPORT.equals(aSecurityAction)) {
			return resolveSpinningWheelPrizeOverviewReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_DAILY_OVERVIEW_REPORT.equals(aSecurityAction)) {
			return resolveSpinningWheelDailyOverviewReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_SALESMAN_REPORT.equals(aSecurityAction)) {
			return resolveSpinningWheelSalesmanReportGenerationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.DISTRIBUTE_NEW_SPINNING_WHEEL_PRIZES.equals(aSecurityAction)) {
			return resolveNewSpinningWheelPrizesDistributionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.REDISTRIBUTE_ALL_SPINNING_WHEEL_PRIZES.equals(aSecurityAction)) {
			return resolveAllSpinningWheelPrizesRedistributionPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_LOTTERY_RESTRICTION_LIST.equals(aSecurityAction)) {
			return resolveLotteryRestrictionListViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.VIEW_LOTTERY_RESTRICTION.equals(aSecurityAction)) {
			return resolveLotteryRestrictionViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.CREATE_LOTTERY_RESTRICTION.equals(aSecurityAction)) {
			return resolveLotteryRestrictionCreationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.MODIFY_LOTTERY_RESTRICTION.equals(aSecurityAction)) {
			return resolveLotteryRestrictionModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnSpinningWheelConfigurationSecurityAction.DELETE_LOTTERY_RESTRICTION.equals(aSecurityAction)) {
			return resolveLotteryRestrictionDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnSpinningWheelConfigurationSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelConfigurationViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_CONFIGURATION,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD_LIST,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PERIOD,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.COPY_SPINNING_WHEEL_PERIOD,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PERIOD,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.INVALID, BCnSpinningWheelPeriodState.PREVIEW },
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean lotteryDrawExists = resolveLotteryDrawExists(
				aSpinningWheelPeriodId,
				null,
				BCnLotteryDrawState.DRAWN,
				BCnLotteryDrawState.RESERVED);

		if (lotteryDrawExists) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodPublicationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.PUBLISH_SPINNING_WHEEL_PERIOD,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PREVIEW },
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodWithdrawalPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.WITHDRAW_SPINNING_WHEEL_PERIOD,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodValidationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VALIDATE_SPINNING_WHEEL_PERIOD,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.INVALID },
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PERIOD_BASE_DATA,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPeriodBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_PERIOD_BASE_DATA,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelRulesDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_RULES_DEFINITION_DATA,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelRulesDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.MODIFY_SPINNING_WHEEL_RULES_DEFINITION_DATA,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				null,
				true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPreviewViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PREVIEW,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PREVIEW, BCnSpinningWheelPeriodState.PUBLISHED },
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPreviewModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPreviewPlayingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPreviewPrizeSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPreviewDrawId,
			BCcDataId aSpinningWheelPrizeId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_LIST,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY,
				null,
				null,
				aSpinningWheelPrizeCategoryId,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.CREATE_SPINNING_WHEEL_PRIZE_CATEGORY,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.INVALID, BCnSpinningWheelPeriodState.PREVIEW },
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = resolveSpinningWheelPeriod(aSpinningWheelPeriodId);
		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = spinningWheelPeriodEO.getLotteryPeriod().getLotteryPrizeCategoryCollection();
		if (!lotteryPrizeCategoryCollection.isEmpty()) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.DELETE_SPINNING_WHEEL_PRIZE_CATEGORY,
				null,
				null,
				aSpinningWheelPrizeCategoryId,
				null,
				null,
				null,
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		boolean lotteryDrawExists = resolveLotteryDrawExists(
				null,
				aSpinningWheelPrizeCategoryId,
				BCnLotteryDrawState.DRAWN,
				BCnLotteryDrawState.RESERVED);

		if (lotteryDrawExists) {
			return BCnPermissionLevel.DISABLED;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_BASE_DATA,
				null,
				null,
				aSpinningWheelPrizeCategoryId,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryIsExtraDrawModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryMonetaryDataViewingPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_MONETARY_DATA,
				null,
				null,
				aSpinningWheelPrizeCategoryId,
				null,
				null,
				null,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = resolveLotteryPrizeCategory(aSpinningWheelPrizeCategoryId);
		if (lotteryPrizeCategoryEO.isExtraDrawPrize()) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryMonetaryDataModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryPriceModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategorySettingsDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_CATEGORY_SETTINGS_DATA,
				null,
				null,
				aSpinningWheelPrizeCategoryId,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeCategorySettingsDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeParameterListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_SPINNING_WHEEL_PRIZE_PARAMETER_LIST,
				null,
				null,
				aSpinningWheelPrizeCategoryId,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeParameterId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeParameterId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeParameterId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelDrawReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_DRAW_REPORT,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelPrizeOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_PRIZE_OVERVIEW_REPORT,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelDailyOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_DAILY_OVERVIEW_REPORT,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveSpinningWheelSalesmanReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.GENERATE_SPINNING_WHEEL_SALESMAN_REPORT,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveNewSpinningWheelPrizesDistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.DISTRIBUTE_NEW_SPINNING_WHEEL_PRIZES,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveAllSpinningWheelPrizesRedistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.REDISTRIBUTE_ALL_SPINNING_WHEEL_PRIZES,
				null,
				aSpinningWheelPeriodId,
				null,
				null,
				null,
				new BCnSpinningWheelPeriodState[] { BCnSpinningWheelPeriodState.PUBLISHED },
				true);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	/* The spinning wheel restrictions */

	@Override
	public BCnPermissionLevel resolveLotteryRestrictionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId) {

		BCnPermissionLevel permissionLevel = resolveSpinningWheelConfigurationPermissionLevel(
				aSessionUser,
				BCnSpinningWheelConfigurationSecurityAction.VIEW_LOTTERY_RESTRICTION_LIST,
				aCompetitionId,
				null,
				null,
				null,
				null,
				null,
				false);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveLotteryRestrictionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryRestrictionId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveLotteryRestrictionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveLotteryRestrictionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryRestrictionId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	@Override
	public BCnPermissionLevel resolveLotteryRestrictionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryRestrictionId) {

		/* HPTASK marketa.jarkovska 17.07.2024 15:28 NOT YET IMPLEMENTED */

		return BCnPermissionLevel.ENABLED;
	}

	/**
	 * Resolves the spinning wheel configuration permission level depending of the security action
	 *
	 * @param aSessionUser the session user
	 * @param aSecurityAction the security action
	 * @param aCompetitionId the identifier of the competition
	 * @param aSpinningWheelPeriodId the identifier of the spinning wheel period
	 * @param aSpinningWheelPrizeCategoryId the identifier of the spinning wheel prize category
	 * @param aSpinningWheelPrizeParameterId the identifier of the spinning wheel prize parameter
	 * @param aLotteryRestrictionId the identifier of the spinning wheel restriction
	 * @param aSpinningWheelPeriodStates spinning wheel period states
	 * @param aWritableAccess the writable access
	 * @return the spinning wheel configuration permission level
	 */
	/* HPTASK dagmar.kalabova 26.07.2024 14:50 VERIFY */
	private BCnPermissionLevel resolveSpinningWheelConfigurationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCnSpinningWheelConfigurationSecurityAction aSecurityAction,
			BCcDataId aCompetitionId,
			BCcDataId aSpinningWheelPeriodId,
			BCcDataId aSpinningWheelPrizeCategoryId,
			BCcDataId aSpinningWheelPrizeParameterId,
			BCcDataId aLotteryRestrictionId,
			BCnSpinningWheelPeriodState[] aSpinningWheelPeriodStates,
			boolean aWritableAccess) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcDataId competitionId;
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = null;
		if (aCompetitionId != null) {
			if (aSpinningWheelPeriodId != null || aSpinningWheelPrizeCategoryId != null || aSpinningWheelPrizeParameterId != null
					|| aLotteryRestrictionId != null || aSpinningWheelPeriodStates != null) {
				throw new IllegalArgumentException(
						"Parameters aSpinningWheelPeriodId/aSpinningWheelPrizeCategoryId/aSpinningWheelPrizeParameterId/aLotteryRestrictionId/aSpinningWheelPeriodStates have to be null ! ");
			}
			competitionId = aCompetitionId;
		}
		else if (aSpinningWheelPeriodId != null) {
			if (aSpinningWheelPrizeCategoryId != null || aSpinningWheelPrizeParameterId != null) {
				throw new IllegalArgumentException("Parameters aSpinningWheelPrizeCategoryId/aSpinningWheelPrizeParameterId have to be null !");
			}

			spinningWheelPeriodEO = resolveSpinningWheelPeriod(aSpinningWheelPeriodId);
			BCcLotteryPeriodEO lotteryPeriodEO = spinningWheelPeriodEO.getLotteryPeriod();

			competitionId = resolveCompetitionId(lotteryPeriodEO);
		}
		else if (aSpinningWheelPrizeCategoryId != null) {
			if (aSpinningWheelPrizeParameterId != null) {
				throw new IllegalArgumentException("Parameters aSpinningWheelPrizeParameterId have to be null !");
			}

			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSpinningWheelPrizeCategoryId, LockMode.NONE);
			BCcLotteryPeriodEO lotteryPeriodEO = lotteryPrizeCategoryEO.getLotteryPeriod();

			spinningWheelPeriodEO = resolveSpinningWheelPeriod(lotteryPeriodEO.getLotteryPeriodId());
			competitionId = resolveCompetitionId(lotteryPeriodEO);
		}
		else if (aSpinningWheelPrizeParameterId != null) {
			BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = lotteryDAO.getLotteryPrizeParameterDefinition(
					aSpinningWheelPrizeParameterId,
					LockMode.NONE);

			BCcLotteryPeriodEO lotteryPeriodEO = lotteryPrizeParameterDefinitionEO.getLotteryPrize().getLotteryPrizeCategory().getLotteryPeriod();

			spinningWheelPeriodEO = resolveSpinningWheelPeriod(lotteryPeriodEO.getLotteryPeriodId());
			competitionId = resolveCompetitionId(lotteryPeriodEO);
		}
		else if (aLotteryRestrictionId != null) {
			BCcLotteryRestrictionEO lotteryRestrictionEO = lotteryDAO.getLotteryRestriction(aLotteryRestrictionId, LockMode.NONE);
			BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryRestrictionEO.getLottery().getLotterySaleEvaluationGroupCollection()
					.stream()
					.findFirst()
					.orElseThrow(() -> new IllegalStateException("Invalid lottery"));

			competitionId = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetition().getCompetitionId();

			BCcLotteryPeriodEO lotteryPeriodEO = lotteryRestrictionEO.getLotteryPeriod();
			spinningWheelPeriodEO = lotteryPeriodEO != null ? resolveSpinningWheelPeriod(lotteryPeriodEO.getLotteryPeriodId()) : null;
		}
		else {
			return BCnPermissionLevel.HIDDEN;
		}

		boolean lotteryExists = lotteryDAO.resolveLotteryExist(competitionId, BCnLotteryType.SPINNING_WHEEL);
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
				null,
				aWritableAccess);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		if (spinningWheelPeriodEO != null) {
			if (aSpinningWheelPeriodStates != null) {
				boolean found = Arrays.asList(aSpinningWheelPeriodStates).contains(spinningWheelPeriodEO.getSpinningWheelPeriodState());
				if (!found) {
					return aWritableAccess ? BCnPermissionLevel.DISABLED : BCnPermissionLevel.HIDDEN;
				}
			}
		}

		return permissionLevel;
	}

	/* HPTASK marketa.jarkovska 05.08.2024 7:46 duplicity (BCcSlotMachineConfigurationSecurityResolver) */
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

	private BCcSpinningWheelPeriodEO resolveSpinningWheelPeriod(BCcDataId aSpinningWheelPeriodId) {
		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aSpinningWheelPeriodId, LockMode.NONE);
		return spinningWheelPeriodEO;
	}

	private BCcLotteryPrizeCategoryEO resolveLotteryPrizeCategory(BCcDataId aSpinningWheelPrizeCategoryId) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aSpinningWheelPrizeCategoryId, LockMode.NONE);
		return lotteryPrizeCategoryEO;
	}

	/* HPTASK marketa.jarkovska 05.08.2024 7:46 duplicity (BCcSlotMachineConfigurationSecurityResolver) */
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

}
