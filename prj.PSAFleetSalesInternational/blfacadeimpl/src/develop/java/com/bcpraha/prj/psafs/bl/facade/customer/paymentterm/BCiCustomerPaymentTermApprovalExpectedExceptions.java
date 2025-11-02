package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer payment term approval expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.04.2023 16:02
 */
public interface BCiCustomerPaymentTermApprovalExpectedExceptions {

	Class<?> getExpectedCustomerPaymentTermApprovalListViewException();

	Class<?> getExpectedCustomerPaymentTermApprovalListExportException();

	Class<?> getExpectedCustomerPaymentTermApprovalAuthorizationViewException();

	Class<?> getExpectedCustomerPaymentTermApprovalAuthorizationModificationException();

}
