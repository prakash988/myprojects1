package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi;

import java.math.BigDecimal;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiScoringKpiValueITO}
 * </p>
 * <p>
 * Description: Scoring kpi value ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2023 15:29
 */
@PlTO
public interface BCiScoringKpiValueITO extends BCiOutputDataObject {

	/**
	 * @return from
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_FROM_NULLABLE)
	@Min(0)
	Integer getVolumeFrom();

	/**
	 * @return points
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_NULLABLE)
	BigDecimal getPoints();

}
