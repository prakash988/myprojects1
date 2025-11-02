package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityAnalysisFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol Profitability Analysis Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.02.2022 18:09
 */
public class BCcProtocolProfitabilityAnalysisFacadeTestParameter extends BCcCommonTestParameter
		implements BCiProtocolProfitabilityAnalysisFacadeTestParameter {

	private final BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aProfitabilityStudySubmissionTestParameter profitability study submission test parameter
	 */
	public BCcProtocolProfitabilityAnalysisFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProfitabilityStudySubmissionTestParameter aProfitabilityStudySubmissionTestParameter) {
		super(aUserTestParameter);
		profitabilityStudySubmissionTestParameter = aProfitabilityStudySubmissionTestParameter;
	}

	@Override
	public BCiProfitabilityStudySubmissionTestParameter getProfitabilityStudySubmissionTestParameter() {
		return profitabilityStudySubmissionTestParameter;
	}
}
