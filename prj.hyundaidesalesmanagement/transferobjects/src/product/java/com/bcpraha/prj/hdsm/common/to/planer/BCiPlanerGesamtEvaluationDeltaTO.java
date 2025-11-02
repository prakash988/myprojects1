package com.bcpraha.prj.hdsm.common.to.planer;

/**
 * <p>
 * Title: {@link BCiPlanerGesamtEvaluationDeltaTO}
 * </p>
 * <p>
 * Description: Evaluation Delta-object used for calculation Gesamt results (= the whole Planer for one dealer).
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 25.04.2020 15:45
 */
public interface BCiPlanerGesamtEvaluationDeltaTO extends BCiAbstractResultPlanerEvaluationDeltaTO  {

	int getTestStopAnzahl();

	int getUngueltigAnzahl();

}
