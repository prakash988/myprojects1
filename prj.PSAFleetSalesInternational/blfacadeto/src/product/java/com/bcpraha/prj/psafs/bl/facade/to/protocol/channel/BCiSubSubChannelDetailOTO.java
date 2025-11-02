package com.bcpraha.prj.psafs.bl.facade.to.protocol.channel;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiSubSubChannelDetailOTO}
 * </p>
 * <p>
 * Description: sub sub channel detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 10:41
 */
@PlTO
@BlTO
public interface BCiSubSubChannelDetailOTO
		extends BCiOutputDataObject, BCiMarketContextAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the sub sub channel
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	BCcDataId getSubSubChannelId();

	/**
	 * @return the identifier of the sub sub channel code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_CODE_LENGTH)
	String getSubSubChannelCode();

	/**
	 * @return the identifier of the sub sub channel name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_LENGTH)
	String getSubSubChannelName();

	/**
	 * @return the valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return the active flag
	 */
	boolean isActive();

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

	/* Action securities */

	/**
	 * Indicates whether "sub sub channel code" field can be modified or not
	 *
	 * @return permission level for sub sub channel code field modification
	 */
	BCnPermissionLevel getSubSubChannelCodeFieldPermissionLevel();

	/**
	 * Indicates whether "valid since" field can be modified or not
	 *
	 * @return permission level for valid since field modification
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

	/**
	 * Indicates whether "valid until" field can be modified or not
	 *
	 * @return permission level for valid until field modification
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();

	/**
	 * Indicates whether "sub sub channel" can be modified or not
	 *
	 * @return permission level for the "sub sub channel" modification
	 */
	BCnPermissionLevel getSubSubChannelModificationPermissionLevel();

	/**
	 * Indicates whether "sub sub channel" can be deleted or not
	 *
	 * @return permission level for the "sub sub channel" deletion
	 */
	BCnPermissionLevel getSubSubChannelDeletionPermissionLevel();

	/**
	 * Indicates whether "sub sub channel" can be terminated or not
	 *
	 * @return permission level for the "sub sub channel" termination
	 */
	BCnPermissionLevel getSubSubChannelTerminationPermissionLevel();
}
