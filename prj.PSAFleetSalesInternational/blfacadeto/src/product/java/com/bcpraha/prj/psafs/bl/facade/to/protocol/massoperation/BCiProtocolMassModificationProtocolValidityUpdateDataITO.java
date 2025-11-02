package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationProtocolValidityUpdateDataITO}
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
public interface BCiProtocolMassModificationProtocolValidityUpdateDataITO extends BCiInputDataObject {

	/**
	 * @return the new valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

}
