package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

/**
 * <p>
 * Title: {@link BCcTrophySaleEvaluationResult}
 * </p>
 * <p>
 * Description: Trophy sale evaluation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 9.11.2011 13:57:13
 */
public class BCcTrophySaleEvaluationResult implements BCiTrophySaleEvaluationResult {

	private final boolean isEvaluationActive;
	private final Integer points;
	private final Integer coins;
	private final Integer lotteryTickets;

	/**
	 * Constructs {@link BCcTrophySaleEvaluationResult}
	 *
	 * @param aIsEvaluationActive is evaluation active
	 * @param aPoints Number of points
	 * @param aCoins Number of coins
	 * @param aLotteryTickets Number of lottery tickets
	 */
	public BCcTrophySaleEvaluationResult(boolean aIsEvaluationActive, Integer aPoints, Integer aCoins, Integer aLotteryTickets) {
		super();
		isEvaluationActive = aIsEvaluationActive;
		points = aPoints;
		coins = aCoins;
		lotteryTickets = aLotteryTickets;
	}

	@Override
	public boolean isEvaluationActive() {
		return isEvaluationActive;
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
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

}
