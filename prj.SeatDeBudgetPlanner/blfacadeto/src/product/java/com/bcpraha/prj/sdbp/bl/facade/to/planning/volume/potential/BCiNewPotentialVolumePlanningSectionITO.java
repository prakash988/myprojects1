package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiNewPotentialVolumePlanningSectionITO}
 * </p>
 * <p>
 * Description: New potential volume planning section ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2021 16:07
 */
@PlTO
public interface BCiNewPotentialVolumePlanningSectionITO extends BCiPotentialVolumePlanningSectionITO {

	/**
	 * @return potential based volume plan id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PLANNING_SECTION_NAME_NULLABLE)
	BCcDataId getPotentialVolumePlanId();

}
