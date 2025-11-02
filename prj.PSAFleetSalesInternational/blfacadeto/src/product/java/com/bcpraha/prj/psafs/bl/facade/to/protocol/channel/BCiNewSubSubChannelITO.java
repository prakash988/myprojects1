package com.bcpraha.prj.psafs.bl.facade.to.protocol.channel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewSubSubChannelITO}
 * </p>
 * <p>
 * Description: new sub sub channel ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 14:24
 */
@PlTO
public interface BCiNewSubSubChannelITO extends BCiSubSubChannelITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.MARKET_ID_NULLABLE)
	BCcDataId getMarketId();

}
