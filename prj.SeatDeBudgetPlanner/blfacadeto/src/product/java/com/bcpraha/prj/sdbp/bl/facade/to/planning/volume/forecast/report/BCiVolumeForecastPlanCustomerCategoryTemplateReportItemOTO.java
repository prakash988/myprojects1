package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.forecast.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: Volume forecast plan customer category template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.05.2022 16:33
 */
public interface BCiVolumeForecastPlanCustomerCategoryTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * @return the customer category name
	 */
	String getCustomerCategoryName();

}
