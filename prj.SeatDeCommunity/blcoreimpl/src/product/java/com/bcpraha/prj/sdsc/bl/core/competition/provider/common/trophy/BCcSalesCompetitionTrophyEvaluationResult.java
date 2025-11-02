package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionTrophyEvaluationResult}
 * </p>
 * <p>
 * Description: Sales competition trophy evaluation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 11.7.2011 14:42:01
 * @version $Rev: 2672 $
 */
public class BCcSalesCompetitionTrophyEvaluationResult implements BCiSalesCompetitionTrophyEvaluationResult {

	private final Integer points;
	private final Integer coins;
	private final BigDecimal bonus;
	private final Boolean presentAwarded;
	private final Integer lotteryTickets;

	/**
	 * Constructs {@link BCcSalesCompetitionTrophyEvaluationResult}
	 *
	 * @param aPoints Number of points
	 * @param aCoins Number of coins
	 * @param aBonus Bonus
	 * @param aPresentAwarded Indicates whether present has been awarded or not
	 * @param aLotteryTickets Number of lottery tickets
	 */
	public BCcSalesCompetitionTrophyEvaluationResult(
			Integer aPoints,
			Integer aCoins,
			BigDecimal aBonus,
			Boolean aPresentAwarded,
			Integer aLotteryTickets) {
		super();
		points = aPoints;
		coins = aCoins;
		bonus = aBonus;
		presentAwarded = aPresentAwarded;
		lotteryTickets = aLotteryTickets;
	}

	@Override
	public Integer getPoints() {
		return points;
	}

	@Override
	public Integer getCoins() {
		return coins;
	}

	@Override
	public BigDecimal getBonus() {
		return bonus;
	}

	@Override
	public Boolean getPresentAwarded() {
		return presentAwarded;
	}

	@Override
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

}
