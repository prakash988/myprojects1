package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiForecastErfassungDistriktLimitItemOTO}
 * </p>
 * <p>
 * Description: BCiForecastErfassungDistriktLimitItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 10.02.2021 13:04
 */
public interface BCiForecastErfassungDistriktLimitItemOTO extends BCiOutputDataObject {
	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return vertrieb kanal ID
	 */
	Long getIdVertriebKanal();

	/**
	 * @return Distrikt ID
	 */
	Long getIdDistrikt();

	/**
	 * @return Region ID
	 */
	Long getIdRegion();

	/**
	 * @return limit value
	 */
	Integer getWert();
}
