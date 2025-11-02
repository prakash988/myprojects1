package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiSalesCompetitionTrophyEvaluationResult}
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
 * @version $Rev: 1713 $
 * @date 11.7.2011 14:38:18
 */
public interface BCiSalesCompetitionTrophyEvaluationResult {

	/**
	 * @return the points
	 */
	Integer getPoints();

	/**
	 * @return the coins
	 */
	Integer getCoins();

	/**
	 * @return the bonus
	 */
	BigDecimal getBonus();

	/**
	 * @return the presentAwarded
	 */
	Boolean getPresentAwarded();

	/**
	 * @return the number of lottery tickets
	 */
	Integer getLotteryTickets();

}
