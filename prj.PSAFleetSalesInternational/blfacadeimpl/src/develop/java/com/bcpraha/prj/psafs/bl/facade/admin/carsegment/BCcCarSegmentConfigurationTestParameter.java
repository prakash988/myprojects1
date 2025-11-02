package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCarSegmentConfigurationTestParameter}
 * </p>
 * <p>
 * Description: Car segment configuration test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:56
 */
public class BCcCarSegmentConfigurationTestParameter implements BCiCarSegmentConfigurationTestParameter {

	private final BCcDataId carSegmentConfigurationId;
	private final BCcDataId secondCarSegmentConfigurationId;
	private final Integer year;
	private final Integer creationYear;
	private final Integer targetYear;
	private final int expectedCarSegmentConfigurationCount;
	private final int expectedAvailableCarSegmentConfigurationYearCount;
	private final Integer expectedFirstSortOrder;
	private final Integer expectedSecondSortOrder;
	private final BCiCarSegmentConfigurationExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarSegmentConfigurationTestParameter}.
	 *
	 * @param aCarSegmentConfigurationId car segment configuration ID
	 * @param aSecondCarSegmentConfigurationId second car segment configuration ID
	 * @param aYear year
	 * @param aCreationYear year for create new
	 * @param aTargetYear target year (for copying)
	 * @param aExpectedCarSegmentConfigurationCount expected number of found car segment configurations
	 * @param aExpectedAvailableCarSegmentConfigurationYearCount expected number of found available car segment configuration years
	 * @param aExpectedFirstSortOrder expected sortOrder of the first car segment configuration (post-swap)
	 * @param aExpectedSecondSortOrder expected sortOrder of the first car segment configuration
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarSegmentConfigurationTestParameter(
			BCcDataId aCarSegmentConfigurationId,
			BCcDataId aSecondCarSegmentConfigurationId,
			Integer aYear,
			Integer aCreationYear,
			Integer aTargetYear,
			int aExpectedCarSegmentConfigurationCount,
			int aExpectedAvailableCarSegmentConfigurationYearCount,
			Integer aExpectedFirstSortOrder,
			Integer aExpectedSecondSortOrder,
			BCiCarSegmentConfigurationExpectedExceptions aExpectedExceptions) {
		carSegmentConfigurationId = aCarSegmentConfigurationId;
		secondCarSegmentConfigurationId = aSecondCarSegmentConfigurationId;
		year = aYear;
		creationYear = aCreationYear;
		targetYear = aTargetYear;
		expectedCarSegmentConfigurationCount = aExpectedCarSegmentConfigurationCount;
		expectedAvailableCarSegmentConfigurationYearCount = aExpectedAvailableCarSegmentConfigurationYearCount;
		expectedFirstSortOrder = aExpectedFirstSortOrder;
		expectedSecondSortOrder = aExpectedSecondSortOrder;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarSegmentConfigurationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCarSegmentConfigurationId() {
		return carSegmentConfigurationId;
	}

	@Override
	public BCcDataId getSecondCarSegmentConfigurationId() {
		return secondCarSegmentConfigurationId;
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
	public int getExpectedCarSegmentConfigurationCount() {
		return expectedCarSegmentConfigurationCount;
	}

	@Override
	public int getExpectedAvailableCarSegmentConfigurationYearCount() {
		return expectedAvailableCarSegmentConfigurationYearCount;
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
