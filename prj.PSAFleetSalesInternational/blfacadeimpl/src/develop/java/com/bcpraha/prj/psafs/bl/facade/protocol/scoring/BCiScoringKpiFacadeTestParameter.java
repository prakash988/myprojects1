package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiScoringKpiFacadeTestParameter}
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
 * @date 18-08-2023 17:36
 */
public interface BCiScoringKpiFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return  ScoringKpiTestParameter
	 */
	BCiScoringKpiTestParameter getScoringKpiTestParameter();


}
