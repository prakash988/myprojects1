package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol authorization expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 10:06 AM
 */
public class BCcProtocolAuthorizationExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolAuthorizationExpectedExceptions {

	private final Class<?> expectedProtocolAuthorizationDefaultDataViewingException;
	private final Class<?> expectedProtocolAuthorizationDataViewingException;
	private final Class<?> expectedProtocolAuthorizationDataExportException;
	private final Class<?> expectedProtocolAuthorizationDataImportException;
	private final Class<?> expectedProtocolAuthorizationCarModelListViewingException;
	private final Class<?> expectedProtocolAuthorizationCarModelListExportException;
	private final Class<?> expectedProtocolAuthorizationRestrictionViewingException;
	private final Class<?> expectedProtocolAuthorizationRestrictionModificationException;
	private final Class<?> expectedProtocolAuthorizationRestrictionHistoryListViewingException;
	private final Class<?> expectedProtocolAuthorizationRestrictionHistoryListExportException;
	private final Class<?> expectedProtocolAuthorizationInconsistencyListViewingException;
	private final Class<?> expectedProtocolAuthorizationInconsistencyListExportException;
	private final Class<?> expectedProtocolAuthorizationRestrictionFindException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcProtocolAuthorizationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolAuthorizationDefaultDataViewingException = aExceptionClass;
		expectedProtocolAuthorizationDataViewingException = aExceptionClass;
		expectedProtocolAuthorizationDataExportException = aExceptionClass;
		expectedProtocolAuthorizationDataImportException = aExceptionClass;
		expectedProtocolAuthorizationCarModelListViewingException = aExceptionClass;
		expectedProtocolAuthorizationCarModelListExportException = aExceptionClass;
		expectedProtocolAuthorizationRestrictionViewingException = aExceptionClass;
		expectedProtocolAuthorizationRestrictionModificationException = aExceptionClass;
		expectedProtocolAuthorizationRestrictionHistoryListViewingException = aExceptionClass;
		expectedProtocolAuthorizationRestrictionHistoryListExportException = aExceptionClass;
		expectedProtocolAuthorizationInconsistencyListViewingException = aExceptionClass;
		expectedProtocolAuthorizationInconsistencyListExportException = aExceptionClass;
		expectedProtocolAuthorizationRestrictionFindException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedProtocolAuthorizationDefaultDataViewingException e
	 * @param aExpectedProtocolAuthorizationDataViewingException e
	 * @param aExpectedProtocolAuthorizationDataExportException e
	 * @param aExpectedProtocolAuthorizationDataImportException e
	 * @param aExpectedProtocolAuthorizationCarModelListViewingException e
	 * @param aExpectedProtocolAuthorizationCarModelListExportException e
	 * @param aExpectedProtocolAuthorizationRestrictionViewingException e
	 * @param aExpectedProtocolAuthorizationRestrictionModificationException e
	 * @param aExpectedProtocolAuthorizationRestrictionHistoryListViewingException e
	 * @param aExpectedProtocolAuthorizationRestrictionHistoryListExportException e
	 * @param aExpectedProtocolAuthorizationInconsistencyListViewingException e
	 * @param aExpectedProtocolAuthorizationInconsistencyListExportException e
	 * @param aExpectedProtocolAuthorizationRestrictionFindException e
	 */
	public BCcProtocolAuthorizationExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolAuthorizationDefaultDataViewingException,
			Class<?> aExpectedProtocolAuthorizationDataViewingException,
			Class<?> aExpectedProtocolAuthorizationDataExportException,
			Class<?> aExpectedProtocolAuthorizationDataImportException,
			Class<?> aExpectedProtocolAuthorizationCarModelListViewingException,
			Class<?> aExpectedProtocolAuthorizationCarModelListExportException,
			Class<?> aExpectedProtocolAuthorizationRestrictionViewingException,
			Class<?> aExpectedProtocolAuthorizationRestrictionModificationException,
			Class<?> aExpectedProtocolAuthorizationRestrictionHistoryListViewingException,
			Class<?> aExpectedProtocolAuthorizationRestrictionHistoryListExportException,
			Class<?> aExpectedProtocolAuthorizationInconsistencyListViewingException,
			Class<?> aExpectedProtocolAuthorizationInconsistencyListExportException,
			Class<?> aExpectedProtocolAuthorizationRestrictionFindException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolAuthorizationDefaultDataViewingException = aExpectedProtocolAuthorizationDefaultDataViewingException;
		expectedProtocolAuthorizationDataViewingException = aExpectedProtocolAuthorizationDataViewingException;
		expectedProtocolAuthorizationDataExportException = aExpectedProtocolAuthorizationDataExportException;
		expectedProtocolAuthorizationDataImportException = aExpectedProtocolAuthorizationDataImportException;
		expectedProtocolAuthorizationCarModelListViewingException = aExpectedProtocolAuthorizationCarModelListViewingException;
		expectedProtocolAuthorizationCarModelListExportException = aExpectedProtocolAuthorizationCarModelListExportException;
		expectedProtocolAuthorizationRestrictionViewingException = aExpectedProtocolAuthorizationRestrictionViewingException;
		expectedProtocolAuthorizationRestrictionModificationException = aExpectedProtocolAuthorizationRestrictionModificationException;
		expectedProtocolAuthorizationRestrictionHistoryListViewingException = aExpectedProtocolAuthorizationRestrictionHistoryListViewingException;
		expectedProtocolAuthorizationRestrictionHistoryListExportException = aExpectedProtocolAuthorizationRestrictionHistoryListExportException;
		expectedProtocolAuthorizationInconsistencyListViewingException = aExpectedProtocolAuthorizationInconsistencyListViewingException;
		expectedProtocolAuthorizationInconsistencyListExportException = aExpectedProtocolAuthorizationInconsistencyListExportException;
		expectedProtocolAuthorizationRestrictionFindException = aExpectedProtocolAuthorizationRestrictionFindException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationDefaultDataViewingException() {
		return expectedProtocolAuthorizationDefaultDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationDataViewingException() {
		return expectedProtocolAuthorizationDataViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationDataExportException() {
		return expectedProtocolAuthorizationDataExportException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationDataImportException() {
		return expectedProtocolAuthorizationDataImportException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationCarModelListViewingException() {
		return expectedProtocolAuthorizationCarModelListViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationCarModelListExportException() {
		return expectedProtocolAuthorizationCarModelListExportException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationRestrictionViewingException() {
		return expectedProtocolAuthorizationRestrictionViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationRestrictionModificationException() {
		return expectedProtocolAuthorizationRestrictionModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationRestrictionHistoryListViewingException() {
		return expectedProtocolAuthorizationRestrictionHistoryListViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationRestrictionHistoryListExportException() {
		return expectedProtocolAuthorizationRestrictionHistoryListExportException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationInconsistencyListViewingException() {
		return expectedProtocolAuthorizationInconsistencyListViewingException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationInconsistencyListExportException() {
		return expectedProtocolAuthorizationInconsistencyListExportException;
	}

	@Override
	public Class<?> getExpectedProtocolAuthorizationRestrictionFindException() {
		return expectedProtocolAuthorizationRestrictionFindException;
	}
}
