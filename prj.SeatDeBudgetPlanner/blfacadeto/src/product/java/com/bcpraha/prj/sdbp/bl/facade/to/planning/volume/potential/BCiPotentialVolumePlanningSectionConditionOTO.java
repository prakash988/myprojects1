package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionConditionOTO}
 * </p>
 * <p>
 * Description: Potential volume planning section condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2021 14:58
 */
@PlTO
public interface BCiPotentialVolumePlanningSectionConditionOTO<T> extends BCiOutputDataObject {

	/**
	 * @return assignment type
	 */
	@NotNull
	BCnConditionAssignmentType getAssignmentType();

	/**
	 * @return condition item list
	 */
	@Valid
	@NotNull
	List<T> getConditionItemList();

	/**
	 * @return condition modification permission level
	 */
	BCnPermissionLevel getConditionModificationPermissionLevel();

}
