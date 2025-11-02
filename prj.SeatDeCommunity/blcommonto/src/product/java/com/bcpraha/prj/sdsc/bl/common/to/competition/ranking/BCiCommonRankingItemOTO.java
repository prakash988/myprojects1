package com.bcpraha.prj.sdsc.bl.common.to.competition.ranking;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCommonRankingItemOTO}
 * </p>
 * <p>
 * Description: Common ranking item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 15:22
 */
public interface BCiCommonRankingItemOTO extends BCiOutputDataObject {

	/**
	 * Gets salesman position
	 *
	 * @return dealer position
	 */
	Integer getPosition();

	/**
	 * Gets current number of registered sales
	 *
	 * @return current number of registered sales
	 */
	Integer getSalesCount();

	/**
	 * Gets current sales points
	 *
	 * @return current sales points
	 */
	Integer getSalesPoints();

	/**
	 * Gets current trophy points
	 *
	 * @return current trophy points
	 */
	Integer getTrophyPoints();

	/**
	 * Gets current total points
	 *
	 * @return current total points
	 */
	Integer getTotalPoints();

	/**
	 * Gets the current total number of coins
	 *
	 * @return the current total number of coins
	 */
	Integer getTotalCoins();

}
