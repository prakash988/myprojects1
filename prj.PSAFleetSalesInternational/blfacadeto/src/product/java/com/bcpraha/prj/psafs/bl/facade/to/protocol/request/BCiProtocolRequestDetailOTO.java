package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.opportunity.BCiOpportunityAwareOTO;

/**
 * <p>
 * Title: {@link BCiProtocolRequestDetailOTO}
 * </p>
 * <p>
 * Description: Protocol request detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 5.12.2020 12:40:00
 */
@PlTO
@BlTO
public interface BCiProtocolRequestDetailOTO extends BCiOutputDataObject, BCiOpportunityAwareOTO, BCiVersionable {

	/**
	 * @return the identifier of the protocol request
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	BCcDataId getProtocolRequestId();

	/**
	 * @return valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return protocol request state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_NULLABLE)
	BCiProtocolRequestStateItemOTO getProtocolRequestState();

	/**
	 * @return the protocol state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_GROUP_NULLABLE)
	BCnProtocolRequestResponsibleUserGroup getResponsibleUserGroup();

	/**
	 * @return comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.COMMENT_NULLABLE)
	String getComment();

	/**
	 * @return the list of available states
	 */
	@NotNull
	List<BCiProtocolRequestStateItemOTO> getAvailableProtocolRequestStateList();

}
