package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCnComparisonOperator;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionDateConditionOTO}
 * </p>
 * <p>
 * Description: Potential volume planning section date condition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2021 15:20
 */
@PlTO
public interface BCiPotentialVolumePlanningSectionDateConditionOTO extends BCiOutputDataObject {

	/**
	 * @return date
	 */
	Date getDate();

	/**
	 * @return comparison operator
	 */
	BCnComparisonOperator getComparisonOperator();

	/**
	 * @return min value
	 */
	Date getMinValue();

	/**
	 * @return max value
	 */
	Date getMaxValue();

	/**
	 * @return is mandatory
	 */
	boolean isMandatory();

	/**
	 * @return comparison operator list
	 */
	List<BCnComparisonOperator> getAvailableComparisonOperatorList();

	/**
	 * @return condition modification permission level
	 */
	BCnPermissionLevel getConditionModificationPermissionLevel();

}
