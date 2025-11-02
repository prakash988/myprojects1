package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiForecastPlanningInstrumentInputITO}
 * </p>
 * <p>
 * Description: Forecast Planning Instrument Input ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2021 13:03
 */
@PlTO
public interface BCiForecastPlanningInstrumentInputITO extends BCiInputDataObject {

	/**
	 * Gets name
	 *
	 * @return name
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_PI_INPUT_ENTITY.INPUT_NAME_NULLABLE)
	String getInputName();
}
