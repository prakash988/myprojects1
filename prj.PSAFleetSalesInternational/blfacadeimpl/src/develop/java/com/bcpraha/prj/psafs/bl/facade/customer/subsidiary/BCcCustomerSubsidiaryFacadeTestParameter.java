package com.bcpraha.prj.psafs.bl.facade.customer.subsidiary;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer subsidiary facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 6:10 PM
 */
public class BCcCustomerSubsidiaryFacadeTestParameter extends BCcCommonTestParameter implements BCiCustomerSubsidiaryFacadeTestParameter {

	private final BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aCustomerSubsidiaryTestParameter customer subsidiary test parameter
	 */
	public BCcCustomerSubsidiaryFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiCustomerSubsidiaryTestParameter aCustomerSubsidiaryTestParameter) {
		super(aUserTestParameter);
		customerSubsidiaryTestParameter = aCustomerSubsidiaryTestParameter;
	}

	@Override
	public BCiCustomerSubsidiaryTestParameter getCustomerSubsidiaryTestParameter() {
		return customerSubsidiaryTestParameter;
	}
}
