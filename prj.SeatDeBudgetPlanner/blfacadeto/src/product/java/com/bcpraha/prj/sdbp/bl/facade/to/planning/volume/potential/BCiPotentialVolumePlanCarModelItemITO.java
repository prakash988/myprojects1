package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanCarModelItemITO}
 * </p>
 * <p>
 * Description: Potential volume plan car model item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 9:20
 */
@PlTO
public interface BCiPotentialVolumePlanCarModelItemITO extends BCiInputDataObject {

	/**
	 * @return item id
	 */
	BCcDataId getItemId();

	/**
	 * @return planned volume value
	 */
	Integer getPlannedVolumeValue();

	/**
	 * @return planned volume value
	 */
	BigDecimal getPlannedVolumeRate();

}
