package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedScoringGroupBaseDataITO}
 * </p>
 * <p>
 * Description: Changed scoring group base data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 10:08
 */
@PlTO
public interface BCiChangedScoringGroupBaseDataITO extends BCiScoringGroupITO, BCiVersionable {

	/**
	 * @return the identifier of the scoring group
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_SCORING_GROUP_ENTITY.SCORING_GROUP_ID_NULLABLE)
	BCcDataId getScoringGroupId();
}
