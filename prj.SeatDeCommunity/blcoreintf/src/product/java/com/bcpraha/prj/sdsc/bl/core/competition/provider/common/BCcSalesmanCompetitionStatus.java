package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

/**
 * <p>
 * Title: {@link BCcSalesmanCompetitionStatus}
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
 * @version $Rev: 2672 $
 * @date 18.5.2011 11:30:40
 */
public class BCcSalesmanCompetitionStatus implements BCiSalesmanCompetitionStatus {

	private final Integer position;
	private final boolean winner;
	private final Integer salesCount;
	private final Integer points;
	private final Integer coins;
	private final Integer remainingCoins;
	private final Integer remainingPointsToWin;
	private final String remainingPointsToWinLabel;

	/**
	 * Constructs {@link BCcSalesmanCompetitionStatus}
	 *
	 * @param aPosition Position
	 * @param aWinner Indicates whether the salesman is among the winners
	 * @param aSalesCount Number of sales
	 * @param aPoints Number of points
	 * @param aCoins Number of coins
	 * @param aRemainingCoins Number of remaining coins
	 * @param aRemainingPointsToWin Remaining points to win
	 * @param aRemainingPointsToWinLabel the label
	 */
	public BCcSalesmanCompetitionStatus(
			Integer aPosition,
			boolean aWinner,
			Integer aSalesCount,
			Integer aPoints,
			Integer aCoins,
			Integer aRemainingCoins, Integer aRemainingPointsToWin,
			String aRemainingPointsToWinLabel) {
		super();
		position = aPosition;
		winner = aWinner;
		salesCount = aSalesCount;
		points = aPoints;
		coins = aCoins;
		remainingCoins = aRemainingCoins;
		remainingPointsToWin = aRemainingPointsToWin;
		remainingPointsToWinLabel = aRemainingPointsToWinLabel;
	}

	@Override
	public Integer getPosition() {
		return position;
	}

	@Override
	public boolean isWinner() {
		return winner;
	}

	@Override
	public Integer getSalesCount() {
		return salesCount;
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
	public Integer getRemainingCoins() {
		return remainingCoins;
	}

	@Override
	public Integer getRemainingPointsToWin() {
		return remainingPointsToWin;
	}

	@Override
	public String getRemainingPointsToWinLabel() {
		return remainingPointsToWinLabel;
	}

}