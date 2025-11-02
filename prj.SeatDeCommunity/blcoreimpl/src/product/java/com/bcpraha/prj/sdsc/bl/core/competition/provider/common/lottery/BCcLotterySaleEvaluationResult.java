package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;


/**
 * <p>
 * Title: {@link BCcLotterySaleEvaluationResult}
 * </p>
 * <p>
 * Description: Lottery sale evaluation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 11.9.2012 20:04:12
 * @version $Rev: 2672 $
 */
public class BCcLotterySaleEvaluationResult implements BCiLotterySaleEvaluationResult {

	private final Integer coins;
	private final Integer lotteryTickets;

	/**
	 * Constructs {@link BCcLotterySaleEvaluationResult}
	 * 
	 * @param aCoins Coins
	 * @param aLotteryTickets Lottery tickets
	 */
	public BCcLotterySaleEvaluationResult(Integer aCoins, Integer aLotteryTickets) {
		super();
		coins = aCoins;
		lotteryTickets = aLotteryTickets;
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
