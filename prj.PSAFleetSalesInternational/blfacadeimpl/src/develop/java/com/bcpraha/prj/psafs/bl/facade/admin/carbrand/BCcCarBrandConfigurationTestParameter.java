package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarBrandConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Car brand configuration test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 28/02/2021 19:22
 */
public class BCcCarBrandConfigurationTestParameter implements BCiCarBrandConfigurationTestParameter {

	private final BCcDataId carBrandConfigurationId;
	private final BCcDataId secondCarBrandConfigurationId;
	private final BCcDataId marketId;
	private final BCcDataId creationMarketId;
	private final Integer year;
	private final Integer creationYear;
	private final Integer targetYear;
	private final int expectedCarBrandConfigurationCount;
	private final int expectedAvailableCarBrandConfigurationYearCount;
	private final Integer expectedFirstSortOrder;
	private final Integer expectedSecondSortOrder;
	private final BCiCarBrandConfigurationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarBrandConfigurationTestParameter}.
	 *
	 * @param aCarBrandConfigurationId car brand configuration ID
	 * @param aSecondCarBrandConfigurationId second car brand configuration ID
	 * @param aMarketId market ID
	 * @param aCreationMarketId market ID for create new
	 * @param aYear year
	 * @param aCreationYear year for create new
	 * @param aTargetYear target year (for copying)
	 * @param aExpectedCarBrandConfigurationCount expected number of found car brand configurations
	 * @param aExpectedAvailableCarBrandConfigurationYearCount expected number of found available car brand configuration years
	 * @param aExpectedFirstSortOrder expected sortOrder of the first car brand configuration (post-swap)
	 * @param aExpectedSecondSortOrder expected sortOrder of the first car brand configuration
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarBrandConfigurationTestParameter(
			BCcDataId aCarBrandConfigurationId,
			BCcDataId aSecondCarBrandConfigurationId,
			BCcDataId aMarketId,
			BCcDataId aCreationMarketId,
			Integer aYear,
			Integer aCreationYear,
			Integer aTargetYear,
			int aExpectedCarBrandConfigurationCount,
			int aExpectedAvailableCarBrandConfigurationYearCount,
			Integer aExpectedFirstSortOrder,
			Integer aExpectedSecondSortOrder,
			BCiCarBrandConfigurationExpectedExceptions aExpectedExceptions) {
		carBrandConfigurationId = aCarBrandConfigurationId;
		secondCarBrandConfigurationId = aSecondCarBrandConfigurationId;
		marketId = aMarketId;
		creationMarketId = aCreationMarketId;
		year = aYear;
		creationYear = aCreationYear;
		targetYear = aTargetYear;
		expectedCarBrandConfigurationCount = aExpectedCarBrandConfigurationCount;
		expectedAvailableCarBrandConfigurationYearCount = aExpectedAvailableCarBrandConfigurationYearCount;
		expectedFirstSortOrder = aExpectedFirstSortOrder;
		expectedSecondSortOrder = aExpectedSecondSortOrder;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarBrandConfigurationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCarBrandConfigurationId() {
		return carBrandConfigurationId;
	}

	@Override
	public BCcDataId getSecondCarBrandConfigurationId() {
		return secondCarBrandConfigurationId;
	}

	@Override
	public BCcDataId getMarketId() {
		return marketId;
	}

	@Override
	public BCcDataId getCreationMarketId() {
		return creationMarketId;
	}

	@Override
	public Integer getYear() {
		return year;
	}

	@Override
	public Integer getCreationYear() {
		return creationYear;
	}

	@Override
	public Integer getTargetYear() {
		return targetYear;
	}

	@Override
	public int getExpectedCarBrandConfigurationCount() {
		return expectedCarBrandConfigurationCount;
	}

	@Override
	public int getExpectedAvailableCarBrandConfigurationYearCount() {
		return expectedAvailableCarBrandConfigurationYearCount;
	}

	@Override
	public Integer getExpectedFirstSortOrder() {
		return expectedFirstSortOrder;
	}

	@Override
	public Integer getExpectedSecondSortOrder() {
		return expectedSecondSortOrder;
	}
}
