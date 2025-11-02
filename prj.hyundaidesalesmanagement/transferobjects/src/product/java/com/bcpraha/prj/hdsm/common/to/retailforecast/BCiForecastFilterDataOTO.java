package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiForecastFilterDataOTO}
 * </p>
 * <p>
 * Description: BCiVertriebKanalFilterDataOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 3:00 PM
 */
@PlTO
public interface BCiForecastFilterDataOTO extends BCiOutputDataObject {
	/**
	 * @return default year for selection in combo years
	 */
	Integer getYear();

	/**
	 * @return default stichtag for selection in combo stichtags
	 */
	Long getIdRFStichtag();

	/**
	 * @return default distrikt for selection in combo distriks
	 */
	Long getIdDistrikt();

	/**
	 * Resolves permission level to create new forecast - button Neuer Forecast
	 *
	 * @return permission level for button Neuer Forecast
	 */
	BCnPermissionLevel getForecastNeu();
}
