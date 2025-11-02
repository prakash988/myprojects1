package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol request car model expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 5:56 PM
 */
public class BCcProtocolRequestCarModelExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolRequestCarModelExpectedExceptions {

	private final Class<?> expectedProtocolRequestCarModelBulkApprovalException;
	private final Class<?> expectedProtocolRequestCarModelBulkRejectionException;
	private final Class<?> expectedViewProtocolRequestCarModelDetailException;
	private final Class<?> expectedProtocolRequestCarModelReplacingException;
	private final Class<?> expectedProtocolRequestCarModelModificationException;
	private final Class<?> expectedProtocolRequestCarModelStateSwitchingException;
	private final Class<?> expectedProtocolRequestCarModelResettingException;
	private final Class<?> expectedViewCarModelDetailException;
	private final Class<?> expectedViewCarModelDetailForNewException;
	private final Class<?> expectedCarModelCreationException;
	private final Class<?> expectedCarModelModificationException;
	private final Class<?> expectedCarModelAddingException;
	private final Class<?> expectedAvailableCarModelListException;
	private final Class<?> expectedCarModelListAddingException;
	private final Class<?> expectedAvailableCarModelDetailException;
	private final Class<?> expectedFindResponsibleUsersException;
	private final Class<?> expectedProfitabilityStudyCarModelDetailException;

