package com.bcpraha.prj.sdsc.bl.facade.sales;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationExpectedExceptions}
 * </p>
 * <p>
 * Description: Sale registration expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/18/2019 12:47 PM
 */
public interface BCiSaleRegistrationExpectedExceptions {

	/**
	 * @return expected exception.
	 */
	Class<?> getExpectedSalesRatingOverviewException();

	/**
	 * @return expected exception.
	 */
	Class<?> getExpectedSaleRegistrationCreationDataViewingException();

	/**
	 * @return expected exception.
	 */
	Class<?> getExpectedSaleRegistrationCreationException();

	/**
	 * @return expected Sale Registration Browse Export exception.
	 */
	Class<?> getExpectedSaleRegistrationBrowseExportException();

	/**
	 * @return expected sale registration statistics exception.
	 */
	Class<?> getExpectedSaleRegistrationStatisticsException();

	/**
	 * @return expected find sale registration exception.
	 */
	Class<?> getExpectedFindSaleRegistrationException();

	/**
	 * @return expected sale registration force validation data exception
	 */
	Class<?> getExpectedSaleRegistrationForceValidationDataException();

	/**
	 * @return expected sale registration force validation modification data exception
	 */
	Class<?> getExpectedModifySaleRegistrationForceValidationDataException();

}
