package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolStateModificationDataOTO}
 * </p>
 * <p>
 * Description: Protocol state modification data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2022 9:49
 */
@PlTO
public interface BCiProtocolStateModificationDataOTO extends BCiOutputDataObject, BCiOpportunityAwareOTO, BCiVersionable {

	/**
	 * @return protocol id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_STATE_NULLABLE)
	BCnProtocolState getProtocolState();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	BCnProtocolResponsibleUserGroup getResponsibleUserGroup();

	/**
	 * @return the internal comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();


	/* Field permissions */

	/**
	 * Indicates whether "protocol state" can be modified or not
	 *
	 * @return permission level for the "protocol state" modification
	 */
	BCnPermissionLevel getProtocolStatePermissionLevel();

	/**
	 * Indicates whether "responsible user group" can be modified or not
	 *
	 * @return permission level for the "responsible user group" modification
	 */
	BCnPermissionLevel getResponsibleUserGroupPermissionLevel();

	/**
	 * Indicates whether "internal comment" can be modified or not
	 *
	 * @return permission level for the "internal comment" modification
	 */
	BCnPermissionLevel getInternalCommentPermissionLevel();

	/* Available data*/

	/**
	 * @return the list of available responsible user groups
	 */
	List<BCnProtocolResponsibleUserGroup> getAvailableResponsibleUserGroupList();

}