	/**
	 * Constructs {@link BCcProtocolRequestCarModelExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolRequestCarModelExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolRequestCarModelBulkApprovalException = aExceptionClass;
		expectedProtocolRequestCarModelBulkRejectionException = aExceptionClass;
		expectedViewProtocolRequestCarModelDetailException = aExceptionClass;
		expectedProtocolRequestCarModelReplacingException = aExceptionClass;
		expectedProtocolRequestCarModelModificationException = aExceptionClass;
		expectedProtocolRequestCarModelStateSwitchingException = aExceptionClass;
		expectedProtocolRequestCarModelResettingException = aExceptionClass;
		expectedViewCarModelDetailException = aExceptionClass;
		expectedViewCarModelDetailForNewException = aExceptionClass;
		expectedCarModelCreationException = aExceptionClass;
		expectedCarModelModificationException = aExceptionClass;
		expectedCarModelAddingException = aExceptionClass;
		expectedAvailableCarModelListException = aExceptionClass;
		expectedFindResponsibleUsersException = aExceptionClass;
		expectedCarModelListAddingException = aExceptionClass;
		expectedAvailableCarModelDetailException = aExceptionClass;
		expectedProfitabilityStudyCarModelDetailException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedProtocolRequestCarModelBulkApprovalException exception class
	 * @param aExpectedProtocolRequestCarModelBulkRejectionException  exception class
	 * @param aExpectedViewProtocolRequestCarModelDetailException exception class
	 * @param aExpectedProtocolRequestCarModelReplacingException exception class
	 * @param aExpectedProtocolRequestCarModelModificationException exception class
	 * @param aExpectedProtocolRequestCarModelStateSwitchingException exception class
	 * @param aExpectedProtocolRequestCarModelResettingException exception class
	 * @param aExpectedViewCarModelDetailException exception class
	 * @param aExpectedViewCarModelDetailForNewException exception class
	 * @param aExpectedCarModelCreationException exception class
	 * @param aExpectedCarModelModificationException exception class
	 * @param aExpectedCarModelAddingException exception class
	 * @param aExpectedAvailableCarModelListException exception class
	 * @param aExpectedCarModelListAddingException exception class
	 * @param aExpectedAvailableCarModelDetailException exception class
	 * @param aExpectedFindResponsibleUsersException exception class
	 * @param aExpectedProfitabilityStudyCarModelDetailException exception class
	 */
	public BCcProtocolRequestCarModelExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolRequestCarModelBulkApprovalException,
			Class<?> aExpectedProtocolRequestCarModelBulkRejectionException,
			Class<?> aExpectedViewProtocolRequestCarModelDetailException,
			Class<?> aExpectedProtocolRequestCarModelReplacingException,
			Class<?> aExpectedProtocolRequestCarModelModificationException,
			Class<?> aExpectedProtocolRequestCarModelStateSwitchingException,
			Class<?> aExpectedProtocolRequestCarModelResettingException,
			Class<?> aExpectedViewCarModelDetailException,
			Class<?> aExpectedViewCarModelDetailForNewException,
			Class<?> aExpectedCarModelCreationException,
			Class<?> aExpectedCarModelModificationException,
			Class<?> aExpectedCarModelAddingException,
			Class<?> aExpectedAvailableCarModelListException,
			Class<?> aExpectedCarModelListAddingException,
			Class<?> aExpectedAvailableCarModelDetailException,
			Class<?> aExpectedFindResponsibleUsersException,
			Class<?> aExpectedProfitabilityStudyCarModelDetailException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolRequestCarModelBulkApprovalException = aExpectedProtocolRequestCarModelBulkApprovalException;
		expectedProtocolRequestCarModelBulkRejectionException = aExpectedProtocolRequestCarModelBulkRejectionException;
		expectedViewProtocolRequestCarModelDetailException = aExpectedViewProtocolRequestCarModelDetailException;
		expectedProtocolRequestCarModelReplacingException = aExpectedProtocolRequestCarModelReplacingException;
		expectedProtocolRequestCarModelModificationException = aExpectedProtocolRequestCarModelModificationException;
		expectedProtocolRequestCarModelStateSwitchingException = aExpectedProtocolRequestCarModelStateSwitchingException;
		expectedProtocolRequestCarModelResettingException = aExpectedProtocolRequestCarModelResettingException;
		expectedViewCarModelDetailException = aExpectedViewCarModelDetailException;
		expectedViewCarModelDetailForNewException = aExpectedViewCarModelDetailForNewException;
		expectedCarModelCreationException = aExpectedCarModelCreationException;
		expectedCarModelModificationException = aExpectedCarModelModificationException;
		expectedCarModelAddingException = aExpectedCarModelAddingException;
		expectedAvailableCarModelListException = aExpectedAvailableCarModelListException;
		expectedCarModelListAddingException = aExpectedCarModelListAddingException;
		expectedAvailableCarModelDetailException = aExpectedAvailableCarModelDetailException;
		expectedFindResponsibleUsersException = aExpectedFindResponsibleUsersException;
		expectedProfitabilityStudyCarModelDetailException = aExpectedProfitabilityStudyCarModelDetailException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestCarModelBulkApprovalException() {
		return expectedProtocolRequestCarModelBulkApprovalException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestCarModelBulkRejectionException() {
		return expectedProtocolRequestCarModelBulkRejectionException;
	}

	@Override
	public Class<?> getExpectedViewProtocolRequestCarModelDetailException() {
		return expectedViewProtocolRequestCarModelDetailException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestCarModelReplacingException() {
		return expectedProtocolRequestCarModelReplacingException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestCarModelModificationException() {
		return expectedProtocolRequestCarModelModificationException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestCarModelStateSwitchingException() {
		return expectedProtocolRequestCarModelStateSwitchingException;
	}

	@Override
	public Class<?> getExpectedProtocolRequestCarModelResettingException() {
		return expectedProtocolRequestCarModelResettingException;
	}

	@Override
	public Class<?> getExpectedViewCarModelDetailException() {
		return expectedViewCarModelDetailException;
	}

	@Override
	public Class<?> getExpectedViewCarModelDetailForNewException() {
		return expectedViewCarModelDetailForNewException;
	}

	@Override
	public Class<?> getExpectedCarModelCreationException() {
		return expectedCarModelCreationException;
	}

	@Override
	public Class<?> getExpectedCarModelModificationException() {
		return expectedCarModelModificationException;
	}

	@Override
	public Class<?> getExpectedCarModelAddingException() {
		return expectedCarModelAddingException;
	}

	@Override
	public Class<?> getExpectedAvailableCarModelListException() {
		return expectedAvailableCarModelListException;
	}

	@Override
	public Class<?> getExpectedCarModelListAddingException() {
		return expectedCarModelListAddingException;
	}

	@Override
	public Class<?> getExpectedAvailableCarModelDetailException() {
		return expectedAvailableCarModelDetailException;
	}

	@Override
	public Class<?> getExpectedFindResponsibleUsersException() {
		return expectedFindResponsibleUsersException;
	}

	@Override
	public Class<?> getExpectedProfitabilityStudyCarModelDetailException() {
		return expectedProfitabilityStudyCarModelDetailException;
	}
}
