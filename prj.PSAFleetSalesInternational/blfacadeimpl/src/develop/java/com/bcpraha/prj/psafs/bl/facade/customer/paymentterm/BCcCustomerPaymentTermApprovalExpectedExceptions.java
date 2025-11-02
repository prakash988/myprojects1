package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalExpectedExceptions}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.04.2023 16:14
 */
public class BCcCustomerPaymentTermApprovalExpectedExceptions implements BCiCustomerPaymentTermApprovalExpectedExceptions {

	private final Class<?> expectedCustomerPaymentTermApprovalListViewException;
	private final Class<?> expectedCustomerPaymentTermApprovalListExportException;
	private final Class<?> expectedCustomerPaymentTermApprovalAuthorizationViewException;
	private final Class<?> expectedCustomerPaymentTermApprovalAuthorizationModificationException;

	/**
	 * @param aExpectedException expected exception
	 */
	public BCcCustomerPaymentTermApprovalExpectedExceptions(Class<?> aExpectedException) {
		expectedCustomerPaymentTermApprovalListViewException = aExpectedException;
		expectedCustomerPaymentTermApprovalListExportException = aExpectedException;
		expectedCustomerPaymentTermApprovalAuthorizationViewException = aExpectedException;
		expectedCustomerPaymentTermApprovalAuthorizationModificationException = aExpectedException;
	}

	/**
	 * @param aExpectedCustomerPaymentTermApprovalListViewException expected exception
	 * @param aExpectedCustomerPaymentTermApprovalListExportException expected exception
	 * @param aExpectedCustomerPaymentTermApprovalAuthorizationViewException expected exception
	 * @param aExpectedCustomerPaymentTermApprovalAuthorizationModificationException expected exception
	 */
	public BCcCustomerPaymentTermApprovalExpectedExceptions(
			Class<?> aExpectedCustomerPaymentTermApprovalListViewException,
			Class<?> aExpectedCustomerPaymentTermApprovalListExportException,
			Class<?> aExpectedCustomerPaymentTermApprovalAuthorizationViewException,
			Class<?> aExpectedCustomerPaymentTermApprovalAuthorizationModificationException) {
		expectedCustomerPaymentTermApprovalListViewException = aExpectedCustomerPaymentTermApprovalListViewException;
		expectedCustomerPaymentTermApprovalListExportException = aExpectedCustomerPaymentTermApprovalListExportException;
		expectedCustomerPaymentTermApprovalAuthorizationViewException = aExpectedCustomerPaymentTermApprovalAuthorizationViewException;
		expectedCustomerPaymentTermApprovalAuthorizationModificationException = aExpectedCustomerPaymentTermApprovalAuthorizationModificationException;
	}

	@Override
	public Class<?> getExpectedCustomerPaymentTermApprovalListViewException() {
		return expectedCustomerPaymentTermApprovalListViewException;
	}

	@Override
	public Class<?> getExpectedCustomerPaymentTermApprovalListExportException() {
		return expectedCustomerPaymentTermApprovalListExportException;
	}

	@Override
	public Class<?> getExpectedCustomerPaymentTermApprovalAuthorizationViewException() {
		return expectedCustomerPaymentTermApprovalAuthorizationViewException;
	}

	@Override
	public Class<?> getExpectedCustomerPaymentTermApprovalAuthorizationModificationException() {
		return expectedCustomerPaymentTermApprovalAuthorizationModificationException;
	}
}
