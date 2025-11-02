package com.bcpraha.prj.psafs.bl.facade.to.protocol.channel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedSubSubChannelITO}
 * </p>
 * <p>
 * Description: changed sub sub channel ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 15:05
 */
@PlTO
public interface BCiChangedSubSubChannelITO extends BCiSubSubChannelITO, BCiVersionable {

	/**
	 * @return the identifier of the sub sub channel
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	BCcDataId getSubSubChannelId();
}
