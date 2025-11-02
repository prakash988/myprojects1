package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedScoringKpiValueITO}
 * </p>
 * <p>
 * Description: New scoring kpi value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2023 15:31
 */
@PlTO
public interface BCiChangedScoringKpiValueITO extends BCiScoringKpiValueITO, BCiVersionable {

	/**
	 * @return scoring kpi value
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_NULLABLE)
	BCcDataId getScoringKpiValueId();

}
