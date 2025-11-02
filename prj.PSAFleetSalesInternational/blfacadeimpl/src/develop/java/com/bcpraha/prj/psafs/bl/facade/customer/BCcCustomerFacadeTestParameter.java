package com.bcpraha.prj.psafs.bl.facade.customer;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer test parameter implementation (wraps customer test parameter, customer
 * person test parameter and customer document test parameter)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.stepan
 * @version $Rev$
 * @date 17.9.2013 8:52:37
 */
public class BCcCustomerFacadeTestParameter extends BCcCommonTestParameter implements BCiCustomerFacadeTestParameter {

	private final BCiCustomerTestParameter customerTestParameter;
	private final BCiCustomerReportTestParameter customerReportTestParameter;
	private final BCiCustomerPersonTestParameter customerPersonTestParameter;
	private final BCiCustomerDocumentTestParameter customerDocumentTestParameter;
	private final BCiCustomerRrdiNumberTestParameter customerRrdiNumberTestParameter;

	/**
	 * Constructs {@link BCcCustomerFacadeTestParameter}
	 *
	 * @param aUser user test parameter
	 * @param aCustomerTestParameter customer test parameter
	 * @param aCustomerReportTestParameter customer report test parameter
	 * @param aCustomerPersonTestParameter customer person test parameter
	 * @param aCustomerDocumentTestParameter customer document test parameter
	 * @param aCustomerRrdiNumberTestParameter customer rrdi number test parameter
	 */
	public BCcCustomerFacadeTestParameter(
			BCiUserTestParameter aUser,
			BCiCustomerTestParameter aCustomerTestParameter,
			BCiCustomerReportTestParameter aCustomerReportTestParameter,
			BCiCustomerPersonTestParameter aCustomerPersonTestParameter,
			BCiCustomerDocumentTestParameter aCustomerDocumentTestParameter,
			BCiCustomerRrdiNumberTestParameter aCustomerRrdiNumberTestParameter) {

		super(aUser);
		this.customerTestParameter = aCustomerTestParameter;
		this.customerReportTestParameter = aCustomerReportTestParameter;
		this.customerPersonTestParameter = aCustomerPersonTestParameter;
		this.customerDocumentTestParameter = aCustomerDocumentTestParameter;
		this.customerRrdiNumberTestParameter = aCustomerRrdiNumberTestParameter;
	}

	@Override
	public BCiCustomerTestParameter getCustomerTestParameter() {
		return this.customerTestParameter;
	}

	@Override
	public BCiCustomerReportTestParameter getCustomerReportTestParameter() {
		return customerReportTestParameter;
	}

	@Override
	public BCiCustomerPersonTestParameter getCustomerPersonTestParameter() {
		return this.customerPersonTestParameter;
	}

	@Override
	public BCiCustomerDocumentTestParameter getCustomerDocumentTestParameter() {
		return this.customerDocumentTestParameter;
	}

	@Override
	public BCiCustomerRrdiNumberTestParameter getCustomerRrdiNumberTestParameter() {
		return customerRrdiNumberTestParameter;
	}
}
