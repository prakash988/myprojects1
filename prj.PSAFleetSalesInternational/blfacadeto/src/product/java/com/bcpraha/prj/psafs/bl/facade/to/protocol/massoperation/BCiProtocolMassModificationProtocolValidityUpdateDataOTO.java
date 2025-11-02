package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationProtocolValidityUpdateDataOTO}
 * </p>
 * <p>
 * Description: The protocol mass modification "protocol validity update" data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 03.05.2024 10:50
 */
@PlTO
@BlTO
public interface BCiProtocolMassModificationProtocolValidityUpdateDataOTO extends BCiOutputDataObject {

	/**
	 * @return the new valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/* Validation */

	/**
	 * @return the minimal valid until value; NULL represents no limitation
	 */
	Date getMinimalValidUntil();

	/**
	 * @return the maximal valid until value; NULL represents no limitation
	 */
	Date getMaximalValidUntil();

	/* Actions securities */

	/**
	 * Indicates whether "valid until" can be viewed/modified or not
	 *
	 * @return permission level for the "valid until" viewing/modification
	 */
	BCnPermissionLevel getValidUntilFieldPermissionLevel();
}
