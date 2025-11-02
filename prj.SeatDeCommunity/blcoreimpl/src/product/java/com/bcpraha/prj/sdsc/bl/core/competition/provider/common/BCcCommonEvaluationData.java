package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.math.BigDecimal;

import org.springframework.lang.NonNull;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCommonEvaluationData}
 * </p>
 * <p>
 * Description: Common evaluation data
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
 * @date 17.1.2011 16:55:41
 */
public class BCcCommonEvaluationData implements Comparable<BCcCommonEvaluationData> {

	private BCcDataId dataId;

	private Integer count;

	private Integer points;

	private BigDecimal upe;

	private Integer coins;

	/**
	 * Constructs {@link BCcCommonEvaluationData}
	 */
	public BCcCommonEvaluationData() {
		super();
	}

	/**
	 * Constructs {@link BCcCommonEvaluationData}
	 *
	 * @param aDataId Identifier of any data
	 * @param aCount Number of records
	 * @param aPoints Count of points
	 */
	public BCcCommonEvaluationData(BCcDataId aDataId, Integer aCount, Integer aPoints) {
		super();
		dataId = aDataId;
		count = aCount;
		points = aPoints;
	}

	/**
	 * Constructs {@link BCcCommonEvaluationData}
	 *
	 * @param aDataId Identifier of any data
	 * @param aCount Number of records
	 * @param aPoints Number points
	 * @param aCoins Number of coins
	 * @param aUpe Upe
	 */
	public BCcCommonEvaluationData(BCcDataId aDataId, Integer aCount, Integer aPoints, Integer aCoins, BigDecimal aUpe) {
		super();
		dataId = aDataId;
		count = aCount;
		points = aPoints;
		coins = aCoins;
		upe = aUpe;
	}

	/**
	 * @return the dataId
	 */
	public BCcDataId getDataId() {
		return dataId;
	}

	/**
	 * @return the number of counted records
	 */
	public Integer getCount() {
		return count;
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see java.lang.Comparable#compareTo(java.lang.Object)
	 */
	@Override
	public int compareTo(@NonNull BCcCommonEvaluationData aData) {

		Integer totalPoints = getPoints();
		if (totalPoints == null) {
			totalPoints = 0;
		}
		Integer comparedTotalPoints = aData.getPoints();
		if (comparedTotalPoints == null) {
			comparedTotalPoints = 0;
		}

		int result = totalPoints.compareTo(comparedTotalPoints);
		if (result != 0) {
			return result;
		}

		Integer count = getCount();
		if (count == null) {
			count = 0;
		}
		Integer comparedCount = aData.getCount();
		if (comparedCount == null) {
			comparedCount = 0;
		}
		result = count.compareTo(comparedCount);
		if (result != 0) {
			return result;
		}

		Integer coins = getCoins();
		if (coins == null) {
			coins = 0;
		}
		Integer comparedCoins = aData.getCoins();
		if (comparedCoins == null) {
			comparedCoins = 0;
		}
		result = coins.compareTo(comparedCoins);
		if (result != 0) {
			return result;
		}

		BigDecimal upe = getUpe();
		if (upe == null) {
			upe = BigDecimal.ZERO;
		}
		BigDecimal comparedUpe = aData.getUpe();
		if (comparedUpe == null) {
			comparedUpe = BigDecimal.ZERO;
		}

		result = upe.compareTo(comparedUpe);
		if (result != 0) {
			return result;
		}

		result = -1 * dataId.compareTo(aData.getDataId());
		return result;
	}

}
