package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiExisitngForecastWertForDistriktStichtagLimitOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 15.02.2021 7:18
 */

public interface BCiExisitngForecastWertForDistriktStichtagLimitOTO extends BCiOutputDataObject  {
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

	Long getIdDistrikt();

	Long getIdRegion();
}
