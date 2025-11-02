package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Date;
import java.util.List;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotteryPrizeParameterValue;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesmanTrophyStatus;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionEvaluationGroupProvider}
 * </p>
 * <p>
 * Description: Sales competition evaluation group provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2786 $
 * @date 16.1.2011 11:10:19
 */
public interface BCiSalesCompetitionEvaluationGroupProvider {

	/**
	 * Gets identifier of sale evaluation group
	 *
	 * @return identifier of sale evaluation group
	 */
	BCcDataId getSaleEvaluationGroupId();

	/**
	 * @return sale registration validity restriction set
	 */
	Set<BCiSaleRegistrationValidityRestrictionOTO> getSaleRegistrationValidityRestrictionSet();

	/**
	 * Indicates whether the competition evaluation group is accessible for the user
	 *
	 * @param aSessionUser the session user
	 * @return <code>true</code> if the competition evaluation group is accessible for the user
	 */
	boolean resolveIsCompetitionEvaluationGroupAccessible(BCiSessionUser aSessionUser);

	/**
	 * Evaluates sale registration
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @param aEvaluateTrophies Indicates whether trophies are evaluated or not
	 * @param aEvaluateLotteries Indicates whether lotteries are evaluated or not
	 * @param aEvaluateDuels Indicates whether duels are evaluated or not
	 * @param aResolveInvalidSaleRegistrationReasons Indicates whether invalid sale registration
	 * 		reasons are resolved or not
	 * @return Sale registration evaluation result
	 */
	BCiSaleRegistrationEvaluationResult evaluateSaleRegistration(
			BCcDataId aSaleRegistrationId,
			boolean aEvaluateTrophies,
			boolean aEvaluateLotteries,
			boolean aEvaluateDuels,
			boolean aResolveInvalidSaleRegistrationReasons);

	/**
	 * Resolves sale registration deletion status
	 *
	 * @param aSaleRegistrationId the sale registration id
	 * @return sale registration deletion status
	 */
	BCiSaleRegistrationDeletionStatus resolveSaleRegistrationDeletionStatus(BCcDataId aSaleRegistrationId);

	/* Coins */

	/**
	 * Resolves whether the "coins" are visible or not
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>null</code> if the provider is not relevant for the salesman; <code>true</code>
	 * 		if the "coins" are visible for the salesman; otherwise <code>false</code>
	 */
	Boolean resolveIsCoinsVisible(BCcDataId aSalesmanId);

	/* Trophies */

	/**
	 * Resolves whatever the trophy is accessible for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>true</code> if the trophy is accessible for the salesman
	 */
	Boolean resolveIsSalesmanTrophyAccessible(BCcDataId aSalesmanId);

	/**
	 * Evaluate salesman trophies for the salesman
	 *
	 * @param aSalesmanId Identifier of salesman
	 */
	void evaluateSalesmanTrophies(BCcDataId aSalesmanId);

	/**
	 * Updates salesman trophies.
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aTrophySaleEvaluationGroupId Identifier of the trophy sale evaluation group
	 */
	void updateSalesmanTrophies(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId);

	/**
	 * Resolves the salesman trophy status
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aTrophySaleEvaluationGroupId Identifier of the trophy sale evaluation group
	 * @param aTrophyStepId identifier of the trophy step
	 * @return Status of the trophy points in the context of a salesman and sale evaluation group
	 */
	BCiSalesmanTrophyStatus resolveSalesmanTrophyStatus(
			BCcDataId aSalesmanId,
			BCcDataId aTrophySaleEvaluationGroupId,
			BCcDataId aTrophyStepId);

	/**
	 * Resolves the condition how to reach next trophy for the salesman.
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aTrophySaleEvaluationGroupId Identifier of the trophy sale evaluation group
	 * @return the condition how to reach next trophy for the salesman
	 */
	String resolveNextSalesmanTrophyCondition(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId);

	/* Lotteries */

	/**
	 * Resolves whatever the lottery is accessible for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotteryType lottery type
	 * @return <code>true</code> if the lottery is accessible for the salesman
	 */
	Boolean resolveIsSalesmanLotteryAccessible(BCcDataId aSalesmanId, BCnLotteryType aLotteryType);

	/**
	 * Evaluate salesman lotteries for the salesman
	 *
	 * @param aSalesmanId Identifier of salesman
	 */
	void evaluateSalesmanLotteries(BCcDataId aSalesmanId);

