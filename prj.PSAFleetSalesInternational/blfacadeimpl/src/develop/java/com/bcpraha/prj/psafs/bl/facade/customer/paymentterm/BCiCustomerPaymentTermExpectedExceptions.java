package com.bcpraha.prj.psafs.bl.facade.customer.paymentterm;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer payment term expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 11:40
 */
public interface BCiCustomerPaymentTermExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCustomerSubsidiaryReleasingException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCustomerSubsidiaryCancellationException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCustomerSubsidiaryTerminationException();

}
