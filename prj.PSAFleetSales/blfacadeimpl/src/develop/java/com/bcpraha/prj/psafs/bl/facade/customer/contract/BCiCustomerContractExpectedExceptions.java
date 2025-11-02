package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerContractExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer contract expected exceptions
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
 * @date 20. 1. 2014 14:17:07
 */
public interface BCiCustomerContractExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return customer contract overview viewing exception
	 */
	Class<?> getExpectedCustomerContractOverviewViewingException();

	/**
	 * @return customer contract overview viewing exception
	 */
	Class<?> getExpectedCustomerContractDataViewingException();

	/**
	 * @return customer contract overview viewing exception
	 */
	Class<?> getExpectedCustomerContractBonusVievingException();

	/**
	 * @return current customer contract viewing exception
	 */
	Class<?> getExpectedCurrentCustomerContractViewingException();

	/**
	 * @return customer contract period car model adding exception
	 */
	Class<?> getExpectedCustomerContractPeriodCarModelAddingException();

	/**
	 * @return expected customer contract report generation exception
	 */
	Class<?> getExpectedCustomerContractReportGenerationException();

	/**
	 * @return expected customer contract bonus report generation exception
	 */
	Class<?> getExpectedCustomerContractBonusReportGenerationException();

	/**
	 * @return expected customer contract appendix1 report generation exception
	 */
	Class<?> getExpectedCustomerContractAppendix1ReportGenerationException();

	/**
	 * @return expected customer contract appendixB report generation exception
	 */
	Class<?> getExpectedCustomerContractAppendixBReportGenerationException();

}
