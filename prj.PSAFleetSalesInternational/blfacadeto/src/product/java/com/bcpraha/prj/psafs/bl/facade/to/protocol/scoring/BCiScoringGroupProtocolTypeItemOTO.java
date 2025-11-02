package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiScoringGroupProtocolTypeItemOTO}
 * </p>
 * <p>
 * Description: Scoring group protocol type item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2023 16:14
 */
@PlTO(idProperty = "protocolTypeId")
@BlTO
public interface BCiScoringGroupProtocolTypeItemOTO extends BCiOutputDataObject {

	/**
	 * Gets protocol type id.
	 *
	 * @return the protocol type id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getProtocolTypeId();

	/**
	 * Gets protocol type code.
	 *
	 * @return the protocol type code
	 */
	String getProtocolTypeCode();

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocol type name
	 */
	String getProtocolTypeName();

	/**
	 * Gets promo codes.
	 *
	 * @return the promo codes
	 */
	String getPromoCodes();

	/**
	 * @return points from
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.POINTS_FROM_NULLABLE)
	BigDecimal getPointsFrom();

	/**
	 * Gets level.
	 *
	 * @return the level
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_SCORING_GROUP_PROTOCOL_TYPE_ENTITY.SCORING_LEVEL_NULLABLE)
	Integer getScoringLevel();

}
