package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastModellSetWertITO}
 * </p>
 * <p>
 * Description: BCiForecastModellSetWertITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/21/2020 3:46 PM
 */
@PlTO
public interface BCiForecastModellSetWertITO extends BCiInputDataObject {
	/**
	 * @return modell set ID
	 */
	Long getIdModellSet();

	/**
	 * @return forecast value
	 */
	Integer getWert();

	//Long getIdRFForecastWert();
}
