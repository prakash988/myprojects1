package com.bcpraha.prj.sdbp.bl.facade.planning.volume.forecast;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanningTestParameter}
 * </p>
 * <p>
 * Description: Volume forecast planning test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2022 9:17
 */
public interface BCiVolumeForecastPlanningTestParameter extends BCiCommonTestParameter {

	/**
	 * @return potential volume plan id
	 */
	BCcDataId getVolumeForecastPlanId();

	/**
	 * @return planning instrument input id
	 */
	BCcDataId getPlanningInstrumentInputId();

	/**
	 * @return data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return file path
	 */
	String getVolumeForecastPlanFilePath();

	/**
	 * @return expected exceptions
	 */
	BCiVolumeForecastPlanningExpectedExceptions getExpectedExceptions();

}
