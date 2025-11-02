package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarSegmentConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Car segment configuration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:08
 */
public interface BCiCarSegmentConfigurationTestParameter
		extends BCiExpectedExceptionsProvider<BCiCarSegmentConfigurationExpectedExceptions> {
	/**
	 * @return Car segment configuration ID
	 */
	BCcDataId getCarSegmentConfigurationId();

	/**
	 * @return Car segment configuration ID
	 */
	BCcDataId getSecondCarSegmentConfigurationId();

	/**
	 * @return Car segment configuration year
	 */
	Integer getYear();

	/**
	 * Get year for creating a new configuration.
	 *
	 * @return Car segment configuration year
	 */
	Integer getCreationYear();

	/**
	 * Get target year for copying
	 *
	 * @return Car segment configuration year
	 */
	Integer getTargetYear();

	/**
	 * Get expected number of found car segment configurations where the car segment is not an estimated total
	 *
	 * @return Expected number of found car segment configurations
	 */
	int getExpectedCarSegmentConfigurationCount();

	/**
	 * @return Expected number of found available car segment configuration years
	 */
	int getExpectedAvailableCarSegmentConfigurationYearCount();

	/**
	 * Get expected sortOrder for the first car segment configuration after the swap.
	 *
	 * @return Expected sortOrder value
	 */
	Integer getExpectedFirstSortOrder();

	/**
	 * Get expected sortOrder for the second car segment configuration after the swap.
	 *
	 * @return Expected sortOrder value
	 */
	Integer getExpectedSecondSortOrder();
}
