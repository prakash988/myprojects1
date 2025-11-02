package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationProtocolUpdateDataITO}
 * </p>
 * <p>
 * Description: The protocol mass modification "protocol update" data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 09.05.2024 13:33
 */
@PlTO
public interface BCiProtocolMassModificationProtocolUpdateDataITO extends BCiInputDataObject {

	/**
	 * @return the new valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();
}
