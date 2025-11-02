package com.bcpraha.prj.psafs.bl.facade.finance.approval.rule;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleExpectedExceptions}
 * </p>
 * <p>
 * Description: Financial Approval Authorization Rule Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 30.06.2022 6:50
 */
public interface BCiFinancialApprovalAuthorizationRuleExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected financial approval authorization rule detail for new viewing exception
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationRuleDetailForNewViewingException();

	/**
	 * @return expected financial approval authorization rule attributes validation exception
	 */
	Class<?> getExpectedFinancialApprovalAuthorizationRuleAttributesValidationException();
}
