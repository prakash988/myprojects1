package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerContractEmployeeCertificateTestParameter}
 * </p>
 * <p>
 * Description: Customer contract employee certificate test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @date 5. 12. 2015 12:47:10
 * @version $Rev$
 */
public interface BCiCustomerContractEmployeeCertificateTestParameter extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiCustomerContractEmployeeCertificateExpectedExceptions> {

	/**
	 * Gets customer contract employee certificate id
	 * 
	 * @return customer contract employee certificate id
	 */
	BCcDataId getCustomerContractEmployeeCertificateId();

	/**
	 * Gets expected number of certificates
	 * 
	 * @return expected number of certificates
	 */
	Integer getExpectedCustomerContractEmployeeCertificateCount();

}
