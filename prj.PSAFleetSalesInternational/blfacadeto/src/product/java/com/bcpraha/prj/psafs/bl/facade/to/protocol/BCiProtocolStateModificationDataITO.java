package com.bcpraha.prj.psafs.bl.facade.to.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityITO;

/**
 * <p>
 * Title: {@link BCiProtocolStateModificationDataITO}
 * </p>
 * <p>
 * Description: Protocol state modification data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2022 9:52
 */
@PlTO
public interface BCiProtocolStateModificationDataITO extends BCiInputDataObject, BCiOpportunityITO, BCiVersionable {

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

}
