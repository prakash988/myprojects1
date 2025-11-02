package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:27
 */
public class BCcProtocolSolicitationAnalysisTestParameter implements BCiProtocolSolicitationAnalysisTestParameter {

	private final BCcDataId marketId;
	private final BCcDataId mandantId;
	private final BCcDataId scoringGroupId;
	private final BCcDataId scoringGroupChangeRequestId;
	private final Integer expectedProtocolSolicitationAnalysisCarModelCount;
	private final BCiProtocolSolicitationAnalysisExpectedExceptions expectedExceptions;

	/**
	 * @param aMarketId identifier of the market
	 * @param aMandantId identifier of the mandant
	 * @param aScoringGroupId identifier of the scoring group
	 * @param aScoringGroupChangeRequestId identifier of the scoring group change request
	 * @param aExpectedProtocolSolicitationAnalysisCarModelCount expected count of protocol solicitation analysis car model
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolSolicitationAnalysisTestParameter(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Integer aExpectedProtocolSolicitationAnalysisCarModelCount,
			BCiProtocolSolicitationAnalysisExpectedExceptions aExpectedExceptions) {
		marketId = aMarketId;
		mandantId = aMandantId;
		scoringGroupId = aScoringGroupId;
		scoringGroupChangeRequestId = aScoringGroupChangeRequestId;
		expectedProtocolSolicitationAnalysisCarModelCount = aExpectedProtocolSolicitationAnalysisCarModelCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the scoringGroupId
	 */
	@Override
	public BCcDataId getScoringGroupId() {
		return scoringGroupId;
	}

	/**
	 * @return the scoringGroupChangeRequestId
	 */
	@Override
	public BCcDataId getScoringGroupChangeRequestId() {
		return scoringGroupChangeRequestId;
	}

	/**
	 * @return the expectedProtocolSolicitationAnalysisCarModelCount
	 */
	@Override
	public Integer getExpectedProtocolSolicitationAnalysisCarModelCount() {
		return expectedProtocolSolicitationAnalysisCarModelCount;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCiProtocolSolicitationAnalysisExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
