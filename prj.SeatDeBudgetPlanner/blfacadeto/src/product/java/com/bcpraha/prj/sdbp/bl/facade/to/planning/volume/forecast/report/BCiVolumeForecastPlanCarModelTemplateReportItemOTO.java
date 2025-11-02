package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanCarModelTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: Volume
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 16:32
 */
public interface BCiVolumeForecastPlanCarModelTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return car model name
	 */
	String getCarModelName();

}
