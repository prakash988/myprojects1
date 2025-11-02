package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:24
 */
public class BCcProtocolSolicitationAnalysisFacadeTestParameter extends BCcCommonTestParameter
		implements BCiProtocolSolicitationAnalysisFacadeTestParameter {

	private final BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter;

	private final BCiScoringGroupChangeRequestTestParameter scoringGroupChangeRequestTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolSolicitationAnalysisTestParameter protocol solicitation analysis test parameter
	 * @param aScoringGroupChangeRequestTestParameter scoring group change request test parameter
	 */
	public BCcProtocolSolicitationAnalysisFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolSolicitationAnalysisTestParameter aProtocolSolicitationAnalysisTestParameter,
			BCiScoringGroupChangeRequestTestParameter aScoringGroupChangeRequestTestParameter) {
		super(aUserTestParameter);
		protocolSolicitationAnalysisTestParameter = aProtocolSolicitationAnalysisTestParameter;
		scoringGroupChangeRequestTestParameter = aScoringGroupChangeRequestTestParameter;
	}

	@Override
	public BCiProtocolSolicitationAnalysisTestParameter getProtocolSolicitationAnalysisTestParameter() {
		return protocolSolicitationAnalysisTestParameter;
	}

	@Override
	public BCiScoringGroupChangeRequestTestParameter getScoringGroupChangeRequestTestParameter() {
		return scoringGroupChangeRequestTestParameter;
	}

}
