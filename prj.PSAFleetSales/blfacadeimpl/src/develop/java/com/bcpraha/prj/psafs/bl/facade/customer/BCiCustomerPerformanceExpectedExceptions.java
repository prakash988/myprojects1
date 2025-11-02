package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerPerformanceExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer performance expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 14. 11. 2016 16:10:17
 */
public interface BCiCustomerPerformanceExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected customer performance overview viewing exceptions
	 */
	Class<?> getExpectedCustomerPerformanceOverviewViewingException();

	/**
	 * @return expected customer performance report generation exception
	 */
	Class<?> getExpectedCustomerPerformanceReportGenerationException();
}
