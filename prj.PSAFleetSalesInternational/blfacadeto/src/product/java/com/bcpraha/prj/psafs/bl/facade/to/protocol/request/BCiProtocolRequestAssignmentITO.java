package com.bcpraha.prj.psafs.bl.facade.to.protocol.request;

import java.util.List;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolRequestAssignmentITO}
 * </p>
 * <p>
 * Description: Protocol request assignment ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2021 11:45
 */
@PlTO
public interface BCiProtocolRequestAssignmentITO extends BCiVersionable, BCiInputDataObject {

	/**
	 * @return protocol request id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_REQUEST_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	BCcDataId getProtocolRequestId();

	/**
	 * @return the protocol type
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCcDataId getProtocolTypeId();

	/**
	 * @return the list of promo codes
	 */
	@Nullable(BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@Size(min = 1)
	List<BCcDataId> getPromoCodeList();

}
