package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolRequestValidSinceDataOTO}
 * </p>
 * <p>
 * Description: Protocol request discount valid since data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2022 11:51
 */
@PlTO
@BlTO
public interface BCiProtocolRequestValidSinceDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return protocol request id
	 */
	@NotNull
	BCcDataId getProtocolRequestId();

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/**
	 * @return valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return original valid since
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.ORIGINAL_VALID_SINCE_NULLABLE)
	Date getOriginalValidSince();

	/**
	 * Indicates whether "protocol request valid since" can be modified or not
	 *
	 * @return permission level for the "protocol request valid since" modification
	 */
	BCnPermissionLevel getProtocolRequestValidSinceModificationPermissionLevel();

}
