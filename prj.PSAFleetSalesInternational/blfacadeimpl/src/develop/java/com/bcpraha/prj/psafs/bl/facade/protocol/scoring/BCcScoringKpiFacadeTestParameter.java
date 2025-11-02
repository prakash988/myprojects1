package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcScoringKpiFacadeTestParameter}
 * </p>
 * <p>
 * Description: ScoringKpiFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18-08-2023 17:40
 */
public class BCcScoringKpiFacadeTestParameter extends BCcCommonTestParameter implements BCiScoringKpiFacadeTestParameter {

	private final BCiScoringKpiTestParameter scoringKpiTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aScoringKpiTestParameter ScoringKpiTestParameter
	 */
	public BCcScoringKpiFacadeTestParameter(BCiUserTestParameter aUserTestParameter, BCiScoringKpiTestParameter aScoringKpiTestParameter) {
		super(aUserTestParameter);
		scoringKpiTestParameter = aScoringKpiTestParameter;
	}

	@Override
	public BCiScoringKpiTestParameter getScoringKpiTestParameter() {
		return scoringKpiTestParameter;
	}
}
