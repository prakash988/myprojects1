package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiChangedPotentialVolumePlanningSectionDataOTO}
 * </p>
 * <p>
 * Description: Changed potential volume planning section data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.10.2021 10:17
 */
@PlTO
public interface BCiChangedPotentialVolumePlanningSectionDataOTO extends BCiOutputDataObject {

	/**
	 * @return get planning sections conditions
	 */
	@Valid
	BCiPotentialVolumePlanningSectionConditionsOTO getPlanningSectionConditions();

	/**
	 * @return car model data
	 */
	@Valid
	BCiPotentialVolumePlanCarModelDataOTO getCarModelData();

}
