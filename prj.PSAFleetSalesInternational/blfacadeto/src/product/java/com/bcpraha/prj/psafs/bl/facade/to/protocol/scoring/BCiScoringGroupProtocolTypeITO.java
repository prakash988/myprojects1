package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiScoringGroupProtocolTypeITO}
 * </p>
 * <p>
 * Description: Scoring group protocol type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.08.2023 12:30
 */
@PlTO
public interface BCiScoringGroupProtocolTypeITO extends BCiInputDataObject {

	/**
	 * Gets protocol type id.
	 *
	 * @return the protocol type id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getProtocolTypeId();

	/**
	 * @return points from
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_NULLABLE)
	BigDecimal getPointsFrom();
}
