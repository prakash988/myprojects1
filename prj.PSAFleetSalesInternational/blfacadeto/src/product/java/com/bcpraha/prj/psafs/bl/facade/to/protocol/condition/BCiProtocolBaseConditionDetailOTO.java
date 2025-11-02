package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiDataOriginTypeAwareOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionDetailOTO}
 * </p>
 * <p>
 * Description: protocol base condition detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/15/2020 3:02 PM
 */
@PlTO
@BlTO
public interface BCiProtocolBaseConditionDetailOTO
		extends BCiOutputDataObject, BCiMarketMandantContextAwareOTO, BCiDataOriginTypeAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the protocol base condition
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return protocol base condition code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_NULLABLE)
	String getProtocolBaseConditionCode();

	/**
	 * @return protocol base condition name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE)
	String getProtocolBaseConditionName();

	/**
	 * @return protocol type key value OTO
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	String getProtocolTypeName();

	/**
	 * @return scoring group name
	 */
	String getScoringGroupName();

	/**
	 * @return scoring level
	 */
	Integer getScoringLevel();

	/**
	 * @return state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.STATE_NULLABLE)
	BCnProtocolBaseConditionState getState();

	/**
	 * @return the created by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return the changed by user name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/* Fields securities */

	/**
	 * Indicates whether "scoring group name" can be viewed or not
	 *
	 * @return permission level for the "scoring group name" viewing
	 */
	BCnPermissionLevel getScoringGroupNameFieldPermissionLevel();

	/**
	 * Indicates whether "scoring level" can be viewed or not
	 *
	 * @return permission level for the "scoring level" viewing
	 */
	BCnPermissionLevel getScoringLevelFieldPermissionLevel();

	/* Tab securities */

	/**
	 * Indicates whether "protocol base condition base data" can be viewed or not
	 *
	 * @return permission level for the "protocol base condition base data" viewing
	 */
	BCnPermissionLevel getViewProtocolBaseConditionBaseDataPermissionLevel();

	/**
	 * Indicates whether "protocol base condition car model list" can be viewed or not
	 *
	 * @return permission level for the "protocol base condition car model list" viewing
	 */
	BCnPermissionLevel getViewProtocolBaseConditionCarModelListPermissionLevel();

	/**
	 * Indicates whether "protocol base condition option list" can be viewed or not
	 *
	 * @return permission level for the "protocol base condition option list" viewing
	 */
	BCnPermissionLevel getViewProtocolBaseConditionOptionListPermissionLevel();

	/**
	 * Indicates whether "protocol mass creation descriptor list" can be viewed or not
	 *
	 * @return permission level for the "protocol mass creation descriptor list" viewing
	 */
	BCnPermissionLevel getViewProtocolCreationDescriptorListPermissionLevel();

	/**
	 * Indicates whether "protocol mass modification list" can be viewed or not
	 *
	 * @return permission level for the "protocol mass modification list" viewing
	 */
	BCnPermissionLevel getViewProtocolMassModificationListPermissionLevel();

	/* Actions securities */

	/**
	 * Indicates whether "protocol base condition" can be modified or not
	 *
	 * @return permission level for the "protocol base condition" modification
	 */
	BCnPermissionLevel getProtocolBaseConditionDeletionPermissionLevel();

	/**
	 * Indicates whether "protocol base condition" can be split or not
	 *
	 * @return permission level for the "protocol base condition" splitting
	 */
	BCnPermissionLevel getProtocolBaseConditionSplittingPermissionLevel();

	/**
	 * @return permission level for the "protocol base condition data" upload
	 */
	BCnPermissionLevel getProtocolBaseConditionDataUploadPermissionLevel();

	/**
	 * @return permission level for the "protocol base condition template" generation
	 */
	BCnPermissionLevel getProtocolBaseConditionTemplateGenerationPermissionLevel();

	/**
	 * @return protocol base condition state modification permission level
	 */
	BCnPermissionLevel getProtocolBaseConditionStateModificationPermissionLevel();

}
