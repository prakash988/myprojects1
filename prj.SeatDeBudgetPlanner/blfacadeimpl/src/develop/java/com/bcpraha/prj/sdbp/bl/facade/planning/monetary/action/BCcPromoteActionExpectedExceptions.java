package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcPromoteActionExpectedExceptions}
 * </p>
 * <p>
 * Description: Promote action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 06.08.2019 14:05
 */
public class BCcPromoteActionExpectedExceptions extends BCcExpectedExceptions implements BCiPromoteActionExpectedExceptions {

	private final Class<?> expectedViewDetailForNewException;
	private final Class<?> expectedGetAvailableVolumeBasisVersionListException;
	private final Class<?> expectedGetAvailablePlanningYearListException;
	private final Class<?> expectedGetAvailableDataSourceTypeListException;
	private final Class<?> expectedGetAvailableCarModelListException;
	private final Class<?> expectedGetAvailableCustomerCategoryListException;
	private final Class<?> expectedGetAvailableExternalActionListException;
	private final Class<?> expectedViewPromoteActionDataException;
	private final Class<?> expectedViewPromoteActionDataForNewPromoteActionException;
	private final Class<?> expectedViewChangedPromoteActionDataException;
	private final Class<?> expectedViewNewPromoteActionVersionBaseDataForNewVersionException;
	private final Class<?> expectedCreatePromoteActionVersionException;
	private final Class<?> expectedCopyPromoteActionVersionException;
	private final Class<?> expectedViewPromoteActionVersionOverviewException;
	private final Class<?> expectedViewPublishedPromoteActionOverviewException;

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedViewDetailForNewException e
	 * @param aExpectedGetAvailableVolumeBasisVersionListException e
	 * @param aExpectedGetAvailablePlanningYearListException e
	 * @param aExpectedGetAvailableDataSourceTypeListException e
	 * @param aExpectedGetAvailableCarModelListException e
	 * @param aExpectedGetAvailableCustomerCategoryListException e
	 * @param aExpectedGetAvailableExternalActionListException e
	 * @param aExpectedViewPromoteActionDataException e
	 * @param aExpectedViewPromoteActionDataForNewPromoteActionException e
	 * @param aExpectedViewChangedPromoteActionDataException e
	 * @param aExpectedViewNewPromoteActionVersionBaseDataForNewVersionException e
	 * @param aExpectedCreatePromoteActionVersionException e
	 * @param aExpectedCopyPromoteActionVersionException e
	 * @param aExpectedViewPromoteActionVersionOverviewException e
	 * @param aExpectedViewPublishedPromoteActionOverviewException e
	 */
	public BCcPromoteActionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedViewDetailForNewException,
			Class<?> aExpectedGetAvailableVolumeBasisVersionListException,
			Class<?> aExpectedGetAvailablePlanningYearListException,
			Class<?> aExpectedGetAvailableDataSourceTypeListException,
			Class<?> aExpectedGetAvailableCarModelListException,
			Class<?> aExpectedGetAvailableCustomerCategoryListException,
			Class<?> aExpectedGetAvailableExternalActionListException,
			Class<?> aExpectedViewPromoteActionDataException,
			Class<?> aExpectedViewPromoteActionDataForNewPromoteActionException,
			Class<?> aExpectedViewChangedPromoteActionDataException,
			Class<?> aExpectedViewNewPromoteActionVersionBaseDataForNewVersionException,
			Class<?> aExpectedCreatePromoteActionVersionException,
			Class<?> aExpectedCopyPromoteActionVersionException,
			Class<?> aExpectedViewPromoteActionVersionOverviewException,
			Class<?> aExpectedViewPublishedPromoteActionOverviewException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedViewDetailForNewException = aExpectedViewDetailForNewException;
		expectedGetAvailableVolumeBasisVersionListException = aExpectedGetAvailableVolumeBasisVersionListException;
		expectedGetAvailablePlanningYearListException = aExpectedGetAvailablePlanningYearListException;
		expectedGetAvailableDataSourceTypeListException = aExpectedGetAvailableDataSourceTypeListException;
		expectedGetAvailableCarModelListException = aExpectedGetAvailableCarModelListException;
		expectedGetAvailableCustomerCategoryListException = aExpectedGetAvailableCustomerCategoryListException;
		expectedGetAvailableExternalActionListException = aExpectedGetAvailableExternalActionListException;
		expectedViewPromoteActionDataException = aExpectedViewPromoteActionDataException;
		expectedViewPromoteActionDataForNewPromoteActionException = aExpectedViewPromoteActionDataForNewPromoteActionException;
		expectedViewChangedPromoteActionDataException = aExpectedViewChangedPromoteActionDataException;
		expectedViewNewPromoteActionVersionBaseDataForNewVersionException = aExpectedViewNewPromoteActionVersionBaseDataForNewVersionException;
		expectedCreatePromoteActionVersionException = aExpectedCreatePromoteActionVersionException;
		expectedCopyPromoteActionVersionException = aExpectedCopyPromoteActionVersionException;
		expectedViewPromoteActionVersionOverviewException = aExpectedViewPromoteActionVersionOverviewException;
		expectedViewPublishedPromoteActionOverviewException=aExpectedViewPublishedPromoteActionOverviewException;
	}

	/**
	 * @param aExceptionClass exception class
	 */
	public BCcPromoteActionExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedViewDetailForNewException = aExceptionClass;
		expectedGetAvailableVolumeBasisVersionListException = aExceptionClass;
		expectedGetAvailablePlanningYearListException = aExceptionClass;
		expectedGetAvailableDataSourceTypeListException = aExceptionClass;
		expectedGetAvailableCarModelListException = aExceptionClass;
		expectedGetAvailableCustomerCategoryListException = aExceptionClass;
		expectedGetAvailableExternalActionListException = aExceptionClass;
		expectedViewPromoteActionDataException = aExceptionClass;
		expectedViewPromoteActionDataForNewPromoteActionException = aExceptionClass;
		expectedViewChangedPromoteActionDataException = aExceptionClass;
		expectedViewNewPromoteActionVersionBaseDataForNewVersionException = aExceptionClass;
		expectedCreatePromoteActionVersionException = aExceptionClass;
		expectedCopyPromoteActionVersionException = aExceptionClass;
		expectedViewPromoteActionVersionOverviewException = aExceptionClass;
		expectedViewPublishedPromoteActionOverviewException = aExceptionClass;
	}

	/**
	 * @return the expectedViewDetailForNewException
	 */
	@Override
	public Class<?> getExpectedViewDetailForNewException() {
		return expectedViewDetailForNewException;
	}

	@Override
	public Class<?> getExpectedGetAvailableVolumeBasisVersionListException() {
		return expectedGetAvailableVolumeBasisVersionListException;
	}

	@Override
	public Class<?> getExpectedGetAvailablePlanningYearListException() {
		return expectedGetAvailablePlanningYearListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableDataSourceTypeListException() {
		return expectedGetAvailableDataSourceTypeListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableCarModelListException() {
		return expectedGetAvailableCarModelListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableCustomerCategoryListException() {
		return expectedGetAvailableCustomerCategoryListException;
	}

	@Override
	public Class<?> getExpectedGetAvailableExternalActionListException() {
		return expectedGetAvailableExternalActionListException;
	}

	@Override
	public Class<?> getExpectedViewPromoteActionDataException() {
		return expectedViewPromoteActionDataException;
	}

	@Override
	public Class<?> getExpectedViewPromoteActionDataForNewPromoteActionException() {
		return expectedViewPromoteActionDataForNewPromoteActionException;
	}

	@Override
	public Class<?> getExpectedViewChangedPromoteActionDataException() {
		return expectedViewChangedPromoteActionDataException;
	}

	@Override
	public Class<?> getExpectedViewNewPromoteActionVersionBaseDataForNewVersionException() {
		return expectedViewNewPromoteActionVersionBaseDataForNewVersionException;
	}

	@Override
	public Class<?> getExpectedCreatePromoteActionVersionException() {
		return expectedCreatePromoteActionVersionException;
	}

	@Override
	public Class<?> getExpectedCopyPromoteActionVersionException() {
		return expectedCopyPromoteActionVersionException;
	}

	@Override
	public Class<?> getExpectedViewPromoteActionVersionOverviewException() {
		return expectedViewPromoteActionVersionOverviewException;
	}

	@Override
	public Class<?> getExpectedViewPublishedPromoteActionOverviewException() {
		return expectedViewPublishedPromoteActionOverviewException;
	}
}
