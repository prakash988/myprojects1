package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

/**
 * <p>
 * Title: {@link BCcSalesmanCompetitionStatusDefinition}
 * </p>
 * <p>
 * Description: Salesman competition status definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 3.8.2011 15:17:51
 * @version $Rev: 2672 $
 */
public class BCcSalesmanCompetitionStatusDefinition implements BCiSalesmanCompetitionStatusDefinition {

	private final boolean coinsVisible;
	private final String remainingPointsToWinLabel;

	/**
	 * Constructs {@link BCcSalesmanCompetitionStatusDefinition}
	 * 
	 * @param aCoinsVisible Indicates whether the "coins" feature is active
	 * @param aRemainingPointsToWinLabel the label
	 */
	public BCcSalesmanCompetitionStatusDefinition(boolean aCoinsVisible, String aRemainingPointsToWinLabel) {
		super();
		coinsVisible = aCoinsVisible;
		remainingPointsToWinLabel = aRemainingPointsToWinLabel;
	}

	@Override
	public boolean isCoinsVisible() {
		return coinsVisible;
	}

	@Override
	public String getRemainingPointsToWinLabel() {
		return remainingPointsToWinLabel;
	}

}
