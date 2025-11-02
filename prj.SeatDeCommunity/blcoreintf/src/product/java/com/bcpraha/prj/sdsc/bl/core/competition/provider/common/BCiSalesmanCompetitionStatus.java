package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

/**
 * <p>
 * Title: {@link BCiSalesmanCompetitionStatus}
 * </p>
 * <p>
 * Description: Salesman competition status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2004 $
 * @date 18.5.2011 11:33:36
 */
public interface BCiSalesmanCompetitionStatus {

	/**
	 * @return the position
	 */
	Integer getPosition();

	/**
	 * @return <code>true</code> when the salesman is among the winners
	 */
	boolean isWinner();

	/**
	 * @return the salesCount
	 */
	Integer getSalesCount();

	/**
	 * @return the points
	 */
	Integer getPoints();

	/**
	 * @return the coins
	 */
	Integer getCoins();

	/**
	 * @return remaining coins
	 */
	Integer getRemainingCoins();

	/**
	 * Gets remaining points to win the prize
	 *
	 * @return remaining points to win the prize
	 */
	Integer getRemainingPointsToWin();

	/**
	 * Gets the label for the field {@link BCiSalesmanCompetitionStatus#getRemainingPointsToWin()}
	 *
	 * @return the label
	 */
	String getRemainingPointsToWinLabel();

}