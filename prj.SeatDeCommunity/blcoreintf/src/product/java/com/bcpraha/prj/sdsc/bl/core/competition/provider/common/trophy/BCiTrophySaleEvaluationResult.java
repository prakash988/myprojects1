package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.trophy;

/**
 * <p>
 * Title: {@link BCiTrophySaleEvaluationResult}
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
 * @version $Rev: 1713 $
 * @date 9.11.2011 13:50:51
 */
public interface BCiTrophySaleEvaluationResult {

	/**
	 * @return is evaluation active
	 */
	boolean isEvaluationActive();

	/**
	 * Gets number of points
	 *
	 * @return number of points
	 */
	Integer getPoints();

	/**
	 * Gets number of coins
	 *
	 * @return number of coins
	 */
	Integer getCoins();

	/**
	 * Gets number of lottery tickets
	 *
	 * @return number of lottery tickets
	 */
	Integer getLotteryTickets();

}
