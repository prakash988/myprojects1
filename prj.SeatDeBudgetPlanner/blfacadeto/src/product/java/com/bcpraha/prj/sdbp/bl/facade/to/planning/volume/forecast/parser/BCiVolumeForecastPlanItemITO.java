package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.parser;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.util.datatype.BCnMonth;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanItemITO}
 * </p>
 * <p>
 * Description: Volume forecast plan item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 16:54
 */
public interface BCiVolumeForecastPlanItemITO extends BCiInputDataObject {

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * @return value map
	 */
	Map<BCnMonth, BigDecimal> getValueMap();

}
