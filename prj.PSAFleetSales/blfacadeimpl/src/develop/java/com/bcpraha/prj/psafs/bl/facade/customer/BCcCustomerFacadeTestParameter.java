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
 * @date 17.9.2013 8:52:37
 * @version $Rev$
 */
public class BCcCustomerFacadeTestParameter extends BCcCommonTestParameter implements BCiCustomerFacadeTestParameter {

	private final BCiCustomerTestParameter customerTestParameter;
	private final BCiCustomerPersonTestParameter customerPersonTestParameter;
	private final BCiCustomerDocumentTestParameter customerDocumentTestParameter;

	/**
	 * Constructs {@link BCcCustomerFacadeTestParameter}
	 * 
	 * @param aUser user test parameter
	 * @param aCustomerTestParameter customer test parameter
	 * @param aCustomerPersonTestParameter customer person test parameter
	 * @param aCustomerDocumentTestParameter customer document test parameter
	 */
	public BCcCustomerFacadeTestParameter(
			BCiUserTestParameter aUser,
			BCiCustomerTestParameter aCustomerTestParameter,
			BCiCustomerPersonTestParameter aCustomerPersonTestParameter,
			BCiCustomerDocumentTestParameter aCustomerDocumentTestParameter) {

		super(aUser);
		this.customerTestParameter = aCustomerTestParameter;
		this.customerPersonTestParameter = aCustomerPersonTestParameter;
		this.customerDocumentTestParameter = aCustomerDocumentTestParameter;
	}

	@Override
	public BCiCustomerTestParameter getCustomerTestParameter() {
		return this.customerTestParameter;
	}

	@Override
	public BCiCustomerPersonTestParameter getCustomerPersonTestParameter() {
		return this.customerPersonTestParameter;
	}

	@Override
	public BCiCustomerDocumentTestParameter getCustomerDocumentTestParameter() {
		return this.customerDocumentTestParameter;
	}
}
