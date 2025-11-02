package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

/**
 * <p>
 * Title: {@link BCcSalesExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/10/2019 4:58 PM
 */
public class BCcSalesExpectedExceptions implements BCiSalesExpectedExceptions {

	private final Class<?> expectedSalesRatingOverviewException;
	private final Class<?> expectedCompetitionSalesRatingViewConfigurationModificationException;
	private final Class<?> expectedSaleRegistrationBrowseViewException;
	private final Class<?> expectedSaleRegistrationStatisticsViewException;
	private final Class<?> expectedInvalidSaleRegistrationReportGenerationException;

	/**
	 * @param aExpectedSalesRatingOverviewException sales rating exception.
	 * @param aExpectedCompetitionSalesRatingViewConfigurationModificationException expected exception.
	 * @param aExpectedSaleRegistrationBrowseViewException sale registration browse expected exception.
	 * @param aExpectedSaleRegistrationStatisticsViewException sale registration statistics expected exception.
	 * @param aExpectedInvalidSaleRegistrationReportGenerationException invalid sale registration report expected exception.
	 */
	public BCcSalesExpectedExceptions(
			Class<?> aExpectedSalesRatingOverviewException,
			Class<?> aExpectedCompetitionSalesRatingViewConfigurationModificationException,
			Class<?> aExpectedSaleRegistrationBrowseViewException,
			Class<?> aExpectedSaleRegistrationStatisticsViewException,
			Class<?> aExpectedInvalidSaleRegistrationReportGenerationException) {
		expectedSalesRatingOverviewException = aExpectedSalesRatingOverviewException;
		expectedCompetitionSalesRatingViewConfigurationModificationException = aExpectedCompetitionSalesRatingViewConfigurationModificationException;
		expectedSaleRegistrationBrowseViewException = aExpectedSaleRegistrationBrowseViewException;
		expectedSaleRegistrationStatisticsViewException = aExpectedSaleRegistrationStatisticsViewException;
		expectedInvalidSaleRegistrationReportGenerationException = aExpectedInvalidSaleRegistrationReportGenerationException;
	}

	/**
	 * Constructs {@link BCcSalesExpectedExceptions}.
	 *
	 * @param aExceptionClass expected exception class.
	 */
	public BCcSalesExpectedExceptions(Class<?> aExceptionClass) {
		expectedSalesRatingOverviewException = aExceptionClass;
		expectedCompetitionSalesRatingViewConfigurationModificationException = aExceptionClass;
		expectedSaleRegistrationBrowseViewException = aExceptionClass;
		expectedSaleRegistrationStatisticsViewException = aExceptionClass;
		expectedInvalidSaleRegistrationReportGenerationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedSalesRatingOverviewException() {
		return expectedSalesRatingOverviewException;
	}

	@Override
	public Class<?> getExpectedCompetitionSalesRatingViewConfigurationModificationException() {
		return expectedCompetitionSalesRatingViewConfigurationModificationException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationBrowseViewException() {
		return expectedSaleRegistrationBrowseViewException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationStatisticsViewException() {
		return expectedSaleRegistrationStatisticsViewException;
	}

	@Override
	public Class<?> getExpectedInvalidSaleRegistrationReportGenerationException() {
		return expectedInvalidSaleRegistrationReportGenerationException;
	}
}
