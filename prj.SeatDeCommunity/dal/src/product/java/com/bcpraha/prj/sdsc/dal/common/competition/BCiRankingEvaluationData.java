package com.bcpraha.prj.sdsc.dal.common.competition;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiRankingEvaluationData}
 * </p>
 * <p>
 * Description: Ranking Evaluation Data.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/22/2019 9:56 AM
 */
public interface BCiRankingEvaluationData extends Comparable<BCiRankingEvaluationData> {

	/**
	 * @return the data id
	 */
	BCcDataId getDataId();

	/**
	 * @return the position
	 */
	Integer getPosition();

	/**
	 * @return the count
	 */
	Integer getCount();

	/**
	 * @return the points
	 */
	Integer getPoints();

	/**
	 * @return the upe
	 */
	BigDecimal getUpe();

	/**
	 * @return the coins
	 */
	Integer getCoins();

}
