package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsTestParameter}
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
 * @date 3/11/2020 1:21 PM
 */
public class BCcPromoteActionStatisticsTestParameter implements BCiPromoteActionStatisticsTestParameter {

	private final BCcDataId promoteActionVersionId;
	private final BCnPromoteActionStatisticsGroupingType primaryGroupingType;
	private final BCnPromoteActionStatisticsGroupingType secondaryGroupingType;
	private final BCnPromoteActionCarBrand promoteActionCarBrand;
	private final List<Integer> expectedNumberOfNodesOfLevelList;
	private final BCiPromoteActionStatisticsExpectedExceptions promoteActionStatisticsExpectedExceptions;

	/**
	 * Constructs {@link BCcPromoteActionStatisticsTestParameter}
	 *
	 * @param aPromoteActionVersionId identifier of the promote action version
	 * @param aPrimaryGroupingType primary grouping type
	 * @param aSecondaryGroupingType secondary grouping type
	 * @param aPromoteActionCarBrand promote action statistics filter type
	 * @param aExpectedNumberOfNodesOfLevelList expected number of nodes of the levels of the statistics tree
	 * @param aPromoteActionStatisticsExpectedExceptions expected exceptions
	 */
	public BCcPromoteActionStatisticsTestParameter(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType,
			BCnPromoteActionStatisticsGroupingType aSecondaryGroupingType,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			List<Integer> aExpectedNumberOfNodesOfLevelList,
			BCiPromoteActionStatisticsExpectedExceptions aPromoteActionStatisticsExpectedExceptions) {
		promoteActionVersionId = aPromoteActionVersionId;
		primaryGroupingType = aPrimaryGroupingType;
		secondaryGroupingType = aSecondaryGroupingType;
		promoteActionCarBrand = aPromoteActionCarBrand;
		expectedNumberOfNodesOfLevelList = aExpectedNumberOfNodesOfLevelList;
		promoteActionStatisticsExpectedExceptions = aPromoteActionStatisticsExpectedExceptions;
	}

	@Override
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	@Override
	public BCnPromoteActionStatisticsGroupingType getPrimaryGroupingType() {
		return primaryGroupingType;
	}

	@Override
	public BCnPromoteActionStatisticsGroupingType getSecondaryGroupingType() {
		return secondaryGroupingType;
	}

	@Override
	public BCnPromoteActionCarBrand getPromoteActionCarBrand() {
		return promoteActionCarBrand;
	}

	@Override
	public List<Integer> getExpectedNumberOfNodesOfLEachLevelList() {
		return expectedNumberOfNodesOfLevelList;
	}

	@Override
	public BCiPromoteActionStatisticsExpectedExceptions getExpectedExceptions() {
		return promoteActionStatisticsExpectedExceptions;
	}

}
