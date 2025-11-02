package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanValidationResultOTO}
 * </p>
 * <p>
 * Description: Potential volume plan validation result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 10:08
 */
@PlTO
public interface BCiPotentialVolumePlanValidationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is plan valid
	 */
	boolean isValid();

	/**
	 * @return overlapping car count
	 */
	Integer getOverlappingCarCount();

	/**
	 * @return missing car count
	 */
	Integer getMissingCarCount();

}