	/**
	 * Updates salesman lottery.
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	void updateSalesmanLottery(BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId);

	/**
	 * Resolves the identifier of the current lottery period
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aReferenceDate the reference date
	 * @return the identifier of the current lottery period
	 */
	BCcDataId resolveCurrentLotteryPeriodId(BCcDataId aLotterySaleEvaluationGroupId, Date aReferenceDate);

	/**
	 * Distributes lottery prizes
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aRegenerateNotUsedPrizes Indicates whether still not used prizes have been removed
	 * 		before new distribution
	 */
	void distributeLotteryPrizes(BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId, boolean aRegenerateNotUsedPrizes);

	/**
	 * Resolves identifier of relevant lottery sale evaluation group for the salesman and given
	 * lottery type
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotteryType Type of the lottery
	 * @return identifier of relevant lottery sale evaluation group
	 */
	BCcDataId resolveSalesmanLotterySaleEvaluationGroupId(BCcDataId aSalesmanId, BCnLotteryType aLotteryType);

	/**
	 * Resolves lottery draw exist for salesman
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return is lottery draw available
	 */
	boolean resolveIsLotteryDrawAvailable(BCcDataId aSalesmanId, BCcDataId aLotterySaleEvaluationGroupId, BCcDataId aLotteryPeriodId);

	/**
	 * Resolves the salesman lottery status
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return Status of the lottery in the context of a salesman and sale evaluation group
	 */
	BCiSalesmanLotteryStatus resolveSalesmanLotteryStatus(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId);

	/**
	 * Resolves won prize categories by salesman in given period
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId the identifier of the period
	 * @return set of won prize categories
	 */
	Set<BCcDataId> resolveSalesmanWonPrizeCategoryIdSet(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId);

	/**
	 * Resolves available lottery coins
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aReferenceDate reference date
	 * @return available lottery coins
	 */
	Integer resolveAvailableLotteryCoinCount(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate);

	/**
	 * Resolves currently not available lottery salesman id set
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId identifier of the lottery period
	 * @param aReferenceDate date
	 * @return currently not available lottery salesman id set
	 */
	Set<BCcDataId> resolveCurrentlyNotAvailableLotterySalesmanIdSet(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate);

	/**
	 * The system draws from the lottery box and returns the result for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aUseExtraLotteryTickets Indicates whether standard or extra lottery tickets are used
	 * @return Identifier of the lottery draw
	 */
	BCcDataId drawSalesmanLottery(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraLotteryTickets);

	/**
	 * Updates salesman lottery prize
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @param aLotteryPrizeParameterValueList list of prize parameter values
	 */
	void updateSalesmanLotteryPrize(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId,
			List<BCiLotteryPrizeParameterValue> aLotteryPrizeParameterValueList);

	/**
	 * Resolves whether the prize is still available for the draw
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @return true if the prize is available false otherwise
	 */
	boolean resolveIsLotteryPrizeAvailable(
			BCcDataId aSalesmanId,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId);

	/**
	 * Resolves whether the lottery tickets are visible or not
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>null</code> if the provider is not relevant for the salesman; <code>true</code>
	 * 		if the lottery tickets are visible for the salesman; otherwise <code>false</code>
	 */
	Boolean resolveIsLotteryTicketVisible(BCcDataId aSalesmanId);

	/* Salesman groups / status */

	/**
	 * Indicates whether the salesman can accept the competition participation
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>true</code> if the acceptation is allowed or not
	 */
	boolean resolvePossibleToAcceptParticipation(BCcDataId aSalesmanId);

	/**
	 * Accepts the competition participation
	 *
	 * @param aSalesmanId Identifier of the salesman
	 */
	void acceptParticipation(BCcDataId aSalesmanId);

	/**
	 * Assigns salesman to the group
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return Identifier of the salesman group definition or <code>null</code> if no group is
	 * 		available for the salesman
	 */
	BCcDataId assignSalesmanToGroup(BCcDataId aSalesmanId);

	/**
	 * Resolves salesman competition status definition for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return The status definition when the salesman is relevant; otherwise <code>null</code>
	 */
	BCiSalesmanCompetitionStatusDefinition resolveSalesmanStatusDefinition(BCcDataId aSalesmanId);

	/**
	 * Generates prizes
	 */
	void generatePrizes();
}
