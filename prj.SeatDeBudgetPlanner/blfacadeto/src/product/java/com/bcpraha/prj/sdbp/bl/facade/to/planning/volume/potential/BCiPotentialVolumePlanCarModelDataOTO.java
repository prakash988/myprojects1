package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanCarModelDataOTO}
 * </p>
 * <p>
 * Description: Potential volume plan car model data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.10.2021 22:44
 */
@PlTO
public interface BCiPotentialVolumePlanCarModelDataOTO extends BCiOutputDataObject {

	/**
	 * @return car model list
	 */
	@Valid
	List<BCiPotentialVolumePlanCarModelItemOTO> getCarModelList();

	/* Column permissions */

	/**
	 * @return indicates whether the column si supported
	 */
	boolean isActualVolumePortionSupported();

	/**
	 * @return indicates whether the column si supported
	 */
	boolean isPlannedVolumeValueSupported();

	/**
	 * @return indicates whether the column si supported
	 */
	boolean isPlannedVolumeRateSupported();

	/**
	 * @return indicates whether the column si supported
	 */
	boolean isActualVolumeValueSupported();

	/**
	 * @return indicates whether the column si supported
	 */
	boolean isActualPlannedDeltaSupported();

	/* Features configuration */

	/**
	 * @return indicates whether the car brand grouping si supported
	 */
	boolean isCarBrandGroupingSupported();

	/**
	 * @return view car list permission level
	 */
	BCnPermissionLevel getViewCarListPermissionLevel();

}
