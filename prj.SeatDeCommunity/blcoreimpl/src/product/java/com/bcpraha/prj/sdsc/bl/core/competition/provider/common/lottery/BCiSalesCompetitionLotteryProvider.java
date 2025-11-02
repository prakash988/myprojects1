package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2628 $
 * @date 11.9.2012 12:33:01
 */
public interface BCiSalesCompetitionLotteryProvider {

	/**
	 * Gets identifier of lottery sale evaluation group
	 *
	 * @return identifier of lottery sale evaluation group
	 */
	BCcDataId getLotterySaleEvaluationGroupId();

	/**
	 * Gets lottery type
	 *
	 * @return lottery type
	 */
	BCnLotteryType getLotteryType();

	/**
	 * Evaluates the sale registration for given lottery
	 *
	 * @param aSaleRegistrationId Identifier of sale registration
	 * @param aSaleRegistrationPoints the sale registration points
	 * @param aSaleRegistrationCoins the sale registration coins
	 * @return if the sale registration is not valid for the lottery returns <code>null</code>
	 */
	BCiLotterySaleEvaluationResult evaluateSaleRegistration(
			BCcDataId aSaleRegistrationId,
			Integer aSaleRegistrationPoints,
			Integer aSaleRegistrationCoins);

	/**
	 * Resolves whatever the sale registration can be deleted
	 *
	 * @param aSaleRegistrationId the sale registration id
	 * @return sale registration deletion possibility
	 */
	boolean resolveIsPossibleToDeleteSaleRegistration(BCcDataId aSaleRegistrationId);

	/**
	 * Updates salesman lottery
	 *
	 * @param aCompetitionScope the competition scope
	 * @param aIsSalesmanParticipating Identifier of salesman participation
	 */
	void updateSalesmanLottery(
			BCiCompetitionScope aCompetitionScope,
			boolean aIsSalesmanParticipating);

	/**
	 * Resolves whatever the lottery is accessible
	 *
	 * @return <code>true</code> if the lottery is accessible
	 */
	boolean resolveIsLotteryAccessible();

	/**
	 * Resolves the identifier of the current lottery period
	 *
	 * @param aReferenceDate the reference date
	 * @return the identifier of the current lottery period
	 */
	BCcDataId resolveCurrentLotteryPeriodId(Date aReferenceDate);

	/**
	 * Generates lottery draws
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period (<code>null</code> means that the
	 * 		current period is used)
	 * @param aRegenerateNotUsedPrizes Indicates whether still not used prizes have been removed
	 * 		before new distribution
	 */
	void distributeLotteryPrizes(BCcDataId aLotteryPeriodId, boolean aRegenerateNotUsedPrizes);

	/**
	 * Resolves available coins count
	 *
	 * @param aLotteryPeriodId identifier of the lottery period
	 * @param aReferenceDate date
	 * @param aCompetitionScopeResolver competition scope resolver
	 * @return available coins count
	 */
	Integer resolveAvailableLotteryCoinCount(
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate,
			Function<BCcDataId, BCiCompetitionScope> aCompetitionScopeResolver);

	/**
	 * Resolves currently not available lottery salesman id set
	 *
	 * @param aLotteryPeriodId identifier of the lottery period
	 * @param aReferenceDate date
	 * @param aCompetitionScopeResolver competition scope resolver
	 * @return currently not available lottery salesman id set
	 */
	Set<BCcDataId> resolveCurrentlyNotAvailableLotterySalesmanIdSet(
			BCcDataId aLotteryPeriodId,
			Date aReferenceDate,
			Function<BCcDataId, BCiCompetitionScope> aCompetitionScopeResolver);

	/**
	 * Resolves lottery draw exist for salesman
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return is lottery draw available
	 */
	boolean resolveIsLotteryDrawAvailable(BCcDataId aSalesmanId, BCcDataId aLotteryPeriodId);

	/**
	 * Resolves the lottery status for the salesman
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @return the lottery status for the salesman
	 */
	BCiSalesmanLotteryStatus resolveSalesmanLotteryStatus(BCiCompetitionScope aCompetitionScope, BCcDataId aLotteryPeriodId);

	/**
	 * Resolves won prize categories by salesman in given period
	 *
	 * @param aCompetitionScope the identifier of the salesman
	 * @param aLotteryPeriodId the identifier of the preiod
	 * @return set of won prize categories
	 */
	Set<BCcDataId> resolveSalesmanWonPrizeCategories(BCiCompetitionScope aCompetitionScope, BCcDataId aLotteryPeriodId);

	/**
	 * The system draws from the lottery box and returns the result for the salesman
	 *
	 * @param aCompetitionScope Identifier of the salesman
	 * @param aLotteryPeriodId the lottery period
	 * @param aUseExtraLotteryTickets Indicates whether standard or extra lottery tickets are used
	 * @return Identifier of the lottery draw
	 */
	BCcDataId drawSalesmanLottery(BCiCompetitionScope aCompetitionScope, BCcDataId aLotteryPeriodId, boolean aUseExtraLotteryTickets);

	/**
	 * Updates salesman lottery prize
	 *
	 * @param aCompetitionScope Competition scope
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @param aPrizeParameterValueList prize parameter value list
	 */
	void updateSalesmanLotteryPrize(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId,
			List<BCiLotteryPrizeParameterValue> aPrizeParameterValueList);

	/**
	 * Resolves whether the prize is still available for the draw
	 *
	 * @param aCompetitionScope Competition scope
	 * @param aLotteryDrawId Identifier of the lottery draw
	 * @param aLotteryPrizeId Identifier of the lottery prize
	 * @return true if the prize is available false otherwise
	 */
	boolean resolveIsLotteryPrizeAvailable(
			BCiCompetitionScope aCompetitionScope,
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId);

}
