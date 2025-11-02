package com.bcpraha.prj.sdsc.bl.core.competition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCompetitionSecurityResolver}
 * </p>
 * <p>
 * Description: The competition security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 14:30
 */
public interface BCiCompetitionSecurityResolver extends BCiCommonSecurityResolver<BCnCompetitionSecurityAction> {

	/**
	 * Resolves permission level for the competition viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the competition viewing
	 */
	BCnPermissionLevel resolveCompetitionViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition overview viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionOverviewId the identifier of the competition overview
	 * @return permission level for the competition overview viewing
	 */
	BCnPermissionLevel resolveCompetitionOverviewViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionOverviewId);

	/**
	 * Resolves permission level for the competition introduction viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the introduction viewing
	 */
	BCnPermissionLevel resolveIntroductionViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition information viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the information viewing
	 */
	BCnPermissionLevel resolveInformationViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition rules viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the rules viewing
	 */
	BCnPermissionLevel resolveRulesViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition ranking list viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the ranking list viewing
	 */
	BCnPermissionLevel resolveRankingListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition salesman ranking list viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the salesman ranking list viewing
	 */
	BCnPermissionLevel resolveSalesmanRankingListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition district ranking list viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the district ranking list viewing
	 */
	BCnPermissionLevel resolveDistrictRankingListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition region ranking list viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the region ranking list viewing
	 */
	BCnPermissionLevel resolveRegionRankingListViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition salesman ranking list report generation
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the salesman ranking list report generation
	 */
	BCnPermissionLevel resolveSalesmanRankingListReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition sales rating viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the sales rating viewing
	 */
	BCnPermissionLevel resolveSalesRatingViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition salesman sale registration list viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return permission level for the salesman sale registration list  viewing
	 */
	BCnPermissionLevel resolveSaleRegistrationListViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId);

	/**
	 * Resolves permission level for the competition statistics viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @return permission level for the competition statistics viewing
	 */
	BCnPermissionLevel resolveSaleRegistrationStatisticsViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSaleRegistrationId);

	/**
	 * Resolves permission level for the invalid sale registration report generation
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @return permission level for the invalid sale registration report generation
	 */
	BCnPermissionLevel resolveInvalidSaleRegistrationReportGenerationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aCompetitionId);

	/**
	 * Resolves permission level for the competition salesman trophies viewing
	 *
	 * @param aSessionUser the session user
	 * @param aCompetitionId the identifier of the competition
	 * @param aSalesmanId the identifier of the salesman
	 * @return permission level for the salesman trophies viewing
	 */
	BCnPermissionLevel resolveSalesmanTrophiesViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId);

	/**
	 * Resolves permission level for the slot machine viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanId Identifier of the salesman
	 * @return permission level for the slot machine viewing
	 */
	BCnPermissionLevel resolveSlotMachineViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId);

	/**
	 * Resolves permission level for the slot machine playing
	 *
	 * @param aSessionUser session user
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aUseExtraCoins indicates whatever extra coins are used for slot machine game
	 * @return permission level for the slot machine playing
	 */
	BCnPermissionLevel resolveSlotMachinePlayingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraCoins);

	/**
	 * Resolves permission level for the slot machine prize selection
	 *
	 * @param aSessionUser session user
	 * @param aLotteryDrawId Identifier of the draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @return permission level for the slot machine prize selection
	 */
	BCnPermissionLevel resolveSlotMachinePrizeSelectionPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId);

	/**
	 * Resolves permission level for the spinning wheel viewing
	 *
	 * @param aSessionUser Session user
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanId Identifier of the salesman
	 * @return permission level for the spinning wheel viewing
	 */
	BCnPermissionLevel resolveSpinningWheelViewingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId);

}
