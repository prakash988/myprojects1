package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanCarModelReportItemOTO}
 * </p>
 * <p>
 * Description: Volume forecast plan car model report item OTO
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
public interface BCiVolumeForecastPlanCarModelReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return value map
	 */
	Map<BCnPlanningMonth, BigDecimal> getValueMap();

	/**
	 * @return customer category list
	 */
	List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> getCustomerCategoryReportItemList();

}
