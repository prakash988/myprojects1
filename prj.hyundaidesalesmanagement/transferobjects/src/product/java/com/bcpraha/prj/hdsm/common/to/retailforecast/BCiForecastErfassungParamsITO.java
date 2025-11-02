package com.bcpraha.prj.hdsm.common.to.retailforecast;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiForecastErfassungParamsITO}
 * </p>
 * <p>
 * Description: BCiForecastErfassungParamsITO - class for patemeters for getting forecast erfassung data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 10/19/2020 8:51 AM
 */
@PlTO
public interface BCiForecastErfassungParamsITO extends BCiInputDataObject {
	@NotNull
	Long getIdRFStichtag();

	@NotNull
	Long getIdDistrikt();
}
