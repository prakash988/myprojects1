package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiForecastHaendlerModellSetIstOTO}
 * </p>
 * <p>
 * Description: BCiForecastHaendlerIstOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 3:47 PM
 */
public interface BCiForecastHaendlerModellSetIstOTO extends BCiOutputDataObject {
	Long getIdHaendler();
	Long getIdModellSet();
	Long getIst();
}