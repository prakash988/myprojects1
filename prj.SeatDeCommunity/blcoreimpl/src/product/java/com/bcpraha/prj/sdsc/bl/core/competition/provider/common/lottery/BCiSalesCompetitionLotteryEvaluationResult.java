package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionLotteryEvaluationResult}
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
 * @date 11.9.2012 20:22:18
 * @version $Rev: 1714 $
 */
public interface BCiSalesCompetitionLotteryEvaluationResult {

	/**
	 * @return the number of coins
	 */
	Integer getCoins();

	/**
	 * @return the number of extra coins
	 */
	Integer getExtraCoins();

	/**
	 * @return the number of lottery tickets
	 */
	Integer getLotteryTickets();

	/**
	 * @return the number of extra lottery tickets
	 */
	Integer getExtraLotteryTickets();

}
