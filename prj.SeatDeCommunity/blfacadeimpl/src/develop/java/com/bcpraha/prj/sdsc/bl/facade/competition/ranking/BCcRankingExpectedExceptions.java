package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

/**
 * <p>
 * Title: {@link BCcRankingExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected Exceptions for the test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/20/2018 12:43 PM
 */
public class BCcRankingExpectedExceptions implements BCiRankingExpectedExceptions {

	private final Class<?> expectedSalesmanRankingBrowseViewException;
	private final Class<?> expectedSalesmanRankingBrowseExportException;
	private final Class<?> expectedDistrictRankingBrowseViewException;
	private final Class<?> expectedDistrictRankingBrowseExportException;
	private final Class<?> expectedRegionRankingBrowseViewException;
	private final Class<?> expectedRegionRankingBrowseExportException;
	private final Class<?> expectedModifyCompetitionRankingListViewConfigurationException;
	private final Class<?> expectedSalesmanRankingListReportGenerationException;

	/**
	 * Constructs {@link BCcRankingExpectedExceptions}.
	 *
	 * @param aExpectedSalesmanRankingBrowseViewException expected exception.
	 * @param aExpectedSalesmanRankingBrowseExportException expected exception.
	 * @param aExpectedDistrictRankingBrowseViewException expected exception.
	 * @param aExpectedDistrictRankingBrowseExportException expected exception.
	 * @param aExpectedRegionRankingBrowseViewException expected exception.
	 * @param aExpectedRegionRankingBrowseExportException expected exception.
	 * @param aExpectedModifyCompetitionRankingListViewConfigurationException expected exception.
	 * @param aExpectedSalesmanRankingListReportGenerationException expected exception
	 */
	public BCcRankingExpectedExceptions(
			Class<?> aExpectedSalesmanRankingBrowseViewException,
			Class<?> aExpectedSalesmanRankingBrowseExportException,
			Class<?> aExpectedDistrictRankingBrowseViewException,
			Class<?> aExpectedDistrictRankingBrowseExportException,
			Class<?> aExpectedRegionRankingBrowseViewException,
			Class<?> aExpectedRegionRankingBrowseExportException,
			Class<?> aExpectedModifyCompetitionRankingListViewConfigurationException,
			Class<?> aExpectedSalesmanRankingListReportGenerationException) {

		expectedSalesmanRankingBrowseViewException = aExpectedSalesmanRankingBrowseViewException;
		expectedSalesmanRankingBrowseExportException = aExpectedSalesmanRankingBrowseExportException;
		expectedDistrictRankingBrowseViewException = aExpectedDistrictRankingBrowseViewException;
		expectedDistrictRankingBrowseExportException = aExpectedDistrictRankingBrowseExportException;
		expectedRegionRankingBrowseViewException = aExpectedRegionRankingBrowseViewException;
		expectedRegionRankingBrowseExportException = aExpectedRegionRankingBrowseExportException;
		expectedModifyCompetitionRankingListViewConfigurationException = aExpectedModifyCompetitionRankingListViewConfigurationException;
		expectedSalesmanRankingListReportGenerationException = aExpectedSalesmanRankingListReportGenerationException;
	}

	/**
	 * Constructs {@link BCcRankingExpectedExceptions}.
	 *
	 * @param aExceptionClass expected exception class.
	 */
	public BCcRankingExpectedExceptions(Class<?> aExceptionClass) {

		expectedSalesmanRankingBrowseViewException = aExceptionClass;
		expectedSalesmanRankingBrowseExportException = aExceptionClass;
		expectedDistrictRankingBrowseViewException = aExceptionClass;
		expectedDistrictRankingBrowseExportException = aExceptionClass;
		expectedRegionRankingBrowseViewException = aExceptionClass;
		expectedRegionRankingBrowseExportException = aExceptionClass;
		expectedModifyCompetitionRankingListViewConfigurationException = aExceptionClass;
		expectedSalesmanRankingListReportGenerationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedSalesmanRankingBrowseViewException() {
		return expectedSalesmanRankingBrowseViewException;
	}

	@Override
	public Class<?> getExpectedSalesmanRankingBrowseExportException() {
		return expectedSalesmanRankingBrowseExportException;
	}

	@Override
	public Class<?> getExpectedDistrictRankingBrowseViewException() {
		return expectedDistrictRankingBrowseViewException;
	}

	@Override
	public Class<?> getExpectedDistrictRankingBrowseExportException() {
		return expectedDistrictRankingBrowseExportException;
	}

	@Override
	public Class<?> getExpectedRegionRankingBrowseViewException() {
		return expectedRegionRankingBrowseViewException;
	}

	@Override
	public Class<?> getExpectedRegionRankingBrowseExportException() {
		return expectedRegionRankingBrowseExportException;
	}

	@Override
	public Class<?> getExpectedModifyCompetitionRankingListViewConfigurationException() {
		return expectedModifyCompetitionRankingListViewConfigurationException;
	}

	@Override
	public Class<?> getExpectedSalesmanRankingListReportGenerationException() {
		return expectedSalesmanRankingListReportGenerationException;
	}
}