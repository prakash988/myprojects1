package com.bcpraha.prj.sdsc.bl.facade.competition.ranking;

/**
 * <p>
 * Title: {@link BCiRankingExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions for the test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/19/2018 11:35 AM
 */
public interface BCiRankingExpectedExceptions {

	/**
	 * @return expected salesman ranking browse view exception.
	 */
	Class<?> getExpectedSalesmanRankingBrowseViewException();

	/**
	 * @return expected salesman ranking browse export exceptions.
	 */
	Class<?> getExpectedSalesmanRankingBrowseExportException();

	/**
	 * @return expected district ranking browse view exceptions.
	 */
	Class<?> getExpectedDistrictRankingBrowseViewException();

	/**
	 * @return expected district ranking browse export exception.
	 */
	Class<?> getExpectedDistrictRankingBrowseExportException();

	/**
	 * @return expected region ranking browse view exception.
	 */
	Class<?> getExpectedRegionRankingBrowseViewException();

	/**
	 * @return expected region ranking browse export exception.
	 */
	Class<?> getExpectedRegionRankingBrowseExportException();

	/**
	 * @return expected modify competition ranking list view configuration exception.
	 */
	Class<?> getExpectedModifyCompetitionRankingListViewConfigurationException();

	/**
	 * @return expected get salesman ranking list report exception
	 */
	Class<?> getExpectedSalesmanRankingListReportGenerationException();
}
