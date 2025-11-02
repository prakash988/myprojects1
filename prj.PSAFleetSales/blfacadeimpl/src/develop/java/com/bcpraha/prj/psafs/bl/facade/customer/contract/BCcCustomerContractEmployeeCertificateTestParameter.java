package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateTestParameter}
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
 * @date 5. 12. 2015 12:57:30
 * @version $Rev$
 */
public class BCcCustomerContractEmployeeCertificateTestParameter extends BCcCommonTestParameter implements BCiCustomerContractEmployeeCertificateTestParameter {

	private final BCcDataId customerContractEmployeeCertificateId;
	private final Integer expectedCustomerContractEmployeeCertificateCount;
	private final BCiCustomerContractEmployeeCertificateExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCustomerContractEmployeeCertificateTestParameter}
	 * 
	 * @param aUserTestParameter User test parameter
	 * @param aCustomerContractEmployeeCertificateId customer contract employee certificate id
	 * @param aExpectedCustomerContractEmployeeCertificateCount Expected customer contract employee
	 *        certificate count
	 * @param aExpectedExceptions Expected exceptions
	 */
	public BCcCustomerContractEmployeeCertificateTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCustomerContractEmployeeCertificateId,
			Integer aExpectedCustomerContractEmployeeCertificateCount,
			BCiCustomerContractEmployeeCertificateExpectedExceptions aExpectedExceptions) {

		super(aUserTestParameter);
		this.customerContractEmployeeCertificateId = aCustomerContractEmployeeCertificateId;
		this.expectedCustomerContractEmployeeCertificateCount = aExpectedCustomerContractEmployeeCertificateCount;
		this.expectedExceptions = aExpectedExceptions;

	}

	@Override
	public BCcDataId getCustomerContractEmployeeCertificateId() {
		return customerContractEmployeeCertificateId;
	}

	@Override
	public BCiCustomerContractEmployeeCertificateExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public Integer getExpectedCustomerContractEmployeeCertificateCount() {
		return expectedCustomerContractEmployeeCertificateCount;
	}

}
