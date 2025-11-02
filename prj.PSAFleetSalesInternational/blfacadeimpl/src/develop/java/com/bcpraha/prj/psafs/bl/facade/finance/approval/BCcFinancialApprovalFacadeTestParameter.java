package com.bcpraha.prj.psafs.bl.facade.finance.approval;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.authorization.BCiFinancialApprovalAuthorizationTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalFacadeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 16:01
 */
public class BCcFinancialApprovalFacadeTestParameter extends BCcCommonTestParameter implements BCiFinancialApprovalFacadeTestParameter {

	private final BCiFinancialApprovalTestParameter financialApprovalTestParameter;
	private final BCiFinancialApprovalAuthorizationTestParameter financialApprovalAuthorizationTestParameter;
	private final BCiFinancialApprovalRequestTestParameter financialApprovalRequestTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalTestParameter financial approval test parameter
	 * @param aFinancialApprovalAuthorizationTestParameter financial approval test parameter
	 * @param aFinancialApprovalRequestTestParameter financial approval request test parameter
	 */
	public BCcFinancialApprovalFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiFinancialApprovalTestParameter aFinancialApprovalTestParameter,
			BCiFinancialApprovalAuthorizationTestParameter aFinancialApprovalAuthorizationTestParameter,
			BCiFinancialApprovalRequestTestParameter aFinancialApprovalRequestTestParameter) {
		super(aUserTestParameter);
		financialApprovalTestParameter = aFinancialApprovalTestParameter;
		financialApprovalAuthorizationTestParameter = aFinancialApprovalAuthorizationTestParameter;
		financialApprovalRequestTestParameter = aFinancialApprovalRequestTestParameter;
	}

	@Override
	public BCiFinancialApprovalTestParameter getFinancialApprovalTestParameter() {
		return financialApprovalTestParameter;
	}

	@Override
	public BCiFinancialApprovalAuthorizationTestParameter getFinancialApprovalAuthorizationTestParameter() {
		return financialApprovalAuthorizationTestParameter;
	}

	@Override
	public BCiFinancialApprovalRequestTestParameter getFinancialApprovalRequestTestParameter() {
		return financialApprovalRequestTestParameter;
	}

}
