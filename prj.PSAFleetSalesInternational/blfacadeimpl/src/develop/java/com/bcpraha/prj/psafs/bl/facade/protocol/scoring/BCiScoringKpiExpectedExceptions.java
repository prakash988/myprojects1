package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiScoringKpiExpectedExceptions}
 * </p>
 * <p>
 * Description: ScoringKpi expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-08-2023 15:57
 */
public interface BCiScoringKpiExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return Scoring Kpi value detail for new expected exception
	 */
	Class<?> getExpectedScoringKpiValueDetailForNewException();

}
