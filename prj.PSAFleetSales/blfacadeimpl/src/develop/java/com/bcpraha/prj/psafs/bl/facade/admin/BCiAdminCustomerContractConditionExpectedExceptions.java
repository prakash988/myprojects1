package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiAdminCustomerContractConditionExpectedExceptions}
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
 * @date Sep 24, 2014 10:12:29 AM
 * @version $Rev$
 */
public interface BCiAdminCustomerContractConditionExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected customer contract condition validation exception
	 */
	Class<?> getExpectedCustomerContractConditionValidationException();

	/**
	 * @return expected customer contract condition import exception
	 */
	Class<?> getExpectedCustomerContractConditionImportException();

	/**
	 * @return expected customer contract period splitting exception
	 */
	Class<?> getExpectedCustomerContractPeriodsSplittingException();

	/**
	 * @return expected get customer contract condition data export exception
	 */
	Class<?> getExpectedGetCustomerContractConditionDataExportException();
}
