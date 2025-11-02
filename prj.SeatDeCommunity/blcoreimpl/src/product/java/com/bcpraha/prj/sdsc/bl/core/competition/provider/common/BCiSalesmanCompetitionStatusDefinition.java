package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

/**
 * <p>
 * Title: {@link BCiSalesmanCompetitionStatusDefinition}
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
 * @date 3.8.2011 15:14:58
 * @version $Rev: 1193 $
 */
public interface BCiSalesmanCompetitionStatusDefinition {

	/**
	 * @return <code>true</code> if the "coins" feature is active
	 */
	boolean isCoinsVisible();
	
	/**
	 * Gets the label for the "remaining points to win" field
	 * 
	 * @return the label
	 */
	String getRemainingPointsToWinLabel();
}
