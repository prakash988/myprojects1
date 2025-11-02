package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;

/**
 * <p>
 * Title: {@link BCiPromoteActionStatisticsTestParameter}
 * </p>
 * <p>
 * Description: Promote action statistics test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/11/2020 1:19 PM
 */
public interface BCiPromoteActionStatisticsTestParameter
		extends BCiExpectedExceptionsProvider<BCiPromoteActionStatisticsExpectedExceptions> {

	/**
	 * @return promote action version id
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return the primary grouping type
	 */
	BCnPromoteActionStatisticsGroupingType getPrimaryGroupingType();

	/**
	 * @return the secondary grouping type
	 */
	BCnPromoteActionStatisticsGroupingType getSecondaryGroupingType();

	/**
	 * @return the promote action car brand
	 */
	BCnPromoteActionCarBrand getPromoteActionCarBrand();

	/**
	 * @return list of the expected number of nodes of each level of the tree
	 */
	List<Integer> getExpectedNumberOfNodesOfLEachLevelList();

}
