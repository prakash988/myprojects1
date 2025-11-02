package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSalesAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: sales analysis expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/24/2021 11:39 PM
 */
public class BCcSalesAnalysisExpectedExceptions extends BCcExpectedExceptions implements BCiSalesAnalysisExpectedExceptions {

	private final Class<?> expectedSalesAnalysisDataUpdatingException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcSalesAnalysisExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedSalesAnalysisDataUpdatingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedSalesAnalysisDataUpdatingException e
	 */
	public BCcSalesAnalysisExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedSalesAnalysisDataUpdatingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedSalesAnalysisDataUpdatingException = aExpectedSalesAnalysisDataUpdatingException;
	}

	@Override
	public Class<?> getExpectedSalesAnalysisDataUpdatingException() {
		return expectedSalesAnalysisDataUpdatingException;
	}
}
