package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleFacadeTestParameter}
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
 * @date 30.06.2022 6:48
 */
public interface BCiFinancialApprovalAuthorizationRuleFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return financial approval test parameter
	 */
	BCiFinancialApprovalAuthorizationRuleTestParameter getFinancialApprovalAuthorizationRuleTestParameter();
}
