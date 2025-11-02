package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanCarModelItemOTO}
 * </p>
 * <p>
 * Description: Potential base volume plan car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.09.2021 14:23
 */
@PlTO(idProperty = "carModelId")
public interface BCiPotentialVolumePlanCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return item id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return potential volume value
	 */
	Integer getPotentialVolumeValue();

	/**
	 * @return the actual volume portion
	 */
	Integer getActualVolumePortion();

	/**
	 * @return planned volume value
	 */
	Integer getPlannedVolumeValue();

	/**
	 * @return planned volume value
	 */
	BigDecimal getPlannedVolumeRate();

	/**
	 * @return actual volume value
	 */
	Integer getActualVolumeValue();

	/**
	 * @return actual/planned delta
	 */
	Integer getActualPlannedDelta();

	/* Column permissions */

	/**
	 * @return field permission
	 */
	BCnPermissionLevel getPlannedVolumeValueFieldPermission();

	/**
	 * @return field permission
	 */
	BCnPermissionLevel getPlannedVolumeRateFieldPermission();

	/**
	 * @return view car list permission level
	 */
	BCnPermissionLevel getViewCarListPermissionLevel();

}
