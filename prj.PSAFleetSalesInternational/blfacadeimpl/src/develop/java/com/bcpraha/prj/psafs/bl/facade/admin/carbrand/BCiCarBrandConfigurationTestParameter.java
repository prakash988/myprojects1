package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiCarBrandConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Car brand configuration test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 18:34
 */
public interface BCiCarBrandConfigurationTestParameter extends BCiExpectedExceptionsProvider<BCiCarBrandConfigurationExpectedExceptions> {
	/**
	 * @return Car brand configuration ID
	 */
	BCcDataId getCarBrandConfigurationId();

	/**
	 * @return Car brand configuration ID
	 */
	BCcDataId getSecondCarBrandConfigurationId();

	/**
	 * @return Market ID
	 */
	BCcDataId getMarketId();

	/**
	 * Get market ID for creating a new configuration.
	 *
	 * @return Market ID
	 */
	BCcDataId getCreationMarketId();

	/**
	 * @return Car brand configuration year
	 */
	Integer getYear();

	/**
	 * Get year for creating a new configuration.
	 *
	 * @return Car brand configuration year
	 */
	Integer getCreationYear();

	/**
	 * Get target year for copying
	 *
	 * @return Car brand configuration year
	 */
	Integer getTargetYear();

	/**
	 * Get expected number of found car brand configurations
	 *
	 * @return Expected number of found car brand configurations
	 */
	int getExpectedCarBrandConfigurationCount();

	/**
	 * @return Expected number of found available car brand configuration years
	 */
	int getExpectedAvailableCarBrandConfigurationYearCount();

	/**
	 * Get expected sortOrder for the first car brand configuration after the swap.
	 *
	 * @return Expected sortOrder value
	 */
	Integer getExpectedFirstSortOrder();

	/**
	 * Get expected sortOrder for the second car brand configuration after the swap.
	 *
	 * @return Expected sortOrder value
	 */
	Integer getExpectedSecondSortOrder();
}
