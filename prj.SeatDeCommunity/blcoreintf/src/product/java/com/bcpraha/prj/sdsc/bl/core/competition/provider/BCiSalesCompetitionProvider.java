package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationDeletionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationEvaluationResult;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSaleRegistrationStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSalesmanCompetitionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotteryPrizeParameterValue;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy.BCiSalesmanTrophyStatus;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionProvider}
 * </p>
 * <p>
 * Description: Sales competition provider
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
 * @date 15.1.2011 22:36:48
 */
public interface BCiSalesCompetitionProvider extends BCiSalesmanCompetitionProvider {

	/* Sales registration / evaluation */

	/**
	 * Evaluates sale registration. Returns map with evaluation result for the sale evaluation group.
	 * Returns <code>null</code> when the sales competition is over (the update is no longer
	 * supported)
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @return Map with evaluation result for the sale evaluation group
	 */
	Map<BCcDataId, BCiSaleRegistrationEvaluationResult> evaluateSaleRegistration(BCcDataId aSaleRegistrationId);

	/**
	 * Resolves status of the sale registration in the context of the sales competition.
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @return status of the sale registration
	 */
	BCiSaleRegistrationStatus resolveSaleRegistrationStatus(BCcDataId aSaleRegistrationId);

	/**
	 * Resolve sale registration deletion status. Returns map with deletion status for the sale evaluation group.
	 *
	 * @param aSaleRegistrationId Identifier of the sale registration
	 * @return Map with deletion status for the sale evaluation group
	 */
	Map<BCcDataId, BCiSaleRegistrationDeletionStatus> resolveSaleRegistrationDeletionStatus(
			BCcDataId aSaleRegistrationId);

	/**
	 * Resolves number of all possible sale registrations that are related to the competition and can
	 * be registered by the salesmen
	 *
	 * @return number of all possible sale registrations
	 */
	Integer resolveAvailableSaleRegistrationCount();

	/* Coins / evaluation */

	/**
	 * Resolves whether the "coins" are visible or not
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>true</code> if the "coins" are visible for the salesman; otherwise
	 * 		<code>false</code>
	 */
	boolean resolveIsCoinsVisible(BCcDataId aSalesmanId);

	/* Trophies / evaluation */

	/**
	 * Resolves whatever the trophy is accessible for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>true</code> if the trophy is accessible for the salesman
	 */
	boolean resolveIsSalesmanTrophyAccessible(BCcDataId aSalesmanId);

	/**
	 * Evaluates salesman trophies for given salesman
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
	 * @param aTrophyStepId Identifier of the trophy step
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
	 * @return the condition how to reach next trophy for the salesman.
	 */
	String resolveNextSalesmanTrophyCondition(BCcDataId aSalesmanId, BCcDataId aTrophySaleEvaluationGroupId);

	/* Lotteries / evaluation */

	/**
	 * Resolves whatever the lottery is accessible for the salesman
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @param aLotteryType lottery type
	 * @return <code>true</code> if the lottery is accessible for the salesman
	 */
	boolean resolveIsSalesmanLotteryAccessible(BCcDataId aSalesmanId, BCnLotteryType aLotteryType);

	/**
	 * Evaluates salesman lotteries for given salesman
	 *
	 * @param aSalesmanId Identifier of salesman
	 */
	void evaluateSalesmanLotteries(BCcDataId aSalesmanId);

	/**
	 * Updates salesman lotteries.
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
	 * /**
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
	 * Resolves available lottery coins count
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
	 * @param aLotteryPrizeParameterValueList lottery prize parameter value list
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
	 * Resolves whether the lottery ticket is visible or not
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return <code>true</code> if the lottery ticket is visible for the salesman; otherwise
	 * 		<code>false</code>
	 */
	boolean resolveIsLotteryTicketVisible(BCcDataId aSalesmanId);

	/* The competition participation */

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
	 * Assigns the salesman to the salesman groups. The result is the list of all valid salesman group
	 * definitions. Returns <code>null</code> when the sales competition is over (the update is no
	 * longer supported)
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return List with salesman group definition identifiers
	 */
	List<BCcDataId> assignSalesmanToGroups(BCcDataId aSalesmanId);

	/**
	 * Resolves the salesman competition status
	 *
	 * @param aSalesmanId Identifier of the salesman
	 * @return Status of the competition points, position in the context of the salesman
	 */
	BCiSalesmanCompetitionStatus resolveSalesmanCompetitionStatus(BCcDataId aSalesmanId);

	/**
	 * Resolves top salesmen from each dependent competition
	 *
	 * @return top salesmen from each dependent competition
	 */
	Set<BCcDataId> resolveDependentCompetitionTopSalesmen();

	/**
	 * Resolves array of comparable competitions for sales rating. Can be <code>null</code> - no
	 * competition for comparison
	 *
	 * @return array of comparable competitions for sales rating
	 */
	BCcDataId[] getSalesRatingComparableCompetitionIds();

	/**
	 * Gets competition year
	 *
	 * @return competition year
	 */
	Integer getCompetitionYear();

	/**
	 * Generates prizes
	 */
	void generatePrizes();
}
