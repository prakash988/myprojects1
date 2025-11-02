package com.bcpraha.prj.psafs.bl.facade.to.protocol.channel;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSubSubChannelITO}
 * </p>
 * <p>
 * Description: sub sub channel ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 19.04.2023 14:26
 */
@PlTO
public interface BCiSubSubChannelITO extends BCiInputDataObject {

	/**
	 * @return the sub sub channel name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_NAME_LENGTH)
	String getSubSubChannelName();

	/**
	 * @return the start date of the sub sub channel
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the start date of the sub sub channel
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();
}
