package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcPromoteActionStatisticsExpectedExceptions}
 * </p>
 * <p>
 * Description: promote action statistics expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 10:35 AM
 */
public class BCcPromoteActionStatisticsExpectedExceptions extends BCcExpectedExceptions
		implements BCiPromoteActionStatisticsExpectedExceptions {

	private final Class<?> expectedPromoteActionStatisticsOverviewViewingException;
	private final Class<?> expectedPromoteActionStatisticsReportGenerationException;

	/**
	 * Constructs BCcPromoteActionStatisticsExpectedExceptions
	 *
	 * @param aExceptionClass e
	 */
	public BCcPromoteActionStatisticsExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedPromoteActionStatisticsOverviewViewingException = aExceptionClass;
		expectedPromoteActionStatisticsReportGenerationException = aExceptionClass;
	}

	/**
	 * Constructs BCcPromoteActionStatisticsExpectedExceptions
	 *
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedPromoteActionStatisticsOverviewViewingException e
	 * @param aExpectedPromoteActionStatisticsReportGenerationException e
	 */
	public BCcPromoteActionStatisticsExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedPromoteActionStatisticsOverviewViewingException,
			Class<?> aExpectedPromoteActionStatisticsReportGenerationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedPromoteActionStatisticsOverviewViewingException = aExpectedPromoteActionStatisticsOverviewViewingException;
		expectedPromoteActionStatisticsReportGenerationException = aExpectedPromoteActionStatisticsReportGenerationException;
	}

	@Override
	public Class<?> getExpectedPromoteActionStatisticsOverviewViewingException() {
		return expectedPromoteActionStatisticsOverviewViewingException;
	}

	@Override
	public Class<?> getExpectedPromoteActionStatisticsReportGenerationException() {
		return expectedPromoteActionStatisticsReportGenerationException;
	}

}
