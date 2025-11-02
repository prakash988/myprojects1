package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewForecastPlanningInstrumentInputITO}
 * </p>
 * <p>
 * Description: New Forecast Planning Instrument Input ITO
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
public interface BCiNewForecastPlanningInstrumentInputITO extends BCiForecastPlanningInstrumentInputITO {

	/**
	 * Gets Forecast Planning Instrument Id
	 *
	 * @return Forecast Planning Instrument Id
	 */
	BCcDataId getForecastPlanningInstrumentId();

}
