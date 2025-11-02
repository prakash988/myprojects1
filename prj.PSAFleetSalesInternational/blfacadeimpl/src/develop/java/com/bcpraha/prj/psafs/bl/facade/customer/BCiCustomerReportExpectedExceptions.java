package com.bcpraha.prj.psafs.bl.facade.customer;

/**
 * <p>
 * Title: {@link BCiCustomerReportExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer report expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2021 10:24
 */
public interface BCiCustomerReportExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCustomerReportDetailViewingException();

	/**
	 * @return expected expected exception
	 */
	Class<?> getExpectedCustomerReportGenerationException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCustomerLeaserProtocolCarModelVersionReportGenerationException();

}
