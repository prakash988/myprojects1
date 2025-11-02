package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanDataITO}
 * </p>
 * <p>
 * Description: Volume forecast plan data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 13:51
 */
public interface BCiVolumeForecastPlanDataITO extends BCiInputDataObject {

	/**
	 * @return plan item list
	 */
	List<BCiVolumeForecastPlanItemITO> getPlanItemList();

}
