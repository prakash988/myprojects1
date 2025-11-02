package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastErfassungItemITO}
 * </p>
 * <p>
 * Description: BCiForecastErfassungItemITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/25/2020 3:06 PM
 */
@PlTO
public interface BCiForecastErfassungItemITO extends BCiInputDataObject {

	Long getIdVertriebKanal();

	Long getIdHaendler();

	List<BCiForecastModellSetWertITO> getModelSetList();
}
