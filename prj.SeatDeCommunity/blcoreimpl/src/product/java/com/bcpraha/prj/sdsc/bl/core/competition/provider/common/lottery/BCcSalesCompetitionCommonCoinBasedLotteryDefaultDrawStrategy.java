package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryRestrictionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCiCoinBasedLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy}
 * </p>
 * <p>
 * Description: Sales competition common coined lottery default draw strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2017 17:21
 */
public abstract class BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy<T extends BCiCoinBasedLotteryPeriodEO>
		extends BCcSalesCompetitionLotteryDrawStrategy {

	/**
	 * Constructs {@link BCcSalesCompetitionLotteryDrawStrategy}
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery
	 */
	public BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	/**
	 * Finds free lottery draw
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aSalesmanEO Identifier of the salesman
	 * @param aSalesmanLotteryStatus salesman lottery status
	 * @param aWinnerCount Number of winners
	 * @param aNoWinnerCount Number of no-winners
	 * @param aSalesmanLotteryPrizeCategoryCountMap Map with already won prize categories
	 * @param aSalesmanTypeLotteryPrizeCategoryCountMap Map with already won prize categories for current salesman type
	 * @param aFreeLotteryDrawEO Tested free lottery draw
	 * @return <code>true</code> if the lottery draw can be used; otherwise <code>false</code>
	 */
	@Override
	protected BCcLotteryDrawEO findFreeLotteryDraw(
			BCcDataId aLotteryPeriodId,
			BCcSalesmanEO aSalesmanEO,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus,
			int aWinnerCount,
			int aNoWinnerCount,
			Map<BCcDataId, Integer> aSalesmanLotteryPrizeCategoryCountMap,
			Map<BCcDataId, Integer> aSalesmanTypeLotteryPrizeCategoryCountMap,
			BCcLotteryDrawEO aFreeLotteryDrawEO) {

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aFreeLotteryDrawEO.getLotteryPrizeCategory();
		if (lotteryPrizeCategoryEO == null) {
			/* No winner */
			return aFreeLotteryDrawEO;
		}

		boolean isDrawRestricted = isDrawRestricted(aLotteryPeriodId, aSalesmanEO.getSalesmanId(), aFreeLotteryDrawEO);
		if (isDrawRestricted) {
			return null;
		}

		Integer maxWonPrizeCountForSalesmanType = resolveMaxWonPrizeCountForSalesmanType(lotteryPrizeCategoryEO, aSalesmanEO.getSalesmanType());
		Integer salesmanTypeWonPrizeCount = aSalesmanTypeLotteryPrizeCategoryCountMap.getOrDefault(
				lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(),
				0);

		if (maxWonPrizeCountForSalesmanType != null && maxWonPrizeCountForSalesmanType.compareTo(salesmanTypeWonPrizeCount) < 1) {
			return null;
		}

		Integer wonPrizeCount = aSalesmanLotteryPrizeCategoryCountMap.getOrDefault(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId(), 0);

		T coinBasedLotteryPeriodEO = resolveCoinBasedLotteryPeriod(aLotteryPeriodId);

		Integer maximalWonPrizes = coinBasedLotteryPeriodEO.getMaximalWonPrizes();
		if (maximalWonPrizes != null) {
			Set<BCcDataId> extraPrizeCategoryIdSet = coinBasedLotteryPeriodEO.getLotteryPeriod().getLotteryPrizeCategoryCollection().stream()
					.filter(BCcLotteryPrizeCategoryEO::isExtraDrawPrize)
					.map(BCcLotteryPrizeCategoryEO::getLotteryPrizeCategoryId)
					.collect(Collectors.toSet());

			int wonPrizeCountTotal = aSalesmanLotteryPrizeCategoryCountMap.entrySet().stream()
					.filter(e -> !extraPrizeCategoryIdSet.contains(e.getKey()))
					.map(Map.Entry::getValue)
					.filter(Objects::nonNull)
					.mapToInt(e -> e)
					.sum();

			if (maximalWonPrizes <= wonPrizeCountTotal) {
				return null;
			}
		}

		Integer minimalCoins = BCsCommonUtils.getMaximalValue(
				coinBasedLotteryPeriodEO.getMinimalCoinsForWin(),
				lotteryPrizeCategoryEO.getMinimalCoinsForWin());

		if (minimalCoins != null) {
			int totalCoins = aSalesmanLotteryStatus.getTotalCoins();
			if (totalCoins < minimalCoins) {
				return null;
			}
		}

		Integer requiredNoWinners = BCsCommonUtils.getMaximalValue(
				coinBasedLotteryPeriodEO.getMinimalNoWinningDraws(),
				lotteryPrizeCategoryEO.getMinimalNoWinningDraws());

		if (requiredNoWinners != null && requiredNoWinners > aNoWinnerCount) {
			return null;
		}

		Integer salesmanPrizeCategoryPossibleWins = lotteryPrizeCategoryEO.getSalesmanPossibleWins();
		if ((salesmanPrizeCategoryPossibleWins == null) || (wonPrizeCount.compareTo(salesmanPrizeCategoryPossibleWins) < 0)) {
			return aFreeLotteryDrawEO;
		}

		return null;
	}

	/**
	 * Resolves whatever is lottery draw restricted for the salesman
	 *
	 * @param aLotteryPeriodId the identifier of the lottery period
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLotteryDrawEO lottery draw
	 * @return is draw restricted for the salesman
	 */
	protected boolean isDrawRestricted(BCcDataId aLotteryPeriodId, BCcDataId aSalesmanId, BCcLotteryDrawEO aLotteryDrawEO) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		List<BCcLotteryRestrictionEO> lotteryRestrictionList = lotteryDAO.getLotteryRestrictionList(
				getLotteryId(),
				aSalesmanId,
				null,
				null,
				null,
				null);

		for (BCcLotteryRestrictionEO lotteryRestrictionEO : lotteryRestrictionList) {
			BCnLotteryRestrictionType restrictionType = lotteryRestrictionEO.getRestrictionType();
			BCcLotteryPeriodEO lotteryPeriodEO = lotteryRestrictionEO.getLotteryPeriod();
			BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryRestrictionEO.getLotteryPrizeCategory();

			if (BCnLotteryRestrictionType.LOTTERY.equals(restrictionType)) {
				return true;
			}
			else if (BCnLotteryRestrictionType.LOTTERY_PERIOD.equals(restrictionType)) {
				if (BCsObjectUtils.objectsEqual(aLotteryPeriodId, lotteryPeriodEO.getLotteryPeriodId())) {
					return true;
				}
			}
			else if (BCnLotteryRestrictionType.LOTTERY_PRIZE_CATEGORY.equals(restrictionType)) {
				if (BCsObjectUtils.objectsEqual(aLotteryPeriodId, lotteryPeriodEO.getLotteryPeriodId())
						&& BCsObjectUtils.objectsEqual(lotteryPrizeCategoryEO, aLotteryDrawEO.getLotteryPrizeCategory())) {
					return true;
				}
			}
			else {
				throw new IllegalArgumentException("Unsupported restriction type [" + restrictionType + "]");
			}
		}

		return false;
	}

	protected abstract T resolveCoinBasedLotteryPeriod(BCcDataId aLotteryPeriodId);

	/**
	 * Initializes the strategy
	 *
	 * @param aLotteryEO Lottery EO
	 */
	@Override
	protected void initializeStrategy(BCcLotteryEO aLotteryEO) {

	}
}
