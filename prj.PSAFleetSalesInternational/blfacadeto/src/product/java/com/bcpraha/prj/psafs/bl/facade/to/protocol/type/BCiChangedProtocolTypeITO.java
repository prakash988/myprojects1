package com.bcpraha.prj.psafs.bl.facade.to.protocol.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedProtocolTypeITO}
 * </p>
 * <p>
 * Description: changed protocol type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/14/2020 11:36 AM
 */
@PlTO
public interface BCiChangedProtocolTypeITO extends BCiProtocolTypeITO, BCiVersionable {

	/**
	 * @return the identifier of the protocol type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getProtocolTypeId();

}
