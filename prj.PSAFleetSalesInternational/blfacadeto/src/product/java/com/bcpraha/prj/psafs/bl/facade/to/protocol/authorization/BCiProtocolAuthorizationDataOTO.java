package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationDataOTO}
 * </p>
 * <p>
 * Description: Protocol authorization data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 16:20:00
 */
@PlTO
public interface BCiProtocolAuthorizationDataOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the protocol authorization
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_ID_NULLABLE)
	BCcDataId getProtocolAuthorizationId();

	/**
	 * @return protocol authorization filter
	 */
	@Valid
	BCiProtocolAuthorizationFilterOTO getProtocolAuthorizationFilter();

	/* Statistics */

	/**
	 * @return the number of conflicts in the discount definition among the various authorization levels
	 */
	Integer getConflictCount();

	/**
	 * @return the number of empty discounts
	 */
	Integer getEmptyDiscountCount();

	/**
	 * @return the number of import errors
	 */
	Integer getImportErrorCount();

	/**
	 * @return created by username
	 */
	String getCreatedByUserName();

	/**
	 * @return createdAt
	 */
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	Date getChangedAt();

	/* Security actions */

	/**
	 * Indicates whether "protocol authorization" can be exported or not
	 *
	 * @return permission level for the "protocol authorization" export
	 */
	BCnPermissionLevel getProtocolAuthorizationExportPermissionLevel();

	/**
	 * Indicates whether "protocol authorization" can be imported or not
	 *
	 * @return permission level for the "protocol authorization" import
	 */
	BCnPermissionLevel getProtocolAuthorizationImportPermissionLevel();

	/**
	 * @return protocol authorization inconsistency list viewing permission level
	 */
	BCnPermissionLevel getProtocolAuthorizationInconsistencyListViewingPermissionLevel();

}
