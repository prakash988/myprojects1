package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolRequestDataOTO}
 * </p>
 * <p>
 * Description: Protocol request data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 4:42 PM
 */
@PlTO
@BlTO
public interface BCiProtocolRequestDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the protocol request
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	BCcDataId getProtocolRequestId();

	/**
	 * @return the protocol request code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_CODE_NULLABLE)
	String getProtocolRequestCode();

	/**
	 * @return protocol request type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_TYPE_NULLABLE)
	BCnProtocolRequestType getProtocolRequestType();

	/**
	 * @return created by username
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return protocol type name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	String getProtocolTypeName();

	/**
	 * @return validity period
	 */
	String getValidityPeriod();

	/**
	 * @return promo code list
	 */
	String getPromoCodes();

	/**
	 * @return protocol buy back type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_BUYBACK_TYPE_NULLABLE)
	BCnProtocolBuybackType getProtocolBuybackType();

	/**
	 * @return protocol request state
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_STATE_NULLABLE)
	BCnProtocolRequestState getProtocolRequestState();

	/**
	 * @return responsible user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getResponsibleUser();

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
	 * @return protocol request financing data
	 */
	@ValidTO
	BCiProtocolRequestFinancingDataOTO getProtocolRequestFinancingData();

	/**
	 * @return (optional) information about the dealer
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.DEALER_ID_NULLABLE)
	BCiProtocolRequestDealerInfoOTO getDealerInfo();

	/**
	 * @return protocol scoring data
	 */
	@ValidTO
	BCiProtocolRequestSolicitationScoringDataOTO getProtocolRequestScoringData();

	/**
	 * @return the "car model set inconsistency" warning flag
	 */
	boolean isCarModelSetInconsistencyWarning();

	/**
	 * @return protocol request modified data map
	 */
	@Nullable(true)
	Map<BCnProtocolRequestModifiedDataType, Boolean> getProtocolRequestModifiedDataMap();

	/* Security actions */

	/**
	 * Indicates whether "protocol request" can be deleted or not
	 *
	 * @return permission level for the "protocol request" deletion
	 */
	BCnPermissionLevel getProtocolRequestDeletionPermissionLevel();

	/**
	 * Indicates whether "protocol request state" can be modified or not
	 *
	 * @return permission level for the "protocol request state" modification
	 */
	BCnPermissionLevel getProtocolRequestStateModificationPermissionLevel();

	/**
	 * @return permission for the "protocol request responsible user group"
	 */
	BCnPermissionLevel getProtocolRequestResponsibleUserGroupFieldPermissionLevel();

	/**
	 * @return permission for the "protocol request responsible user"
	 */
	BCnPermissionLevel getProtocolRequestResponsibleUserFieldPermissionLevel();

	/**
	 * Indicates whether "protocol request assignment" can be modified or not
	 *
	 * @return permission level for the "protocol request assignment" modification
	 */
	BCnPermissionLevel getProtocolRequestAssignmentModificationPermissionLevel();

	/**
	 * Indicates whether "protocol request dealer info" can be shown or not
	 *
	 * @return permission level for the "protocol request dealer info"
	 */
	BCnPermissionLevel getViewProtocolRequestDealerInfoPermissionLevel();

	/**
	 * Indicates whether "protocol request scoring data" can be shown or not
	 *
	 * @return permission level for the "protocol request data info"
	 */
	BCnPermissionLevel getViewProtocolRequestScoringDataPermissionLevel();

	/* TABS */

	/**
	 * @return permission level for protocol request protocol data view
	 */
	BCnPermissionLevel getViewProtocolRequestProtocolDataViewingPermissionLevel();

	/**
	 * @return permission level for protocol request car model list
	 */
	BCnPermissionLevel getViewProtocolRequestCarModelListPermissionLevel();

	/**
	 * @return permission level for the "profitability study" view
	 */
	BCnPermissionLevel getViewProfitabilityStudyDataPermissionLevel();

	/**
	 * @return permission level for the "protocol request solicitation data" view
	 */
	BCnPermissionLevel getViewProtocolRequestSolicitationDataPermissionLevel();
}
