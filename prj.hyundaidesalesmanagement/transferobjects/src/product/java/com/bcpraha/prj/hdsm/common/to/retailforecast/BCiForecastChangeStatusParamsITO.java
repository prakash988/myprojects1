package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastChangeStatusParamsITO}
 * </p>
 * <p>
 * Description: BCiForecastChangeStatusParamsITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/23/2020 1:30 PM
 */
@PlTO
public interface BCiForecastChangeStatusParamsITO extends BCiInputDataObject {
	/**
	 * @return id stichtag
	 */
	Long getIdRFStichtag();

	/**
	 * @return id distrikt
	 */
	Long getIdDistrikt();
}
