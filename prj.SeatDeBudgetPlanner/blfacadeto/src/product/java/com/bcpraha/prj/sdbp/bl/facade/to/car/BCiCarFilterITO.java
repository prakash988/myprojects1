package com.bcpraha.prj.sdbp.bl.facade.to.car;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFilterType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;

/**
 * <p>
 * Title: {@link BCiCarFilterITO}
 * </p>
 * <p>
 * Description: Car filter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.10.2021 11:14
 */
@PlTO
public interface BCiCarFilterITO extends BCiInputDataObject {

	/**
	 * @return filter type
	 */
	@NotNull
	BCnCarFilterType getFilterType();

	/**
	 * @return potential volume plan id
	 */
	BCcDataId getPotentialVolumePlanId();

	/**
	 * @return potential volume planning section id
	 */
	List<BCcDataId> getPotentialVolumePlanningSectionIdList();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return planning parameter id
	 */
	BCcDataId getPlanningParameterId();

	/**
	 * @return planning parameter definition type
	 */
	BCnPlanningParameterDefinitionType getPlanningParameterDefinitionType();
}
