package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionLotteryEvaluationResult}
 * </p>
 * <p>
 * Description: Sales competition lottery evaluation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 11.9.2012 20:23:07
 * @version $Rev: 2672 $
 */
public class BCcSalesCompetitionLotteryEvaluationResult implements BCiSalesCompetitionLotteryEvaluationResult {

	private final Integer coins;
	private final Integer extraCoins;
	private final Integer lotteryTickets;
	private final Integer extraLotteryTickets;

	/**
	 * Constructs {@link BCcSalesCompetitionLotteryEvaluationResult}
	 * 
	 * @param aCoins Coins
	 * @param aExtraCoins Extra coins
	 * @param aLotteryTickets Lottery tickets
	 * @param aExtraLotteryTickets Extra lottery tickets
	 */
	public BCcSalesCompetitionLotteryEvaluationResult(
			Integer aCoins,
			Integer aExtraCoins,
			Integer aLotteryTickets,
			Integer aExtraLotteryTickets) {
		super();
		coins = aCoins;
		extraCoins = aExtraCoins;
		lotteryTickets = aLotteryTickets;
		extraLotteryTickets = aExtraLotteryTickets;
	}

	@Override
	public Integer getCoins() {
		return coins;
	}

	@Override
	public Integer getExtraCoins() {
		return extraCoins;
	}

	@Override
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

	@Override
	public Integer getExtraLotteryTickets() {
		return extraLotteryTickets;
	}

}
