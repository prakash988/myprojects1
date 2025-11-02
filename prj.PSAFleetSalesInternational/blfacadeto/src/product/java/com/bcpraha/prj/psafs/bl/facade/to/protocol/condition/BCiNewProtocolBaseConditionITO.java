package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewProtocolBaseConditionITO}
 * </p>
 * <p>
 * Description: new protocol base condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/15/2020 3:00 PM
 */
@PlTO
public interface BCiNewProtocolBaseConditionITO extends BCiProtocolBaseConditionITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	BCcDataId getMandantId();

	/**
	 * @return source protocol base condition (optional) for split
	 */
	@Nullable(value = true)
	BCcDataId getSourceProtocolBaseConditionId();

	/**
	 * @return base condition split type (mandatory if sourceBaseConditionId is not null) otherwise must be null
	 */
	@Nullable(value = true)
	BCnProtocolBaseConditionSplitType getProtocolBaseConditionSplitType();

}
