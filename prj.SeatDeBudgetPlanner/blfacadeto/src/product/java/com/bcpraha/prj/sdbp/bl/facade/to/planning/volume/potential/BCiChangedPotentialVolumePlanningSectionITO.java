package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedPotentialVolumePlanningSectionITO}
 * </p>
 * <p>
 * Description: Changed potential volume planning section ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 9:28
 */
@PlTO
public interface BCiChangedPotentialVolumePlanningSectionITO extends BCiPotentialVolumePlanningSectionITO, BCiVersionable {

	/**
	 * @return potential volume plan section id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PBV_PLANNING_SECTION_ID_NULLABLE)
	BCcDataId getPotentialVolumePlanningSectionId();

}
