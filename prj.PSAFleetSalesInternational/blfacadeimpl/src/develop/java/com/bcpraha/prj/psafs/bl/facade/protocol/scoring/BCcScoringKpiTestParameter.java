package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcScoringKpiTestParameter}
 * </p>
 * <p>
 * Description: ScoringKpiTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18-08-2023 11:43
 */
public class BCcScoringKpiTestParameter implements BCiScoringKpiTestParameter {

	private final BCcDataId scoringKpiId;
	private final BCcDataId scoringKpiValueId;
	private final BCcDataId marketId;
	private final Integer expectedScoringKpiCount;
	private final String scoringKpiType;
	private final Integer volumeFrom;
	private final BigDecimal points;
	private final BCiScoringKpiExpectedExceptions expectedExceptions;

	/**
	 * @param aVolumeFrom, volumnFrom
	 * @param aPoints, points
	 * @param aScoringKpiId ScoringKpiId
	 * @param aScoringKpiValueId ScoringKpiValueId
	 * @param aMarketId MarketId
	 * @param aScoringKpiType ScoringKpiType
	 * @param aExpectedScoringKpiCount ExpectedScoringKpiCount
	 * @param aExpectedExceptions ExpectedExceptions
	 */
	public BCcScoringKpiTestParameter(
			BCcDataId aScoringKpiId,
			BCcDataId aScoringKpiValueId,
			BCcDataId aMarketId,
			String aScoringKpiType,
			Integer aExpectedScoringKpiCount,
			Integer aVolumeFrom,
			BigDecimal aPoints, BCiScoringKpiExpectedExceptions aExpectedExceptions) {
		scoringKpiId = aScoringKpiId;
		scoringKpiValueId = aScoringKpiValueId;
		marketId = aMarketId;
		expectedScoringKpiCount = aExpectedScoringKpiCount;
		volumeFrom = aVolumeFrom;
		points = aPoints;
		expectedExceptions = aExpectedExceptions;
		scoringKpiType = aScoringKpiType;
	}

	@Override
	public BCcDataId getScoringKpiId() {
		return scoringKpiId;
	}

	@Override
	public BCcDataId getScoringKpiValueId() {
		return scoringKpiValueId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public String getScoringKpiType() {
		return scoringKpiType;
	}

	@Override
	public int getExpectedScoringKpiCount() {
		return expectedScoringKpiCount;
	}

	@Override
	public int getVolumeFrom() {
		return volumeFrom;
	}

	@Override
	public BigDecimal getPoints() {
		return points;
	}


	@Override
	public BCiScoringKpiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
