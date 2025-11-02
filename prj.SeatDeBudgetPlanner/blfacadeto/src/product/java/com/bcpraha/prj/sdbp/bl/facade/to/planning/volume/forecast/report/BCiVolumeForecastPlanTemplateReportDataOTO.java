package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnForecastPeriodType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanTemplateReportDataOTO}
 * </p>
 * <p>
 * Description: Volume forecast plan template report data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 13:49
 */
public interface BCiVolumeForecastPlanTemplateReportDataOTO extends BCiOutputDataObject {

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
	 * @return is the actual data enabled
	 */
	boolean isActualDataEnabled();

	/**
	 * @return car model template report item list
	 */
	List<BCiVolumeForecastPlanCarModelTemplateReportItemOTO> getCarModelReportItemList();

	/**
	 * @return customer category template report item list
	 */
	List<BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO> getCustomerCategoryTemplateReportItemList();

}
