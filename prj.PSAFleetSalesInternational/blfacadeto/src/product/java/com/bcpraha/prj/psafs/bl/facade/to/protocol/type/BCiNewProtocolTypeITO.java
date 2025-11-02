package com.bcpraha.prj.psafs.bl.facade.to.protocol.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewProtocolTypeITO}
 * </p>
 * <p>
 * Description: new protocol type ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/14/2020 11:38 AM
 */
@PlTO
public interface BCiNewProtocolTypeITO extends BCiProtocolTypeITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_TYPE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();
}
