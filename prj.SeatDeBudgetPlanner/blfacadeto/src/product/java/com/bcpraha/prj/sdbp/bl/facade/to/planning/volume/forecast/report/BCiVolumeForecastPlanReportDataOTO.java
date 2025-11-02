package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanReportDataOTO}
 * </p>
 * <p>
 * Description: Volume forecast plan report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2022 16:16
 */
public interface BCiVolumeForecastPlanReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return forecast period type
	 */
	BCnForecastPeriodType getForecastPeriodType();

	/**
	 * @return plan name
	 */
	String getPlanName();

	/**
	 * @return the data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return planning month list
	 */
	List<BCnPlanningMonth> getActualMonthList();

	/**
	 * @return planning month list
	 */
	List<BCnPlanningMonth> getForecastMonthList();

	/**
	 * @return car model report list
	 */
	List<BCiVolumeForecastPlanCarModelReportItemOTO> getCarModelReportItemList();

	/**
	 * @return customer category list
	 */
	Map<BCnPlanningMonth, BigDecimal> getTotalVolumeValueMap();

	/**
	 * @return customer category list
	 */
	List<BCiVolumeForecastPlanCustomerCategoryReportItemOTO> getTotalCustomerCategoryReportItemList();

}
