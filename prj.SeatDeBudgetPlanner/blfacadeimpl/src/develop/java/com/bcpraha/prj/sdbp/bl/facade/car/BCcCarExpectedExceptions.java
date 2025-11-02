package com.bcpraha.prj.sdbp.bl.facade.car;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarExpectedExceptions}
 * </p>
 * <p>
 * Description: Car expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 10:50
 */
public class BCcCarExpectedExceptions extends BCcExpectedExceptions implements BCiCarExpectedExceptions {

	private final Class<?> expectedStartCarTransactionException;
	private final Class<?> expectedCloseCarTransactionException;
	private final Class<?> expectedCarSelectionException;
	private final Class<?> expectedCarDeselectionException;
	private final Class<?> expectedAllCarsSelectionException;
	private final Class<?> expectedCarsSelectionException;
	private final Class<?> expectedCarsSelectionByPlanningParameterException;
	private final Class<?> expectedCarSelectionDeletionException;
	private final Class<?> expectedCarPlanningDataModificationException;
	private final Class<?> expectedGetCarBulkModificationException;
	private final Class<?> expectedCarBulkModificationException;

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedStartCarTransactionException e
	 * @param aExpectedCloseCarTransactionException e
	 * @param aExpectedCarSelectionException e
	 * @param aExpectedCarDeselectionException e
	 * @param aExpectedAllCarsSelectionException e
	 * @param aExpectedCarsSelectionException e
	 * @param aExpectedCarsSelectionByPlanningParameterException e
	 * @param aExpectedCarSelectionDeletionException e
	 * @param aExpectedCarPlanningDataModificationException e
	 * @param aExpectedGetCarBulkModificationException e
	 * @param aExpectedCarBulkModificationException e
	 */
	public BCcCarExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedStartCarTransactionException,
			Class<?> aExpectedCloseCarTransactionException,
			Class<?> aExpectedCarSelectionException,
			Class<?> aExpectedCarDeselectionException,
			Class<?> aExpectedAllCarsSelectionException,
			Class<?> aExpectedCarsSelectionException,
			Class<?> aExpectedCarsSelectionByPlanningParameterException,
			Class<?> aExpectedCarSelectionDeletionException,
			Class<?> aExpectedCarPlanningDataModificationException,
			Class<?> aExpectedGetCarBulkModificationException,
			Class<?> aExpectedCarBulkModificationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedStartCarTransactionException = aExpectedStartCarTransactionException;
		expectedCloseCarTransactionException = aExpectedCloseCarTransactionException;
		expectedCarSelectionException = aExpectedCarSelectionException;
		expectedCarDeselectionException = aExpectedCarDeselectionException;
		expectedAllCarsSelectionException = aExpectedAllCarsSelectionException;
		expectedCarsSelectionException = aExpectedCarsSelectionException;
		expectedCarsSelectionByPlanningParameterException = aExpectedCarsSelectionByPlanningParameterException;
		expectedCarSelectionDeletionException = aExpectedCarSelectionDeletionException;
		expectedCarPlanningDataModificationException = aExpectedCarPlanningDataModificationException;
		expectedGetCarBulkModificationException = aExpectedGetCarBulkModificationException;
		expectedCarBulkModificationException = aExpectedCarBulkModificationException;
	}

	/**
	 * @param aExceptionClass e
	 */
	public BCcCarExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedStartCarTransactionException = aExceptionClass;
		expectedCloseCarTransactionException = aExceptionClass;
		expectedCarSelectionException = aExceptionClass;
		expectedCarDeselectionException = aExceptionClass;
		expectedAllCarsSelectionException = aExceptionClass;
		expectedCarsSelectionException = aExceptionClass;
		expectedCarsSelectionByPlanningParameterException = aExceptionClass;
		expectedCarSelectionDeletionException = aExceptionClass;
		expectedCarPlanningDataModificationException = aExceptionClass;
		expectedGetCarBulkModificationException = aExceptionClass;
		expectedCarBulkModificationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedStartCarTransactionException() {
		return expectedStartCarTransactionException;
	}

	@Override
	public Class<?> getExpectedCloseCarTransactionException() {
		return expectedCloseCarTransactionException;
	}

	@Override
	public Class<?> getExpectedCarSelectionException() {
		return expectedCarSelectionException;
	}

	@Override
	public Class<?> getExpectedCarDeselectionException() {
		return expectedCarDeselectionException;
	}

	@Override
	public Class<?> getExpectedAllCarsSelectionException() {
		return expectedAllCarsSelectionException;
	}

	@Override
	public Class<?> getExpectedCarsSelectionException() {
		return expectedCarsSelectionException;
	}

	@Override
	public Class<?> getExpectedCarsSelectionByPlanningParameterException() {
		return expectedCarsSelectionByPlanningParameterException;
	}

	@Override
	public Class<?> getExpectedCarSelectionDeletionException() {
		return expectedCarSelectionDeletionException;
	}

	@Override
	public Class<?> getExpectedCarPlanningDataModificationException() {
		return expectedCarPlanningDataModificationException;
	}

	@Override
	public Class<?> getExpectedGetCarBulkModificationException() {
		return expectedGetCarBulkModificationException;
	}

	@Override
	public Class<?> getExpectedCarBulkModificationException() {
		return expectedCarBulkModificationException;
	}
}
