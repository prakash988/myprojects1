package com.bcpraha.prj.sdsc.bl.core.competition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSlotMachineConfigurationSecurityResolver}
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
 * @date 13.09.2017 10:36
 */
public interface BCiSlotMachineConfigurationSecurityResolver extends BCiCommonSecurityResolver<BCnSlotMachineConfigurationSecurityAction> {

	/**
	 * Resolves permission level for the slot machine configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for the slot machine configuration viewing
	 */
	BCnPermissionLevel resolveSlotMachineConfigurationViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId);


	/* The slot machine periods */

	/**
	 * Resolves permission level for slot machine period list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for slot machine period list viewing
	 */
	BCnPermissionLevel resolveSlotMachinePeriodListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for slot machine period viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine period viewing
	 */
	BCnPermissionLevel resolveSlotMachinePeriodViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine period creation
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for slot machine period creation
	 */
	BCnPermissionLevel resolveSlotMachinePeriodCreationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for slot machine period copying
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for slot machine period copying
	 */
	BCnPermissionLevel resolveSlotMachinePeriodCopyingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for slot machine period deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the competition
	 * @return permission level for slot machine period deletion
	 */
	BCnPermissionLevel resolveSlotMachinePeriodDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine period publication
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the competition
	 * @return permission level for slot machine period activation
	 */
	BCnPermissionLevel resolveSlotMachinePeriodPublicationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine period withdrawal
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the competition
	 * @return permission level for slot machine period withdrawal
	 */
	BCnPermissionLevel resolveSlotMachinePeriodWithdrawalPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine period validation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the competition
	 * @return permission level for slot machine period validation
	 */
	BCnPermissionLevel resolveSlotMachinePeriodValidationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine period base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine period base data viewing
	 */
	BCnPermissionLevel resolveSlotMachinePeriodBaseDataViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine period base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine period base data modification
	 */
	BCnPermissionLevel resolveSlotMachinePeriodBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine info layout definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine  info layout data viewing
	 */
	BCnPermissionLevel resolveSlotMachineInfoLayoutDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine  info layout data definition modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine  info layout data modification
	 */
	BCnPermissionLevel resolveSlotMachineInfoLayoutDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine panel layout definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine panel layout data viewing
	 */
	BCnPermissionLevel resolveSlotMachinePanelLayoutDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine panel layout definition data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine panel layout data modification
	 */
	BCnPermissionLevel resolveSlotMachinePanelLayoutDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine panel layout data viewing
	 */
	BCnPermissionLevel resolveSlotMachineRulesDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine panel layout definition data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine panel layout data modification
	 */
	BCnPermissionLevel resolveSlotMachineRulesDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine overview definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine  overview viewing
	 */
	BCnPermissionLevel resolveSlotMachineOverviewDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine overview definition data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine overview data modification
	 */
	BCnPermissionLevel resolveSlotMachineOverviewDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine prize overview definition data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine prize overview viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeOverviewDefinitionDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine prize overview definition data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine prize overview data modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeOverviewDefinitionDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine preview viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine preview viewing
	 */
	BCnPermissionLevel resolveSlotMachinePreviewViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine preview modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine preview modification
	 */
	BCnPermissionLevel resolveSlotMachinePreviewModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine preview playing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine preview playing
	 */
	BCnPermissionLevel resolveSlotMachinePreviewPlayingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine preview prize selection
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePreviewDrawId Identifier of the slot machine preview draw
	 * @param aLotteryPrizeId Identifier of the lottery prize id
	 * @return permission level for slot machine preview prize selection
	 */
	BCnPermissionLevel resolveSlotMachinePreviewPrizeSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePreviewDrawId, BCcDataId aLotteryPrizeId);

	/**
	 * Resolves permission level for slot machine prize category list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine prize category list viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine prize category  viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine period prize category  viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category creation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine prize category creation
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine prize category deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category deletion
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category base data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category base data viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryBaseDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category base data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category base data modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryBaseDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category is extra draw modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category is extra draw modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryIsExtraDrawModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category monetary data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category monetary data viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryMonetaryDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category monetary data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category monetary data modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category price modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category price modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryPriceModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category other monetary settings modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category other monetary settings modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category settings data viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category settings data viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategorySettingsDataViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize category settings data modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize category settings data modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeCategorySettingsDataModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize parameter list viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine prize parameter list viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeParameterListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize parameter viewing
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeParameterId Identifier of the slot machine prize category
	 * @return permission level for slot machine period prize parameter viewing
	 */
	BCnPermissionLevel resolveSlotMachinePrizeParameterViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeParameterId);

	/**
	 * Resolves permission level for slot machine prize parameter creation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeCategoryId Identifier of the slot machine prize category
	 * @return permission level for slot machine period prize parameter creation
	 */
	BCnPermissionLevel resolveSlotMachinePrizeParameterCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeCategoryId);

	/**
	 * Resolves permission level for slot machine prize parameter modification
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeParameterId Identifier of the slot machine prize parameter
	 * @return permission level for slot machine period prize parameter modification
	 */
	BCnPermissionLevel resolveSlotMachinePrizeParameterModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeParameterId);

	/**
	 * Resolves permission level for slot machine prize parameter deletion
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePrizeParameterId Identifier of the slot machine prize parameter
	 * @return permission level for slot machine period prize parameter deletion
	 */
	BCnPermissionLevel resolveSlotMachinePrizeParameterDeletionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePrizeParameterId);

	/**
	 * Resolves permission level for slot machine draw report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine draw report generation
	 */
	BCnPermissionLevel resolveSlotMachineDrawReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine prize overview report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine prize overview  report generation
	 */
	BCnPermissionLevel resolveSlotMachinePrizeOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine daily overview report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine daily overview  report generation
	 */
	BCnPermissionLevel resolveSlotMachineDailyOverviewReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for slot machine salesman report generation
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for slot machine salesman report generation
	 */
	BCnPermissionLevel resolveSlotMachineSalesmanReportGenerationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for new slot machine prizes distribution
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for new slot machine prizes distribution
	 */
	BCnPermissionLevel resolveNewSlotMachinePrizesDistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);

	/**
	 * Resolves permission level for all slot machine prizes redistribution
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachinePeriodId Identifier of the slot machine period
	 * @return permission level for all slot machine prizes redistribution
	 */
	BCnPermissionLevel resolveAllSlotMachinePrizesRedistributionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId);


	/* The slot machine restrictions */

	/**
	 * Resolves permission level for slot machine restriction list viewing permission level
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for slot machine restriction list viewing permission level
	 */
	BCnPermissionLevel resolveSlotMachineRestrictionListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for slot machine restriction viewing permission level
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachineRestrictionId Identifier of the slot machine restriction
	 * @return permission level for slot machine restriction viewing permission level
	 */
	BCnPermissionLevel resolveSlotMachineRestrictionViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachineRestrictionId);

	/**
	 * Resolves permission level for slot machine restriction creation permission level
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @return permission level for slot machine restriction creation permission level
	 */
	BCnPermissionLevel resolveSlotMachineRestrictionCreationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for slot machine restriction modification permission level
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachineRestrictionId Identifier of the slot machine restriction
	 * @return permission level for slot machine restriction modification permission level
	 */
	BCnPermissionLevel resolveSlotMachineRestrictionModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachineRestrictionId);

	/**
	 * Resolves permission level for slot machine restriction deletion permission level
	 *
	 * @param aSessionUser Session user
	 * @param aSlotMachineRestrictionId Identifier of the slot machine restriction
	 * @return permission level for slot machine restriction deletion permission level
	 */
	BCnPermissionLevel resolveSlotMachineRestrictionDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aSlotMachineRestrictionId);

}