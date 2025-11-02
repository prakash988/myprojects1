package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedStockPlanningParameterITO}
 * </p>
 * <p>
 * Description: Changed stock planning parameter ITO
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
public interface BCiChangedStockPlanningParameterITO extends BCiStockPlanningParameterITO, BCiVersionable {

	/**
	 * @return standard planning parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_NULLABLE)
	BCcDataId getStockPlanningParameterId();

}
