package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProfitabilityStudyFacadeTestParameter}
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
 * @date 21.07.2021 10:56
 */
public interface BCiProfitabilityStudyFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return profitability study submission test parameter
	 */
	BCiProfitabilityStudySubmissionTestParameter getProfitabilityStudySubmissionTestParameter();

	/**
	 * @return query profitability study protocol data test parameter
	 */
	BCiQueryProfitabilityStudyProtocolDataTestParameter getQueryProfitabilityStudyProtocolDataTestParameter();

	/**
	 * @return profitability study car model test parameter
	 */
	BCiProfitabilityStudyCarModelTestParameter getProfitabilityStudyCarModelTestParameter();
}
