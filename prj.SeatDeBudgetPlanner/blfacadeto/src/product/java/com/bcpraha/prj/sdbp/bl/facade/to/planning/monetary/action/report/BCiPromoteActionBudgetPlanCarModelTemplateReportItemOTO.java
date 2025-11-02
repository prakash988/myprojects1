package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: Report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 11:44
 */
public interface BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return the average UPE for the car model
	 */
	BigDecimal getAverageUpe();

	/**
	 * @return the volume value (number of existing/planned cars for the particular customer category, car model and period)
	 */
	Integer getVolumeValue();

}
