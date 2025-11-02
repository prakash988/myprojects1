package com.bcpraha.prj.hdsm.common.to.planer;

/**
 * <p>
 * Title: {@link BCiPlanerEventForNotConsolidatedRichtlinieOTO}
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
 * @date 26.04.2020 11:58
 */
public interface BCiPlanerEventForNotConsolidatedRichtlinieOTO extends BCiPlanerEventOTO {

	BCiPlanerRichtlinieEvaluationDeltaTO getSummedEvaluationDeltas();
}
