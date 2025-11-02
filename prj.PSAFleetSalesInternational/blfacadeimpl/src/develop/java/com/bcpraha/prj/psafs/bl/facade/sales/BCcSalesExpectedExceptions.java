package com.bcpraha.prj.psafs.bl.facade.sales;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSalesExpectedExceptions}
 * </p>
 * <p>
 * Description: Sales expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.03.2021 12:53
 */
public class BCcSalesExpectedExceptions extends BCcExpectedExceptions implements BCiSalesExpectedExceptions {

	private final Class<?> expectedSalesUpdatingException;

	/**
	 * @param aExpectedException exception
	 */
	public BCcSalesExpectedExceptions(Class<?> aExpectedException) {
		super(aExpectedException);
		expectedSalesUpdatingException = aExpectedException;
	}

	/**
	 * @param aExpectedBrowseViewException exception
	 * @param aExpectedBrowseExportException exception
	 * @param aExpectedViewDetailException exception
	 * @param aExpectedCreationException exception
	 * @param aExpectedModificationException exception
	 * @param aExpectedDeletionException exception
	 * @param aExpectedSalesUpdatingException exception
	 */
	public BCcSalesExpectedExceptions(
			Class<?> aExpectedBrowseViewException,
			Class<?> aExpectedBrowseExportException,
			Class<?> aExpectedViewDetailException,
			Class<?> aExpectedCreationException,
			Class<?> aExpectedModificationException,
			Class<?> aExpectedDeletionException,
			Class<?> aExpectedSalesUpdatingException) {
		super(
				aExpectedBrowseViewException,
				aExpectedBrowseExportException,
				aExpectedViewDetailException,
				aExpectedCreationException,
				aExpectedModificationException,
				aExpectedDeletionException);
		expectedSalesUpdatingException = aExpectedSalesUpdatingException;
	}

	@Override
	public Class<?> getExpectedSalesUpdatingException() {
		return expectedSalesUpdatingException;
	}
}
