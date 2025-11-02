package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedTransportPlanningParameterITO}
 * </p>
 * <p>
 * Description: Changed transport planning parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:48
 */
@PlTO
public interface BCiChangedTransportPlanningParameterITO extends BCiTransportPlanningParameterITO, BCiVersionable {

	/**
	 * @return standard planning parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_NULLABLE)
	BCcDataId getTransportPlanningParameterId();

}
