package com.bcpraha.prj.hdsm.common.to.retailforecast;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;

/**
 * <p>
 * Title: {@link BCiPortletForecastGraphParamsITO}
 * </p>
 * <p>
 * Description: Represents input data for graph generation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2020 12:09
 */

@PlTO
public interface BCiPortletForecastGraphParamsITO extends BCiInputDataObject {
	/**
	 * @return id stichtag
	 */
	@NotNull
	Long getIdRFStichtag();

	/**
	 * @return enum GeoTyp
	 */

	BCnForecastGeoTyp getGeoTyp();

	/**
	 * @return id distrikt
	 */

	Long getIdDistrikt();

	/**
	 * @return id region
	 */

	Long getIdRegion();
}

