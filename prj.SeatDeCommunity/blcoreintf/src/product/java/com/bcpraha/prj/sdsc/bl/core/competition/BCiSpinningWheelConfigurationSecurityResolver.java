package com.bcpraha.prj.sdsc.bl.core.competition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSpinningWheelConfigurationSecurityResolver}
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
 * @date 17.07.2024 15:11
 */
public interface BCiSpinningWheelConfigurationSecurityResolver
		extends BCiCommonSecurityResolver<BCnSpinningWheelConfigurationSecurityAction> {

	/**
	 * Resolves permission level for the spinning wheel configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for the spinning wheel configuration viewing
	 */
	BCnPermissionLevel resolveSpinningWheelConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId);


	/* The spinning wheel periods */

	/**
	 * Resolves permission level for spinning wheel period list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for spinning wheel period list viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for spinning wheel period viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel period viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel period creation
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for spinning wheel period creation
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for spinning wheel period copying
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for spinning wheel period copying
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for spinning wheel period deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the competition
	 * @return permission level for spinning wheel period deletion
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel period publication
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the competition
	 * @return permission level for spinning wheel period activation
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodPublicationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel period withdrawal
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the competition
	 * @return permission level for spinning wheel period withdrawal
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodWithdrawalPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel period validation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the competition
	 * @return permission level for spinning wheel period validation
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodValidationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel period base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel period base data viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel period base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel period base data modification
	 */
	BCnPermissionLevel resolveSpinningWheelPeriodBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel panel rules definition data viewing
	 */
	BCnPermissionLevel resolveSpinningWheelRulesDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel panel rules definition data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel panel rules definition data modification
	 */
	BCnPermissionLevel resolveSpinningWheelRulesDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel preview viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel preview viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPreviewViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel preview modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel preview modification
	 */
	BCnPermissionLevel resolveSpinningWheelPreviewModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel preview playing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel preview playing
	 */
	BCnPermissionLevel resolveSpinningWheelPreviewPlayingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel preview prize selection
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPreviewDrawId Identifier of the spinning wheel preview draw
	 * @param aLotteryPrizeId Identifier of the lottery prize id
	 * @return permission level for spinning wheel preview prize selection
	 */
	BCnPermissionLevel resolveSpinningWheelPreviewPrizeSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPreviewDrawId, BCcDataId aLotteryPrizeId);

	/**
	 * Resolves permission level for spinning wheel prize category list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel prize category list viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel prize category  viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel period prize category  viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category creation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel prize category creation
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel prize category deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category deletion
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category base data viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category base data modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category is extra draw modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category is extra draw modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryIsExtraDrawModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category monetary data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category monetary data viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryMonetaryDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category monetary data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category monetary data modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryMonetaryDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category price modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category price modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryPriceModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category other monetary settings modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category other monetary settings modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category settings data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category settings data viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategorySettingsDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize category settings data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize category settings data modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeCategorySettingsDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize parameter list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel prize parameter list viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeParameterListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize parameter viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeParameterId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel period prize parameter viewing
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeParameterId);

	/**
	 * Resolves permission level for spinning wheel prize parameter creation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeCategoryId Identifier of the spinning wheel prize category
	 * @return permission level for spinning wheel period prize parameter creation
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeCategoryId);

	/**
	 * Resolves permission level for spinning wheel prize parameter modification
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeParameterId Identifier of the spinning wheel prize parameter
	 * @return permission level for spinning wheel period prize parameter modification
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeParameterId);

	/**
	 * Resolves permission level for spinning wheel prize parameter deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPrizeParameterId Identifier of the spinning wheel prize parameter
	 * @return permission level for spinning wheel period prize parameter deletion
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPrizeParameterId);

	/**
	 * Resolves permission level for spinning wheel draw report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel draw report generation
	 */
	BCnPermissionLevel resolveSpinningWheelDrawReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel prize overview report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel prize overview  report generation
	 */
	BCnPermissionLevel resolveSpinningWheelPrizeOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel daily overview report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel daily overview  report generation
	 */
	BCnPermissionLevel resolveSpinningWheelDailyOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for spinning wheel salesman report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for spinning wheel salesman report generation
	 */
	BCnPermissionLevel resolveSpinningWheelSalesmanReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for new spinning wheel prizes distribution
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for new spinning wheel prizes distribution
	 */
	BCnPermissionLevel resolveNewSpinningWheelPrizesDistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/**
	 * Resolves permission level for all spinning wheel prizes redistribution
	 *
	 * @param aSessionUser Session user
	 * @param aSpinningWheelPeriodId Identifier of the spinning wheel period
	 * @return permission level for all spinning wheel prizes redistribution
	 */
	BCnPermissionLevel resolveAllSpinningWheelPrizesRedistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSpinningWheelPeriodId);

	/* The lottery restrictions */

	/**
	 * Resolves permission level for lottery restriction list viewing permission level
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for lottery restriction list viewing permission level
	 */
	BCnPermissionLevel resolveLotteryRestrictionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for lottery restriction viewing permission level
	 *
	 * @param aSessionUser Session user
	 * @param aLotteryRestrictionId Identifier of the lottery restriction
	 * @return permission level for lottery restriction viewing permission level
	 */
	BCnPermissionLevel resolveLotteryRestrictionViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryRestrictionId);

	/**
	 * Resolves permission level for lottery restriction creation permission level
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for lottery restriction creation permission level
	 */
	BCnPermissionLevel resolveLotteryRestrictionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for lottery restriction modification permission level
	 *
	 * @param aSessionUser Session user
	 * @param aLotteryRestrictionId Identifier of the lottery restriction
	 * @return permission level for lottery restriction modification permission level
	 */
	BCnPermissionLevel resolveLotteryRestrictionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryRestrictionId);

	/**
	 * Resolves permission level for lottery restriction deletion permission level
	 *
	 * @param aSessionUser Session user
	 * @param aLotteryRestrictionId Identifier of the lottery restriction
	 * @return permission level for lottery restriction deletion permission level
	 */
	BCnPermissionLevel resolveLotteryRestrictionDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryRestrictionId);
}
