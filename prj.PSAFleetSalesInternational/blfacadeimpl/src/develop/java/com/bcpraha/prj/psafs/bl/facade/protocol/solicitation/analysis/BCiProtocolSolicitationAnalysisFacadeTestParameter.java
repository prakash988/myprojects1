package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationAnalysisFacadeTestParameter}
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
 * @date 14.11.2023 11:14
 */
public interface BCiProtocolSolicitationAnalysisFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol solicitation analysis test parameter
	 */
	BCiProtocolSolicitationAnalysisTestParameter getProtocolSolicitationAnalysisTestParameter();

	/**
	 * @return scoring group change request test parameter
	 */
	BCiScoringGroupChangeRequestTestParameter getScoringGroupChangeRequestTestParameter();

}
