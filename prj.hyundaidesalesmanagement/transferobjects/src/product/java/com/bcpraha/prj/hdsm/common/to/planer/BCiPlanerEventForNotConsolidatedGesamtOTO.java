package com.bcpraha.prj.hdsm.common.to.planer;

/**
 * <p>
 * Title: {@link BCiPlanerEventForNotConsolidatedGesamtOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 26.04.2020 17:57
 */
public interface BCiPlanerEventForNotConsolidatedGesamtOTO extends BCiPlanerEventOTO {

	BCiPlanerGesamtEvaluationDeltaTO getSummedEvaluationDeltas();
}
