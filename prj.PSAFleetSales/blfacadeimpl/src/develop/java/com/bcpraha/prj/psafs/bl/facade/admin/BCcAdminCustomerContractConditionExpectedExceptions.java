package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcAdminCustomerContractConditionExpectedExceptions}
 * </p>
 * <p>
 * Description: Admin customer contract expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Sep 24, 2014 10:16:29 AM
 */
public class BCcAdminCustomerContractConditionExpectedExceptions extends BCcExpectedExceptions implements
		BCiAdminCustomerContractConditionExpectedExceptions {

	private final Class<?> expectedCustomerContractConditionValidationException;
	private final Class<?> expectedCustomerContractConditionImportException;
	private final Class<?> expectedCustomerContractPeriodsSplittingException;
	private final Class<?> expectedGetCustomerContractConditionDataExportException;

	/**
	 * Constructs {@link BCcAdminCustomerContractConditionExpectedExceptions}
	 *
	 * @param aExpectedException expected exception
	 */
	public BCcAdminCustomerContractConditionExpectedExceptions(Class<?> aExpectedException) {
		super(aExpectedException);
		expectedCustomerContractPeriodsSplittingException = aExpectedException;
		expectedCustomerContractConditionImportException = aExpectedException;
		expectedCustomerContractConditionValidationException = aExpectedException;
		expectedGetCustomerContractConditionDataExportException = aExpectedException;
	}

	/**
	 * Constructs {@link BCcExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aCustomerContractConditionValidationExceptionClass customer contract condition
	 * 		validation expected exception
	 * @param aCustomerContractConditionImportExceptionClass customer contract condition import
	 * 		expected exception
	 * @param aCustomerContractPeriodsSplittingExceptionClass customer contract condition
	 * 		periods splitting expected exception
	 * @param aGetCustomerContractConditionDataExportException customer contract condition data export expected exception
	 */
	public BCcAdminCustomerContractConditionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aCustomerContractConditionValidationExceptionClass,
			Class<?> aCustomerContractConditionImportExceptionClass,
			Class<?> aCustomerContractPeriodsSplittingExceptionClass,
			Class<?> aGetCustomerContractConditionDataExportException) {

		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);

		expectedCustomerContractConditionValidationException = aCustomerContractConditionValidationExceptionClass;
		expectedCustomerContractConditionImportException = aCustomerContractConditionImportExceptionClass;
		expectedCustomerContractPeriodsSplittingException = aCustomerContractPeriodsSplittingExceptionClass;
		expectedGetCustomerContractConditionDataExportException = aGetCustomerContractConditionDataExportException;
	}

	@Override
	public Class<?> getExpectedCustomerContractConditionValidationException() {
		return expectedCustomerContractConditionValidationException;
	}

	@Override
	public Class<?> getExpectedCustomerContractConditionImportException() {
		return expectedCustomerContractConditionImportException;
	}

	@Override
	public Class<?> getExpectedCustomerContractPeriodsSplittingException() {
		return expectedCustomerContractPeriodsSplittingException;
	}

	@Override
	public Class<?> getExpectedGetCustomerContractConditionDataExportException() {
		return expectedGetCustomerContractConditionDataExportException;
	}

}
