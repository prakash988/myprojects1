package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;

/**
 * <p>
 * Title: {@link BCiForecastErfassungLimitItemOTO}
 * </p>
 * <p>
 * Description: BCiForecastErfassungLimitItemITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 1/29/2021 8:09 AM
 */
public interface BCiForecastErfassungLimitItemOTO extends BCiOutputDataObject {
	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return vertrieb kanal ID
	 */
	Long getIdVertriebKanal();

	/**
	 * @return limit value
	 */
	Integer getWert();

	/**
	 * @return sum of forecast of dealers from other then selected distrikt
	 */
	Integer getDiffHaendlerForecast();

	/**
	 * @return typ of checked limit
	 */
	BCnForecastGeoTyp getGeoTyp();
}
