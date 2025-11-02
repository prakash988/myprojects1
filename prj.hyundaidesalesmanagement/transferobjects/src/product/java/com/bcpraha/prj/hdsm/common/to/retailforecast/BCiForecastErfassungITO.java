package com.bcpraha.prj.hdsm.common.to.retailforecast;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastErfassungITO}
 * </p>
 * <p>
 * Description: BCiForecastErfassungITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 11/25/2020 2:49 PM
 */
@PlTO
public interface BCiForecastErfassungITO extends BCiInputDataObject {
	@NotNull
	Long getIdRFStichtag();

	@NotNull
	Long getIdDistrikt();

	/**
	 * @return data from forecast mask erfassung - list of vetrieb kanale with changed values
	 */
	List<BCiForecastErfassungItemITO> getForecastErfassungItemList();
}
