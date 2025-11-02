package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi;

import java.math.BigDecimal;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiScoringKpiValueDetailOTO}
 * </p>
 * <p>
 * Description: Scoring KPI value detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.08.2023 15:20
 */
@PlTO
public interface BCiScoringKpiValueDetailOTO extends BCiOutputDataObject, BCiVersionable, BCiMarketContextAwareOTO {

	/**
	 * @return scoring kpi value id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_VALUE_ENTITY.SCORING_KPI_VALUE_ID_NULLABLE)
	BCcDataId getScoringKpiValueId();

	/**
	 * @return scoring kpi type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_ENTITY.SCORING_KPI_TYPE_NULLABLE)
	BCnScoringKpiType getScoringKpiType();

	/**
	 * @return from
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_VALUE_ENTITY.VOLUME_FROM_NULLABLE)
	@Min(0)
	Integer getVolumeFrom();

	/**
	 * @return to
	 */
	Integer getVolumeTo();

	/**
	 * @return points
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_KPI_VALUE_ENTITY.POINTS_NULLABLE)
	BigDecimal getPoints();

	/* Permissions */

	/**
	 * @return scoring kpi value modification permission level
	 */
	BCnPermissionLevel getScoringKpiValueModificationPermissionLevel();

	/**
	 * @return scoring kpi value deletion permission level
	 */
	BCnPermissionLevel getScoringKpiValueDeletionPermissionLevel();

}
