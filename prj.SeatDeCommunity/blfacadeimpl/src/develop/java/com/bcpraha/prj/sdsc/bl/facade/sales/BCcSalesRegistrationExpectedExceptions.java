package com.bcpraha.prj.sdsc.bl.facade.sales;

/**
 * <p>
 * Title: {@link BCcSalesRegistrationExpectedExceptions}
 * </p>
 * <p>
 * Description: Sales Registration Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/18/2019 12:48 PM
 */
public class BCcSalesRegistrationExpectedExceptions implements BCiSaleRegistrationExpectedExceptions {

	private final Class<?> expectedSalesRatingOverviewException;
	private final Class<?> expectedSaleRegistrationCreationDataViewingException;
	private final Class<?> expectedSaleRegistrationCreationException;
	private final Class<?> expectedSaleRegistrationBrowseExportException;
	private final Class<?> expectedSaleRegistrationStatisticsException;
	private final Class<?> expectedFindSaleRegistrationException;
	private final Class<?> expectedSaleRegistrationForceValidationDataException;
	private final Class<?> expectedModifySaleRegistrationForceValidationDataException;

	/**
	 * @param aExpectedException exception
	 */
	public BCcSalesRegistrationExpectedExceptions(Class<?> aExpectedException) {
		expectedSalesRatingOverviewException = aExpectedException;
		expectedSaleRegistrationCreationDataViewingException = aExpectedException;
		expectedSaleRegistrationCreationException = aExpectedException;
		expectedSaleRegistrationBrowseExportException = aExpectedException;
		expectedSaleRegistrationStatisticsException = aExpectedException;
		expectedFindSaleRegistrationException = aExpectedException;
		expectedSaleRegistrationForceValidationDataException = aExpectedException;
		expectedModifySaleRegistrationForceValidationDataException = aExpectedException;
	}

	/**
	 * @param aExpectedSalesRatingOverviewException expected exception.
	 * @param aExpectedSaleRegistrationCreationDataViewingException expected exception.
	 * @param aExpectedSaleRegistrationCreationException expected exception.
	 * @param aExpectedSaleRegistrationBrowseExportException expected exception for sale registration browse export.
	 * @param aExpectedSaleRegistrationStatisticsException expected exception for sale registration statistics.
	 * @param aExpectedFindSaleRegistrationException expected exception for find sale registration.
	 * @param aExpectedSaleRegistrationForceValidationDataException expected exception for find sale registration force validation.
	 * @param aExpectedModifySaleRegistrationForceValidationDataException expected exception for modification sale registration force validation.
	 */
	public BCcSalesRegistrationExpectedExceptions(
			Class<?> aExpectedSalesRatingOverviewException,
			Class<?> aExpectedSaleRegistrationCreationDataViewingException,
			Class<?> aExpectedSaleRegistrationCreationException,
			Class<?> aExpectedSaleRegistrationBrowseExportException,
			Class<?> aExpectedSaleRegistrationStatisticsException,
			Class<?> aExpectedFindSaleRegistrationException,
			Class<?> aExpectedSaleRegistrationForceValidationDataException,
			Class<?> aExpectedModifySaleRegistrationForceValidationDataException) {
		expectedSalesRatingOverviewException = aExpectedSalesRatingOverviewException;
		expectedSaleRegistrationCreationDataViewingException = aExpectedSaleRegistrationCreationDataViewingException;
		expectedSaleRegistrationCreationException = aExpectedSaleRegistrationCreationException;
		expectedSaleRegistrationBrowseExportException = aExpectedSaleRegistrationBrowseExportException;
		expectedSaleRegistrationStatisticsException = aExpectedSaleRegistrationStatisticsException;
		expectedFindSaleRegistrationException = aExpectedFindSaleRegistrationException;
		expectedSaleRegistrationForceValidationDataException = aExpectedSaleRegistrationForceValidationDataException;
		expectedModifySaleRegistrationForceValidationDataException = aExpectedModifySaleRegistrationForceValidationDataException;
	}

	@Override
	public Class<?> getExpectedSalesRatingOverviewException() {
		return expectedSalesRatingOverviewException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationCreationDataViewingException() {
		return expectedSaleRegistrationCreationDataViewingException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationCreationException() {
		return expectedSaleRegistrationCreationException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationBrowseExportException() {
		return expectedSaleRegistrationBrowseExportException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationStatisticsException() {
		return expectedSaleRegistrationStatisticsException;
	}

	@Override
	public Class<?> getExpectedFindSaleRegistrationException() {
		return expectedFindSaleRegistrationException;
	}

	@Override
	public Class<?> getExpectedSaleRegistrationForceValidationDataException() {
		return expectedSaleRegistrationForceValidationDataException;
	}

	@Override
	public Class<?> getExpectedModifySaleRegistrationForceValidationDataException() {
		return expectedModifySaleRegistrationForceValidationDataException;
	}
}
