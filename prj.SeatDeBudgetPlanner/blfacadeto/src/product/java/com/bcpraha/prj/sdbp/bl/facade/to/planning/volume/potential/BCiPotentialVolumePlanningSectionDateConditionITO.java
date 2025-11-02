package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.filter.BCnComparisonOperator;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionDateConditionITO}
 * </p>
 * <p>
 * Description: Potential volume planning section condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2021 16:09
 */
@PlTO
@BlTO
public interface BCiPotentialVolumePlanningSectionDateConditionITO extends BCiInputDataObject {

	/**
	 * @return date
	 */
	@NotNull
	Date getDate();

	/**
	 * @return comparison operator
	 */
	@NotNull
	BCnComparisonOperator getComparisonOperator();

}
