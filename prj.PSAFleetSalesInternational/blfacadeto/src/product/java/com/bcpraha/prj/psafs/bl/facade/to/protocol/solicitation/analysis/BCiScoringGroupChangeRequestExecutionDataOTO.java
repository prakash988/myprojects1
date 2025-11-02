package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiScoringGroupChangeRequestExecutionDataOTO}
 * </p>
 * <p>
 * Description: Scoring group change request execution data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 11:01
 */
@PlTO
public interface BCiScoringGroupChangeRequestExecutionDataOTO extends BCiOutputDataObject {

	/**
	 * @return scoring group change request id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE)
	BCcDataId getScoringGroupChangeRequestId();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

}
