package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationProtocolUpdateDataOTO}
 * </p>
 * <p>
 * Description: The protocol mass modification protocol update data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.05.2024 15:13
 */
@PlTO
@BlTO
public interface BCiProtocolMassModificationProtocolUpdateDataOTO extends BCiOutputDataObject {

	/**
	 * @return the protocol base condition id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return the protocol base condition code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_CODE_NULLABLE)
	String getProtocolBaseConditionCode();

	/**
	 * @return the protocol base condition name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_NAME_NULLABLE)
	String getProtocolBaseConditionName();

	/**
	 * @return the protocol base condition state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.STATE_NULLABLE)
	BCnProtocolBaseConditionState getProtocolBaseConditionState();

	/**
	 * @return the protocol type name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	String getProtocolTypeName();

	/**
	 * @return the new valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the original valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	Date getOriginalValidSince();

	/* Validation */

	/**
	 * @return the minimal valid since value; NULL represents no limitation
	 */
	Date getMinimalValidSince();

	/**
	 * @return the maximal valid since value; NULL represents no limitation
	 */
	Date getMaximalValidSince();

	/* Actions securities */

	/**
	 * Indicates whether "valid since" can be viewed/modified or not
	 *
	 * @return permission level for the "valid since" viewing/modification
	 */
	BCnPermissionLevel getValidSinceFieldPermissionLevel();

}
