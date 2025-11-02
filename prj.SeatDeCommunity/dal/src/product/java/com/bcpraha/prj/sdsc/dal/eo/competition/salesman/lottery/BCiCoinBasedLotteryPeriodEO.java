package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCoinBasedLotteryPeriodEO}
 * </p>
 * <p>
 * Description: Lottery period EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2024 12:42
 */
public interface BCiCoinBasedLotteryPeriodEO {

	/**
	 * @return lottery period id
	 */
	BCcDataId getLotteryPeriodId();

	/**
	 * @return lottery period
	 */
	BCcLotteryPeriodEO getLotteryPeriod();

	/**
	 * @return the coinsPerAttempt
	 */
	Integer getCoinsPerAttempt();

	/**
	 * @param aCoinsPerAttempt the coinsPerAttempt
	 */
	void setCoinsPerAttempt(Integer aCoinsPerAttempt);

	/**
	 * @return the extraCoinsPerExtraAttempt
	 */
	Integer getExtraCoinsPerExtraAttempt();

	/**
	 * @param aExtraCoinsPerExtraAttempt the extraCoinsPerExtraAttempt
	 */
	void setExtraCoinsPerExtraAttempt(Integer aExtraCoinsPerExtraAttempt);

	/**
	 * @return the minimalCoinsForWin
	 */
	Integer getMinimalCoinsForWin();

	/**
	 * @param aMinimalCoinsForWin the minimalCoinsForWin
	 */
	void setMinimalCoinsForWin(Integer aMinimalCoinsForWin);

	/**
	 * @return the minimalNoWinningDraws
	 */
	Integer getMinimalNoWinningDraws();

	/**
	 * @param aMinimalNoWinningDraws the minimalNoWinningDraws
	 */
	void setMinimalNoWinningDraws(Integer aMinimalNoWinningDraws);

	/**
	 * @return the maximalDrawsPerDay
	 */
	Integer getMaximalDrawsPerDay();

	/**
	 * @param aMaximalDrawsPerDay the maximalDrawsPerDay
	 */
	void setMaximalDrawsPerDay(Integer aMaximalDrawsPerDay);

	/**
	 * @return the maximalWonPrizes
	 */
	Integer getMaximalWonPrizes();

	/**
	 * @param aMaximalWonPrizes the maximalWonPrizes
	 */
	void setMaximalWonPrizes(Integer aMaximalWonPrizes);

}
