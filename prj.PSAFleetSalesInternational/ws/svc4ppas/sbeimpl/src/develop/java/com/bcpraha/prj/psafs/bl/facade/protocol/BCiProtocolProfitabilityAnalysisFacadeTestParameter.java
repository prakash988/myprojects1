package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolProfitabilityAnalysisFacadeTestParameter}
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
 * @date 02.02.2022 17:57
 */
public interface BCiProtocolProfitabilityAnalysisFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return profitability study submission test parameter
	 */
	BCiProfitabilityStudySubmissionTestParameter getProfitabilityStudySubmissionTestParameter();
}
