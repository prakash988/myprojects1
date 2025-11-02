package com.bcpraha.prj.sdbp.bl.common.planning.volume;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanCondition}
 * </p>
 * <p>
 * Description: Potential volume plan condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2021 12:19
 */
public interface BCiPotentialVolumePlanCondition {

	/**
	 * @return condition type
	 */
	BCnPotentialVolumePlanConditionType getConditionType();

	/**
	 * @return potential volume planning sheet id
	 */
	BCcDataId getPotentialVolumePlanningSheetId();

	/**
	 * @return potential volume planning section id
	 */
	List<BCcDataId> getPotentialVolumePlanningSectionIdList();

	/**
	 * @return excluded selling dealer number
	 */
	String getExcludedSellingDealerNumber();

	/**
	 * @return is customer assignment date null
	 */
	Boolean getIsCustomerAssignmentDateNull();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car condition
	 */
	BCiPotentialVolumePlanCarCondition getCarCondition();

	enum BCnPotentialVolumePlanConditionType {
		SIMPLE, NEW_OR_UPDATE_CAR_EXIST, DUPLICATES, MISSING_CARS
	}

}
