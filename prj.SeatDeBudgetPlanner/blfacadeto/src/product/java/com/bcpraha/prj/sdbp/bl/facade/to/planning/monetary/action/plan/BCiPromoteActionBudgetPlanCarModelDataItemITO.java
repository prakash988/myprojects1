package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanCarModelDataItemITO}
 * </p>
 * <p>
 * Description: Promote Action Plan Car Model Template Item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.02.2020 9:55
 */
public interface BCiPromoteActionBudgetPlanCarModelDataItemITO extends BCiOutputDataObject {

	/**
	 * @return car model code
	 */
	@NotNull
	String getCarModelCode();

	/**
	 * @return the average UPE for the car model
	 */
	@NotNull
	BigDecimal getAverageUpe();

	/**
	 * @return the total volume value
	 */
	@NotNull
	Integer getTotalVolumeValue();

	/**
	 * @return the volume value (number of existing/planned cars for the particular customer category, car model and period)
	 */
	@NotNull
	Integer getVolumeValue();

	/**
	 * @return the planned budget per car
	 */
	BigDecimal getPlannedBudgetPerCar();

	/**
	 * @return the planned budget per car rate/percentage
	 */
	BigDecimal getPlannedBudgetPerCarRate();

	/**
	 * @return the planned volume value
	 */
	Integer getPlannedVolumeValue();

	/**
	 * @return the planned volume value rate/percentage
	 */
	BigDecimal getPlannedVolumeValueRate();
}
