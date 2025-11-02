package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedForecastPlanningInstrumentInputITO}
 * </p>
 * <p>
 * Description: Changed Forecast Planning Instrument Input ITO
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
public interface BCiChangedForecastPlanningInstrumentInputITO extends BCiForecastPlanningInstrumentInputITO, BCiVersionable {

	/**
	 * Gets Forecast planning instrument input id
	 *
	 * @return Forecast planning instrument input id
	 */
	@Nullable(BCcgTOConstraintMetadata.DPL_FORECAST_PI_INPUT_ENTITY.FORECAST_PI_ID_NULLABLE)
	BCcDataId getForecastPlanningInstrumentInputId();

}
