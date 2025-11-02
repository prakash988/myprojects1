package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalAuthorizationRuleFacadeTestParameter}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 30.06.2022 7:04
 */
public class BCcFinancialApprovalAuthorizationRuleFacadeTestParameter extends BCcCommonTestParameter implements BCiFinancialApprovalAuthorizationRuleFacadeTestParameter{

	private final BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aFinancialApprovalAuthorizationRuleTestParameter financial approval authorization rule test parameter
	 */
	public BCcFinancialApprovalAuthorizationRuleFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiFinancialApprovalAuthorizationRuleTestParameter aFinancialApprovalAuthorizationRuleTestParameter) {
		super(aUserTestParameter);
		financialApprovalAuthorizationRuleTestParameter = aFinancialApprovalAuthorizationRuleTestParameter;
	}

	@Override
	public BCiFinancialApprovalAuthorizationRuleTestParameter getFinancialApprovalAuthorizationRuleTestParameter() {
		return financialApprovalAuthorizationRuleTestParameter;
	}
}
