package com.bcpraha.prj.psafs.bl.facade.to.protocol.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedProtocolBaseDataITO}
 * </p>
 * <p>
 * Description: Changed protocol base data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.9.2020 12:30:00
 */
@PlTO
public interface BCiChangedProtocolBaseDataITO extends BCiProtocolITO, BCiVersionable {

	/**
	 * @return protocol id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	BCcDataId getProtocolId();

}
