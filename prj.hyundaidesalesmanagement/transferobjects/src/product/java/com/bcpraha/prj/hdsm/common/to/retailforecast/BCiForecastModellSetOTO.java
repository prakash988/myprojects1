package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastModellSetOTO}
 * </p>
 * <p>
 * Description: BCiForecastModellSetOTO - represent dynamic columns model sets
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/12/2020 6:16 PM
 */
@PlTO(idProperty = "idModellSet")
public interface BCiForecastModellSetOTO extends BCiOutputDataObject {
	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return name of modellSet
	 */
	String getModellSetName();
}
