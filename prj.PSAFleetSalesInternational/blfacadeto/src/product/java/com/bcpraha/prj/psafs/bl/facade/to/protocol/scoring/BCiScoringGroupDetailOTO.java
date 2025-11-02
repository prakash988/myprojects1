package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupDetailOTO}
 * </p>
 * <p>
 * Description: Scoring group detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 9:57
 */
@PlTO
@BlTO
public interface BCiScoringGroupDetailOTO extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the scoring group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_NULLABLE)
	BCcDataId getScoringGroupId();

	/**
	 * @return the scoringGroupCode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_CODE_NULLABLE)
	String getScoringGroupCode();

	/**
	 * @return the scoringGroupName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_NAME_NULLABLE)
	String getScoringGroupName();

	/**
	 * @return car model set name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CAR_MODEL_SET_ID_NULLABLE
			|| BCcgTOConstraintMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_NAME_NULLABLE)
	String getCarModelSetName();

	/**
	 * @return the state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.STATE_NULLABLE)
	BCnScoringGroupState getState();

	/**
	 * @return the createdByUserName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return the createdAt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changedByUserName
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return the changedAt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Tab securities */

	/**
	 * Indicates whether "scoring group base data" can be viewed or not
	 *
	 * @return permission level for the "scoring group base data" viewing
	 */
	BCnPermissionLevel getViewScoringGroupBaseDataPermissionLevel();

	/**
	 * Indicates whether "scoring group car model list" can be viewed or not
	 *
	 * @return permission level for the "scoring group car model list" viewing
	 */
	BCnPermissionLevel getViewScoringGroupCarModelListPermissionLevel();

	/**
	 * @return permission level for accessing scoring group history
	 */
	BCnPermissionLevel getViewScoringGroupHistoryDataPermissionLevel();

	/* Actions securities*/

	/**
	 * Indicates whether "scoring group" can be deleted or not
	 *
	 * @return permission level for the "scoring group" deletion
	 */
	BCnPermissionLevel getScoringGroupDeletionPermissionLevel();

	/**
	 * @return scoring group state modification permission level
	 */
	BCnPermissionLevel getScoringGroupStateModificationPermissionLevel();
}
