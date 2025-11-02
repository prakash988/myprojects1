package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionConditionITO}
 * </p>
 * <p>
 * Description: BCiPotential volume planning section condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2021 16:23
 */
@PlTO
@BlTO
public interface BCiPotentialVolumePlanningSectionConditionITO<T> extends BCiInputDataObject {

	/**
	 * @return assignment type
	 */
	@NotNull
	BCnConditionAssignmentType getAssignmentType();

	/**
	 * @return condition item list
	 */
	List<T> getConditionItemList();

}
