package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiScoringKpiValueValidationResultOTO}
 * </p>
 * <p>
 * Description: Scoring kpi value validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.09.2023 11:53
 */
@PlTO
public interface BCiScoringKpiValueValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return from
	 */
	Integer getVolumeFrom();

	/**
	 * @return to
	 */
	Integer getVolumeTo();

}
