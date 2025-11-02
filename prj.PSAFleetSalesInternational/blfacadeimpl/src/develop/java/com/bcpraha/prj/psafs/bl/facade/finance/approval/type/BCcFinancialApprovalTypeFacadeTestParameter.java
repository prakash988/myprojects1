package com.bcpraha.prj.psafs.bl.facade.finance.approval.type;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTypeFacadeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Type Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 14:51
 */
public class BCcFinancialApprovalTypeFacadeTestParameter extends BCcCommonTestParameter
		implements BCiFinancialApprovalTypeFacadeTestParameter {

	private final BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter;
	private final BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalTypeTestParameter financial approval type test parameter
	 * @param aFinancialApprovalTypeAuthorizationTestParameter financial approval type authorization test parameter
	 */
	public BCcFinancialApprovalTypeFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiFinancialApprovalTypeTestParameter aFinancialApprovalTypeTestParameter,
			BCiFinancialApprovalTypeAuthorizationTestParameter aFinancialApprovalTypeAuthorizationTestParameter) {
		super(aUserTestParameter);
		financialApprovalTypeTestParameter = aFinancialApprovalTypeTestParameter;
		financialApprovalTypeAuthorizationTestParameter = aFinancialApprovalTypeAuthorizationTestParameter;
	}

	@Override
	public BCiFinancialApprovalTypeTestParameter getFinancialApprovalTypeTestParameter() {
		return financialApprovalTypeTestParameter;
	}

	@Override
	public BCiFinancialApprovalTypeAuthorizationTestParameter getFinancialApprovalTypeAuthorizationTestParameter() {
		return financialApprovalTypeAuthorizationTestParameter;
	}

}
