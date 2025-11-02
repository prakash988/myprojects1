package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

/**
 * <p>Title: {@link BCiLotterySaleEvaluationResult}</p>
 * <p>Description: Lottery sale evaluation result</p>
 * <p>Copyright: Copyright (c) 2012 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 11.9.2012 16:40:51
 * @version $Rev: 1714 $
 *
 */
public interface BCiLotterySaleEvaluationResult {

	/**
	 * Gets number of coins
	 * @return number of coins
	 */
	Integer getCoins();

	/**
	 * Gets number of lottery tickets
	 * @return number of lottery tickets
	 */
	Integer getLotteryTickets();
	
}
