package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer payment term expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 11:43
 */
public class BCcCustomerPaymentTermExpectedExceptions extends BCcExpectedExceptions implements BCiCustomerPaymentTermExpectedExceptions {

	private final Class<?> expectedCustomerSubsidiaryReleasingException;
	private final Class<?> expectedCustomerSubsidiaryCancellationException;
	private final Class<?> expectedCustomerSubsidiaryTerminationException;

	/**
	 * @param aExceptionClass exception
	 */
	public BCcCustomerPaymentTermExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedCustomerSubsidiaryReleasingException = aExceptionClass;
		expectedCustomerSubsidiaryCancellationException = aExceptionClass;
		expectedCustomerSubsidiaryTerminationException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception
	 * @param aBrowseExportExceptionClass exception
	 * @param aViewDetailExceptionClass exception
	 * @param aCreationExceptionClass exception
	 * @param aModificationExceptionClass exception
	 * @param aDeletionExceptionClass exception
	 * @param aExpectedCustomerSubsidiaryReleasingException exception
	 * @param aExpectedCustomerSubsidiaryCancellationException exception
	 * @param aExpectedCustomerSubsidiaryTerminationException exception
	 */
	public BCcCustomerPaymentTermExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedCustomerSubsidiaryReleasingException,
			Class<?> aExpectedCustomerSubsidiaryCancellationException,
			Class<?> aExpectedCustomerSubsidiaryTerminationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedCustomerSubsidiaryReleasingException = aExpectedCustomerSubsidiaryReleasingException;
		expectedCustomerSubsidiaryCancellationException = aExpectedCustomerSubsidiaryCancellationException;
		expectedCustomerSubsidiaryTerminationException = aExpectedCustomerSubsidiaryTerminationException;
	}

	@Override
	public Class<?> getExpectedCustomerSubsidiaryReleasingException() {
		return expectedCustomerSubsidiaryReleasingException;
	}

	@Override
	public Class<?> getExpectedCustomerSubsidiaryCancellationException() {
		return expectedCustomerSubsidiaryCancellationException;
	}

	@Override
	public Class<?> getExpectedCustomerSubsidiaryTerminationException() {
		return expectedCustomerSubsidiaryTerminationException;
	}
}
