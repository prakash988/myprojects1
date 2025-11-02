package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewScoringGroupITO}
 * </p>
 * <p>
 * Description: New scoring group ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 10:01
 */
@PlTO
public interface BCiNewScoringGroupITO extends BCiScoringGroupITO {

	/**
	 * @return market id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	BCcDataId getMandantId();
}
