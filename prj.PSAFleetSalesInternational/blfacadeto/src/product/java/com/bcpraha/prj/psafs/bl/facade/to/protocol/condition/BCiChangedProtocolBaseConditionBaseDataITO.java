package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedProtocolBaseConditionBaseDataITO}
 * </p>
 * <p>
 * Description: changed protocol base condition base data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/15/2020 2:56 PM
 */
@PlTO
public interface BCiChangedProtocolBaseConditionBaseDataITO extends BCiProtocolBaseConditionITO, BCiVersionable {

	/**
	 * @return the identifier of the protocol base condition
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionId();
}
