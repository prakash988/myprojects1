package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedMonthlyPlanningInstrumentInputITO}
 * </p>
 * <p>
 * Description: Changed Monthly Planning Instrument Input ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2021 13:04
 */
@PlTO
public interface BCiChangedMonthlyPlanningInstrumentInputITO extends BCiMonthlyPlanningInstrumentInputITO, BCiVersionable {

	/**
	 * Gets Monthly planning instrument input id
	 *
	 * @return Monthly planning instrument input id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.MONTHLY_PI_ID_NULLABLE)
	BCcDataId getMonthlyPlanningInstrumentInputId();

}
