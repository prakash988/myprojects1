package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization rule volume restriction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2022 10:05
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionOTO
		extends BCiFinancialApprovalAuthorizationRuleMandantRestrictionOTO,
		BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO {

}
