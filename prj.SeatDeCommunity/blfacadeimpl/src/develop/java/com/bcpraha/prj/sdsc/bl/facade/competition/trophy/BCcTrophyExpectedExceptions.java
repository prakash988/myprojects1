package com.bcpraha.prj.sdsc.bl.facade.competition.trophy;

/**
 * <p>
 * Title: {@link BCcTrophyExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected Exceptions for the test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/28/2019 9:51 AM
 */
public class BCcTrophyExpectedExceptions implements BCiTrophyExpectedExceptions {

	private final Class<?> expectedSalesmanTrophiesViewConfigurationModificationException;
	private final Class<?> expectedTrophyOverviewException;
	private final Class<?> expectedTrophyBrowseViewException;

	/**
	 * @param aExpectedSalesmanTrophiesViewConfigurationModificationException e
	 * @param aExpectedTrophyOverviewException e
	 * @param aExpectedTrophyBrowseViewException e
	 */
	public BCcTrophyExpectedExceptions(
			Class<?> aExpectedSalesmanTrophiesViewConfigurationModificationException,
			Class<?> aExpectedTrophyOverviewException,
			Class<?> aExpectedTrophyBrowseViewException) {
		expectedSalesmanTrophiesViewConfigurationModificationException = aExpectedSalesmanTrophiesViewConfigurationModificationException;
		expectedTrophyOverviewException = aExpectedTrophyOverviewException;
		expectedTrophyBrowseViewException = aExpectedTrophyBrowseViewException;
	}

	/**
	 * @param aExpectedException e
	 */
	public BCcTrophyExpectedExceptions(Class<?> aExpectedException) {
		expectedSalesmanTrophiesViewConfigurationModificationException = aExpectedException;
		expectedTrophyOverviewException = aExpectedException;
		expectedTrophyBrowseViewException = aExpectedException;
	}

	@Override
	public Class<?> getExpectedSalesmanTrophiesViewConfigurationModificationException() {
		return expectedSalesmanTrophiesViewConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedTrophyOverviewException() {
		return expectedTrophyOverviewException;
	}

	@Override
	public Class<?> getExpectedTrophyBrowseViewException() {
		return expectedTrophyBrowseViewException;
	}
}
