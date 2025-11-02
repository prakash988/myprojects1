package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Map;

/**
 * <p>
 * Title: {@link BCiPlanerRichtlinieEvaluationDeltaTO}
 * </p>
 * <p>
 * Description: Evaluation Delta-object used for calculation of Richtlinie results (= result of one ModellSet)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 25.04.2020 15:42
 */
public interface BCiPlanerRichtlinieEvaluationDeltaTO extends BCiAbstractResultPlanerEvaluationDeltaTO {

	Map<String, Integer> getGueltigeModellNamesWithCountsMap();

	Map<String, Integer> getKarenzzeitModellNamesWithCountsMap();

	int getTestStopNWVertragAnzahl();

	int getTestStopSpecVertragArtIdAnzahl();

	int getTestStopModellSetAnzahl();

}
