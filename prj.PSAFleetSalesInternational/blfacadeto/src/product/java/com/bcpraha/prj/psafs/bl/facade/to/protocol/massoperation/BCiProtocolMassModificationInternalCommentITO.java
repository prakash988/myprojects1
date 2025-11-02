package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationInternalCommentITO}
 * </p>
 * <p>
 * Description: Protocol mass modification internal comment data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.06.2024 13:15
 */
@PlTO
public interface BCiProtocolMassModificationInternalCommentITO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return mass operation id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return the internal comment
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.INTERNAL_COMMENT_NULLABLE)
	String getInternalComment();

}
