package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyFacadeTestParameter}
 * </p>
 * <p>
 * Description: Profitability study facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.07.2021 11:05
 */
public class BCcProfitabilityStudyFacadeTestParameter extends BCcCommonTestParameter implements BCiProfitabilityStudyFacadeTestParameter {

	private final BCiProfitabilityStudySubmissionTestParameter profitabilityStudySubmissionTestParameter;
	private final BCiQueryProfitabilityStudyProtocolDataTestParameter queryProfitabilityStudyProtocolDataTestParameter;
	private final BCiProfitabilityStudyCarModelTestParameter profitabilityStudyCarModelTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aProfitabilityStudySubmissionTestParameter profitability study submission test parameter
	 * @param aQueryProfitabilityStudyProtocolDataTestParameter query profitability study protocol data test parameter
	 * @param aProfitabilityStudyCarModelTestParameter profitability study car model test parameter
	 */
	public BCcProfitabilityStudyFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProfitabilityStudySubmissionTestParameter aProfitabilityStudySubmissionTestParameter,
			BCiQueryProfitabilityStudyProtocolDataTestParameter aQueryProfitabilityStudyProtocolDataTestParameter,
			BCiProfitabilityStudyCarModelTestParameter aProfitabilityStudyCarModelTestParameter) {
		super(aUserTestParameter);
		profitabilityStudySubmissionTestParameter = aProfitabilityStudySubmissionTestParameter;
		queryProfitabilityStudyProtocolDataTestParameter = aQueryProfitabilityStudyProtocolDataTestParameter;
		profitabilityStudyCarModelTestParameter = aProfitabilityStudyCarModelTestParameter;
	}

	@Override
	public BCiProfitabilityStudySubmissionTestParameter getProfitabilityStudySubmissionTestParameter() {
		return profitabilityStudySubmissionTestParameter;
	}

	@Override
	public BCiQueryProfitabilityStudyProtocolDataTestParameter getQueryProfitabilityStudyProtocolDataTestParameter() {
		return queryProfitabilityStudyProtocolDataTestParameter;
	}

	@Override
	public BCiProfitabilityStudyCarModelTestParameter getProfitabilityStudyCarModelTestParameter() {
		return profitabilityStudyCarModelTestParameter;
	}
}
