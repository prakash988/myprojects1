package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastOTO}
 * </p>
 * <p>
 * Description: BCiForecastOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/12/2020 6:13 PM
 */
@PlTO
public interface BCiForecastOTO extends BCiOutputDataObject {

	/**
	 * @return list of model set, for dynamic columns in ubersicht or erfassung mask
	 */
	List<BCiForecastModellSetOTO> getModellSetList();

	/**
	 * @return data for forecast mask ubersicht or erfassung
	 */
	List<BCiForecastItemOTO> getData();
}
