package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer contract employee certificate expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 9. 12. 2015 13:51:54
 * @version $Rev$
 */
public interface BCiCustomerContractEmployeeCertificateExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected customer contract employee certificate report generation exception
	 */
	Class<?> getExpectedCustomerContractEmployeeCertificateReportGenerationException();

}
