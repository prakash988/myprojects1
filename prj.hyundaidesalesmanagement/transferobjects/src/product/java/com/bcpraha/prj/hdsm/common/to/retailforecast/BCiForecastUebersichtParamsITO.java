package com.bcpraha.prj.hdsm.common.to.retailforecast;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastUebersichtParamsITO}
 * </p>
 * <p>
 * Description: BCiGetForecastUebersichtParamsITO - transfer object for the parameters of a method that returns forecast overview data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.10.2020 9:21
 */
@PlTO
public interface BCiForecastUebersichtParamsITO extends BCiInputDataObject {
	@NotNull
	Long getIdRFStichtag();
}
