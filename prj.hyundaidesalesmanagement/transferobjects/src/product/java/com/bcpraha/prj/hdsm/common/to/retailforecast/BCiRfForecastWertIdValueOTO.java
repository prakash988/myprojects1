package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiRfForecastWertIdValueOTO}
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
 * @date 25.02.2021 13:01
 */
public interface BCiRfForecastWertIdValueOTO extends BCiOutputDataObject {
	/**
	 * @return Id of object distrikt/region/haendler
	 */
	Long getId();

	/**
	 * @return sum of forecast values
	 */
	Integer getSum();
}

