package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

/**
 * <p>
 * Title: {@link BCiSalesExpectedExceptions}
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
 * @date 1/10/2019 4:57 PM
 */
public interface BCiSalesExpectedExceptions {

	/**
	 * @return expected exception.
	 */
	Class<?> getExpectedSalesRatingOverviewException();

	/**
	 * @return modify competition sales rating view configuration expected exception.
	 */
	Class<?> getExpectedCompetitionSalesRatingViewConfigurationModificationException();

	/**
	 * @return sale registration browse expected exception.
	 */
	Class<?> getExpectedSaleRegistrationBrowseViewException();

	/**
	 * @return sale registration statistics expected exception.
	 */
	Class<?> getExpectedSaleRegistrationStatisticsViewException();

	/**
	 * @return invalid sale registration report expected exception.
	 */
	Class<?> getExpectedInvalidSaleRegistrationReportGenerationException();
}
