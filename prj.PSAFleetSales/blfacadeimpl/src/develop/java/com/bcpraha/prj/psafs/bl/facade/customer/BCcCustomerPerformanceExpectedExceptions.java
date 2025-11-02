package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerPerformanceExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 14. 11. 2016 16:11:53
 */
public class BCcCustomerPerformanceExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerPerformanceExpectedExceptions {

	private final Class<?> expectedCustomerPerformanceOverviewViewingException;
	private final Class<?> expectedCustomerPerformanceReportGenerationException;

	/**
	 * Constructs {@link BCcCustomerPerformanceExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aCustomerPerformanceOverviewViewingExceptionClass exception
	 * @param aExpectedCustomerPerformanceReportGenerationException exception
	 */
	public BCcCustomerPerformanceExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aCustomerPerformanceOverviewViewingExceptionClass,
			Class<?> aExpectedCustomerPerformanceReportGenerationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCustomerPerformanceOverviewViewingException = aCustomerPerformanceOverviewViewingExceptionClass;
		expectedCustomerPerformanceReportGenerationException = aExpectedCustomerPerformanceReportGenerationException;
	}

	/**
	 * Constructs {@link BCcCustomerPerformanceExpectedExceptions}
	 *
	 * @param aExceptionClass exception
	 */
	public BCcCustomerPerformanceExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedCustomerPerformanceOverviewViewingException = aExceptionClass;
		expectedCustomerPerformanceReportGenerationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedCustomerPerformanceOverviewViewingException() {
		return expectedCustomerPerformanceOverviewViewingException;
	}

	@Override
	public Class<?> getExpectedCustomerPerformanceReportGenerationException() {
		return expectedCustomerPerformanceReportGenerationException;
	}

}
